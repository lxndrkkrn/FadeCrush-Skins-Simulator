package org.example.fcbalancemicroservice.components.listeners;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.fcbalancemicroservice.services.domain.BalanceService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

@Component
@Slf4j
@RequiredArgsConstructor

public class UserListener {

    private final KafkaTemplate<String, String> kafkaTemplate;

    private final BalanceService balanceService;

    @KafkaListener(topics = "user-creation-request", groupId = "balance-service-group")
    public void handleUserCreation(String message) {
        Long userId = null;

        try {

            JsonNode json = new ObjectMapper().readTree(message);
            userId = json.get("userId").asLong();

            balanceService.createBalance(userId);

            sendResponseCreate(userId, "SUCCESS");

        } catch (DataIntegrityViolationException e) {

            if (userId != null) {
                sendResponseCreate(userId, "SUCCESS");
            }

        } catch (Exception e) {

            if (userId != null) {
                sendResponseCreate(userId, "FAILED");
            }

        }
    }

    @KafkaListener(topics = "user-deletion-request", groupId = "balance-service-group")
    public void handleUserDeletion(String message) {

        Long userId = null;

        try {

            JsonNode json = new ObjectMapper().readTree(message);
            userId = json.get("userId").asLong();

            balanceService.deleteBalanceByUserId(userId);

            sendResponseDelete(userId, "SUCCESS");

        } catch (DataIntegrityViolationException e) {

            if (userId != null) {
                sendResponseDelete(userId, "SUCCESS");
            }

        } catch (Exception e) {

            if (userId != null) {
                sendResponseDelete(userId, "FAILED");
            }

        }
    }

    private void sendResponseCreate(Long userId, String status) {
        String responseJson = String.format("{\"userId\": %d, \"status\": \"%s\"}", userId, status);
        kafkaTemplate.send("balance-creation-results", responseJson);
    }

    private void sendResponseDelete(Long userId, String status) {
        String responseJson = String.format("{\"userId\": %d, \"status\": \"%s\"}", userId, status);
        kafkaTemplate.send("balance-deletion-results", responseJson);
    }

}
