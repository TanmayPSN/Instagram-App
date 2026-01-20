package org.example;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class InstComments {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column
    private String comment;

    @Column
    private int likes;

    @Column
    private LocalDate createdAt;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "post_id")
    @JsonBackReference
    private InstPost post;

    public InstComments() {}

    public InstComments(String comment, int likes, LocalDate createdAt) {
        this.comment = comment;
        this.likes = likes;
        this.createdAt = createdAt;
    }

    public Long getId() {return id;}

    public String getComment() {return comment;}
    public void setComment(String comment) {this.comment = comment;}

    public int getLikes() {return likes;}
    public void setLikes(int likes) {this.likes = likes;}

    public LocalDate getCreatedAt() {return createdAt;}
    public void setCreatedAt(LocalDate createdAt) {this.createdAt = createdAt;}

    public InstPost getPost() {return post;}
    public void setPost(InstPost post) {this.post = post;}
}