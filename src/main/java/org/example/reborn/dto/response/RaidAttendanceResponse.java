package org.example.reborn.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RaidAttendanceResponse {

    private Long id;
    private Long raidId;
    private String raidName;
    private Long userId;
    private String characterName;
    private Integer pointsEarned;
    private Boolean wasPresent;
    private String notes;
    private LocalDateTime createdAt;
}
