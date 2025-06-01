package org.javadev.bankapi.specification.filter;

import org.javadev.bankapi.entity.User;
import org.springframework.data.jpa.domain.Specification;

public interface UserFilter {

    Specification<User> apply(Specification<User> specification);

}