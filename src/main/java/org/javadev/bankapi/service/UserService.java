package org.javadev.bankapi.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.javadev.bankapi.dto.UserDTO;
import org.javadev.bankapi.dto.UserSearchCriteriaDTO;
import org.javadev.bankapi.entity.User;
import org.javadev.bankapi.mapper.UserMapper;
import org.javadev.bankapi.repository.UserRepository;
import org.javadev.bankapi.specification.UserSpecifications;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Service
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository userRepository;

    private final UserMapper userMapper;

    public Page<UserDTO> findUsers(UserSearchCriteriaDTO criteria) {
        log.info("Searching users with criteria: {}", criteria);

        validatePaginationParameters(criteria.getPage(), criteria.getSize());

        Specification<User> specification = UserSpecifications.filterUsers(criteria);
        Pageable pageable = PageRequest.of(criteria.getPage(), criteria.getSize());

        Page<User> result = userRepository.findAll(specification, pageable);
        log.info("Found users: {}", result.getContent());

        return userMapper.toDTOPage(result);
    }

    private void validatePaginationParameters(int page, int size) {
        if (page < 0) {
            throw new IllegalArgumentException("Page number must be non-negative");
        }
        if (size <= 0) {
            throw new IllegalArgumentException("Page size must be greater than zero");
        }
    }

    public List<UserDTO> getAllUser() {
        List<User> users = userRepository.findAll();
        return userMapper.toDTOs(users).stream().toList();
    }

}