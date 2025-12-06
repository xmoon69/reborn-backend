package org.example.reborn.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.reborn.entity.Raid;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RaidResponse {

    private Long id;
    private String name;
    private LocalDateTime raidDate;
    private Raid.RaidDifficulty difficulty;
    private Integer bossKills;
    private Integer pointsAwarded;
    private String notes;
    private Raid.RaidStatus status;
    private Integer attendeeCount;
    private LocalDateTime createdAt;
}
