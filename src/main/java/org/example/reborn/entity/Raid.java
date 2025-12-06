package org.example.reborn.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "raids")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Raid {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name; // e.g., "Amirdrassil Heroic", "Vault of the Incarnates Mythic"

    @Column(name = "raid_date", nullable = false)
    private LocalDateTime raidDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RaidDifficulty difficulty;

    @Column(name = "boss_kills")
    private Integer bossKills = 0;

    @Column(name = "points_awarded")
    private Integer pointsAwarded; // Points given to each attendee

    @Column(columnDefinition = "TEXT")
    private String notes;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RaidStatus status = RaidStatus.SCHEDULED;

    @OneToMany(mappedBy = "raid", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RaidAttendance> attendances = new ArrayList<>();

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    public enum RaidDifficulty {
        NORMAL, HEROIC, MYTHIC
    }

    public enum RaidStatus {
        SCHEDULED, IN_PROGRESS, COMPLETED, CANCELLED
    }
}
