package org.example.fcskinsmicroservice.repositories;

import jakarta.persistence.LockModeType;
import org.example.fcskinsmicroservice.entities.outbox.OutboxCreateSkin;
import org.example.fcskinsmicroservice.enums.OutboxStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import java.util.List;

public interface OutboxCreateSkinRepository extends JpaRepository<OutboxCreateSkin, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    List<OutboxCreateSkin> findTop10ByStatus(OutboxStatus status);

}
