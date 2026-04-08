package com.crm.sales.lead.dto;
import lombok.Data;
@Data
public class LeadPatchRequest {
    private String location;
    private Integer score;
}
