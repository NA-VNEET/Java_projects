package com.project.blogify.service;

import com.project.blogify.dto.CommentRequest;

public interface CommentService {
    void addComment(CommentRequest request);
}
