package org.example.fadecrush.repositories;

import org.example.fadecrush.entities.OutboxUser;
import org.example.fadecrush.enums.OutboxStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface OutboxRepository extends JpaRepository<OutboxUser, Long> {

    List<OutboxUser> findTop10ByStatus(OutboxStatus status);

}
