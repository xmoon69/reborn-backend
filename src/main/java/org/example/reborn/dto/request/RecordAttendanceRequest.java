package org.example.reborn.dto.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecordAttendanceRequest {

    @NotNull(message = "Raid ID is required")
    private Long raidId;

    @NotEmpty(message = "User IDs are required")
    private List<Long> userIds;

    @NotNull(message = "Points earned is required")
    private Integer pointsEarned;

    private String notes;
}
