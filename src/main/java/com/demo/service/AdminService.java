package com.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.entity.Admin;
import com.demo.repo.AdminRepo;

@Service
public class AdminService {

    @Autowired
    private AdminRepo adminRepo;

    // ================= GET ALL ADMINS =================
    public List<Admin> getAllAdmin() {
        return adminRepo.findAll();
    }

    // ================= GET ADMIN BY ID =================
    public Admin getAdminById(Long id) {
        return adminRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Admin with id " + id + " not found"));
    }

    // ================= CREATE ADMIN =================
    public void createUser(Admin admin) {
        adminRepo.save(admin);
    }

    // ================= UPDATE ADMIN =================
    public void updateAdmin(Admin admin) {

        adminRepo.findById(admin.getId())
                .orElseThrow(() ->
                        new RuntimeException("Admin with id "
                                + admin.getId() + " not found"));

        adminRepo.save(admin);
    }

    // ================= DELETE ADMIN =================
    public void deleteAdmin(Long id) {

        adminRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Admin with id " + id + " not found"));

        adminRepo.deleteById(id);
    }

    // ================= LOGIN VERIFY =================
    public boolean verifyCredentials(String email, String password) {

        Admin admin = adminRepo.findByEmail(email);

        // ✅ important null check
        if (admin == null) {
            return false;
        }

        // ✅ password check
        return admin.getPassword().equals(password);
    }
}
