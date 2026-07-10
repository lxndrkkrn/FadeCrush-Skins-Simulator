package org.example.fadecrush.operations.User;

import org.example.fadecrush.entities.User;
import org.example.fadecrush.strategies.ChangeStrategy;

public class ChangeEmail implements ChangeStrategy {

    @Override
    public void execute(User user, String change) {
        user.setEmail(change);
    }

}
