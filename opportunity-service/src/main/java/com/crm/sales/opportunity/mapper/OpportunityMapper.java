package com.crm.sales.opportunity.mapper;
import com.crm.sales.opportunity.dto.OpportunityRequest;
import com.crm.sales.opportunity.dto.OpportunityResponse;
import com.crm.sales.opportunity.entity.Opportunity;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = org.mapstruct.NullValuePropertyMappingStrategy.IGNORE, unmappedTargetPolicy = org.mapstruct.ReportingPolicy.IGNORE)
public interface OpportunityMapper {
    Opportunity toEntity(OpportunityRequest dto);
    OpportunityResponse toResponse(Opportunity entity);
}
