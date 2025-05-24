package org.javadev.bankapi.repository;

import org.javadev.bankapi.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

}