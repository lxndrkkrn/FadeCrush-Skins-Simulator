package org.example.fadecrush.operations.User;

import org.example.fadecrush.entities.User;
import org.example.fadecrush.strategies.ChangeStrategy;

public class ChangeName implements ChangeStrategy {

    @Override
    public void execute(User user, String change) {
        user.setName(change);
    }

}
