package org.example.fcbalancemicroservice.repositories;

import org.example.fcbalancemicroservice.entities.Balance;
import org.example.fcbalancemicroservice.entities.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WalletRepository extends JpaRepository<Wallet, Long> {
}
