package org.example;

public class PostDto {
    private Long id;
    private String caption;
    private long commentCount;

    public PostDto(Long id, String caption, long commentCount) {
        this.id = id;
        this.caption = caption;
        this.commentCount = commentCount;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCaption() {
        return caption;
    }

    public void setCaption(String caption) {
        this.caption = caption;
    }

    public long getCommentCount() {
        return commentCount;
    }

    public void setCommentCount(long commentCount) {
        this.commentCount = commentCount;
    }
}
