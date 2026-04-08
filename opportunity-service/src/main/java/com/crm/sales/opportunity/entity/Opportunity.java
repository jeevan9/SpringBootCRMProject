package com.crm.sales.opportunity.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "OPPORTUNITIES")
@EntityListeners(AuditingEntityListener.class)
@Data
public class Opportunity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "OPTY_SEQ")
    @SequenceGenerator(name = "OPTY_SEQ", sequenceName = "OPTY_SEQ", allocationSize = 1)
    private Long id;

    @Column(name = "LEAD_ID", nullable = false)
    private Long leadId;

    @Column(nullable = false)
    private String name;

    @Column(name = "ACCOUNT_NAME")
    private String accountName;

    @Column(name = "CONTACT_NAME")
    private String contactName;

    @Column(name = "ACCOUNT_ID")
    private Long accountId;

    @Column(name = "CONTACT_ID")
    private Long contactId;

    @Column(name = "OWNER_RESOURCE_ID")
    private Long ownerResourceId;

    @Column(name = "PHONE_NUMBER")
    private String phoneNumber;

    private BigDecimal amount;

    @Column(name = "SALES_METHOD")
    private String salesMethod;

    @Column(name = "SALES_STAGE")
    private String salesStage = "PROSPECTING";

    @Column(name = "WIN_PROBABILITY")
    private Integer winProbability;

    @Column(name = "EXPECTED_REVENUE")
    private BigDecimal expectedRevenue;

    @CreatedBy
    @Column(name = "CREATED_BY", updatable = false)
    private Long createdBy;

    @LastModifiedBy
    @Column(name = "UPDATED_BY")
    private Long updatedBy;

    @CreatedDate
    @Column(name = "CREATED_AT", updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "UPDATED_AT")
    private LocalDateTime updatedAt;
}
