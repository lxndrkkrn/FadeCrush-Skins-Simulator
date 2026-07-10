package org.example.fcbalancemicroservice.strategies;

import org.example.fcbalancemicroservice.entities.Balance;

import java.math.BigDecimal;

public interface BalanceStrategy {

    void execute(Balance balance, BigDecimal delta);

}
