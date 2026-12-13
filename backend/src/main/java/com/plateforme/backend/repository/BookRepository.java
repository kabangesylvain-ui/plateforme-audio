package com.plateforme.backend.repository;

import com.plateforme.backend.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface BookRepository extends JpaRepository<Book, UUID> {
    List<Book> findByUserId(UUID userId);
}