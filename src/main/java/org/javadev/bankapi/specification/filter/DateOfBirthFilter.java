package org.javadev.bankapi.specification.filter;

import org.javadev.bankapi.entity.User;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;

public class DateOfBirthFilter implements UserFilter {

    private final LocalDate dateOfBirth;

    public DateOfBirthFilter(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    @Override
    public Specification<User> apply(Specification<User> specification) {

        return specification.and((root, query, criteriaBuilder) ->
            criteriaBuilder.greaterThan(root.get("dateOfBirth"), dateOfBirth)
        );
    }

}