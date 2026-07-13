package org.example.fadecrush.entities.outbox;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;
import org.example.fadecrush.enums.OutboxStatus;

@Entity
@Table(name = "outbox_create_users")
@Getter
@Setter
@ToString

@Slf4j

public class OutboxCreateUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Enumerated(EnumType.STRING)
    private OutboxStatus status = OutboxStatus.NEW;

    @NotNull
    private String topic;

    @NotNull
    private String payload;

}
