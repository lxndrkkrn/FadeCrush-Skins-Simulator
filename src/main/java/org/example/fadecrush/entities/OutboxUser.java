package org.example.fadecrush.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.apache.kafka.common.protocol.types.Field;
import org.example.fadecrush.enums.OutboxStatus;

@Entity
@Table(name = "outbox_users")
@Getter
@Setter
@ToString

public class OutboxUser {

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
