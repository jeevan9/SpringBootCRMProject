package com.crm.sales.lead.mapper;
import com.crm.sales.lead.dto.LeadRequest;
import com.crm.sales.lead.dto.LeadResponse;
import com.crm.sales.lead.entity.Lead;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;

import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface LeadMapper {
    Lead toEntity(LeadRequest dto);
    LeadResponse toResponse(Lead entity);
}
