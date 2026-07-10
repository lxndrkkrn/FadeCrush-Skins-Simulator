package org.example.fadecrush.services.domain;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.exceptions.domain.client.BadRequest;
import org.example.exceptions.domain.client.NotFound;
import org.example.fadecrush.entities.Profile;
import org.example.fadecrush.enums.StatisticType;
import org.example.fadecrush.repositories.ProfileRepository;
import org.example.fadecrush.strategies.StatisticStrategy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service
@Slf4j
@RequiredArgsConstructor

public class ProfileService {

    private final ProfileRepository profileRepository;

    private final Map<StatisticType, StatisticStrategy> operations = Map.of(

            StatisticType.CASE, Profile::addCaseCount,
            StatisticType.UPGRADE, Profile::addUpgradeCount,
            StatisticType.CONTRACT, Profile::addContractCount,
            StatisticType.AVIATOR, Profile::addAviatorCount,
            StatisticType.MINE, Profile::addMineCount

    );

    @Transactional
    public Profile pickUpToStatistic(Long id, StatisticType type) {
        log.info("Попытка добавить 1 еденицу для {} в статистику профиля {}", type, id);

        StatisticStrategy stat = operations.get(type);

        if (stat == null) {
            log.error("Неизвестный тип статистики");
            throw new BadRequest("Неизвестный тип статистики");
        }

        Profile profile = profileRepository.findById(id)
                .orElseThrow(() -> new NotFound("Профиль не найден"));

        stat.execute(profile);

        log.info("Добавлена 1 еденица {} в статистику профиля {}", type, id);

        return profileRepository.save(profile);
    }

}
