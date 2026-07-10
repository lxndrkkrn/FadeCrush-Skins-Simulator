package org.example.fcbalancemicroservice.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;

import jakarta.persistence.Version;
import org.example.exceptions.domain.client.BadRequest;
import org.example.exceptions.domain.client.PaymentRequired;

import java.math.BigDecimal;

@Entity
@Table(name = "balances")
@Getter
@Setter
@ToString

@Slf4j

public class Balance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(unique = true)
    private Long userId;

    @NotNull
    @PositiveOrZero
    private BigDecimal balance = BigDecimal.ZERO;

    @NotNull
    @PositiveOrZero
    private BigDecimal frozenBalance = BigDecimal.ZERO;

    @NotNull
    @PositiveOrZero
    private BigDecimal totalBalance = BigDecimal.ZERO;

    @Version
    private Long version;

    public BigDecimal addBalance(BigDecimal amount) {
        log.info("Попытка добавления баланса {}, ID: {}", amount, this.id);

        if (amount == null || amount.signum() <= 0) {
            log.error("Для пополнения баланса надо указать сумму больше нуля");
            throw new BadRequest("Для пополнения баланса надо указать сумму больше нуля");
        }

        this.balance = this.balance.add(amount);
        this.totalBalance = this.totalBalance.add(amount);

        log.info("Баланс {} изменён (+ {}) итог: {}", this.id, amount, this.balance);

        return this.balance;
    }

    public BigDecimal takeBalance(BigDecimal amount) {
        log.info("Попытка снятия баланса {}, ID: {}", amount, this.id);

        if (amount == null || amount.signum() <= 0) {
            log.error("Для отнимания баланса надо указать сумму больше нуля");
            throw new BadRequest("Для отнимания баланса надо указать сумму больше нуля");
        }

        this.balance = this.balance.subtract(amount);
        this.totalBalance = this.totalBalance.subtract(amount);

        log.info("Баланс {} изменён (- {}) итог: {}", this.id, amount, this.balance);

        return this.balance;
    }

    public BigDecimal fixBalance(BigDecimal amount) {
        log.info("Попытка установки баланса {}, ID: {}", amount, this.id);

        if (amount == null || amount.signum() <= 0) {
            log.error("Для установки баланса надо указать сумму больше нуля");
            throw new BadRequest("Для установки баланса надо указать сумму больше нуля");
        }

        this.balance = amount;
        this.totalBalance = amount;

        log.info("Баланс {} изменён (new {}) итог: {}", this.id, amount, this.balance);

        return this.balance;
    }

    public BigDecimal freezingBalance(BigDecimal amount) {
        log.info("Попытка заморозки баланса {}, ID: {}", amount, this.id);

        if (amount == null || amount.signum() <= 0) {
            log.error("Для заморозки баланса надо указать сумму больше нуля");
            throw new BadRequest("Для заморозки баланса надо указать сумму больше нуля");
        }
        if (this.balance.compareTo(amount) < 0) {
            log.error("Недостаточно доступных средств для заморозки. Доступно: {}, Требуется: {}", this.balance, amount);
            throw new PaymentRequired("Недостаточно доступных средств для заморозки");
        }

        this.balance = this.balance.subtract(amount);
        this.frozenBalance = this.frozenBalance.add(amount);

        log.info("Баланс {} заморожен (freeze {}). Доступный баланс: {}; Замороженный баланс: {}; На бумаге: {}", this.id, amount, this.balance, this.frozenBalance, this.totalBalance);

        return this.frozenBalance;
    }

    public BigDecimal unfreezingBalance(BigDecimal amount) {
        log.info("Попытка разморозки баланса {}, ID: {}", amount, this.id);

        if (amount == null || amount.signum() <= 0) {
            log.error("Для разморозки баланса надо указать сумму больше нуля");
            throw new BadRequest("Для разморозки баланса надо указать сумму больше нуля");
        }
        if (this.frozenBalance.compareTo(amount) < 0) {
            log.error("Нельзя разморозить больше, чем сейчас находится в холде. Заморожено: {}, Требуется: {}", this.frozenBalance, amount);
            throw new PaymentRequired("Нельзя разморозить больше, чем сейчас находится в холде");
        }

        this.frozenBalance = this.frozenBalance.subtract(amount);
        this.balance = this.balance.add(amount);

        log.info("Баланс {} разморожен (unfreeze {}). Доступный баланс: {}; Замороженный баланс: {}; На бумаге: {}", this.id, amount, this.balance, this.frozenBalance, this.totalBalance);

        return this.frozenBalance;
    }

    public void clearingBalance() {
        log.info("Попытка клиринга");

        if (this.frozenBalance.signum() == 0) return;

        this.totalBalance = this.totalBalance.subtract(this.frozenBalance);
        this.frozenBalance = BigDecimal.ZERO;

        log.info("Баланс {} клирингирован (freeze 0). Доступный баланс: {}; Замороженный баланс: {}; На бумаге: {}", this.id, this.balance, this.frozenBalance, this.totalBalance);
    }

    public void changeUserId(Long newUserId) {
        log.info("Попытка смены владельца баланса ID: {}, на ID: {}", this.id, newUserId);

        this.userId = newUserId;
        log.info("Владелец для баланса {} изменён на {}", this.id, this.userId);
    }
}
