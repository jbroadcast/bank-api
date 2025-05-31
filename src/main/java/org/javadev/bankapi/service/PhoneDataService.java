package org.javadev.bankapi.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.javadev.bankapi.entity.PhoneData;
import org.javadev.bankapi.entity.User;
import org.javadev.bankapi.exception.*;
import org.javadev.bankapi.repository.PhoneDataRepository;
import org.javadev.bankapi.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@RequiredArgsConstructor
@Service
@Transactional(readOnly = true)
public class PhoneDataService {

    private static final int MIN_PHONES_ALLOWED = 1;

    private final UserRepository userRepository;

    private final PhoneDataRepository phoneDataRepository;

    @Transactional
    public void addPhone(Long userId, String newPhone) {
        log.info("Adding new phone: {} for user with id: {}", newPhone, userId);

        // Проверка на уникальность newPhone
        validatePhoneUniqueness(newPhone);

        User user = getUser(userId);
        PhoneData newPhoneData = PhoneData.builder().user(user).phone(newPhone).build();

        phoneDataRepository.save(newPhoneData);

        log.info("Phone added successfully");
    }

    @Transactional
    public void updatePhone(Long userId, Long phoneId, String newPhone) {
        log.info("Updating phone with id: {} for user with id: {} to new phone: {}", phoneId, userId, newPhone);

        // Проверка на уникальность newPhone
        validatePhoneUniqueness(newPhone);

        // Находим PhoneData по phoneId
        PhoneData phoneData = getPhoneData(phoneId);

        // Проверяем принадлежность phone к пользователю
        validatePhoneOwnership(phoneData, userId);

        phoneData.setPhone(newPhone);

        phoneDataRepository.save(phoneData);
        log.info("Phone updated successfully");
    }

    @Transactional
    public void deletePhone(Long userId, Long phoneId) {
        log.info("Deleting phone with id: {} for user with id: {}", phoneId, userId);

        // Находим PhoneData по phoneId
        PhoneData phoneData = getPhoneData(phoneId);

        // Проверяем принадлежность телефона к пользователю
        validatePhoneOwnership(phoneData, userId);

        // Проверяем, что у пользователя есть более одного телефона
        ensureUserHasMultiplePhones(userId);

        // Удаляем телефон
        phoneDataRepository.delete(phoneData);
        log.info("Phone deleted successfully");
    }

    private User getUser(Long userId) {
        return userRepository.findById(userId)
            .orElseThrow(() -> new UserNotFoundException(userId));
    }

    private PhoneData getPhoneData(Long phoneId) {
        return phoneDataRepository.findById(phoneId)
            .orElseThrow(() -> new PhoneNotFoundException(phoneId));
    }

    private void validatePhoneUniqueness(String newPhone) {
        if (phoneDataRepository.existsByPhone(newPhone)) {
            throw new ForbiddenAddDuplicatePhoneException(newPhone);
        }
    }

    private void validatePhoneOwnership(PhoneData phoneData, Long userId) {
        if (!phoneData.getUser().getId().equals(userId)) {
            throw new PhoneOwnershipException(phoneData.getId(), userId);
        }
    }

    private void ensureUserHasMultiplePhones(Long userId) {
        long phoneCount = phoneDataRepository.countByUserId(userId);
        if (phoneCount <= MIN_PHONES_ALLOWED) {
            throw new ForbiddenDeleteLastPhoneException(userId);
        }
    }

}