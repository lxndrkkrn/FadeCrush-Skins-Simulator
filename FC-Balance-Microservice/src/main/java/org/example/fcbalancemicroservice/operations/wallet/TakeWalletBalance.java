package org.example.fcbalancemicroservice.balance_operations.wallet;

import org.example.fcbalancemicroservice.entities.Wallet;
import org.example.fcbalancemicroservice.strategies.WalletStrategy;

import java.math.BigDecimal;

public class TakeWalletBalance implements WalletStrategy {

    @Override
    public void execute(Wallet wallet, BigDecimal delta) {

        wallet.takeBalance(delta);

    }
}
