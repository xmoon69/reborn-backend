package org.example.reborn.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.reborn.dto.request.RecordAttendanceRequest;
import org.example.reborn.dto.response.RaidAttendanceResponse;
import org.example.reborn.service.RaidAttendanceService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
@RequiredArgsConstructor
public class RaidAttendanceController {

    private final RaidAttendanceService attendanceService;

    @PostMapping
    @PreAuthorize("hasAnyRole('Alar', 'Phenix')")
    public ResponseEntity<List<RaidAttendanceResponse>> recordAttendance(
            @Valid @RequestBody RecordAttendanceRequest request) {
        List<RaidAttendanceResponse> attendance = attendanceService.recordAttendance(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(attendance);
    }

    @GetMapping("/raid/{raidId}")
    public ResponseEntity<List<RaidAttendanceResponse>> getRaidAttendees(@PathVariable Long raidId) {
        List<RaidAttendanceResponse> attendees = attendanceService.getRaidAttendees(raidId);
        return ResponseEntity.ok(attendees);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<RaidAttendanceResponse>> getUserAttendance(@PathVariable Long userId) {
        List<RaidAttendanceResponse> attendance = attendanceService.getUserAttendance(userId);
        return ResponseEntity.ok(attendance);
    }

    @GetMapping("/user/{userId}/count")
    public ResponseEntity<Long> getUserAttendanceCount(@PathVariable Long userId) {
        long count = attendanceService.getUserAttendanceCount(userId);
        return ResponseEntity.ok(count);
    }

    @PatchMapping("/{attendanceId}")
    @PreAuthorize("hasAnyRole('Alar', 'Phenix')")
    public ResponseEntity<RaidAttendanceResponse> updateAttendance(
            @PathVariable Long attendanceId,
            @RequestParam Boolean wasPresent,
            @RequestParam(required = false) String notes) {
        RaidAttendanceResponse updated = attendanceService.updateAttendance(attendanceId, wasPresent, notes);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{attendanceId}")
    @PreAuthorize("hasRole('Phenix')")
    public ResponseEntity<Void> deleteAttendance(@PathVariable Long attendanceId) {
        attendanceService.deleteAttendance(attendanceId);
        return ResponseEntity.noContent().build();
    }
}
