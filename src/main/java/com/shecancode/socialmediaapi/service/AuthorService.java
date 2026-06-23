package com.shecancode.socialmediaapi.service;


import com.shecancode.socialmediaapi.dto.author.*;
import com.shecancode.socialmediaapi.model.Author;
import com.shecancode.socialmediaapi.exception.DuplicateResourceException;
import com.shecancode.socialmediaapi.exception.ResourceNotFoundException;
import com.shecancode.socialmediaapi.repository.AuthorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthorService {

    private final AuthorRepository authorRepository;

    @Transactional
    public AuthorResponse createAuthor(CreateAuthorRequest request) {
        if (authorRepository.existsByUsername(request.getUsername())) {
            throw new DuplicateResourceException("Username already taken: " + request.getUsername());
        }
        if (authorRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Email already in use: " + request.getEmail());
        }

        Author author = new Author();
        author.setFullName(request.getFullName());
        author.setUsername(request.getUsername());
        author.setEmail(request.getEmail());

        Author saved = authorRepository.save(author);
        return toResponse(saved, "Author created successfully");
    }

    public AuthorResponse getAuthorById(Long id) {
        Author author = findAuthorOrThrow(id);
        return toResponse(author, "Author retrieved successfully");
    }

    public AuthorResponse getAuthorByUsername(String username) {
        Author author = authorRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with username: " + username));
        return toResponse(author, "Author retrieved successfully");
    }

    public AuthorResponse getAuthorByEmail(String email) {
        Author author = authorRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with email: " + email));
        return toResponse(author, "Author retrieved successfully");
    }

    public List<AuthorResponse> getAllAuthors() {
        return authorRepository.findAll().stream()
                .map(author -> toResponse(author, null))
                .toList();
    }

    public List<AuthorResponse> getAuthorsCreatedBetween(LocalDateTime start, LocalDateTime end) {
        return authorRepository.findByCreatedAtBetween(start, end).stream()
                .map(author -> toResponse(author, null))
                .toList();
    }

    @Transactional
    public AuthorResponse updateBio(Long id, UpdateAuthorBioRequest request) {
        Author author = findAuthorOrThrow(id);
        author.setBio(request.getBio());
        Author updated = authorRepository.save(author);
        return toResponse(updated, "Bio updated successfully");
    }

    @Transactional
    public AuthorResponse updateProfile(Long id, UpdateAuthorProfileRequest request) {
        Author author = findAuthorOrThrow(id);

        if (!author.getUsername().equals(request.getUsername())
                && authorRepository.existsByUsername(request.getUsername())) {
            throw new DuplicateResourceException("Username already taken: " + request.getUsername());
        }
        if (!author.getEmail().equals(request.getEmail())
                && authorRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Email already in use: " + request.getEmail());
        }

        author.setFullName(request.getFullName());
        author.setUsername(request.getUsername());
        author.setEmail(request.getEmail());

        Author updated = authorRepository.save(author);
        return toResponse(updated, "Profile updated successfully");
    }

    @Transactional
    public void deleteAuthor(Long id) {
        Author author = findAuthorOrThrow(id);
        authorRepository.delete(author);
    }

    private Author findAuthorOrThrow(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + id));
    }

    private AuthorResponse toResponse(Author author, String message) {
        return AuthorResponse.builder()
                .message(message)
                .id(author.getId())
                .fullName(author.getFullName())
                .username(author.getUsername())
                .email(author.getEmail())
                .bio(author.getBio())
                .createdAt(author.getCreatedAt())
                .build();
    }
}
