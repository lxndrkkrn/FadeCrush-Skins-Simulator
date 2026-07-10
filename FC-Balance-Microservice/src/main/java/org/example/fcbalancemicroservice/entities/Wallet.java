package org.example.fcbalancemicroservice.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;

import jakarta.persistence.Version;
import org.example.exceptions.domain.client.BadRequest;

import java.math.BigDecimal;

@Entity
@Table(name = "wallets")
@Getter
@Setter
@ToString
@Slf4j

public class Wallet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private String name;

    @NotNull
    private BigDecimal balance = BigDecimal.ZERO;

    @Version
    private Long version;

    public BigDecimal addBalance(BigDecimal amount) {
        log.info("Попытка добавления баланса счёта {}, ID: {}", amount, this.id);

        if (amount == null || amount.signum() <= 0) {
            log.error("Для пополнения баланса надо указать сумму больше нуля");
            throw new BadRequest("Для пополнения баланса надо указать сумму больше нуля");
        }

        this.balance = this.balance.add(amount);
        log.info("Баланс {} изменён (+)", this.id);

        return this.balance;
    }

    public BigDecimal takeBalance(BigDecimal amount) {
        log.info("Попытка снятия баланса счёта {}, ID: {}", amount, this.id);

        if (amount == null || amount.signum() <= 0) {
            log.error("Для отнимания баланса надо указать сумму больше нуля");
            throw new BadRequest("Для пополнения баланса надо указать сумму больше нуля");
        }

        this.balance = this.balance.subtract(amount);
        log.info("Баланс {} изменён (-)", this.id);

        return this.balance;
    }

    public BigDecimal fixBalance(BigDecimal amount) {
        log.info("Попытка установки баланса счёта {}, ID: {}", amount, this.id);

        if (amount == null || amount.signum() <= 0) {
            log.error("Для установки баланса надо указать сумму больше нуля");
            throw new BadRequest("Для пополнения баланса надо указать сумму больше нуля");
        }

        this.balance = amount;
        log.info("Баланс {} изменён (new)", this.id);

        return this.balance;
    }

}
