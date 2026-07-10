package org.example.fcbalancemicroservice.components;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.fcbalancemicroservice.services.domain.BalanceService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.node.ObjectNode;

@Component
@Slf4j
@RequiredArgsConstructor

public class UserCreationListener {

    private final KafkaTemplate<String, String> kafkaTemplate;

    private final BalanceService balanceService;

    @KafkaListener(topics = "user-creation-request", groupId = "balance-service-group")
    public void handleUserCreation(String message) {
        Long userId = null;

        try {

            JsonNode json = new ObjectMapper().readTree(message);
            userId = json.get("userId").asLong();

            balanceService.createBalance(userId);

            sendResponse(userId, "SUCCESS");

        } catch (DataIntegrityViolationException e) {

            if (userId != null) {
                sendResponse(userId, "SUCCESS");
            }

        } catch (Exception e) {

            if (userId != null) {
                sendResponse(userId, "FAILED");
            }

        }
    }

    private void sendResponse(Long userId, String status) {

        String responseJson = String.format("{\"userId\": %d, \"status\": \"%s\"}", userId, status);
        kafkaTemplate.send("balance-creation-results", responseJson);

    }

}
