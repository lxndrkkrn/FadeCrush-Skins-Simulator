package org.example.fcbalancemicroservice.repositories;

import org.example.fcbalancemicroservice.entities.Balance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BalanceRepository extends JpaRepository<Balance, Long> {

    Optional<Balance> findBalanceByUserId(Long id);

}
