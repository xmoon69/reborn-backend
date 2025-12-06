package org.example.reborn.service;

import lombok.RequiredArgsConstructor;
import org.example.reborn.dto.request.CreateRaidRequest;
import org.example.reborn.dto.response.RaidResponse;
import org.example.reborn.entity.Raid;
import org.example.reborn.repository.RaidAttendanceRepository;
import org.example.reborn.repository.RaidRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RaidService {

    private final RaidRepository raidRepository;
    private final RaidAttendanceRepository raidAttendanceRepository;

    @Transactional
    public RaidResponse createRaid(CreateRaidRequest request) {
        Raid raid = new Raid();
        raid.setName(request.getName());
        raid.setRaidDate(request.getRaidDate());
        raid.setDifficulty(request.getDifficulty());
        raid.setBossKills(request.getBossKills() != null ? request.getBossKills() : 0);
        raid.setPointsAwarded(request.getPointsAwarded());
        raid.setNotes(request.getNotes());
        raid.setStatus(Raid.RaidStatus.SCHEDULED);

        Raid savedRaid = raidRepository.save(raid);
        return mapToRaidResponse(savedRaid);
    }

    public RaidResponse getRaidById(Long id) {
        Raid raid = raidRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Raid not found"));
        return mapToRaidResponse(raid);
    }

    public List<RaidResponse> getAllRaids() {
        return raidRepository.findAllByOrderByRaidDateDesc()
                .stream()
                .map(this::mapToRaidResponse)
                .collect(Collectors.toList());
    }

    public List<RaidResponse> getRaidsByStatus(Raid.RaidStatus status) {
        return raidRepository.findByStatus(status)
                .stream()
                .map(this::mapToRaidResponse)
                .collect(Collectors.toList());
    }

    public List<RaidResponse> getUpcomingRaids() {
        return raidRepository.findByRaidDateAfterAndStatusOrderByRaidDateAsc(
                        LocalDateTime.now(),
                        Raid.RaidStatus.SCHEDULED
                )
                .stream()
                .map(this::mapToRaidResponse)
                .collect(Collectors.toList());
    }

    public List<RaidResponse> getCompletedRaids() {
        return raidRepository.findByStatusOrderByRaidDateDesc(Raid.RaidStatus.COMPLETED)
                .stream()
                .map(this::mapToRaidResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public RaidResponse updateRaid(Long id, CreateRaidRequest request) {
        Raid raid = raidRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Raid not found"));

        raid.setName(request.getName());
        raid.setRaidDate(request.getRaidDate());
        raid.setDifficulty(request.getDifficulty());
        raid.setBossKills(request.getBossKills() != null ? request.getBossKills() : raid.getBossKills());
        raid.setPointsAwarded(request.getPointsAwarded());
        raid.setNotes(request.getNotes());

        Raid updatedRaid = raidRepository.save(raid);
        return mapToRaidResponse(updatedRaid);
    }

    @Transactional
    public RaidResponse updateRaidStatus(Long id, Raid.RaidStatus status) {
        Raid raid = raidRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Raid not found"));
        raid.setStatus(status);

        Raid updatedRaid = raidRepository.save(raid);
        return mapToRaidResponse(updatedRaid);
    }

    @Transactional
    public void deleteRaid(Long id) {
        Raid raid = raidRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Raid not found"));
        raidRepository.delete(raid);
    }

    // Helper method to map Raid entity to RaidResponse DTO
    private RaidResponse mapToRaidResponse(Raid raid) {
        int attendeeCount = raidAttendanceRepository.findByRaidId(raid.getId()).size();

        RaidResponse response = new RaidResponse();
        response.setId(raid.getId());
        response.setName(raid.getName());
        response.setRaidDate(raid.getRaidDate());
        response.setDifficulty(raid.getDifficulty());
        response.setBossKills(raid.getBossKills());
        response.setPointsAwarded(raid.getPointsAwarded());
        response.setNotes(raid.getNotes());
        response.setStatus(raid.getStatus());
        response.setAttendeeCount(attendeeCount);
        response.setCreatedAt(raid.getCreatedAt());
        return response;
    }
}
