package org.example.fcbalancemicroservice.balance_operations.common;

import org.example.fcbalancemicroservice.entities.Balance;
import org.example.fcbalancemicroservice.strategies.BalanceStrategy;

import java.math.BigDecimal;

public class TakeBalanceExecute implements BalanceStrategy {

    @Override
    public void execute(Balance balance, BigDecimal delta) {

        balance.takeBalance(delta);

    }

}
