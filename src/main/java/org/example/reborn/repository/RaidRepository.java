package org.example.reborn.repository;

import org.example.reborn.entity.Raid;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface RaidRepository extends JpaRepository<Raid, Long> {

    List<Raid> findByStatus(Raid.RaidStatus status);

    List<Raid> findByDifficulty(Raid.RaidDifficulty difficulty);

    // Get raids within a date range
    List<Raid> findByRaidDateBetween(LocalDateTime start, LocalDateTime end);

    // Get upcoming raids
    List<Raid> findByRaidDateAfterAndStatusOrderByRaidDateAsc(
            LocalDateTime date,
            Raid.RaidStatus status
    );

    // Get completed raids ordered by date
    List<Raid> findByStatusOrderByRaidDateDesc(Raid.RaidStatus status);

    // Get all raids ordered by date (most recent first)
    List<Raid> findAllByOrderByRaidDateDesc();
}
