package org.example.reborn.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.reborn.entity.User;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LeaderboardResponse {

    private Long userId;
    private String characterName;
    private User.WowClass wowClass;
    private User.Specialization specialization;
    private User.Role role;
    private Integer points;
    private Integer raidsAttended;
    private Integer rank;
}
