package com.crm.sales.lead.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Table(name = "LEADS")
@EntityListeners(AuditingEntityListener.class)
@Data
public class Lead {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "LEAD_SEQ")
    @SequenceGenerator(name = "LEAD_SEQ", sequenceName = "LEAD_SEQ", allocationSize = 1)
    private Long id;

    @Column(name = "FIRST_NAME")
    private String firstName;

    @Column(name = "LAST_NAME")
    private String lastName;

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

    @Column(unique = true, nullable = false)
    private String email;

    private String location;

    private String status = "UNQUALIFIED";

    private Integer score = 0;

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
