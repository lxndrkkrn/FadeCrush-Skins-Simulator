package org.example.fadecrush.repositories;

import org.example.fadecrush.entities.outbox.OutboxCreateUser;
import org.example.fadecrush.enums.OutboxStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OutboxCreateUserRepository extends JpaRepository<OutboxCreateUser, Long> {

    List<OutboxCreateUser> findTop10ByStatus(OutboxStatus status);

}
