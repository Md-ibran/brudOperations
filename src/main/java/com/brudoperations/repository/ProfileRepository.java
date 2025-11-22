package com.brudoperations.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.brudoperations.entity.Profile;

public interface ProfileRepository extends JpaRepository<Profile, Long> {

}
