package com.example.security2.repository;

import com.example.security2.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
    Account findByUsername(String username); // Hàm tự tạo để tìm User theo tên đăng nhập
}