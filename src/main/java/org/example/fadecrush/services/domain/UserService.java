package org.example.fadecrush.services.domain;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.exceptions.domain.client.BadRequest;
import org.example.exceptions.domain.client.NotFound;
import org.example.fadecrush.entities.outbox.OutboxCreateUser;
import org.example.fadecrush.entities.outbox.OutboxDeleteUser;
import org.example.fadecrush.entities.Profile;
import org.example.fadecrush.entities.User;
import org.example.fadecrush.enums.ChangeType;
import org.example.fadecrush.enums.UserState;
import org.example.fadecrush.repositories.OutboxCreateUserRepository;
import org.example.fadecrush.repositories.OutboxDeleteUserRepository;
import org.example.fadecrush.repositories.UserRepository;
import org.example.fadecrush.strategies.ChangeStrategy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service
@Slf4j
@RequiredArgsConstructor

public class UserService {

    private final UserRepository userRepository;
    private final OutboxCreateUserRepository outboxCreateUserRepository;
    private final OutboxDeleteUserRepository outboxDeleteUserRepository;

    private final Map<ChangeType, ChangeStrategy> operations = Map.of(

            ChangeType.NAME, User::setName,
            ChangeType.EMAIL, User::setEmail,
            ChangeType.TRADEURL, User::setTradeUrl,
            ChangeType.TGACCOUNT, User::setTgAccount

    );

    @Transactional
    public User createUser(String name, String email, String password) {
        log.info("Попытка создания пользователя");

        //pass enc...
        String pass = password;

        User user = new User();

        user.setName(name);
        user.setEmail(email);
        user.setPassword(pass);

        userRepository.save(user);

        OutboxCreateUser outbox = new OutboxCreateUser();

        String topic = "user-creation-request";
        String payload = String.format("{\"userId\": %d}", user.getId());

        outbox.setTopic(topic);
        outbox.setPayload(payload);

        outboxCreateUserRepository.save(outbox);

        log.info("Пользователь {} начал создаваться, ждём ответа", user.getId());

        return user;
    }

    @Transactional
    public void deleteUser(Long id) {
        log.info("Попытка удаления пользователя");

        User user = userRepository.findById(id)
                        .orElseThrow(() -> new NotFound("Пользователь не найден"));

        OutboxDeleteUser outbox = new OutboxDeleteUser();

        String topic = "user-deletion-request";
        String payload = String.format("{\"userId\": %d}", user.getId());

        outbox.setTopic(topic);
        outbox.setPayload(payload);

        outboxDeleteUserRepository.save(outbox);

        log.info("Пользователь {} начал удаляться, ждём ответа", user.getId());
    }

    @Transactional
    public void changeState(Long id, UserState state) {
        log.info("Попытка сменить статус пользователю {} на {}", id, state);

        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFound("Пользователь не найден"));

        user.changeState(state);

        userRepository.saveAndFlush(user);
    }

    @Transactional
    public void changeProfile(Long id, Profile profile) {
        log.info("Попытка сменить профиль пользователю {} на {}", id, profile);

        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFound("Пользователь не найден"));

        user.changeProfile(profile);

        userRepository.save(user);
    }

    @Transactional
    public User changeData(Long id, ChangeType type, String change) {
        log.info("Попытка сменить внутренние данные {} у пользователя {}", type, id);

        ChangeStrategy operation = operations.get(type);

        if (operation == null) {
            log.error("Неизвестная операция (нужное поле не найдено)");
            throw new BadRequest("Неизвестная операция");
        }

        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFound("Пользователь не найден"));

        operation.execute(user, change);

        log.info("Внутренние данные пользователя {} успешно изменены ({} : {})", id, type, change);

        return userRepository.save(user);
    }

//    @Transactional
//    public void changePassword(Long id, String newPassword) {
//        log.info("Попытка сменить пользователю {} пароль на {}", id, newPassword);
//
//        User user = userRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("404"));
//
//        user.setPassword(newPassword);
//
//        userRepository.save(user);
//        log.info("Пользователю {} успешно сменили пароль", id);
//    }

}
