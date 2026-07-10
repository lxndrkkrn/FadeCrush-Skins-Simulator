package org.example.fadecrush.operations.User;

import org.example.fadecrush.entities.User;
import org.example.fadecrush.strategies.ChangeStrategy;

public class ChangeTgAccount implements ChangeStrategy {

    @Override
    public void execute(User user, String change) {
        user.setTgAccount(change);
    }

}
