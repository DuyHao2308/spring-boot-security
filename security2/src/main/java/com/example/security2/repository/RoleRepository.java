package com.example.security2.repository;

import com.example.security2.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
    Role findByName(String name); // Hàm tự tạo để tìm quyền theo tên
}