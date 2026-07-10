package org.example.fadecrush.components;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.common.protocol.types.Field;
import org.example.fadecrush.enums.UserState;
import org.example.fadecrush.services.domain.UserService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

@Component
@RequiredArgsConstructor
@Slf4j

public class BalanceCreationListener {

    private final UserService userService;

    private final KafkaTemplate<String, String> kafkaTemplate;

    @KafkaListener(topics = "balance-creation-results", groupId = "user-service-group")
    public void handleBalanceCreation(String message) {

        JsonNode json = new ObjectMapper().readTree(message);

        Long userId = json.get("userId").asLong();
        String status = json.get("status").asString();

        if (status.equals("SUCCESS")) {
            log.info("Баланс успешно привязался для пользователя {}", userId);
            userService.changeState(userId, UserState.ACTIVE);
        } else {
            log.error("Произошла ошибка во время привязки баланса к пользователю");
        }
    }

}
