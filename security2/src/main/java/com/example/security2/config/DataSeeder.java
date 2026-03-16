package com.example.security2.config;

import com.example.security2.entity.Account;
import com.example.security2.entity.Role;
import com.example.security2.repository.AccountRepository;
import com.example.security2.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // 1. Kiểm tra và tạo bảng Role trước
        if (roleRepository.findByName("ROLE_ADMIN") == null) {
            Role roleAdmin = new Role();
            roleAdmin.setName("ROLE_ADMIN");
            roleRepository.save(roleAdmin);
        }

        if (roleRepository.findByName("ROLE_USER") == null) {
            Role roleUser = new Role();
            roleUser.setName("ROLE_USER");
            roleRepository.save(roleUser);
        }

        // 2. Tạo tài khoản Admin
        if (accountRepository.findByUsername("admin") == null) {
            Account admin = new Account();
            admin.setUsername("admin");
            // Mã hóa mật khẩu "admin123" bằng BCrypt trước khi lưu
            admin.setPassword(passwordEncoder.encode("admin123"));

            Set<Role> roles = new HashSet<>();
            roles.add(roleRepository.findByName("ROLE_ADMIN"));
            admin.setRoles(roles);

            accountRepository.save(admin);
            System.out.println("Đã tự động tạo tài khoản: admin | Pass: admin123");
        }

        // 3. Tạo tài khoản User1
        if (accountRepository.findByUsername("user1") == null) {
            Account user1 = new Account();
            user1.setUsername("user1");
            // Mã hóa mật khẩu "123456"
            user1.setPassword(passwordEncoder.encode("123456"));

            Set<Role> roles = new HashSet<>();
            roles.add(roleRepository.findByName("ROLE_USER"));
            user1.setRoles(roles);

            accountRepository.save(user1);
            System.out.println("Đã tự động tạo tài khoản: user1 | Pass: 123456");
        }
    }
}