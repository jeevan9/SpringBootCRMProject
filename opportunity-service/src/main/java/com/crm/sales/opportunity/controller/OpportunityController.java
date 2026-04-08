package com.crm.sales.opportunity.controller;

import com.crm.sales.common.dto.PageResponse;
import com.crm.sales.opportunity.dto.OpportunityPatchRequest;
import com.crm.sales.opportunity.dto.OpportunityRequest;
import com.crm.sales.opportunity.dto.OpportunityResponse;
import com.crm.sales.opportunity.service.OpportunityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/opportunities")
public class OpportunityController {

    @Autowired
    private OpportunityService opportunityService;

    @GetMapping("/{id}")
    public OpportunityResponse getOpportunity(@PathVariable Long id) {
        return opportunityService.getOpportunity(id);
    }

    @GetMapping
    public PageResponse<OpportunityResponse> listOpportunities(
            @RequestParam(required = false) String q,
            @RequestParam(defaultValue = "0") int offset,
            @RequestParam(defaultValue = "50") int pageSize) {
        Page<OpportunityResponse> page = opportunityService.listOpportunities(q, PageRequest.of(offset / pageSize, pageSize));
        return new PageResponse<>(page.getContent(), offset, pageSize, page.getTotalElements());
    }

    @PutMapping("/{id}")
    public OpportunityResponse updateOpportunity(@PathVariable Long id, @RequestBody OpportunityRequest request, @AuthenticationPrincipal Jwt jwt) {
        return opportunityService.updateOpportunity(id, request, jwt.getClaim("userId"));
    }

    @PatchMapping("/{id}")
    public OpportunityResponse patchOpportunity(@PathVariable Long id, @RequestBody OpportunityPatchRequest request, @AuthenticationPrincipal Jwt jwt) {
        return opportunityService.patchOpportunity(id, request, jwt.getClaim("userId"));
    }

    @DeleteMapping("/{id}")
    public void deleteOpportunity(@PathVariable Long id) {
        opportunityService.deleteOpportunity(id);
    }

    @PostMapping("/{id}/stage")
    public OpportunityResponse changeStage(@PathVariable Long id, @RequestParam String newStage, @AuthenticationPrincipal Jwt jwt) {
        return opportunityService.changeStage(id, newStage, jwt.getClaim("userId"));
    }
}
