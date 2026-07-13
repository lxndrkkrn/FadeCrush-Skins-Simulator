package org.example.fcbalancemicroservice.services.domain;

import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.example.exceptions.domain.client.BadRequest;
import org.example.exceptions.domain.client.NotFound;
import org.example.fcbalancemicroservice.entities.Balance;
import org.example.fcbalancemicroservice.enums.BalanceOperation;
import org.example.fcbalancemicroservice.enums.FrozenBalanceOperation;
import org.example.fcbalancemicroservice.repositories.BalanceRepository;
import org.example.fcbalancemicroservice.strategies.BalanceStrategy;
import org.example.fcbalancemicroservice.strategies.FrozenBalanceStrategy;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Service
@Slf4j
@RequiredArgsConstructor

public class BalanceService {

    private final BalanceRepository balanceRepository;

    //private final KafkaTemplate kafkaTemplate;

    private final Map<BalanceOperation, BalanceStrategy> commonOperations = Map.of(

            BalanceOperation.ADD, Balance::addBalance,
            BalanceOperation.TAKE, Balance::takeBalance,
            BalanceOperation.FIX, Balance::fixBalance

    );

    private final Map<FrozenBalanceOperation, FrozenBalanceStrategy> frozenOperations = Map.of(
            FrozenBalanceOperation.FREEZE, Balance::freezingBalance,
            FrozenBalanceOperation.UNFREEZE, Balance::unfreezingBalance
    );

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public Balance createBalance(Long userId) {
        log.info("Попытка создания баланса для пользователя {}", userId);

        Balance balance = new Balance();

        balance.setUserId(userId);

        balanceRepository.saveAndFlush(balance);
        log.info("Баланс ({}) создан для пользователя {}", balance.getId(), userId);

        return balance;
    }

    @Transactional
    public void deleteBalance(Long id) {
        log.info("Попытка удаления баланса {}", id);

        Balance balance = balanceRepository.findById(id)
                        .orElseThrow(() -> new NotFound("Баланс не найден"));

        balanceRepository.delete(balance);
        log.info("Баланс {} удалён", id);
    }

    @Transactional
    public void deleteBalanceByUserId(Long id) {
        log.info("Попытка удаления баланса по id пользователя ({})", id);

        Balance balance = balanceRepository.findBalanceByUserId(id)
                .orElseThrow(() -> new NotFound("Баланс не найден"));

        balanceRepository.delete(balance);
        log.info("Баланс {} у пользователя {} удалён", balance.getId(), id);
    }

    @Transactional
    public void changeOwner(Long id, Long ownerId) {

        Balance balance = balanceRepository.findById(id)
                .orElseThrow(() -> new NotFound("Баланс не найден"));

        balance.changeUserId(ownerId);

        balanceRepository.save(balance);
    }

    @Transactional
    public void clearingBalance(Long id) {

        Balance balance = balanceRepository.findById(id)
                .orElseThrow(() -> new NotFound("Баланс не найден"));

        balance.clearingBalance();

        balanceRepository.save(balance);
    }

    @Transactional
    public Balance changeCommonBalance(Long id, BalanceOperation type, BigDecimal delta) {
        log.info("Попытка совершения операции {} для пользователя {} (Common)", type, id);

        BalanceStrategy operation = commonOperations.get(type);

        if (operation == null) {
            log.error("Неизвестная операция (Common)");
            throw new BadRequest("Неизвестная операция");
        }

        Balance balance = balanceRepository.findById(id)
                .orElseThrow(() -> new NotFound("Баланс не найден"));

        operation.execute(balance, delta);

        return balanceRepository.save(balance);
    }

    @Transactional
    public Balance changeFrozenBalance(Long id, FrozenBalanceOperation type, BigDecimal delta) {
        log.info("Попытка совершения операции {} для пользователя {} (Freeze)", type, id);

        FrozenBalanceStrategy operation = frozenOperations.get(type);

        if (operation == null) {
            log.error("Неизвестная операция (Freeze)");
            throw new BadRequest("Неизвестная операция");
        }

        Balance balance = balanceRepository.findById(id)
                .orElseThrow(() -> new NotFound("Баланс не найден"));

        operation.execute(balance, delta);

        return balanceRepository.save(balance);
    }

}
