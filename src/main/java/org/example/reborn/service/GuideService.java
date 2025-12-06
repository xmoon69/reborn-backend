package org.example.reborn.service;

import lombok.RequiredArgsConstructor;
import org.example.reborn.dto.request.CreateGuideRequest;
import org.example.reborn.dto.response.GuideResponse;
import org.example.reborn.entity.Guide;
import org.example.reborn.entity.User;
import org.example.reborn.repository.GuideRepository;
import org.example.reborn.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GuideService {

    private final GuideRepository guideRepository;
    private final UserRepository userRepository;

    @Transactional
    public GuideResponse createGuide(CreateGuideRequest request, Long authorId) {
        User author = userRepository.findById(authorId)
                .orElseThrow(() -> new RuntimeException("Author not found"));

        Guide guide = new Guide();
        guide.setTitle(request.getTitle());
        guide.setWowClass(request.getWowClass());
        guide.setSpecialization(request.getSpecialization());
        guide.setType(request.getType());
        guide.setContent(request.getContent());
        guide.setAuthor(author);
        guide.setIsPublished(request.getIsPublished());
        guide.setViewCount(0);

        Guide savedGuide = guideRepository.save(guide);
        return mapToGuideResponse(savedGuide);
    }

    public GuideResponse getGuideById(Long id) {
        Guide guide = guideRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Guide not found"));
        return mapToGuideResponse(guide);
    }

    @Transactional
    public GuideResponse incrementViewCount(Long id) {
        Guide guide = guideRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Guide not found"));

        guide.setViewCount(guide.getViewCount() + 1);
        Guide updated = guideRepository.save(guide);
        return mapToGuideResponse(updated);
    }

    public List<GuideResponse> getAllPublishedGuides() {
        return guideRepository.findByIsPublishedTrueOrderByCreatedAtDesc()
                .stream()
                .map(this::mapToGuideResponse)
                .collect(Collectors.toList());
    }

    public List<GuideResponse> getGuidesByClass(User.WowClass wowClass) {
        return guideRepository.findByWowClassAndIsPublishedTrue(wowClass)
                .stream()
                .map(this::mapToGuideResponse)
                .collect(Collectors.toList());
    }

    public List<GuideResponse> getGuidesByClassAndSpec(User.WowClass wowClass, User.Specialization spec) {
        return guideRepository.findByWowClassAndSpecializationAndIsPublishedTrue(wowClass, spec)
                .stream()
                .map(this::mapToGuideResponse)
                .collect(Collectors.toList());
    }

    public List<GuideResponse> getGuidesByType(Guide.GuideType type) {
        return guideRepository.findByTypeAndIsPublishedTrue(type)
                .stream()
                .map(this::mapToGuideResponse)
                .collect(Collectors.toList());
    }

    public List<GuideResponse> getGuidesByAuthor(Long authorId) {
        return guideRepository.findByAuthorId(authorId)
                .stream()
                .map(this::mapToGuideResponse)
                .collect(Collectors.toList());
    }

    public List<GuideResponse> getMostViewedGuides() {
        return guideRepository.findTop10ByIsPublishedTrueOrderByViewCountDesc()
                .stream()
                .map(this::mapToGuideResponse)
                .collect(Collectors.toList());
    }

    public List<GuideResponse> searchGuides(String keyword) {
        return guideRepository.findByTitleContainingIgnoreCaseAndIsPublishedTrue(keyword)
                .stream()
                .map(this::mapToGuideResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public GuideResponse updateGuide(Long id, CreateGuideRequest request) {
        Guide guide = guideRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Guide not found"));

        guide.setTitle(request.getTitle());
        guide.setWowClass(request.getWowClass());
        guide.setSpecialization(request.getSpecialization());
        guide.setType(request.getType());
        guide.setContent(request.getContent());
        guide.setIsPublished(request.getIsPublished());

        Guide updated = guideRepository.save(guide);
        return mapToGuideResponse(updated);
    }

    @Transactional
    public GuideResponse publishGuide(Long id) {
        Guide guide = guideRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Guide not found"));

        guide.setIsPublished(true);
        Guide updated = guideRepository.save(guide);
        return mapToGuideResponse(updated);
    }

    @Transactional
    public void deleteGuide(Long id) {
        Guide guide = guideRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Guide not found"));
        guideRepository.delete(guide);
    }

    // Helper method to map Guide entity to GuideResponse DTO
    private GuideResponse mapToGuideResponse(Guide guide) {
        GuideResponse response = new GuideResponse();
        response.setId(guide.getId());
        response.setTitle(guide.getTitle());
        response.setWowClass(guide.getWowClass());
        response.setSpecialization(guide.getSpecialization());
        response.setType(guide.getType());
        response.setContent(guide.getContent());
        response.setAuthorId(guide.getAuthor().getId());
        response.setAuthorName(guide.getAuthor().getUsername());
        response.setViewCount(guide.getViewCount());
        response.setIsPublished(guide.getIsPublished());
        response.setCreatedAt(guide.getCreatedAt());
        response.setUpdatedAt(guide.getUpdatedAt());
        return response;
    }
}
