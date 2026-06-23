package com.shecancode.socialmediaapi.service;


import com.shecancode.socialmediaapi.dto.post.*;
import com.shecancode.socialmediaapi.model.Author;
import com.shecancode.socialmediaapi.model.Post;
import com.shecancode.socialmediaapi.exception.ResourceNotFoundException;
import com.shecancode.socialmediaapi.repository.AuthorRepository;
import com.shecancode.socialmediaapi.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;
    private final AuthorRepository authorRepository;


    @Transactional
    public PostResponse createPost(CreatePostRequest request) {
        Author author = authorRepository.findById(request.getAuthorId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cannot create post: author not found with id " + request.getAuthorId()));

        Post post = new Post();
        post.setTitle(request.getTitle());
        post.setContent(request.getContent());
        post.setVisibility(request.getVisibility() != null ? request.getVisibility() : com.shecancode.socialmediaapi.model.Visibility.PUBLIC);
        post.setCreatedBy(author);

        Post saved = postRepository.save(post);
        return toResponse(saved, "Post created successfully");
    }


    public List<PostResponse> getAllPosts() {
        return postRepository.findAll().stream()
                .map(post -> toResponse(post, null))
                .toList();
    }

    public PostResponse getPostById(Long id) {
        Post post = findPostOrThrow(id);
        return toResponse(post, "Post retrieved successfully");
    }

    public List<PostResponse> getPostsByAuthor(Long authorId) {

        if (!authorRepository.existsById(authorId)) {
            throw new ResourceNotFoundException("Author not found with id: " + authorId);
        }
        return postRepository.findByCreatedById(authorId).stream()
                .map(post -> toResponse(post, null))
                .toList();
    }

    @Transactional
    public PostResponse updatePost(Long id, UpdatePostRequest request) {
        Post post = findPostOrThrow(id);
        post.setTitle(request.getTitle());
        post.setContent(request.getContent());

        Post updated = postRepository.save(post);
        return toResponse(updated, "Post updated successfully");
    }

    @Transactional
    public void deletePostById(Long id) {
        Post post = findPostOrThrow(id);
        postRepository.delete(post);
    }

    @Transactional
    public void deletePostsByAuthor(Long authorId) {
        if (!authorRepository.existsById(authorId)) {
            throw new ResourceNotFoundException("Author not found with id: " + authorId);
        }
        postRepository.deleteByCreatedById(authorId);
    }

    @Transactional
    public void deletePostsBetween(LocalDateTime start, LocalDateTime end) {
        postRepository.deleteByCreatedAtBetween(start, end);
    }


    private Post findPostOrThrow(Long id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found with id: " + id));
    }

    private PostResponse toResponse(Post post, String message) {
        return PostResponse.builder()
                .message(message)
                .id(post.getId())
                .title(post.getTitle())
                .content(post.getContent())
                .visibility(post.getVisibility())
                .createdAt(post.getCreatedAt())
                .createdBy(post.getCreatedBy().getFullName())
                .build();
    }
}
