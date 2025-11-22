package com.brudoperations.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.brudoperations.entity.Post;

public interface PostRepository extends JpaRepository<Post, Long> {

}
