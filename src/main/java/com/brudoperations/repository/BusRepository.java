package com.brudoperations.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.brudoperations.entity.Bus;

public interface BusRepository extends JpaRepository<Bus, Long> {

}
