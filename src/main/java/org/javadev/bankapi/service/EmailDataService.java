package org.javadev.bankapi.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.javadev.bankapi.entity.EmailData;
import org.javadev.bankapi.entity.User;
import org.javadev.bankapi.exception.*;
import org.javadev.bankapi.repository.EmailDataRepository;
import org.javadev.bankapi.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@RequiredArgsConstructor
@Service
@Transactional(readOnly = true)
public class EmailDataService {

    private static final int MIN_EMAILS_ALLOWED = 1;

    private final UserRepository userRepository;

    private final EmailDataRepository emailDataRepository;

    @Transactional
    public void addEmail(Long userId, String newEmail) {
        log.info("Adding new email: {} for user with id: {}", newEmail, userId);

        // Проверка на уникальность newEmail
        validateEmailUniqueness(newEmail);

        User user = getUser(userId);
        EmailData newEmailData = EmailData.builder().user(user).email(newEmail).build();

        emailDataRepository.save(newEmailData);

        log.info("Email added successfully");
    }

    @Transactional
    public void updateEmail(Long userId, Long emailId, String newEmail) {
        log.info("Updating email with id: {} for user with id: {} to new email: {}", emailId, userId, newEmail);

        // Проверка на уникальность newEmail
        validateEmailUniqueness(newEmail);

        // Находим EmailData по emailId
        EmailData emailData = getEmailData(emailId);

        // Проверяем принадлежность email к пользователю
        validateEmailOwnership(emailData, userId);

        emailData.setEmail(newEmail);

        emailDataRepository.save(emailData);
        log.info("Email updated successfully");
    }

    @Transactional
    public void deleteEmail(Long userId, Long emailId) {
        log.info("Deleting email with id: {} for user with id: {}", emailId, userId);

        // Находим EmailData по emailId
        EmailData emailData = getEmailData(emailId);

        // Проверяем принадлежность email к пользователю
        validateEmailOwnership(emailData, userId);

        // Проверяем, что у пользователя есть более одного адреса электронной почты
        ensureUserHasMultipleEmails(userId);

        // Удаляем адрес электронной почты
        emailDataRepository.delete(emailData);
        log.info("Email deleted successfully");
    }

    private User getUser(Long userId) {
        return userRepository.findById(userId)
            .orElseThrow(() -> new UserNotFoundException(userId));
    }

    private EmailData getEmailData(Long emailId) {
        return emailDataRepository.findById(emailId)
            .orElseThrow(() -> new EmailNotFoundException(emailId));
    }

    private void validateEmailUniqueness(String newEmail) {
        if (emailDataRepository.existsByEmail(newEmail)) {
            throw new ForbiddenAddDuplicateEmailException(newEmail);
        }
    }

    private void validateEmailOwnership(EmailData emailData, Long userId) {
        if (!emailData.getUser().getId().equals(userId)) {
            throw new EmailOwnershipException(emailData.getId(), userId);
        }
    }

    private void ensureUserHasMultipleEmails(Long userId) {
        long emailCount = emailDataRepository.countByUserId(userId);
        if (emailCount <= MIN_EMAILS_ALLOWED) {
            throw new ForbiddenDeleteLastEmailException(userId);
        }
    }

}