package com.crm.sales.auth.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "ROLES")
@Data
public class Role {
    @Id
    @Column(name = "ROLE_ID")
    private Long id;
    
    @Column(name = "ROLE_NAME")
    private String name;
}
