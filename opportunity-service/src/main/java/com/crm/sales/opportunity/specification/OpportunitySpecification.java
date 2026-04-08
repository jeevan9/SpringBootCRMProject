package com.crm.sales.opportunity.specification;

import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.List;

public class OpportunitySpecification<T> implements Specification<T> {
    private final String filterString;

    public OpportunitySpecification(String filterString) {
        this.filterString = filterString;
    }

    @Override
    public Predicate toPredicate(Root<T> root, CriteriaQuery<?> query, CriteriaBuilder builder) {
        if (filterString == null || filterString.trim().isEmpty()) {
            return builder.conjunction();
        }
        List<Predicate> predicates = new ArrayList<>();
        String[] conditions = filterString.split(";");
        for (String condition : conditions) {
            String[] parts = condition.split("=", 2);
            if (parts.length == 2) {
                String key = parts[0];
                String value = parts[1].replace("'", "");
                predicates.add(builder.equal(root.get(key), value));
            }
        }
        return builder.and(predicates.toArray(new Predicate[0]));
    }
}
