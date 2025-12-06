package org.example.reborn.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.reborn.dto.request.CreateRaidRequest;
import org.example.reborn.dto.response.RaidResponse;
import org.example.reborn.entity.Raid;
import org.example.reborn.service.RaidService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/raids")
@RequiredArgsConstructor
public class RaidController {

    private final RaidService raidService;

    @PostMapping
    @PreAuthorize("hasAnyRole('Alar', 'Phenix')")
    public ResponseEntity<RaidResponse> createRaid(@Valid @RequestBody CreateRaidRequest request) {
        RaidResponse raid = raidService.createRaid(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(raid);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RaidResponse> getRaidById(@PathVariable Long id) {
        RaidResponse raid = raidService.getRaidById(id);
        return ResponseEntity.ok(raid);
    }

    @GetMapping
    public ResponseEntity<List<RaidResponse>> getAllRaids() {
        List<RaidResponse> raids = raidService.getAllRaids();
        return ResponseEntity.ok(raids);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<RaidResponse>> getRaidsByStatus(@PathVariable Raid.RaidStatus status) {
        List<RaidResponse> raids = raidService.getRaidsByStatus(status);
        return ResponseEntity.ok(raids);
    }

    @GetMapping("/upcoming")
    public ResponseEntity<List<RaidResponse>> getUpcomingRaids() {
        List<RaidResponse> raids = raidService.getUpcomingRaids();
        return ResponseEntity.ok(raids);
    }

    @GetMapping("/completed")
    public ResponseEntity<List<RaidResponse>> getCompletedRaids() {
        List<RaidResponse> raids = raidService.getCompletedRaids();
        return ResponseEntity.ok(raids);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('Alar', 'Phenix')")
    public ResponseEntity<RaidResponse> updateRaid(
            @PathVariable Long id,
            @Valid @RequestBody CreateRaidRequest request) {
        RaidResponse updated = raidService.updateRaid(id, request);
        return ResponseEntity.ok(updated);
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('Alar', 'Phenix')")
    public ResponseEntity<RaidResponse> updateRaidStatus(
            @PathVariable Long id,
            @RequestParam Raid.RaidStatus status) {
        RaidResponse updated = raidService.updateRaidStatus(id, status);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('Alar', 'Phenix')")
    public ResponseEntity<Void> deleteRaid(@PathVariable Long id) {
        raidService.deleteRaid(id);
        return ResponseEntity.noContent().build();
    }
}
