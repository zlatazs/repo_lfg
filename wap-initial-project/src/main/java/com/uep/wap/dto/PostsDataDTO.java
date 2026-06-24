package com.uep.wap.dto;
import java.util.List;

public class PostsDataDTO {
    private List<PostDTO> posts;

    public List<PostDTO> getPosts() { return posts; }
    public void setPosts(List<PostDTO> posts) { this.posts = posts; }
}