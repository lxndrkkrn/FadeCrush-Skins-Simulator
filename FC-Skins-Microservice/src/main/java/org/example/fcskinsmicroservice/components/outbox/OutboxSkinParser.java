package org.example.fcskinsmicroservice.components.outbox;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.fcskinsmicroservice.entities.Skin;
import org.example.fcskinsmicroservice.entities.outbox.OutboxCreateSkin;
import org.example.fcskinsmicroservice.enums.OutboxStatus;
import org.example.fcskinsmicroservice.repositories.OutboxCreateSkinRepository;
import org.example.fcskinsmicroservice.repositories.SkinRepository;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@Slf4j
@RequiredArgsConstructor

public class OutboxSkinParser {

    private final KafkaTemplate<String, String> kafkaTemplate;

    private final OutboxCreateSkinRepository outboxCreateSkinRepository;

    private final SkinRepository skinRepository;

    @Scheduled(fixedDelay = 5000)
    @Transactional
    public void processSkinCreation() {

        List<OutboxCreateSkin> skins = outboxCreateSkinRepository.findTop10ByStatus(OutboxStatus.NEW);

        for (OutboxCreateSkin outbox : skins) {

            outbox.setStatus(OutboxStatus.PROCESSED);
            outboxCreateSkinRepository.saveAndFlush(outbox);

            try {

                kafkaTemplate.send(outbox.getTopic(), outbox.getPayload()).get();
                outboxCreateSkinRepository.delete(outbox);

            } catch (Exception e) {
                log.error("Не удалось отправить событие о создании скина в кафку. Повторяем...");
                outbox.setStatus(OutboxStatus.NEW);
            }
        }
    }

}
