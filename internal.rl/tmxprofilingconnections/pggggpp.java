package com.threatmetrix.internal.rl.tmxprofilingconnections;

import kotlin.jvm.internal.CharCompanionObject;

/* loaded from: classes8.dex */
public final class pggggpp {
    public static final int c0063006300630063c0063 = 57344;
    public static final int c0063c00630063c0063 = 56320;
    public static final int cc006300630063c0063 = 56320;
    public static final int ccc00630063c0063 = 55296;
    public static int g00670067g00670067g = 33;
    public static int g0067g006700670067g = 1;
    public static int gg0067006700670067g = 2;
    public static int ggg006700670067g;
    private final int c0063ccc00630063;
    private int cc0063cc00630063;
    private final String ccccc00630063;

    public pggggpp(String str) {
        this.ccccc00630063 = str;
        this.c0063ccc00630063 = str.length();
    }

    public static int g00670067006700670067g() {
        return 89;
    }

    public int r0072r0072r0072r() {
        char cCharAt = this.ccccc00630063.charAt(this.cc0063cc00630063);
        int i2 = g00670067g00670067g;
        int i3 = g0067g006700670067g;
        int i4 = gg0067006700670067g;
        if (((i2 + i3) * i2) % i4 != ggg006700670067g) {
            if ((i2 * (i3 + i2)) % i4 != 0) {
                g00670067g00670067g = g00670067006700670067g();
                ggg006700670067g = 36;
            }
            g00670067g00670067g = 41;
            ggg006700670067g = g00670067006700670067g();
        }
        this.cc0063cc00630063++;
        return cCharAt & CharCompanionObject.MAX_VALUE;
    }

    public boolean rr00720072r0072r() {
        if (this.cc0063cc00630063 >= this.c0063ccc00630063) {
            return false;
        }
        int i2 = g00670067g00670067g;
        int i3 = g0067g006700670067g;
        int i4 = i2 * (i2 + i3);
        int i5 = gg0067006700670067g;
        if (i4 % i5 != 0) {
            g00670067g00670067g = 42;
            ggg006700670067g = 13;
            if ((42 * (i3 + 42)) % i5 != 0) {
                g00670067g00670067g = g00670067006700670067g();
                ggg006700670067g = g00670067006700670067g();
            }
        }
        return true;
    }
}