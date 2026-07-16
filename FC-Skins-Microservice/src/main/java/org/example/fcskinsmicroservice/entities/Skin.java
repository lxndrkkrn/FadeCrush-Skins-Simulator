package org.example.fcskinsmicroservice.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;
import org.example.fcskinsmicroservice.enums.*;
import org.hibernate.validator.constraints.Range;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "skins")
@ToString
@Getter
@Setter

@Slf4j

public class Skin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private String name;

    @NotNull
    @Enumerated(EnumType.STRING)
    private SkinType type;

    @NotNull
    @Enumerated(EnumType.STRING)
    private SkinRarity rarity;

    @NotNull
    @Enumerated(EnumType.STRING)
    private SkinMod modificator;

    @NotNull
    @Enumerated(EnumType.STRING)
    private SkinWear wear;

    @NotNull
    @Range(min = 0, max = 1, message = "Флоат скина должен быть в диапазоне от 0 до 1")
    private Float skinFloat;

    @NotNull
    @Positive(message = "Цена должна быть выше нуля")
    private BigDecimal price;

    @NotNull
    @Enumerated(EnumType.STRING)
    private SkinStatus status = SkinStatus.NEW;

    public void changeName(String name) {
        log.info("Изменение названия скина на {}", name);
        this.name = name;
    }

    public void changeType(SkinType type) {
        log.info("Изменение типа скина на {}", type);
        this.type = type;
    }

    public void changeRarity(SkinRarity rarity) {
        log.info("Изменение редкости скина на {}", rarity);
        this.rarity = rarity;
    }

    public void changeModificator(SkinMod mod) {
        log.info("Изменение модификатора скина на {}", mod);
        this.modificator = mod;
    }

    public void changeWear(SkinWear wear) {
        log.info("Изменение качества скина на {}", wear);
        this.wear = wear;
    }

    public void changeFloat(Float skinFloat) {
        log.info("Изменение износа скина на {}", skinFloat);
        this.skinFloat = skinFloat;
    }

    public void changePrice(BigDecimal price) {
        log.info("Изменение цены скина на {}", price);
        this.price = price;
    }

    public void changeStatus(SkinStatus status) {
        log.info("Изменение статуса скина на {}", status);
        this.status = status;
    }
}
