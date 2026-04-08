package com.crm.sales.opportunity.config;

import com.crm.sales.common.dto.LeadConvertedEvent;
import com.crm.sales.opportunity.service.OpportunityService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class LeadEventConsumer {

    @Autowired
    private OpportunityService opportunityService;

    @KafkaListener(topics = "lead-conversion-topic", groupId = "opportunity-group")
    public void consumeLeadConversion(LeadConvertedEvent event) {
        log.info("Received Lead Conversion Event: {}", event.getEventId());
        try {
            opportunityService.processLeadConversion(event);
            log.info("Successfully processed opportunity for Lead {}", event.getLeadId());
        } catch (Exception e) {
            log.error("Failed to process event {} - Routing to DLQ...", event.getEventId(), e);
            throw e;
        }
    }
}
