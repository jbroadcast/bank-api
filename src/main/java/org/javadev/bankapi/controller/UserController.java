package org.javadev.bankapi.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.javadev.bankapi.dto.UserDTO;
import org.javadev.bankapi.dto.UserSearchCriteriaDTO;
import org.javadev.bankapi.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RequiredArgsConstructor
@Validated
@RequestMapping("/api/v1/users")
@RestController
public class UserController {

    private final UserService userService;

    @PostMapping("/search")
    public ResponseEntity<Page<UserDTO>> searchUsers(@RequestBody UserSearchCriteriaDTO criteria) {
        Page<UserDTO> usersDTO = userService.findUsers(criteria);
        return ResponseEntity.ok(usersDTO);
    }

}