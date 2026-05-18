package com.shop.electronicshop.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;


@Data
@Entity
@Table(name = "users")
public class User extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)// auto increment
    private Integer id;

    @Column(name = "username", unique = true, nullable = false, length = 50)// username varchar(50) unique notnull
    private String username;

    private String password;

    @Column(name = "full_name")
    private String fullName;
    private String email;
    private String phone;
    private String address;
    @Column(name = "image_url")
    private String imageUrl;
    private String status;//0,1

    @Enumerated(EnumType.STRING)
    private Role role;
}
