package org.example.fcgamesmicroservice.repositories;

import org.example.fcgamesmicroservice.entities.Case;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CaseRepository extends JpaRepository<Case, Long> {
}
