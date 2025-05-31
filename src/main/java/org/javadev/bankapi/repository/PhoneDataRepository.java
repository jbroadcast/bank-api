package org.javadev.bankapi.repository;

import jakarta.persistence.LockModeType;
import org.javadev.bankapi.entity.PhoneData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import java.util.Optional;

public interface PhoneDataRepository extends JpaRepository<PhoneData, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<PhoneData> findById(Long phoneId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    boolean existsByPhone(String phone);

    long countByUserId(Long userId);

}