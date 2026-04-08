package com.crm.sales.opportunity.service;
import com.crm.sales.common.dto.LeadConvertedEvent;
import com.crm.sales.opportunity.dto.OpportunityPatchRequest;
import com.crm.sales.opportunity.dto.OpportunityRequest;
import com.crm.sales.opportunity.dto.OpportunityResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface OpportunityService {
    OpportunityResponse getOpportunity(Long id);
    Page<OpportunityResponse> listOpportunities(String filter, Pageable pageable);
    OpportunityResponse updateOpportunity(Long id, OpportunityRequest request, Long updatedBy);
    OpportunityResponse patchOpportunity(Long id, OpportunityPatchRequest request, Long updatedBy);
    void deleteOpportunity(Long id);
    OpportunityResponse changeStage(Long id, String newStage, Long updatedBy);
    void processLeadConversion(LeadConvertedEvent event);
}
