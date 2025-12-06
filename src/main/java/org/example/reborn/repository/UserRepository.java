package org.example.reborn.repository;

import org.example.reborn.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

    Optional<User> findByEmail(String email);

    Optional<User> findByCharacterName(String characterName);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    List<User> findByIsActiveTrue();

    List<User> findByWowClass(User.WowClass wowClass);

    List<User> findByRole(User.Role role);

    // Get users ordered by Points (leaderboard)
    List<User> findAllByOrderByPointsDesc();

    // Find users with Points above a threshold
    List<User> findByPointsGreaterThanEqual(Integer minPoints);
}
