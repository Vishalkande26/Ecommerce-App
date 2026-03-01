package com.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.demo.entity.Admin;

import jakarta.transaction.Transactional;

@Repository
public interface AdminRepo extends JpaRepository<Admin, Long> {

    Admin findByEmail(String email);

    @Transactional
    @Modifying
    @Query(value = "ALTER TABLE admins AUTO_INCREMENT = 1", nativeQuery = true)
    void resetAdminSequence();
}
