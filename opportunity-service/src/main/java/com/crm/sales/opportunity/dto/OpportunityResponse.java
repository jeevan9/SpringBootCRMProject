package com.crm.sales.opportunity.dto;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Data
public class OpportunityResponse {
    private Long id;
    private Long leadId;
    private String name;
    private String accountName;
    private String contactName;
    private Long accountId;
    private Long contactId;
    private Long ownerResourceId;
    private String phoneNumber;
    private BigDecimal amount;
    private String salesMethod;
    private String salesStage;
    private Integer winProbability;
    private BigDecimal expectedRevenue;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
