package com.brudoperations.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.brudoperations.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
