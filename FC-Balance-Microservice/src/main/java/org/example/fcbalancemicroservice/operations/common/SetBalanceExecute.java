package org.example.fcbalancemicroservice.operations.common;

import org.example.fcbalancemicroservice.entities.Balance;
import org.example.fcbalancemicroservice.strategies.BalanceStrategy;

import java.math.BigDecimal;

public class SetBalanceExecute implements BalanceStrategy {

    @Override
    public void execute(Balance balance, BigDecimal delta) {

        balance.fixBalance(delta);

    }

}
