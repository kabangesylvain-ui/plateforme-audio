package com.plateforme.backend.repository;

import com.plateforme.backend.entity.Chapter;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface ChapterRepository extends JpaRepository<Chapter, UUID> {
    List<Chapter> findByBookIdOrderByChapterOrderAsc(UUID bookId);
}