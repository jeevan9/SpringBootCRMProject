package com.crm.sales.lead.dto;
import lombok.Data;
@Data
public class LeadRequest {
    private String firstName;
    private String lastName;
    private String accountName;
    private String contactName;
    private String phoneNumber;
    private String email;
    private String location;
}
