package org.javadev.bankapi.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.javadev.bankapi.dto.EmailDataRequestDTO;
import org.javadev.bankapi.service.EmailDataService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RequiredArgsConstructor
@Validated
@RequestMapping("/api/v1/emails")
@RestController
public class EmailDataController {

    private final EmailDataService emailDataService;

    @PostMapping("/{userId}")
    public ResponseEntity<Void> addEmail(@PathVariable Long userId, @RequestBody @Valid EmailDataRequestDTO newEmail) {
        emailDataService.addEmail(userId, newEmail.getEmail());
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PatchMapping("/{userId}/{emailId}")
    public ResponseEntity<Void> updateEmail(@PathVariable Long userId, @PathVariable Long emailId,
                                            @RequestBody @Valid EmailDataRequestDTO updatedEmail) {
        emailDataService.updateEmail(userId, emailId, updatedEmail.getEmail());
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping("/{userId}/{emailId}")
    public ResponseEntity<Void> deleteEmail(@PathVariable Long userId, @PathVariable Long emailId) {
        emailDataService.deleteEmail(userId, emailId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}