package org.javadev.bankapi.repository;

import org.javadev.bankapi.entity.PhoneData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PhoneDataRepository extends JpaRepository<PhoneData, Long> {

}