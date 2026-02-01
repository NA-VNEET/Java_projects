package com.project.blogify.service;

import com.project.blogify.dto.CommentRequest;
import com.project.blogify.entity.Comment;
import com.project.blogify.entity.Post;
import com.project.blogify.repository.CommentRepository;
import com.project.blogify.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepo;
    private final PostRepository postRepo;

    @Override
    public void addComment(CommentRequest request) {
        Post post = postRepo.findById(request.getPostId())
                .orElseThrow(() -> new RuntimeException("Post not found"));

        Comment comment = new Comment();
        comment.setText(request.getText());
        comment.setPost(post);
        comment.setCreatedAt(LocalDateTime.now());

        commentRepo.save(comment);
    }
}

