package org.example.fcskinsmicroservice.enums;

import lombok.Getter;

@Getter

public enum SkinRarity {

    WHITE("Consumer Grade"),
    LIGHT_BLUE("Industrial Grade"),
    BLUE("Mil-Spec Grade"),
    PURPLE("Restricted"),
    MAGENTA("Classified"),
    RED("Covert"),
    YELLOW("Contraband"),
    GOLD("Gold"),
    VANILLA("Vanilla");

    private final String displayName;

    SkinRarity(String displayName) {
        this.displayName = displayName;
    }

}
