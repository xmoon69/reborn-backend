package org.example.reborn.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.reborn.entity.Points;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PointsResponse {

    private Long id;
    private Long userId;
    private String characterName;
    private Integer amount;
    private Points.TransactionType type;
    private String reason;
    private Long raidId;
    private String raidName;
    private String processedByUsername;
    private Integer balanceAfter;
    private LocalDateTime createdAt;
}
