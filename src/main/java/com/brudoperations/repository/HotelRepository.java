package com.brudoperations.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.brudoperations.entity.Hotel;

public interface HotelRepository extends JpaRepository<Hotel, Long> {

}
