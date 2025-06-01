package org.javadev.bankapi.specification.filter;

import org.javadev.bankapi.entity.User;
import org.springframework.data.jpa.domain.Specification;

public class EmailFilter implements UserFilter {

    private final String email;

    public EmailFilter(String email) {
        this.email = email;
    }

    @Override
    public Specification<User> apply(Specification<User> specification) {

        return specification.and((root, query, criteriaBuilder) ->
            criteriaBuilder.equal(root.join("emails").get(UserField.EMAIL.getFieldName()), email)
        );
    }

}