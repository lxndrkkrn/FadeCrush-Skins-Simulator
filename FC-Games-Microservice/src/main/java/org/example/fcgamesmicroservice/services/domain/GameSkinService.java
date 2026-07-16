package org.example.fcgamesmicroservice.services.domain;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.fcgamesmicroservice.entities.GameSkin;
import org.example.fcgamesmicroservice.repositories.CaseRepository;
import org.example.fcgamesmicroservice.repositories.GameSessionRepository;
import org.example.fcgamesmicroservice.repositories.GameSkinRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor

public class GameSkinService {

    private final CaseRepository caseRepository;
    private final GameSkinRepository gameSkinRepository;

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public GameSkin createGameSkin(Long skinId) {
        log.info("попытка добавления в систему скина {}", skinId);

        GameSkin gameSkin = new GameSkin();

        gameSkin.setSkinId(skinId);

        gameSkinRepository.saveAndFlush(gameSkin);
        log.info("Скин {} добавлен в систему", skinId);

        return gameSkin;
    }

}
