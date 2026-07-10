package org.example.fadecrush.components;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.common.protocol.types.Field;
import org.example.fadecrush.entities.OutboxUser;
import org.example.fadecrush.enums.OutboxStatus;
import org.example.fadecrush.repositories.OutboxRepository;
import org.example.fadecrush.repositories.UserRepository;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.List;

@Component
@Slf4j
@RequiredArgsConstructor

public class OutboxParser {

    private final UserRepository userRepository;
    private final OutboxRepository outboxRepository;

    private final KafkaTemplate<String, String> kafkaTemplate;

    @Scheduled(fixedDelay = 3000)
    @Transactional
    public void processOutbox() {

        List<OutboxUser> pendingList = outboxRepository.findTop10ByStatus(OutboxStatus.NEW);

        for (OutboxUser outbox : pendingList) {

            outbox.setStatus(OutboxStatus.PROCESSED);
            outboxRepository.saveAndFlush(outbox);

            try {

                kafkaTemplate.send(outbox.getTopic(), outbox.getPayload()).get();
                outboxRepository.delete(outbox);

                log.info("Пользователь из таблицы ожидания удалён - сообщение о его создании отправлено");

            } catch (Exception e) {
                outbox.setStatus(OutboxStatus.NEW);
                log.error("Произошла ошибка при отправления события для создания пользователя, повторяем...");
            }
        }
    }

}
