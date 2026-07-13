package org.example.fadecrush.entities.outbox;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.example.fadecrush.enums.OutboxStatus;

@Entity
@Getter
@Setter
@Table(name = "outbox_delete_user")

@Slf4j

public class OutboxDeleteUser {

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
