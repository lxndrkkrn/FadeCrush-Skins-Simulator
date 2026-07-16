package org.example.fcgamesmicroservice.repositories;

import org.example.fcgamesmicroservice.entities.GameSkin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GameSkinRepository extends JpaRepository<GameSkin, Long> {
}
