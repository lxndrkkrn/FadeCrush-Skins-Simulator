package org.example.fcgamesmicroservice.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;
import org.example.fcgamesmicroservice.enums.GameType;
import org.example.fcgamesmicroservice.enums.SessionStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "game_sessions")
@ToString
@Getter
@Setter

@Slf4j

public class GameSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private Long userId;

    @NotNull
    @Enumerated(EnumType.STRING)
    private GameType gameType;

    @NotNull
    @Enumerated(EnumType.STRING)
    private SessionStatus status = SessionStatus.NEW;

    private Long betSkinId;

    private BigDecimal betBalance;

    private Long winSkinId;

    @NotNull
    private LocalDateTime createdAt = LocalDateTime.now();

}
