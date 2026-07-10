package org.example.fcbalancemicroservice.operations.frozen;

import org.example.fcbalancemicroservice.entities.Balance;
import org.example.fcbalancemicroservice.strategies.FrozenBalanceStrategy;

import java.math.BigDecimal;

public class UnfreezeBalance implements FrozenBalanceStrategy {

    @Override
    public void execute(Balance balance, BigDecimal delta) {
        balance.unfreezingBalance(delta);
    }

}
