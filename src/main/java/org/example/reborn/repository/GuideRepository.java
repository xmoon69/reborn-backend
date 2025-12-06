package org.example.reborn.repository;

import org.example.reborn.entity.Guide;
import org.example.reborn.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GuideRepository extends JpaRepository<Guide, Long> {

    // Get all published guides
    List<Guide> findByIsPublishedTrueOrderByCreatedAtDesc();

    // Get guides by class
    List<Guide> findByWowClassAndIsPublishedTrue(User.WowClass wowClass);

    // Get guides by class and spec
    List<Guide> findByWowClassAndSpecializationAndIsPublishedTrue(
            User.WowClass wowClass,
            User.Specialization specialization
    );

    // Get guides by type
    List<Guide> findByTypeAndIsPublishedTrue(Guide.GuideType type);

    // Get guides by author
    List<Guide> findByAuthorOrderByCreatedAtDesc(User author);

    List<Guide> findByAuthorId(Long authorId);

    // Get most viewed guides
    List<Guide> findTop10ByIsPublishedTrueOrderByViewCountDesc();

    // Search guides by title
    List<Guide> findByTitleContainingIgnoreCaseAndIsPublishedTrue(String keyword);
}
