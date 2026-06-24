package com.uep.wap.controller;

import com.uep.wap.dto.PostsDataDTO;
import com.uep.wap.service.PostService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping
    public ResponseEntity<PostsDataDTO> getAllPosts() {
        return ResponseEntity.ok(postService.getAllPostsAsDTO());
    }
}