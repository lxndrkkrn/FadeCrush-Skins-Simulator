package org.example.fadecrush.strategies;

import org.example.fadecrush.entities.User;

public interface ChangeStrategy {

    void execute(User user, String change);

}
