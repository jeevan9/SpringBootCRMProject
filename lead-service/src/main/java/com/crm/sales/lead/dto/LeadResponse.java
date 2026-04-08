package com.crm.sales.lead.dto;
import lombok.Data;
import java.time.LocalDateTime;
@Data
public class LeadResponse {
    private Long id;
    private String firstName;
    private String lastName;
    private String accountName;
    private String contactName;
    private Long accountId;
    private Long contactId;
    private Long ownerResourceId;
    private String phoneNumber;
    private String email;
    private String location;
    private String status;
    private Integer score;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
