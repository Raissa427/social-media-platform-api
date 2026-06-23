package com.shecancode.socialmediaapi.dto.author;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateAuthorBioRequest {

    @NotBlank(message = "Bio cannot be blank")
    private String bio;
}
