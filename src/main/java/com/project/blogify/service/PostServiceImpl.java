package com.project.blogify.service;

import com.project.blogify.dto.PostRequest;
import com.project.blogify.dto.PostResponse;
import com.project.blogify.entity.Post;
import com.project.blogify.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {

    private final PostRepository postRepo;

    @Override
    public List<PostResponse> getAll() {
        return postRepo.findAll()
                .stream()
                .map(p -> new PostResponse(p.getId(), p.getTitle(), p.getContent()))
                .toList();
    }

    @Override
    public PostResponse create(PostRequest request) {
        Post post = new Post();
        post.setTitle(request.getTitle());
        post.setContent(request.getContent());
        post.setCreatedAt(LocalDateTime.now());

        Post saved = postRepo.save(post);
        return new PostResponse(saved.getId(), saved.getTitle(), saved.getContent());
    }
}
