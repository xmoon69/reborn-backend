package org.example.reborn.service;

import lombok.RequiredArgsConstructor;
import org.example.reborn.dto.request.AwardPointsRequest;
import org.example.reborn.dto.response.PointsResponse;
import org.example.reborn.entity.Points;
import org.example.reborn.entity.Raid;
import org.example.reborn.entity.User;
import org.example.reborn.repository.PointsRepository;
import org.example.reborn.repository.RaidRepository;
import org.example.reborn.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PointsService {

    private final PointsRepository pointsRepository;
    private final UserRepository userRepository;
    private final RaidRepository raidRepository;

    @Transactional
    public List<PointsResponse> awardPoints(AwardPointsRequest request, Long processedByUserId) {
        User processedBy = userRepository.findById(processedByUserId)
                .orElseThrow(() -> new RuntimeException("Processor user not found"));

        Raid raid = null;
        if (request.getRaidId() != null) {
            raid = raidRepository.findById(request.getRaidId())
                    .orElseThrow(() -> new RuntimeException("Raid not found"));
        }

        List<PointsResponse> responses = new ArrayList<>();

        for (Long userId : request.getUserIds()) {
            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found: " + userId));

            // Update user's points balance
            int newBalance = user.getPoints() + request.getAmount();
            user.setPoints(newBalance);
            userRepository.save(user);

            // Create transaction record
            Points transaction = new Points();
            transaction.setUser(user);
            transaction.setAmount(request.getAmount());
            transaction.setType(request.getType());
            transaction.setReason(request.getReason());
            transaction.setRaid(raid);
            transaction.setProcessedBy(processedBy);
            transaction.setBalanceAfter(newBalance);

            Points savedTransaction = pointsRepository.save(transaction);
            responses.add(mapToPointsResponse(savedTransaction));
        }

        return responses;
    }

    public List<PointsResponse> getUserTransactions(Long userId) {
        return pointsRepository.findByUserIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(this::mapToPointsResponse)
                .collect(Collectors.toList());
    }

    public List<PointsResponse> getRecentTransactions(Long userId, int limit) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return pointsRepository.findTop20ByUserOrderByCreatedAtDesc(user)
                .stream()
                .map(this::mapToPointsResponse)
                .collect(Collectors.toList());
    }

    public List<PointsResponse> getRaidTransactions(Long raidId) {
        return pointsRepository.findByRaidId(raidId)
                .stream()
                .map(this::mapToPointsResponse)
                .collect(Collectors.toList());
    }

    public Integer getUserTotalEarned(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Integer total = pointsRepository.sumPointsEarnedByUser(user);
        return total != null ? total : 0;
    }

    public Integer getUserTotalSpent(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Integer total = pointsRepository.sumPointsSpentByUser(user);
        return total != null ? Math.abs(total) : 0;
    }

    @Transactional
    public PointsResponse deductPoints(Long userId, Integer amount, String reason, Long processedByUserId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        User processedBy = userRepository.findById(processedByUserId)
                .orElseThrow(() -> new RuntimeException("Processor user not found"));

        // Check if user has enough points
        if (user.getPoints() < amount) {
            throw new RuntimeException("Insufficient points");
        }

        // Update user's points balance
        int newBalance = user.getPoints() - amount;
        user.setPoints(newBalance);
        userRepository.save(user);

        // Create transaction record (negative amount)
        Points transaction = new Points();
        transaction.setUser(user);
        transaction.setAmount(-amount);
        transaction.setType(Points.TransactionType.LOOT_PURCHASE);
        transaction.setReason(reason);
        transaction.setProcessedBy(processedBy);
        transaction.setBalanceAfter(newBalance);

        Points savedTransaction = pointsRepository.save(transaction);
        return mapToPointsResponse(savedTransaction);
    }

    // Helper method to map Points entity to PointsResponse DTO
    private PointsResponse mapToPointsResponse(Points points) {
        PointsResponse response = new PointsResponse();
        response.setId(points.getId());
        response.setUserId(points.getUser().getId());
        response.setCharacterName(points.getUser().getCharacterName());
        response.setAmount(points.getAmount());
        response.setType(points.getType());
        response.setReason(points.getReason());

        if (points.getRaid() != null) {
            response.setRaidId(points.getRaid().getId());
            response.setRaidName(points.getRaid().getName());
        }

        if (points.getProcessedBy() != null) {
            response.setProcessedByUsername(points.getProcessedBy().getUsername());
        }

        response.setBalanceAfter(points.getBalanceAfter());
        response.setCreatedAt(points.getCreatedAt());
        return response;
    }
}
