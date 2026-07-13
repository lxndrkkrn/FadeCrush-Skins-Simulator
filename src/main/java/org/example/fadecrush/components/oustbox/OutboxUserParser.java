package org.example.fadecrush.components.oustbox;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.fadecrush.entities.outbox.OutboxCreateUser;
import org.example.fadecrush.entities.outbox.OutboxDeleteUser;
import org.example.fadecrush.enums.OutboxStatus;
import org.example.fadecrush.repositories.OutboxCreateUserRepository;
import org.example.fadecrush.repositories.OutboxDeleteUserRepository;
import org.example.fadecrush.repositories.UserRepository;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@Slf4j
@RequiredArgsConstructor

public class OutboxUserParser {

    private final UserRepository userRepository;
    private final OutboxCreateUserRepository outboxCreateUserRepository;
    private final OutboxDeleteUserRepository outboxDeleteUserRepository ;

    private final KafkaTemplate<String, String> kafkaTemplate;

    @Scheduled(fixedDelay = 3000)
    @Transactional
    public void processOutboxCreate() {

        List<OutboxCreateUser> pendingList = outboxCreateUserRepository.findTop10ByStatus(OutboxStatus.NEW);

        for (OutboxCreateUser outbox : pendingList) {

            outbox.setStatus(OutboxStatus.PROCESSED);
            outboxCreateUserRepository.saveAndFlush(outbox);

            try {

                kafkaTemplate.send(outbox.getTopic(), outbox.getPayload()).get();
                outboxCreateUserRepository.delete(outbox);

                log.info("Пользователь из таблицы ожидания удалён - сообщение о его создании отправлено");

            } catch (Exception e) {
                outbox.setStatus(OutboxStatus.NEW);
                log.error("Произошла ошибка при отправления события для создания пользователя, повторяем...");
            }
        }
    }

    @Scheduled(fixedDelay = 3000)
    @Transactional
    public void processOutboxDelete() {

        List<OutboxDeleteUser> pendingList = outboxDeleteUserRepository.findTop10ByStatus(OutboxStatus.NEW);

        for (OutboxDeleteUser outbox : pendingList) {

            outbox.setStatus(OutboxStatus.PROCESSED);
            outboxDeleteUserRepository.saveAndFlush(outbox);

            try {

                kafkaTemplate.send(outbox.getTopic(), outbox.getPayload()).get();
                outboxDeleteUserRepository.delete(outbox);

                log.info("Пользователь из таблицы ожидания удалён - сообщение о его удалении отправлено");

            } catch (Exception e) {
                outbox.setStatus(OutboxStatus.NEW);
                log.error("Произошла ошибка при отправке сообщения в кафку о удалении пользователя");
            }

        }

    }

}
