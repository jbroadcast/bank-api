package org.javadev.bankapi.specification;

import lombok.extern.slf4j.Slf4j;
import org.javadev.bankapi.dto.UserSearchCriteriaDTO;
import org.javadev.bankapi.entity.User;
import org.javadev.bankapi.specification.filter.*;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

import static org.springframework.util.StringUtils.hasText;

@Slf4j
public class UserSpecifications {

    private UserSpecifications() {
        throw new UnsupportedOperationException("Utility class should not be instantiated");
    }

    public static Specification<User> filterUsers(UserSearchCriteriaDTO criteria) {
        List<UserFilter> filters = new ArrayList<>();

        if (criteria.getDateOfBirth() != null) {
            filters.add(new DateOfBirthFilter(criteria.getDateOfBirth()));
        }
        if (hasText(criteria.getPhone())) {
            filters.add(new PhoneFilter(criteria.getPhone()));
        }
        if (hasText(criteria.getName())) {
            filters.add(new NameFilter(criteria.getName()));
        }
        if (hasText(criteria.getEmail())) {
            filters.add(new EmailFilter(criteria.getEmail()));
        }

        Specification<User> specification = Specification.where(null);

        for (UserFilter filter : filters) {
            specification = filter.apply(specification);
        }
        log.info("Applying filters: {}", filters);
        return specification;
    }

}