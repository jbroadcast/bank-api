package org.javadev.bankapi.repository;

import jakarta.persistence.LockModeType;
import org.javadev.bankapi.entity.EmailData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import java.util.Optional;

public interface EmailDataRepository extends JpaRepository<EmailData, Long> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<EmailData> findById(Long emailId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    boolean existsByEmail(String email);

    long countByUserId(Long userId);

}