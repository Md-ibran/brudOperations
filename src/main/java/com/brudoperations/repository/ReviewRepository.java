package com.brudoperations.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.brudoperations.entity.Review;

public interface ReviewRepository extends JpaRepository<Review, Long> {

}
