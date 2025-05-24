package org.javadev.bankapi.repository;

import org.javadev.bankapi.entity.EmailData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmailDataRepository extends JpaRepository<EmailData, Long> {

}
