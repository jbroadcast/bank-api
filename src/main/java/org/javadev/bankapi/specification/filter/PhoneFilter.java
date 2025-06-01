package org.javadev.bankapi.specification.filter;

import org.javadev.bankapi.entity.User;
import org.springframework.data.jpa.domain.Specification;

public class PhoneFilter implements UserFilter {

    private final String phone;

    public PhoneFilter(String phone) {
        this.phone = phone;
    }

    @Override
    public Specification<User> apply(Specification<User> specification) {

        return specification.and((root, query, criteriaBuilder) ->
            criteriaBuilder.equal(root.join("phones").get(UserField.PHONE.getFieldName()), phone)
        );
    }

}