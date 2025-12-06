package org.example.reborn.repository;

import org.example.reborn.entity.Raid;
import org.example.reborn.entity.RaidAttendance;
import org.example.reborn.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RaidAttendanceRepository extends JpaRepository<RaidAttendance, Long> {

    List<RaidAttendance> findByRaid(Raid raid);

    List<RaidAttendance> findByUser(User user);

    Optional<RaidAttendance> findByRaidAndUser(Raid raid, User user);

    List<RaidAttendance> findByRaidId(Long raidId);

    List<RaidAttendance> findByUserId(Long userId);

    // Count total raids attended by user
    long countByUserAndWasPresentTrue(User user);

    // Get attendance percentage
    @Query("SELECT COUNT(ra) FROM RaidAttendance ra WHERE ra.user = :user AND ra.wasPresent = true")
    long countAttendedRaidsByUser(User user);
}
