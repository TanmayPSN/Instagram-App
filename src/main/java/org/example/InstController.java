package org.example;
import org.example.InstComments;
import org.example.InstPost;
import org.example.InstService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/instagram")
public class InstController {
    private final InstService service;

    public InstController(InstService service) {this.service = service;}

    // Create a post
    @PostMapping("/createPost/{caption}")
    public InstPost createPost(@PathVariable(name = "caption") String caption) {
        return service.createPost(caption);
    }

    // Get post by id
    @GetMapping("/postById/{postId}")
    public InstPost getPostById(@PathVariable(name = "postId") Long postId) {
        return service.getPostById(postId);
    }

    // Get posts by page
    @GetMapping("/pagination")
    public Page<InstPost> getPagination(@RequestParam(name = "page", defaultValue = "0") int page,
                                        @RequestParam(name = "size", defaultValue = "2") int size) {
        return service.getPostsByPage(page, size);
    }

    // Get all posts
    @GetMapping("/allPosts")
//    public List<PostDto> getAllPosts() {
//        return service.getAllPostsDto();
//    }
    public List<InstPost> getAllPosts() {
        return service.getAllPosts();
    }

    //
    @GetMapping("/sorted-by-comments")
    public Page<InstPost> getPostsSortedByComments(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "2") int size
    ) {
        return service.getPostsSortedByComments(page, size);
    }

    // Adding a comment to a post
    @PostMapping("/addComment/{postId}/{commentText}")
    public InstComments addComment(@PathVariable(name = "postId") Long postId,
                           @PathVariable(name = "commentText") String commentText) {
        return service.addComment(postId, commentText);
    }

    // Delete a post
    @DeleteMapping("/deletePost/{postId}")
    public String deletePost(@PathVariable(name = "postId") Long postId) {
        service.deletePost(postId);
        return "Post deleted";
    }

    // Delete a comment from a post
    @DeleteMapping("/deleteComment/{commentId}")
    public String deleteComment(@PathVariable(name = "commentId") Long commentId) {
        service.deleteComment(commentId);
        return "Comment deleted";
    }

    // Get all comments of a post
    @GetMapping("/allComments/{postId}")
    public List<InstComments> getCommentsByPost(@PathVariable(name = "postId") Long postId){
        return service.getCommentsByPost(postId);
    }
}
