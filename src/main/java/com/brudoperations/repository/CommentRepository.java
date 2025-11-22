package com.brudoperations.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.brudoperations.entity.Comment;

public interface CommentRepository extends JpaRepository<Comment, Long> {

}
