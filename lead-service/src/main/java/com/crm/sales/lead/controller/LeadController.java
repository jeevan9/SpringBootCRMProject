package com.crm.sales.lead.controller;

import com.crm.sales.common.dto.PageResponse;
import com.crm.sales.lead.dto.LeadPatchRequest;
import com.crm.sales.lead.dto.LeadRequest;
import com.crm.sales.lead.dto.LeadResponse;
import com.crm.sales.lead.service.LeadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/leads")
public class LeadController {

    @Autowired
    private LeadService leadService;

    @PostMapping
    public LeadResponse createLead(@RequestBody LeadRequest request, @AuthenticationPrincipal Jwt jwt) {
        Long userId = jwt.getClaim("userId");
        return leadService.createLead(request, userId);
    }

    @GetMapping("/{id}")
    public LeadResponse getLead(@PathVariable Long id) {
        return leadService.getLead(id);
    }

    @GetMapping
    public PageResponse<LeadResponse> listLeads(
            @RequestParam(required = false) String q,
            @RequestParam(defaultValue = "0") int offset,
            @RequestParam(defaultValue = "50") int pageSize) {
        
        Page<LeadResponse> page = leadService.listLeads(q, PageRequest.of(offset / pageSize, pageSize));
        return new PageResponse<>(page.getContent(), offset, pageSize, page.getTotalElements());
    }

    @PutMapping("/{id}")
    public LeadResponse updateLead(@PathVariable Long id, @RequestBody LeadRequest request, @AuthenticationPrincipal Jwt jwt) {
        return leadService.updateLead(id, request, jwt.getClaim("userId"));
    }

    @PatchMapping("/{id}")
    public LeadResponse patchLead(@PathVariable Long id, @RequestBody LeadPatchRequest request, @AuthenticationPrincipal Jwt jwt) {
        return leadService.patchLead(id, request, jwt.getClaim("userId"));
    }

    @DeleteMapping("/{id}")
    public void deleteLead(@PathVariable Long id) {
        leadService.deleteLead(id);
    }

    @PostMapping("/{id}/assign")
    public LeadResponse assignLead(@PathVariable Long id, @AuthenticationPrincipal Jwt jwt) {
        return leadService.assignLead(id, jwt.getClaim("userId"));
    }

    @PostMapping("/{id}/qualify")
    public LeadResponse qualifyLead(@PathVariable Long id, @AuthenticationPrincipal Jwt jwt) {
        return leadService.qualifyLead(id, jwt.getClaim("userId"));
    }

    @PostMapping("/{id}/convert-to-opportunity")
    public LeadResponse convertToOpportunity(@PathVariable Long id, @AuthenticationPrincipal Jwt jwt) {
        return leadService.convertToOpportunity(id, jwt.getClaim("userId"));
    }
}
