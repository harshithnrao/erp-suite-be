package com.ahgg.erp.crm.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.DynamicUpdate;

import java.time.LocalDateTime;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@DynamicUpdate
@Table(name = "lead_follow_up")
public class LeadFollowUp {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "lead_id", referencedColumnName = "id", nullable = false)
    private Lead lead;

    @Column(nullable = false)
    private String visitedBy;

    @Column(nullable = false)
    private String visitedTo;

    @Column(nullable = false)
    private LocalDateTime visitDate;

    @Column(nullable = false)
    private String reasonForVisit;

    @Column(nullable = false)
    private LocalDateTime nextFollowUp;

    @Column(nullable = false)
    private LocalDateTime validFrom;

    private LocalDateTime validTill;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @Column(nullable = false, updatable = false)
    private String createdBy;

    private String modifiedBy;

    private LocalDateTime deletedAt;

    @Version
    private Integer version;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
