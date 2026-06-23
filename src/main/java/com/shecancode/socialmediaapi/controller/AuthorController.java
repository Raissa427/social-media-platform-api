package com.shecancode.socialmediaapi.controller;

import com.shecancode.socialmediaapi.dto.author.*;
import com.shecancode.socialmediaapi.service.AuthorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/authors")
@RequiredArgsConstructor
public class AuthorController {

    private final AuthorService authorService;

    @PostMapping
    public ResponseEntity<AuthorResponse> createAuthor(@Valid @RequestBody CreateAuthorRequest request) {
        return new ResponseEntity<>(authorService.createAuthor(request), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuthorResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(authorService.getAuthorById(id));
    }

    @GetMapping("/username/{username}")
    public ResponseEntity<AuthorResponse> getByUsername(@PathVariable String username) {
        return ResponseEntity.ok(authorService.getAuthorByUsername(username));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<AuthorResponse> getByEmail(@PathVariable String email) {
        return ResponseEntity.ok(authorService.getAuthorByEmail(email));
    }

    @GetMapping
    public ResponseEntity<List<AuthorResponse>> getAll() {
        return ResponseEntity.ok(authorService.getAllAuthors());
    }

    @GetMapping("/created-between")
    public ResponseEntity<List<AuthorResponse>> getCreatedBetween(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        return ResponseEntity.ok(authorService.getAuthorsCreatedBetween(start, end));
    }

    @PatchMapping("/{id}/bio")
    public ResponseEntity<AuthorResponse> updateBio(@PathVariable Long id,
                                                    @Valid @RequestBody UpdateAuthorBioRequest request) {
        return ResponseEntity.ok(authorService.updateBio(id, request));
    }

    @PutMapping("/{id}/profile")
    public ResponseEntity<AuthorResponse> updateProfile(@PathVariable Long id,
                                                        @Valid @RequestBody UpdateAuthorProfileRequest request) {
        return ResponseEntity.ok(authorService.updateProfile(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAuthor(@PathVariable Long id) {
        authorService.deleteAuthor(id);
        return ResponseEntity.noContent().build();
    }
}
