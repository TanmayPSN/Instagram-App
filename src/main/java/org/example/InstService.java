package org.example;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class InstService {
    private final  PostRepo postRepo;
    private final CommentRepo commentRepo;
    public InstService(PostRepo postRepo, CommentRepo commentRepo) {
        this.postRepo = postRepo;
        this.commentRepo = commentRepo;
    }

    // Creating a post
    public InstPost createPost(String caption) {
        InstPost post = new InstPost(caption, 0, 0, LocalDate.now());
        return postRepo.save(post);
    }

    // Get post by id
    public InstPost getPostById(Long id) {
        return postRepo.findById(id).orElse(null);
    }

    // Get posts by page
    public Page<InstPost> getPostsByPage(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return postRepo.findAll(pageable);
    }

    // Get all posts
//    public List<PostDto> getAllPostsDto() {
//        return postRepo.findPostDtos();
//    }
    public List<InstPost> getAllPosts() {
        return postRepo.findAll();

    }

    // Sorting posts by count of comments
    public Page<InstPost> getPostsSortedByComments(int page, int size) {
        return postRepo.findPostsSortedByCommentCount(
                PageRequest.of(page, size)
        );
    }

    // Adding a comment to a post
    public InstComments addComment(Long postId, String commentText) {
        InstPost post = postRepo.findById(postId).orElseThrow(() -> new RuntimeException("Post not found"));
        InstComments comment = new InstComments(commentText, 0, LocalDate.now());
        post.addComment(comment);
        postRepo.save(post);
        return comment;
    }

    // Delete a Post
    public void deletePost(Long postId) {
        postRepo.deleteById(postId);
    }

    // Delete a comment
    public void deleteComment(Long commentId) {
        commentRepo.deleteById(commentId);
    }

    // Get all comments of a post
    public List<InstComments> getCommentsByPost(Long postId) {
        return commentRepo.findByPostId(postId);
    }
}
