package com.aditya.leave.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aditya.leave.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
	User findByEmail(String email);
}
