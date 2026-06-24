package com.uep.wap.service;

import com.uep.wap.dto.PostDTO;
import com.uep.wap.dto.PostsDataDTO;
import com.uep.wap.model.Post;
import com.uep.wap.repository.PostRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostService {

    private final PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    public PostsDataDTO getAllPostsAsDTO() {
        // 1. Получаем список всех постов из базы
        List<Post> posts = postRepository.findAll();

        // 2. Преобразуем каждую модель Post в PostDTO
        List<PostDTO> postDTOs = posts.stream().map(post -> {
            PostDTO dto = new PostDTO();
            dto.setId(post.getId());
            dto.setTitle(post.getTitle());
            // Используем метод из модели Post (description)
            // и сохраняем его в content для DTO
            dto.setContent(post.getDescription());
            return dto;
        }).collect(Collectors.toList());

        // 3. Упаковываем список в PostsDataDTO
        PostsDataDTO data = new PostsDataDTO();
        data.setPosts(postDTOs);

        return data;
    }

    public Post addPost(PostDTO postDTO) {
        Post post = new Post();
        post.setTitle(postDTO.getTitle());
        // Используем метод из модели Post (description)
        post.setDescription(postDTO.getContent());
        return postRepository.save(post);
    }
}