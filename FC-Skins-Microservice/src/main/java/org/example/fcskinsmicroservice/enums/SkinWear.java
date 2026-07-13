package org.example.fcskinsmicroservice.enums;

import lombok.Getter;

@Getter

public enum SkinWear {
    FACTORY_NEW("Factory New", 0.00f, 0.07f),
    MINIMAL_WEAR("Minimal Wear", 0.07f, 0.15f),
    FIELD_TESTED("Field-Tested", 0.15f, 0.38f),
    WELL_WORN("Well-Worn", 0.38f, 0.45f),
    BATTLE_SCARRED("Battle-Scarred", 0.45f, 1.00f),
    VANILLA("Vanilla", 0.00f, 0.00f);

    private final String displayName;
    private final float minFloat;
    private final float maxFloat;

    SkinWear(String displayName, float minFloat, float maxFloat) {
        this.displayName = displayName;
        this.minFloat = minFloat;
        this.maxFloat = maxFloat;
    }

}
