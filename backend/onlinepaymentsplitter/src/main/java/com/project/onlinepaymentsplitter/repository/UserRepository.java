package com.project.onlinepaymentsplitter.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.onlinepaymentsplitter.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {
    User findByEmail(String email);
}
