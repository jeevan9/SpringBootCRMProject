package com.crm.sales.opportunity.dto;
import lombok.Data;
import java.math.BigDecimal;
@Data
public class OpportunityPatchRequest {
    private BigDecimal amount;
    private String salesMethod;
}
