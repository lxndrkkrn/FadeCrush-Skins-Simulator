package org.example.fcbalancemicroservice.strategies;

import org.example.fcbalancemicroservice.entities.Wallet;

import java.math.BigDecimal;

public interface WalletStrategy {

    void execute(Wallet wallet, BigDecimal delta);

}
