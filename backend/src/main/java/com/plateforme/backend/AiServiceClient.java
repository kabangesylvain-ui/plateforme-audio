package com.plateforme.backend.service;

import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.client.SimpleClientHttpRequestFactory;

import java.io.IOException;

@Service
public class AiServiceClient {

    private final RestTemplate restTemplate;
    // Utilisation de 127.0.0.1 au lieu de localhost pour éviter les problèmes IPv6 sous Windows
    private final String AI_SERVICE_URL = "http://127.0.0.1:8000/convert";

    public AiServiceClient() {
        // Configuration du timeout (le traitement d'un PDF peut prendre du temps)
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(5000); // 5 secondes pour se connecter
        factory.setReadTimeout(300000);  // 5 minutes pour lire la réponse (TTS peut être long)
        this.restTemplate = new RestTemplate(factory);
    }

    // Ajout du paramètre "targetLanguage" pour transmettre la langue de traduction
    public byte[] convertPdfToAudio(MultipartFile file, String voice, String targetLanguage) throws IOException {
        // 1. Préparer le corps de la requête (multipart/form-data)
        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        
        // On doit convertir le MultipartFile en ByteArrayResource pour RestTemplate
        ByteArrayResource fileResource = new ByteArrayResource(file.getBytes()) {
            @Override
            public String getFilename() {
                return file.getOriginalFilename();
            }
        };
        
        body.add("file", fileResource);
        body.add("voice", voice); // Voix choisie
        body.add("target_language", targetLanguage); // Langue de traduction

        // 2. Configurer les headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);

        // 3. Créer l'entité HTTP
        HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);

        // 4. Envoyer la requête au service Python
        ResponseEntity<byte[]> response = restTemplate.postForEntity(
                AI_SERVICE_URL,
                requestEntity,
                byte[].class
        );

        return response.getBody();
    }
}