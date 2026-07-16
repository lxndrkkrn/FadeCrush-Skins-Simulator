package org.example.fcskinsmicroservice.services.domain;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.exceptions.domain.client.NotFound;
import org.example.fcskinsmicroservice.entities.Skin;
import org.example.fcskinsmicroservice.entities.outbox.OutboxCreateSkin;
import org.example.fcskinsmicroservice.enums.*;
import org.example.fcskinsmicroservice.repositories.OutboxCreateSkinRepository;
import org.example.fcskinsmicroservice.repositories.SkinRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor

public class SkinService {

    private final SkinRepository skinRepository;
    private final OutboxCreateSkinRepository outboxCreateSkinRepository;

    @Transactional
    public Skin createSkin(String name, SkinType type, SkinRarity rarity, SkinMod mod, SkinWear wear, Float skinFloat, BigDecimal price) {
        log.info("Попытка создания скина: {} {} | {} ({} - {}): {}", mod, type, name, wear, skinFloat, price);

        Skin skin = new Skin();

        skin.setName(name);
        skin.setType(type);
        skin.setRarity(rarity);
        skin.setModificator(mod);
        skin.setWear(wear);
        skin.setSkinFloat(skinFloat);
        skin.setPrice(price);

        skinRepository.saveAndFlush(skin);

        OutboxCreateSkin outbox = new OutboxCreateSkin();

        String topic = "skin-creation-request";
        String payload = String.format("{\"skinId\": %d}", skin.getId());

        outbox.setTopic(topic);
        outbox.setPayload(payload);

        outboxCreateSkinRepository.save(outbox);

        log.info("Скин {} {} | {} ({} - {}): {} создан, ожидаем подтверждения...", mod, type, name, wear, skinFloat, price);

        return skin;
    }

    @Transactional
    public void deleteSkin(Long id) {
        log.info("Попытка удаления скина ID: {}", id);

        skinRepository.deleteById(id);
        log.info("Скин {} удалён", id);
    }

    @Transactional(readOnly = true)
    public List<Skin> findSkinByName(String name) {
        log.info("Ищем скин по имени {}", name);

        return skinRepository.findSkinByName(name);
    }

    @Transactional(readOnly = true)
    public List<Skin> findSkinByPrice(BigDecimal minPrice, BigDecimal maxPrice) {
        log.info("Ищем скин по цене: от {} до {}", minPrice, maxPrice);

        return skinRepository.findSkinByPriceBetween(minPrice, maxPrice)  ;
    }

    @Transactional(readOnly = true)
    public Skin findSkinById(Long id) {
        log.info("Ищем скин по ID: {}", id);

        return skinRepository.findById(id)
                .orElseThrow(() -> new NotFound("Такого скина не существует"));
    }

    @Transactional
    public void changeStatus(Long id, SkinStatus status) {
        log.info("Попытка сменить скину {} статус на {}", id, status);

        Skin skin = skinRepository.findById(id)
                .orElseThrow(() -> new NotFound("Скин не найден"));

        skin.changeStatus(status);

        skinRepository.save(skin);
    }

}
