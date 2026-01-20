package org.example;

import org.example.InstComments;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepo extends JpaRepository<InstComments, Long> {

    List<InstComments> findByPostId(Long postId);
}