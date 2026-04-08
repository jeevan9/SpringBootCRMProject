package com.crm.sales.opportunity.dto;
import lombok.Data;
import java.math.BigDecimal;
@Data
public class OpportunityRequest {
    private String name;
    private String accountName;
    private String contactName;
    private Long accountId;
    private Long contactId;
    private Long ownerResourceId;
    private String phoneNumber;
    private BigDecimal amount;
    private String salesMethod;
}
