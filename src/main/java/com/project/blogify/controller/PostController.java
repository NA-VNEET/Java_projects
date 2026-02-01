package com.project.blogify.controller;

import com.project.blogify.dto.PostRequest;
import com.project.blogify.dto.PostResponse;
import com.project.blogify.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @GetMapping
    public List<PostResponse> getAll() {
        return postService.getAll();
    }

    @PostMapping
    public PostResponse create(@RequestBody PostRequest request) {
        return postService.create(request);
    }
}
