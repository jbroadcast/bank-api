package org.javadev.bankapi.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.javadev.bankapi.dto.PhoneDataRequestDTO;
import org.javadev.bankapi.service.PhoneDataService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RequiredArgsConstructor
@Validated
@RequestMapping("/api/v1/phones")
@RestController
public class PhoneDataController {

    private final PhoneDataService phoneDataService;

    @PostMapping("/{userId}")
    public ResponseEntity<Void> addPhone(@PathVariable Long userId, @RequestBody @Valid PhoneDataRequestDTO newPhone) {
        phoneDataService.addPhone(userId, newPhone.getPhone());
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PatchMapping("/{userId}/{phoneId}")
    public ResponseEntity<Void> updatePhone(@PathVariable Long userId, @PathVariable Long phoneId,
                                            @RequestBody @Valid PhoneDataRequestDTO updatedPhone) {
        phoneDataService.updatePhone(userId, phoneId, updatedPhone.getPhone());
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping("/{userId}/{phoneId}")
    public ResponseEntity<Void> deletePhone(@PathVariable Long userId, @PathVariable Long phoneId) {
        phoneDataService.deletePhone(userId, phoneId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}