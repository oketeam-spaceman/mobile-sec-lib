package com.threatmetrix.internal.rl.profiling;

import kotlin.jvm.internal.CharCompanionObject;

/* loaded from: classes8.dex */
public final class vwvwwvw {
    public static final int b00620062bbb0062 = 56320;
    public static final int b0062bbbb0062 = 55296;
    public static final int bb0062bbb0062 = 56320;
    public static final int bbb0062bb0062 = 57344;
    public static int h0068006800680068hhh = 82;
    public static int h00680068hh0068hh = 0;
    public static int h0068hhh0068hh = 2;
    public static int hhhhh0068hh = 1;
    private int b006200620062bb0062;
    private final String b0062b0062bb0062;
    private final int bb00620062bb0062;

    public vwvwwvw(String str) {
        this.b0062b0062bb0062 = str;
        this.bb00620062bb0062 = str.length();
    }

    public static int hh0068hh0068hh() {
        return 89;
    }

    public boolean q0071qqqqq0071() {
        if (this.b006200620062bb0062 >= this.bb00620062bb0062) {
            return false;
        }
        int i2 = h0068006800680068hhh;
        if (((hhhhh0068hh + i2) * i2) % h0068hhh0068hh != h00680068hh0068hh) {
            h0068006800680068hhh = 92;
            h00680068hh0068hh = hh0068hh0068hh();
        }
        return true;
    }

    public int qqqqqqq0071() {
        char cCharAt = this.b0062b0062bb0062.charAt(this.b006200620062bb0062);
        this.b006200620062bb0062++;
        return cCharAt & CharCompanionObject.MAX_VALUE;
    }
}