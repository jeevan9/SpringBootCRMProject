package com.crm.sales.lead.repository;

import com.crm.sales.lead.entity.LocationResourceMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LocationResourceMappingRepository extends JpaRepository<LocationResourceMapping, String> {
}
