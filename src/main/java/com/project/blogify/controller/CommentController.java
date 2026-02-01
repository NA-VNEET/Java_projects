package com.project.blogify.controller;

import com.project.blogify.dto.CommentRequest;
import com.project.blogify.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @PostMapping
    public void addComment(@RequestBody CommentRequest request) {
        commentService.addComment(request);
    }
}

