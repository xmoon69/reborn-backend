package org.example.reborn.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.reborn.dto.request.AwardPointsRequest;
import org.example.reborn.dto.response.PointsResponse;
import org.example.reborn.security.CustomUserDetails;
import org.example.reborn.service.PointsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/points")
@RequiredArgsConstructor
public class PointsController {

    private final PointsService pointsService;

    @PostMapping("/award")
    @PreAuthorize("hasAnyRole('Alar', 'Phenix')")
    public ResponseEntity<List<PointsResponse>> awardPoints(
            @Valid @RequestBody AwardPointsRequest request,
            @AuthenticationPrincipal CustomUserDetails userDetails) {
        Long processedBy = userDetails.getUser().getId();
        List<PointsResponse> transactions = pointsService.awardPoints(request, processedBy);
        return ResponseEntity.status(HttpStatus.CREATED).body(transactions);
    }

    @PostMapping("/deduct/{userId}")
    @PreAuthorize("hasAnyRole('Alar', 'Phenix')")
    public ResponseEntity<PointsResponse> deductPoints(
            @PathVariable Long userId,
            @RequestParam Integer amount,
            @RequestParam String reason,
            @AuthenticationPrincipal CustomUserDetails userDetails) {
        Long processedBy = userDetails.getUser().getId();
        PointsResponse transaction = pointsService.deductPoints(userId, amount, reason, processedBy);
        return ResponseEntity.ok(transaction);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<PointsResponse>> getUserTransactions(@PathVariable Long userId) {
        List<PointsResponse> transactions = pointsService.getUserTransactions(userId);
        return ResponseEntity.ok(transactions);
    }

    @GetMapping("/user/{userId}/recent")
    public ResponseEntity<List<PointsResponse>> getRecentTransactions(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "20") int limit) {
        List<PointsResponse> transactions = pointsService.getRecentTransactions(userId, limit);
        return ResponseEntity.ok(transactions);
    }

    @GetMapping("/raid/{raidId}")
    public ResponseEntity<List<PointsResponse>> getRaidTransactions(@PathVariable Long raidId) {
        List<PointsResponse> transactions = pointsService.getRaidTransactions(raidId);
        return ResponseEntity.ok(transactions);
    }

    @GetMapping("/user/{userId}/earned")
    public ResponseEntity<Integer> getUserTotalEarned(@PathVariable Long userId) {
        Integer total = pointsService.getUserTotalEarned(userId);
        return ResponseEntity.ok(total);
    }

    @GetMapping("/user/{userId}/spent")
    public ResponseEntity<Integer> getUserTotalSpent(@PathVariable Long userId) {
        Integer total = pointsService.getUserTotalSpent(userId);
        return ResponseEntity.ok(total);
    }
}
