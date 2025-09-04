package com.ahgg.erp.hrms.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.Map;
import java.util.function.Function;

@Service
public class JwtService {
    @Value("${jwt.secret.access}")
    private String accessSecret;

    @Value("${jwt.secret.refresh}")
    private String refreshSecret;

    @Value("${jwt.access-token.expiration}")
    private long accessExpire;

    @Value(("${jwt.refresh-token.expiration}"))
    private long refreshExpire;

    private Key accessKey;
    private Key refreshKey;

    @PostConstruct
    public void init(){
        this.accessKey = Keys.hmacShaKeyFor(accessSecret.getBytes());
        this.refreshKey = Keys.hmacShaKeyFor(refreshSecret.getBytes());
    }

    public String generateAccessToken(String subject, Map<String,Object> claims){
        System.out.println("in the generate access token");
        return generateToken(subject,claims,accessExpire,accessKey);
    }

    public String generateRefreshToken(String subject,Map<String,Object> claims){
        return generateToken(subject,claims,refreshExpire,refreshKey);
    }

    private String generateToken(String subject,Map<String,Object>claims,long expTime,Key signingKey){
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(subject)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+expTime))
                .signWith(signingKey, SignatureAlgorithm.HS256)
                .compact();
    }

    public String extractUsername(String token, boolean isAccessToken){
        return extractClaim(token, claims -> claims.getSubject(),isAccessToken);
    }

    public <T>T extractClaim(String token, Function<Claims, T> resolver,boolean isAccessToken){
        Claims claims = extractAllClaims(token,isAccessToken);
        return resolver.apply(claims);
    }

    public boolean isTokenValid(String token, String expectedUsername, boolean isAccessToken) {
        final String username = extractUsername(token,isAccessToken);
        return username.equals(expectedUsername) && !isTokenExpired(token,isAccessToken);
    }

    private boolean isTokenExpired(String token,boolean isAccessToken) {
        return extractExpiration(token,isAccessToken).before(new Date());
    }

    private Date extractExpiration(String token,boolean isAccessToken) {
        return extractClaim(token, Claims::getExpiration,isAccessToken);
    }

    private Claims extractAllClaims(String token, boolean isAccessToken) {
        Key key = isAccessToken ? accessKey : refreshKey;
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}

