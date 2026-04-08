package com.crm.sales.opportunity.service.impl;

import com.crm.sales.common.dto.LeadConvertedEvent;
import com.crm.sales.common.exception.BusinessException;
import com.crm.sales.opportunity.dto.OpportunityPatchRequest;
import com.crm.sales.opportunity.dto.OpportunityRequest;
import com.crm.sales.opportunity.dto.OpportunityResponse;
import com.crm.sales.opportunity.entity.Opportunity;
import com.crm.sales.opportunity.mapper.OpportunityMapper;
import com.crm.sales.opportunity.repository.OpportunityRepository;
import com.crm.sales.opportunity.service.OpportunityService;
import com.crm.sales.opportunity.specification.OpportunitySpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Service
public class OpportunityServiceImpl implements OpportunityService {

    @Autowired
    private OpportunityRepository repository;

    @Autowired
    private OpportunityMapper mapper;

    private static final List<String> STAGES = List.of("PROSPECTING", "QUALIFICATION", "PROPOSAL", "NEGOTIATION", "CLOSED");
    private static final Map<String, Integer> PROBABILITIES = Map.of(
            "PROSPECTING", 10,
            "QUALIFICATION", 30,
            "PROPOSAL", 60,
            "NEGOTIATION", 80,
            "CLOSED", 100
    );

    @Override
    public OpportunityResponse getOpportunity(Long id) {
        return mapper.toResponse(findOpportunity(id));
    }

    @Override
    public Page<OpportunityResponse> listOpportunities(String filter, Pageable pageable) {
        return repository.findAll(new OpportunitySpecification<>(filter), pageable)
                .map(mapper::toResponse);
    }

    @Override
    public OpportunityResponse updateOpportunity(Long id, OpportunityRequest request, Long updatedBy) {
        Opportunity entity = findOpportunity(id);
        entity.setName(request.getName());
        entity.setAccountName(request.getAccountName());
        entity.setContactName(request.getContactName());
        entity.setAccountId(request.getAccountId());
        entity.setContactId(request.getContactId());
        entity.setOwnerResourceId(request.getOwnerResourceId());
        entity.setPhoneNumber(request.getPhoneNumber());
        entity.setAmount(request.getAmount());
        entity.setSalesMethod(request.getSalesMethod());
        entity.setUpdatedBy(updatedBy);
        recalculateRevenue(entity);
        return mapper.toResponse(repository.save(entity));
    }

    @Override
    public OpportunityResponse patchOpportunity(Long id, OpportunityPatchRequest request, Long updatedBy) {
        Opportunity entity = findOpportunity(id);
        if (request.getAmount() != null) entity.setAmount(request.getAmount());
        if (request.getSalesMethod() != null) entity.setSalesMethod(request.getSalesMethod());
        entity.setUpdatedBy(updatedBy);
        recalculateRevenue(entity);
        return mapper.toResponse(repository.save(entity));
    }

    @Override
    public void deleteOpportunity(Long id) {
        Opportunity entity = findOpportunity(id);
        if ("CLOSED".equals(entity.getSalesStage())) {
            throw new BusinessException("ERR_OPTY_001", "Cannot delete a closed opportunity");
        }
        repository.delete(entity);
    }

    @Override
    public OpportunityResponse changeStage(Long id, String newStage, Long updatedBy) {
        Opportunity entity = findOpportunity(id);
        
        int currentIndex = STAGES.indexOf(entity.getSalesStage());
        int newIndex = STAGES.indexOf(newStage);

        if (newIndex == -1) {
            throw new BusinessException("ERR_OPTY_002", "Invalid stage");
        }
        if (newIndex != currentIndex + 1 && newIndex <= currentIndex) {
            throw new BusinessException("ERR_OPTY_003", "Invalid state transition. Must progress sequentially forward.");
        }

        entity.setSalesStage(newStage);
        entity.setWinProbability(PROBABILITIES.get(newStage));
        entity.setUpdatedBy(updatedBy);
        recalculateRevenue(entity);

        return mapper.toResponse(repository.save(entity));
    }

    @Override
    public void processLeadConversion(LeadConvertedEvent event) {
        Opportunity opportunity = new Opportunity();
        opportunity.setLeadId(event.getLeadId());
        opportunity.setName(event.getName());
        opportunity.setAccountName(event.getAccountName());
        opportunity.setContactName(event.getContactName());
        opportunity.setAccountId(event.getAccountId());
        opportunity.setContactId(event.getContactId());
        opportunity.setOwnerResourceId(event.getOwnerResourceId());
        opportunity.setPhoneNumber(event.getPhoneNumber());
        opportunity.setAmount(BigDecimal.ZERO);
        opportunity.setSalesMethod("DIRECT");
        opportunity.setSalesStage("PROSPECTING");
        opportunity.setWinProbability(10);
        opportunity.setCreatedBy(event.getOwnerResourceId());
        recalculateRevenue(opportunity);
        repository.save(opportunity);
    }

    private void recalculateRevenue(Opportunity entity) {
        if (entity.getAmount() != null && entity.getWinProbability() != null) {
            BigDecimal prob = new BigDecimal(entity.getWinProbability()).divide(new BigDecimal(100));
            entity.setExpectedRevenue(entity.getAmount().multiply(prob));
        }
    }

    private Opportunity findOpportunity(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new BusinessException("ERR_OPTY_404", "Opportunity not found"));
    }
}
