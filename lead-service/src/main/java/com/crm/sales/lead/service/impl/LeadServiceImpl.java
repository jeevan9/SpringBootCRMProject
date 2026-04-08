package com.crm.sales.lead.service.impl;

import com.crm.sales.common.dto.LeadConvertedEvent;
import com.crm.sales.common.exception.BusinessException;
import com.crm.sales.lead.dto.LeadPatchRequest;
import com.crm.sales.lead.dto.LeadRequest;
import com.crm.sales.lead.dto.LeadResponse;
import com.crm.sales.lead.entity.Lead;
import com.crm.sales.lead.entity.LocationResourceMapping;
import com.crm.sales.lead.mapper.LeadMapper;
import com.crm.sales.lead.repository.LeadRepository;
import com.crm.sales.lead.repository.LocationResourceMappingRepository;
import com.crm.sales.lead.service.LeadService;
import com.crm.sales.lead.specification.LeadSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class LeadServiceImpl implements LeadService {

    @Autowired
    private LeadRepository leadRepository;

    @Autowired
    private LocationResourceMappingRepository mappingRepository;

    @Autowired
    private LeadMapper leadMapper;

    @Autowired
    private KafkaTemplate<String, LeadConvertedEvent> kafkaTemplate;

    @Override
    public LeadResponse createLead(LeadRequest request, Long createdBy) {
        Lead lead = leadMapper.toEntity(request);
        lead.setStatus("UNQUALIFIED");
        lead.setCreatedBy(createdBy);
        return leadMapper.toResponse(leadRepository.save(lead));
    }

    @Override
    public LeadResponse getLead(Long id) {
        return leadMapper.toResponse(findLead(id));
    }

    @Override
    public Page<LeadResponse> listLeads(String filter, Pageable pageable) {
        return leadRepository.findAll(new LeadSpecification<>(filter), pageable)
                .map(leadMapper::toResponse);
    }

    @Override
    public LeadResponse updateLead(Long id, LeadRequest request, Long updatedBy) {
        Lead lead = findLead(id);
        lead.setFirstName(request.getFirstName());
        lead.setLastName(request.getLastName());
        lead.setAccountName(request.getAccountName());
        lead.setContactName(request.getContactName());
        lead.setPhoneNumber(request.getPhoneNumber());
        lead.setEmail(request.getEmail());
        lead.setLocation(request.getLocation());
        lead.setUpdatedBy(updatedBy);
        return leadMapper.toResponse(leadRepository.save(lead));
    }

    @Override
    public LeadResponse patchLead(Long id, LeadPatchRequest request, Long updatedBy) {
        Lead lead = findLead(id);
        if (request.getLocation() != null) lead.setLocation(request.getLocation());
        if (request.getScore() != null) lead.setScore(request.getScore());
        lead.setUpdatedBy(updatedBy);
        return leadMapper.toResponse(leadRepository.save(lead));
    }

    @Override
    public void deleteLead(Long id) {
        Lead lead = findLead(id);
        if ("CONVERTED".equals(lead.getStatus())) {
            throw new BusinessException("ERR_LEAD_001", "Cannot delete a converted lead");
        }
        leadRepository.delete(lead);
    }

    @Override
    public LeadResponse assignLead(Long id, Long updatedBy) {
        Lead lead = findLead(id);
        LocationResourceMapping mapping = mappingRepository.findById(lead.getLocation())
                .orElseThrow(() -> new BusinessException("ERR_LEAD_002", "No resource mapping found for location"));
        
        lead.setOwnerResourceId(mapping.getResourceId());
        lead.setStatus("ASSIGNED");
        lead.setUpdatedBy(updatedBy);
        return leadMapper.toResponse(leadRepository.save(lead));
    }

    @Override
    public LeadResponse qualifyLead(Long id, Long updatedBy) {
        Lead lead = findLead(id);
        if (!"UNQUALIFIED".equals(lead.getStatus()) && !"ASSIGNED".equals(lead.getStatus())) {
            throw new BusinessException("ERR_LEAD_003", "Lead must be UNQUALIFIED or ASSIGNED to qualify");
        }
        lead.setStatus("QUALIFIED");
        lead.setUpdatedBy(updatedBy);
        return leadMapper.toResponse(leadRepository.save(lead));
    }

    @Override
    public LeadResponse convertToOpportunity(Long id, Long updatedBy) {
        Lead lead = findLead(id);
        if (!"QUALIFIED".equals(lead.getStatus())) {
            throw new BusinessException("ERR_LEAD_004", "Lead must be QUALIFIED to convert");
        }
        
        lead.setStatus("CONVERTED");
        lead.setUpdatedBy(updatedBy);
        Lead saved = leadRepository.save(lead);

        String oppName = saved.getContactName() + " - " + saved.getAccountName() + " Opportunity";
        
        LeadConvertedEvent event = LeadConvertedEvent.builder()
                .eventId(java.util.UUID.randomUUID().toString())
                .version("v1")
                .leadId(saved.getId())
                .name(oppName)
                .accountName(saved.getAccountName())
                .contactName(saved.getContactName())
                .accountId(saved.getAccountId())
                .contactId(saved.getContactId())
                .ownerResourceId(saved.getOwnerResourceId())
                .phoneNumber(saved.getPhoneNumber())
                .timestamp(LocalDateTime.now().toString())
                .build();

        kafkaTemplate.send("lead-conversion-topic", String.valueOf(saved.getId()), event);
        
        return leadMapper.toResponse(saved);
    }

    private Lead findLead(Long id) {
        return leadRepository.findById(id)
                .orElseThrow(() -> new BusinessException("ERR_LEAD_404", "Lead not found"));
    }
}
