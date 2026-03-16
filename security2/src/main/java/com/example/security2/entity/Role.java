package com.example.security2.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "role")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Tên quyền (Sẽ lưu là ROLE_ADMIN hoặc ROLE_USER theo chuẩn Spring Security)
    @Column(nullable = false, unique = true)
    private String name;

    // Các hàm Getters / Setters bắt buộc
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}