package org.javadev.bankapi.specification.filter;

import org.javadev.bankapi.entity.User;
import org.springframework.data.jpa.domain.Specification;

public class NameFilter implements UserFilter {

    private final String name;

    public NameFilter(String name) {
        this.name = name;
    }

    @Override
    public Specification<User> apply(Specification<User> specification) {

        return specification.and((root, query, criteriaBuilder) ->
            criteriaBuilder.like(root.get(UserField.NAME.getFieldName()), name + "%")
        );
    }

}