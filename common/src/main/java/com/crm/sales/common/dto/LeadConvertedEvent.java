package com.crm.sales.common.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LeadConvertedEvent {
    private String version;
    private String eventId;
    private Long leadId;
    private String name;
    private String accountName;
    private String contactName;
    private Long accountId;
    private Long contactId;
    private Long ownerResourceId;
    private String phoneNumber;
    private String timestamp;
}
