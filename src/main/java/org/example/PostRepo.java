package org.example;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PostRepo extends JpaRepository<InstPost, Long> {

    @Query("Select p from InstPost p Left Join Fetch p.comments")
    List<InstPost> findAll();

//    @Query("Select p from InstPost p Left Join Fetch p.comments")
    Page<InstPost> findAll(Pageable pageable);
//       @Query("""
//       SELECT new org.example.PostDto(p.id, p.caption, COUNT(c))
//       FROM InstPost p LEFT JOIN p.comments c GROUP BY p.id, p.caption""")
//       List<PostDto> findPostDtos();


    @Query("""
        SELECT p FROM InstPost p ORDER BY (
        SELECT COUNT(c) FROM InstComments c WHERE c.post = p) DESC""")
    Page<InstPost> findPostsSortedByCommentCount(Pageable pageable);
}