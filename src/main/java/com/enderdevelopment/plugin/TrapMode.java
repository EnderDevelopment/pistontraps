package com.enderdevelopment.plugin;

/** Trap types the tool can place. */
public enum TrapMode {
    SPIKE("Spike Trap"),
    CAGE("Cage Trap"),
    PIT("Pit Trap");

    private final String label;

    TrapMode(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }

    public TrapMode next() {
        TrapMode[] all = values();
        return all[(ordinal() + 1) % all.length];
    }
}
