package com.project.blogify.service;

import com.project.blogify.dto.PostRequest;
import com.project.blogify.dto.PostResponse;

import java.util.List;

public interface PostService {
    List<PostResponse> getAll();
    PostResponse create(PostRequest request);
}
