package org.example.reborn.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.reborn.entity.Guide;
import org.example.reborn.entity.User;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateGuideRequest {

    @NotBlank(message = "Title is required")
    private String title;

    @NotNull(message = "Class is required")
    private User.WowClass wowClass;

    private User.Specialization specialization;

    @NotNull(message = "Guide type is required")
    private Guide.GuideType type;

    @NotBlank(message = "Content is required")
    private String content;

    private Boolean isPublished = false;
}
