package com.postManager;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Post {
    private int id;
    private int postId;
    private String email;
    private String body;
    @JsonProperty
    private String author;


    public void setId(int id) {
        this.id = id;
    }
    public void setPostId(int postId) {

    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setBody(String body) {
        this.body = body;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public int getId() {
        return id;
    }
    public int getPostId() {
        return postId;
    }
    public String getEmail() {
        return email;
    }
    public String getBody() {
        return body;
    }
    public String getAuthor() {
        return author;
    }

}


