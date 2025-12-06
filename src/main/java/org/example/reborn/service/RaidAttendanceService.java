package org.example.reborn.service;

import lombok.RequiredArgsConstructor;
import org.example.reborn.dto.request.RecordAttendanceRequest;
import org.example.reborn.dto.response.RaidAttendanceResponse;
import org.example.reborn.entity.Raid;
import org.example.reborn.entity.RaidAttendance;
import org.example.reborn.entity.User;
import org.example.reborn.repository.RaidAttendanceRepository;
import org.example.reborn.repository.RaidRepository;
import org.example.reborn.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RaidAttendanceService {

    private final RaidAttendanceRepository raidAttendanceRepository;
    private final RaidRepository raidRepository;
    private final UserRepository userRepository;

    @Transactional
    public List<RaidAttendanceResponse> recordAttendance(RecordAttendanceRequest request) {
        Raid raid = raidRepository.findById(request.getRaidId())
                .orElseThrow(() -> new RuntimeException("Raid not found"));

        List<RaidAttendanceResponse> responses = new ArrayList<>();

        for (Long userId : request.getUserIds()) {
            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found: " + userId));

            // Check if attendance already exists
            if (raidAttendanceRepository.findByRaidAndUser(raid, user).isPresent()) {
                throw new RuntimeException("Attendance already recorded for user: " + user.getCharacterName());
            }

            RaidAttendance attendance = new RaidAttendance();
            attendance.setRaid(raid);
            attendance.setUser(user);
            attendance.setPointsEarned(request.getPointsEarned());
            attendance.setWasPresent(true);
            attendance.setNotes(request.getNotes());

            RaidAttendance saved = raidAttendanceRepository.save(attendance);
            responses.add(mapToResponse(saved));
        }

        return responses;
    }

    public List<RaidAttendanceResponse> getRaidAttendees(Long raidId) {
        return raidAttendanceRepository.findByRaidId(raidId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<RaidAttendanceResponse> getUserAttendance(Long userId) {
        return raidAttendanceRepository.findByUserId(userId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public long getUserAttendanceCount(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return raidAttendanceRepository.countByUserAndWasPresentTrue(user);
    }

    @Transactional
    public RaidAttendanceResponse updateAttendance(Long attendanceId, Boolean wasPresent, String notes) {
        RaidAttendance attendance = raidAttendanceRepository.findById(attendanceId)
                .orElseThrow(() -> new RuntimeException("Attendance record not found"));

        attendance.setWasPresent(wasPresent);
        if (notes != null) {
            attendance.setNotes(notes);
        }

        RaidAttendance updated = raidAttendanceRepository.save(attendance);
        return mapToResponse(updated);
    }

    @Transactional
    public void deleteAttendance(Long attendanceId) {
        RaidAttendance attendance = raidAttendanceRepository.findById(attendanceId)
                .orElseThrow(() -> new RuntimeException("Attendance record not found"));
        raidAttendanceRepository.delete(attendance);
    }

    // Helper method to map RaidAttendance entity to Response DTO
    private RaidAttendanceResponse mapToResponse(RaidAttendance attendance) {
        RaidAttendanceResponse response = new RaidAttendanceResponse();
        response.setId(attendance.getId());
        response.setRaidId(attendance.getRaid().getId());
        response.setRaidName(attendance.getRaid().getName());
        response.setUserId(attendance.getUser().getId());
        response.setCharacterName(attendance.getUser().getCharacterName());
        response.setPointsEarned(attendance.getPointsEarned());
        response.setWasPresent(attendance.getWasPresent());
        response.setNotes(attendance.getNotes());
        response.setCreatedAt(attendance.getCreatedAt());
        return response;
    }
}
