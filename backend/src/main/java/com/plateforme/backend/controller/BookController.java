package com.plateforme.backend.controller;

import com.plateforme.backend.entity.Book;
import com.plateforme.backend.entity.Chapter;
import com.plateforme.backend.entity.User;
import com.plateforme.backend.repository.BookRepository;
import com.plateforme.backend.repository.ChapterRepository;
import com.plateforme.backend.repository.UserRepository;
import com.plateforme.backend.service.AiServiceClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private ChapterRepository chapterRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AiServiceClient aiServiceClient;

    // 1. Récupérer tous les livres de l'utilisateur connecté
    @GetMapping
    public List<Book> getAllBooks(@AuthenticationPrincipal Jwt jwt) {
        String email = jwt.getClaimAsString("email");
        User user = userRepository.findByEmail(email).orElse(null);
        if (user == null) return List.of();
        return bookRepository.findByUserId(user.getId());
    }

    // 2. Uploader un PDF, générer les audios (ZIP) et sauvegarder les chapitres
    @PostMapping("/upload")
    public ResponseEntity<String> uploadPdfAndGenerateAudio(
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "voice", defaultValue = "fr-FR-DeniseNeural") String voice,
            @RequestParam(value = "targetLanguage", defaultValue = "fr") String targetLanguage,
            @AuthenticationPrincipal Jwt jwt) {
        try {
            String email = jwt.getClaimAsString("email");
            String username = jwt.getClaimAsString("preferred_username");

            // 1. Envoyer le PDF au service Python (retourne un ZIP)
            byte[] zipBytes = aiServiceClient.convertPdfToAudio(file, voice, targetLanguage);

            // 2. Sauvegarder le ZIP temporairement
            String uploadDir = "uploads/";
            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();

            String zipFileName = "temp_" + System.currentTimeMillis() + ".zip";
            Path zipPath = Paths.get(uploadDir + zipFileName);
            Files.write(zipPath, zipBytes);

            // 3. Extraire le ZIP dans un dossier temporaire
            String extractDir = uploadDir + "extract_" + System.currentTimeMillis() + "/";
            new File(extractDir).mkdirs();

            try (ZipInputStream zis = new ZipInputStream(new FileInputStream(zipPath.toFile()))) {
                ZipEntry entry;
                while ((entry = zis.getNextEntry()) != null) {
                    Path entryPath = Paths.get(extractDir + entry.getName());
                    Files.copy(zis, entryPath, StandardCopyOption.REPLACE_EXISTING);
                }
            }
            Files.delete(zipPath); // Supprimer le ZIP

            // 4. Récupérer ou créer l'utilisateur
            User user = userRepository.findByEmail(email).orElseGet(() -> {
                User newUser = new User();
                newUser.setEmail(email);
                newUser.setUsername(username);
                return userRepository.save(newUser);
            });

            // 5. Créer le Livre
            Book book = new Book();
            book.setTitle(file.getOriginalFilename());
            book.setOriginalLanguage("fr");
            book.setUser(user);
            book = bookRepository.save(book);

            // 6. Créer un Chapitre par fichier audio
            File[] audioFiles = new File(extractDir).listFiles();
            int chapterCount = 0;
            if (audioFiles != null) {
                Arrays.sort(audioFiles); // Trier par nom (chapitre_1, chapitre_2...)
                int order = 1;
                for (File audioFile : audioFiles) {
                    // Déplacer le fichier vers uploads/ (à plat)
                    Path finalPath = Paths.get(uploadDir + audioFile.getName());
                    Files.move(audioFile.toPath(), finalPath, StandardCopyOption.REPLACE_EXISTING);

                    Chapter chapter = new Chapter();
                    chapter.setTitle("Chapitre " + order);
                    chapter.setAudioUrl("/api/books/audio/" + audioFile.getName());
                    chapter.setChapterOrder(order);
                    chapter.setBook(book);
                    chapterRepository.save(chapter);
                    order++;
                    chapterCount++;
                }
            }

            // Nettoyage
            new File(extractDir).delete();

            return ResponseEntity.ok("Livre sauvegardé avec " + chapterCount + " chapitres !");

        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erreur : " + e.getMessage());
        }
    }

    // 3. Télécharger l'audio généré
    @GetMapping("/audio/{fileName}")
    public ResponseEntity<Resource> downloadAudio(@PathVariable String fileName) {
        try {
            Path filePath = Paths.get("uploads/" + fileName);
            Resource resource = new UrlResource(filePath.toUri());

            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType("audio/mpeg"))
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource.getFilename() + "\"")
                    .body(resource);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    // 4. Supprimer un livre par son ID
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBook(@PathVariable UUID id, @AuthenticationPrincipal Jwt jwt) {
        String email = jwt.getClaimAsString("email");
        User user = userRepository.findByEmail(email).orElse(null);
        if (user == null) return ResponseEntity.status(403).body("Utilisateur non trouvé");

        Book book = bookRepository.findById(id).orElse(null);
        if (book == null) return ResponseEntity.notFound().build();

        // Vérifier que le livre appartient bien à l'utilisateur
        if (!book.getUser().getId().equals(user.getId())) {
            return ResponseEntity.status(403).body("Vous n'êtes pas le propriétaire de ce livre");
        }

        // Supprimer les fichiers audio associés
        for (Chapter chapter : book.getChapters()) {
            String audioUrl = chapter.getAudioUrl();
            if (audioUrl != null && audioUrl.startsWith("/api/books/audio/")) {
                String fileName = audioUrl.substring("/api/books/audio/".length());
                Path filePath = Paths.get("uploads/" + fileName);
                try {
                    Files.deleteIfExists(filePath);
                } catch (Exception e) {
                    // Ignorer les erreurs de suppression de fichier
                }
            }
        }

        bookRepository.delete(book);
        return ResponseEntity.ok("Livre supprimé avec succès");
    }
}