package com.ahgg.erp.fin.model;

import com.ahgg.erp.scm.model.PurchaseOrder;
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
@Table(name = "ap_po_transaction")
public class APPOTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String fromAccount;

    @ManyToOne
    @JoinColumn(name = "ap_account_id",referencedColumnName = "id",nullable = false)
    private APAccount apAccount;

    @ManyToOne
    @JoinColumn(name = "po_id",referencedColumnName = "id",nullable = false)
    private PurchaseOrder purchaseOrder;

    @Column(nullable = false)
    private LocalDateTime transactionDate;

    @Column(nullable = false)
    private Double totalAmount;

    @Column(nullable = false)
    private Double pendingAmount;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false)
    private String transactionType;

    @Column(nullable = false)
    private String format;

    @Column(nullable = false)
    private LocalDateTime validFrom;

    private LocalDateTime validTill;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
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
