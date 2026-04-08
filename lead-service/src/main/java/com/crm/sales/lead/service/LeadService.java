package com.crm.sales.lead.service;

import com.crm.sales.lead.dto.LeadPatchRequest;
import com.crm.sales.lead.dto.LeadRequest;
import com.crm.sales.lead.dto.LeadResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface LeadService {
    LeadResponse createLead(LeadRequest request, Long createdBy);
    LeadResponse getLead(Long id);
    Page<LeadResponse> listLeads(String filter, Pageable pageable);
    LeadResponse updateLead(Long id, LeadRequest request, Long updatedBy);
    LeadResponse patchLead(Long id, LeadPatchRequest request, Long updatedBy);
    void deleteLead(Long id);
    LeadResponse assignLead(Long id, Long updatedBy);
    LeadResponse qualifyLead(Long id, Long updatedBy);
    LeadResponse convertToOpportunity(Long id, Long updatedBy);
}
