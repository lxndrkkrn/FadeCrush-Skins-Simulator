package org.example.fcskinsmicroservice.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;
import org.example.fcskinsmicroservice.enums.InventoryStatus;

import java.time.LocalDateTime;

@Entity
@Table(name = "inventories")
@ToString
@Getter
@Setter

@Slf4j

public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private Long userId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "skin_id", nullable = false)
    private Skin skin;

    @NotNull
    @Enumerated(EnumType.STRING)
    private InventoryStatus status = InventoryStatus.NEW;

    @NotNull
    private LocalDateTime createdAt = LocalDateTime.now();

    private void changeUserId(Long id) {
        log.info("Смена id владельца на {}", id);
        this.userId = id;
    }

    public void changeSkin(Skin skin) {
        log.info("Смена скина на {} | {} ({})", skin.getType(), skin.getName(), skin.getId());
        this.skin = skin;
    }

    public void changeStatus(InventoryStatus status) {
        log.info("Смена статуса инвенторя на {}", status);
        this.status = status;
    }

}
