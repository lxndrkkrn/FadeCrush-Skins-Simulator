package org.example.fcskinsmicroservice.enums;

import lombok.Getter;

@Getter

public enum SkinType {

    // --- ПИСТОЛЕТЫ ---
    GLOCK_18("Glock-18"),
    USP_S("USP-S"),
    P2000("P2000"),
    P250("P250"),
    DUAL_BERETTAS("Dual Berettas"),
    TEC_9("Tec-9"),
    FIVE_SEVEN("Five-SeveN"),
    CZ75_AUTO("CZ75-Auto"),
    DESERT_EAGLE("Desert Eagle"),
    R8_REVOLVER("R8 Revolver"),

    // --- ПИСТОЛЕТЫ-ПУЛЕМЕТЫ ---
    MAC_10("MAC-10"),
    MP9("MP9"),
    MP7("MP7"),
    MP5_SD("MP5-SD"),
    UMP_45("UMP-45"),
    P90("P90"),
    PP_BIZON("PP-Bizon"),

    // --- ШТУРМОВЫЕ ВИНТОВКИ ---
    GALIL_AR("Galil AR"),
    FAMAS("FAMAS"),
    AK_47("AK-47"),
    M4A4("M4A4"),
    M4A1_S("M4A1-S"),
    SG_553("SG 553"),
    AUG("AUG"),

    // --- СНАЙПЕРСКИЕ ВИНТОВКИ ---
    SSG_08("SSG 08"),
    AWP("AWP"),
    G3SG1("G3SG1"),
    SCAR_20("SCAR-20"),

    // --- ТЯЖЕЛОЕ ОРУЖИЕ ---
    NOVA("Nova"),
    XM1014("XM1014"),
    SAWED_OFF("Sawed-Off"),
    MAG_7("MAG-7"),
    M249("M249"),
    NEGEV("Negev"),

    // --- ЭКИПИРОВКА ---
    ZEUS_X27("Zeus x27"),

    // --- СТАНДАРТНЫЙ НОЖ ---
    KNIFE("Knife"),

    // --- РЕДКИЕ ОСОБЫЕ НОЖИ (★) ---
    BAYONET("★ Bayonet"),
    BOWIE_KNIFE("★ Bowie Knife"),
    BUTTERFLY_KNIFE("★ Butterfly Knife"),
    CLASSIC_KNIFE("★ Classic Knife"),
    FALCHION_KNIFE("★ Falchion Knife"),
    FLIP_KNIFE("★ Flip Knife"),
    GUT_KNIFE("★ Gut Knife"),
    HUNTSMAN_KNIFE("★ Huntsman Knife"),
    KARAMBIT("★ Karambit"),
    KUKRI_KNIFE("★ Kukri Knife"),
    M9_BAYONET("★ M9 Bayonet"),
    NAVAJA_KNIFE("★ Navaja Knife"),
    NOMAD_KNIFE("★ Nomad Knife"),
    PARACORD_KNIFE("★ Paracord Knife"),
    SHADOW_DAGGERS("★ Shadow Daggers"),
    SKELETON_KNIFE("★ Skeleton Knife"),
    SURVIVAL_KNIFE("★ Survival Knife"),
    TALON_KNIFE("★ Talon Knife"),
    URSUS_KNIFE("★ Ursus Knife");

    private final String displayName;

    SkinType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static SkinType fromDisplayName(String name) {
        for (SkinType type : SkinType.values()) {
            if (type.displayName.equalsIgnoreCase(name)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unknown weapon: " + name);
    }

}
