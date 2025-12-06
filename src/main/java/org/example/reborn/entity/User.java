package org.example.reborn.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(name = "character_name", nullable = false)
    private String characterName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private WowClass wowClass;

    @Enumerated(EnumType.STRING)
    private Specialization specialization;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @Column(name = "points", nullable = false)
    private Integer points = 0;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserRole userRole ;

    @Column(name = "is_active")
    private Boolean isActive = true;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Enums - Classes
    public enum WowClass {
        WARRIOR, PALADIN, HUNTER, ROGUE, PRIEST,
        SHAMAN, MAGE, WARLOCK, DRUID, DEATH_KNIGHT
    }

    public enum Specialization {
        // Warrior
        ARMS, FURY, PROTECTION,
        // Paladin
        HOLY, PROTECTION_PALADIN, RETRIBUTION,
        // Hunter
        BEAST_MASTERY, MARKSMANSHIP, SURVIVAL,
        // Rogue
        ASSASSINATION, COMBAT, SUBTLETY,
        // Priest
        DISCIPLINE, HOLY_PRIEST, SHADOW,
        // Shaman
        ELEMENTAL, ENHANCEMENT, RESTORATION_SHAMAN,
        // Mage
        ARCANE, FIRE, FROST_MAGE,
        // Warlock
        AFFLICTION, DEMONOLOGY, DESTRUCTION,
        // Druid
        BALANCE, FERAL_COMBAT, RESTORATION_DRUID,
        // Death Knight
        BLOOD, FROST_DK, UNHOLY
    }

    public enum Role {
        TANK, HEALER, DPS
    }

    public enum UserRole {
        Alar, Allumette, Braise, Etincelle, Immortel, Phenix

    }
}
