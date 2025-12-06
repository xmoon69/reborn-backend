package org.example.reborn.repository;

import org.example.reborn.entity.Points;
import org.example.reborn.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PointsRepository extends JpaRepository<Points, Long> {

    // Get all transactions for a user (most recent first)
    List<Points> findByUserOrderByCreatedAtDesc(User user);

    List<Points> findByUserIdOrderByCreatedAtDesc(Long userId);

    // Get transactions by type
    List<Points> findByType(Points.TransactionType type);

    // Get transactions in a date range
    List<Points> findByCreatedAtBetween(LocalDateTime start, LocalDateTime end);

    // Get user's transaction history with pagination-friendly ordering
    List<Points> findTop20ByUserOrderByCreatedAtDesc(User user);

    // Calculate total points earned by user
    @Query("SELECT SUM(pt.amount) FROM Points pt WHERE pt.user = :user AND pt.amount > 0")
    Integer sumPointsEarnedByUser(User user);

    // Calculate total points spent by user
    @Query("SELECT SUM(pt.amount) FROM Points pt WHERE pt.user = :user AND pt.amount < 0")
    Integer sumPointsSpentByUser(User user);

    // Get all transactions for a specific raid
    List<Points> findByRaidId(Long raidId);
}
