package org.example.reborn.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.reborn.entity.Raid;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateRaidRequest {

    @NotBlank(message = "Raid name is required")
    private String name;

    @NotNull(message = "Raid date is required")
    private LocalDateTime raidDate;

    @NotNull(message = "Difficulty is required")
    private Raid.RaidDifficulty difficulty;

    private Integer bossKills;

    @Positive(message = "Points awarded must be positive")
    private Integer pointsAwarded;

    private String notes;
}
