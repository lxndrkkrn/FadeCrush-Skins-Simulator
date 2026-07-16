package org.example.fcgamesmicroservice.repositories;

import org.example.fcgamesmicroservice.entities.GameSession;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GameSessionRepository extends JpaRepository<GameSession, Long> {
}
