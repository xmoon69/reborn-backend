package org.example.reborn.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.reborn.entity.Guide;
import org.example.reborn.entity.User;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GuideResponse {

    private Long id;
    private String title;
    private User.WowClass wowClass;
    private User.Specialization specialization;
    private Guide.GuideType type;
    private String content;
    private Long authorId;
    private String authorName;
    private Integer viewCount;
    private Boolean isPublished;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
