package com.ahgg.erp.hrms.service;

import com.ahgg.erp.hrms.dao.EmployeeDao;
import com.ahgg.erp.hrms.dao.RefreshTokenDao;
import com.ahgg.erp.hrms.dto.EmployeeLoginDto;
import com.ahgg.erp.hrms.dto.EmployeeResponseDto;
import com.ahgg.erp.hrms.model.Employee;
import com.ahgg.erp.hrms.model.RefreshToken;
import com.ahgg.erp.hrms.security.JwtService;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Map;

@Service
public class AuthenticationService {
    private final EmployeeDao employeeDao;
    private final RefreshTokenDao refreshTokenDao;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public AuthenticationService(EmployeeDao employeeDao, RefreshTokenDao refreshTokenDao, JwtService jwtService, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager) {
        this.employeeDao = employeeDao;
        this.refreshTokenDao = refreshTokenDao;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
    }

    public ResponseEntity<EmployeeResponseDto> authenticate(EmployeeLoginDto request,HttpServletResponse response){

        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
            );
        } catch (Exception ex) {
            ex.printStackTrace();
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(null); // Or send an error DTO
        }

        Employee employee = employeeDao.findByEmail(request.getEmail()).orElseThrow(()->new UsernameNotFoundException("Email not found"));
        Map<String,Object> claims = Map.of(
                "employeeId", employee.getId(),
                "name", employee.getName(),
                "role", employee.getJobTitle()
        );

        String accessToken = jwtService.generateAccessToken(employee.getEmail(),claims);
        String refreshTokenString = jwtService.generateRefreshToken(employee.getEmail(),claims);

        RefreshToken refreshToken = RefreshToken.builder()
                .employee(employee)
                .token(refreshTokenString)
                .createdAt(LocalDateTime.now())
                .expiresAt(LocalDateTime.now().plusDays(7))
                .build();
        refreshTokenDao.save(refreshToken);

        setTokenCookie(response, "access_token", accessToken, 60 * 15);  // 15 minutes
        setTokenCookie(response, "refresh_token", refreshTokenString, 60 * 60 * 24 * 7);  // 7 days
        System.out.println("in line 64");
        EmployeeResponseDto dto = new EmployeeResponseDto(
                employee.getId(),
                employee.getName(),
                employee.getEmail(),
                employee.getJobTitle(),
                employee.getPhoneNumber()
        );

        return ResponseEntity.ok(dto);
    }

    private void setTokenCookie(HttpServletResponse response, String name, String value, int maxAgeSeconds) {
        ResponseCookie cookie = ResponseCookie.from(name, value)
                .httpOnly(true)
                .secure(false)
                .path("/")
                .maxAge(maxAgeSeconds)
                .sameSite("Lax") // or "Lax" if you want cross-origin POST login to work
                .build();

        response.addHeader("Set-Cookie", cookie.toString());
    }
    private void clearTokenCookie(HttpServletResponse response, String name) {
        ResponseCookie cookie = ResponseCookie.from(name, "")
                .httpOnly(true)
                .secure(false)  // set to true if using HTTPS
                .path("/")
                .maxAge(0)
                .sameSite("Lax")
                .build();

        response.addHeader("Set-Cookie", cookie.toString());
    }

    public ResponseEntity<EmployeeResponseDto> refreshToken(String refreshToken, HttpServletResponse response) {
        if (!jwtService.isTokenValid(refreshToken, jwtService.extractUsername(refreshToken, false), false)) {
            throw new RuntimeException("Invalid refresh token");
        }
        RefreshToken tokenEntity = refreshTokenDao.findByToken(refreshToken)
                .orElseThrow(() -> new RuntimeException("Refresh token not found in DB"));

        if (tokenEntity.isExpired() || tokenEntity.isRevoked()) {
            throw new RuntimeException("Refresh token is expired or revoked");
        }
        Employee employee = tokenEntity.getEmployee();
        Map<String, Object> claims = Map.of(
                "employeeId", employee.getId(),
                "name", employee.getName(),
                "role", employee.getJobTitle()
        );

        String newAccessToken = jwtService.generateAccessToken(employee.getEmail(),claims);

        setTokenCookie(response, "access_token", newAccessToken, 60 * 15);
        EmployeeResponseDto dto = new EmployeeResponseDto(
                employee.getId(),
                employee.getName(),
                employee.getEmail(),
                employee.getJobTitle(),
                employee.getPhoneNumber()
        );

        return ResponseEntity.ok(dto);

    }

    public ResponseEntity<Void> logout(String refreshToken, HttpServletResponse response) {
if(refreshToken!=null){
    refreshTokenDao.findByToken(refreshToken).ifPresent(token->{token.setRevokedAt(LocalDateTime.now());refreshTokenDao.save(token);});
}
        clearTokenCookie(response, "access_token");
        clearTokenCookie(response, "refresh_token");

        return ResponseEntity.ok().build();
    }

}