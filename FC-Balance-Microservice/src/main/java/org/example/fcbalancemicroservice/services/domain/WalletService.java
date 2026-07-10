package org.example.fcbalancemicroservice.services.domain;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.exceptions.domain.client.BadRequest;
import org.example.exceptions.domain.client.NotFound;
import org.example.fcbalancemicroservice.entities.Balance;
import org.example.fcbalancemicroservice.entities.Wallet;
import org.example.fcbalancemicroservice.enums.WalletOperation;
import org.example.fcbalancemicroservice.repositories.WalletRepository;
import org.example.fcbalancemicroservice.strategies.WalletStrategy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Map;

@Service
@Slf4j
@RequiredArgsConstructor

public class WalletService {

    private final WalletRepository walletRepository;

    private final Map<WalletOperation, WalletStrategy> operations = Map.of(
            WalletOperation.ADD, Wallet::addBalance,
            WalletOperation.TAKE, Wallet::takeBalance,
            WalletOperation.FIX, Wallet::fixBalance
    );

    @Transactional
    public Wallet createWallet(String name) {
        log.info("Попытка создания счёта с названием {}", name);

        Wallet wallet = new Wallet();

        wallet.setName(name);

        walletRepository.save(wallet);
        log.info("Счёт ({}) создан с названием {}", wallet.getId(), name);

        return wallet;
    }

    @Transactional
    public void deleteWallet(Long id) {
        log.info("Попытка удаления счёта, ID: {}", id);

        Wallet wallet = walletRepository.findById(id)
                        .orElseThrow(() -> new NotFound("Счёт не найден"));

        walletRepository.delete(wallet);
        log.info("Счёт {} удалён", id);
    }

    @Transactional
    public Wallet changeWalletBalance(Long id, WalletOperation type, BigDecimal delta) {
        log.info("Попытка совершить операцию {} для счёта {}", type, id);

        WalletStrategy operation = operations.get(type);

        if (operation == null) {
            log.error("Неизвестная операция (Wallet)");
            throw new BadRequest("Неизвестная операция");
        }

        Wallet wallet = walletRepository.findById(id)
                .orElseThrow(() -> new NotFound("Счёт не найден"));

        operation.execute(wallet, delta);

        return walletRepository.save(wallet);
    }

}
