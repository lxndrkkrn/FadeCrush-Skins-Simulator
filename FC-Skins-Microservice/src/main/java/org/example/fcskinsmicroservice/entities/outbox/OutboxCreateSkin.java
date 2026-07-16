package org.example.fcskinsmicroservice.entities.outbox;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;
import org.example.fcskinsmicroservice.enums.OutboxStatus;

@Entity
@Table(name = "outbox_create_skin")
@ToString
@Getter
@Setter

@Slf4j

public class OutboxCreateSkin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Enumerated(EnumType.STRING)
    private OutboxStatus status = OutboxStatus.NEW;

    @NotNull
    private String payload;

    @NotNull
    private String topic;

}
