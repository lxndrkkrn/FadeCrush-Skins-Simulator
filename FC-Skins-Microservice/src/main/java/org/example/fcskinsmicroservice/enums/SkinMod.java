package org.example.fcskinsmicroservice.enums;

import lombok.Getter;

@Getter

public enum SkinMod {

    NONE(""),
    STAT_TRACK("Stat-Track"),
    SOUVENIR("Souvenir"),
    STAR("★"),
    VANILLA("");

    private final String displayName;

    SkinMod(String displayName) {
        this.displayName = displayName;
    }

}
