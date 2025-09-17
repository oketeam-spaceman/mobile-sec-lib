package com.threatmetrix.internal.rl.profiling;

/* loaded from: classes8.dex */
public enum neneene {
    NOT_CHECKED(""),
    NONE("none"),
    UNKNOWN("unknown"),
    PERMISSIVE("permissive"),
    ENFORCING("enforcing");

    private final String i0069i00690069i0069;

    neneene(String str) {
        this.i0069i00690069i0069 = str;
    }

    public static neneene valueOf(String str) {
        return (neneene) ydyyyyy.ttt007400740074t(neneene.class, str);
    }

    public String identifier() {
        return this.i0069i00690069i0069;
    }
}