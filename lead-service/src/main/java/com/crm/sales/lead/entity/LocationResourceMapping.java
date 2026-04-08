package com.crm.sales.lead.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "LOCATION_RESOURCE_MAPPING")
@Data
public class LocationResourceMapping {
    @Id
    private String location;

    @Column(name = "RESOURCE_ID")
    private Long resourceId;
}
