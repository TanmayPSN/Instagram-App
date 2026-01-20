package org.example;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.*;

@Entity
public class InstPost {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @Column
    private String caption;

    @Column
    private int likes;

    @Column
    private int shares;

    @Column
    private LocalDate createdAt;

    @OneToMany(
            mappedBy = "post",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @JsonManagedReference
    private List<InstComments> comments = new ArrayList<>();

    public InstPost() {}

    public InstPost(String caption, int likes, int shares,  LocalDate createdAt) {
        this.caption = caption;
        this.likes = likes;
        this.shares = shares;
        this.createdAt = createdAt;
    }

    public void addComment(InstComments comment) {
        comments.add(comment);
        comment.setPost(this);
    }
    public void removeComment(InstComments comment) {
        comments.remove(comment);
        comment.setPost(null);
    }

    public Long getId() {return id;}

    public String getCaption() {return caption;}
    public void setCaption(String post) {this.caption = caption;}

    public int getLikes() {return likes;}
    public void setLikes(int likes) {this.likes = likes;}

    public int getShares() {return shares;}
    public void setShares(int shares) {this.shares = shares;}

    public LocalDate getCreatedAt() {return createdAt;}
    public void setCreatedAt(LocalDate createdAt) {this.createdAt = createdAt;}

    public List<InstComments> getComments() {return comments;}
}
