package org.example.reborn.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.reborn.dto.request.CreateGuideRequest;
import org.example.reborn.dto.response.GuideResponse;
import org.example.reborn.entity.Guide;
import org.example.reborn.entity.User;
import org.example.reborn.security.CustomUserDetails;
import org.example.reborn.service.GuideService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/guides")
@RequiredArgsConstructor
public class GuideController {

    private final GuideService guideService;

    @PostMapping
    @PreAuthorize("hasAnyRole('Alar', 'Phenix')")
    public ResponseEntity<GuideResponse> createGuide(
            @Valid @RequestBody CreateGuideRequest request,
            @AuthenticationPrincipal CustomUserDetails userDetails) {
        Long authorId = userDetails.getUser().getId();
        GuideResponse guide = guideService.createGuide(request, authorId);
        return ResponseEntity.status(HttpStatus.CREATED).body(guide);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GuideResponse> getGuideById(@PathVariable Long id) {
        GuideResponse guide = guideService.incrementViewCount(id);
        return ResponseEntity.ok(guide);
    }

    @GetMapping("/public/all")
    public ResponseEntity<List<GuideResponse>> getAllPublishedGuides() {
        List<GuideResponse> guides = guideService.getAllPublishedGuides();
        return ResponseEntity.ok(guides);
    }

    @GetMapping("/class/{wowClass}")
    public ResponseEntity<List<GuideResponse>> getGuidesByClass(@PathVariable User.WowClass wowClass) {
        List<GuideResponse> guides = guideService.getGuidesByClass(wowClass);
        return ResponseEntity.ok(guides);
    }

    @GetMapping("/class/{wowClass}/spec/{specialization}")
    public ResponseEntity<List<GuideResponse>> getGuidesByClassAndSpec(
            @PathVariable User.WowClass wowClass,
            @PathVariable User.Specialization specialization) {
        List<GuideResponse> guides = guideService.getGuidesByClassAndSpec(wowClass, specialization);
        return ResponseEntity.ok(guides);
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<GuideResponse>> getGuidesByType(@PathVariable Guide.GuideType type) {
        List<GuideResponse> guides = guideService.getGuidesByType(type);
        return ResponseEntity.ok(guides);
    }

    @GetMapping("/author/{authorId}")
    public ResponseEntity<List<GuideResponse>> getGuidesByAuthor(@PathVariable Long authorId) {
        List<GuideResponse> guides = guideService.getGuidesByAuthor(authorId);
        return ResponseEntity.ok(guides);
    }

    @GetMapping("/popular")
    public ResponseEntity<List<GuideResponse>> getMostViewedGuides() {
        List<GuideResponse> guides = guideService.getMostViewedGuides();
        return ResponseEntity.ok(guides);
    }

    @GetMapping("/search")
    public ResponseEntity<List<GuideResponse>> searchGuides(@RequestParam String keyword) {
        List<GuideResponse> guides = guideService.searchGuides(keyword);
        return ResponseEntity.ok(guides);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('Alar', 'Phenix')")
    public ResponseEntity<GuideResponse> updateGuide(
            @PathVariable Long id,
            @Valid @RequestBody CreateGuideRequest request) {
        GuideResponse updated = guideService.updateGuide(id, request);
        return ResponseEntity.ok(updated);
    }

    @PatchMapping("/{id}/publish")
    @PreAuthorize("hasAnyRole('Alar', 'Phenix')")
    public ResponseEntity<GuideResponse> publishGuide(@PathVariable Long id) {
        GuideResponse guide = guideService.publishGuide(id);
        return ResponseEntity.ok(guide);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('Phenix')")
    public ResponseEntity<Void> deleteGuide(@PathVariable Long id) {
        guideService.deleteGuide(id);
        return ResponseEntity.noContent().build();
    }
}
