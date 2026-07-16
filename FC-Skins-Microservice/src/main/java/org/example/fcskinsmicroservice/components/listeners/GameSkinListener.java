package org.example.fcskinsmicroservice.components.listeners;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.fcskinsmicroservice.enums.SkinStatus;
import org.example.fcskinsmicroservice.services.domain.SkinService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

@Component
@Slf4j
@RequiredArgsConstructor

public class GameSkinListener {

    private final SkinService skinService;

    @KafkaListener(topics = "gameSkin-creation-response", groupId = "skin-service-group")
    public void handleGameSkinCreation(String message) {

        JsonNode json = new ObjectMapper().readTree(message);

        Long skinId = json.get("skinId").asLong();
        String status = json.get("status").asString();

        if (status.equals("SUCCESS")) {
            log.info("Скин успешно зарегистрирован в системе, ID: {}", skinId);
            skinService.changeStatus(skinId, SkinStatus.ACTIVE);
        } else {
            log.error("Произошла ошибка при создании скина внутри системы");
        }
    }

}
