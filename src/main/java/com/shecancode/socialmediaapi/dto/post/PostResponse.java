package com.shecancode.socialmediaapi.dto.post;

import com.shecancode.socialmediaapi.model.Visibility;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PostResponse {
    private String message;
    private Long id;
    private String title;
    private String content;
    private Visibility visibility;
    private LocalDateTime createdAt;
    private String createdBy;
}
