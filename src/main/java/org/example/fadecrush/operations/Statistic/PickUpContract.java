package org.example.fadecrush.operations.Statistic;

import org.example.fadecrush.entities.Profile;
import org.example.fadecrush.strategies.StatisticStrategy;

public class PickUpContract implements StatisticStrategy {

    @Override
    public void execute(Profile profile) {
        profile.addContractCount();
    }

}
