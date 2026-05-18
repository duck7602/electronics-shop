package com.shop.electronicshop.repository;

import com.shop.electronicshop.entity.Role;
import com.shop.electronicshop.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

public interface IUserRepository extends JpaRepository<User, Integer>, JpaSpecificationExecutor<User> {
    Optional<User> findByUsername(String username);

    User findByUsernameAndStatus(String username, String status);

    boolean existsByUsername(String username);

    User findByUsernameAndRole(String username, Role role);

    User findByEmail(String email);
}
