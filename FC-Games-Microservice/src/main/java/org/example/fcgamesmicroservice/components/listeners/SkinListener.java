package org.example.fcgamesmicroservice.components.listeners;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.fcgamesmicroservice.entities.GameSkin;
import org.example.fcgamesmicroservice.repositories.GameSkinRepository;
import org.example.fcgamesmicroservice.services.domain.GameSkinService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

@Component
@Slf4j
@RequiredArgsConstructor

public class SkinListener {

    private final KafkaTemplate<String, String> kafkaTemplate;

    private final GameSkinService gameSkinService;

    @KafkaListener(topics = "skin-creation-request", groupId = "game-service-group")
    public void handleSkinCreation(String message) {

        Long skinId = null;

        try {

            JsonNode json = new ObjectMapper().readTree(message);
            skinId = json.get("skinId").asLong();

            gameSkinService.createGameSkin(skinId);

            sendResponseCreate(skinId, "SUCCESS");

        } catch (DataIntegrityViolationException e) {

            if (skinId != null) {
                sendResponseCreate(skinId, "SUCCESS");
            }

        } catch (Exception e) {

            if (skinId != null) {
                sendResponseCreate(skinId, "FAILED");
            }

        }
    }

    private void sendResponseCreate(Long skinId, String status) {
        String responseJson = String.format("{\"skinId\": %d, \"status\": \"%s\"}", skinId, status);
        kafkaTemplate.send("gameSkin-creation-response", responseJson);
    }

}
