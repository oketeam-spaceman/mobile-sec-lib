package com.threatmetrix.internal.rl.profiling;

/* loaded from: classes8.dex */
public final class vwwvwvw extends jhhhjjj {
    private static final int b00620062b00620062b = 127;
    private static final int b0062b006200620062b = 1921;
    private static final int bbb006200620062b = 2048;
    public static int h00680068hhhhh = 1;
    public static int h0068hhhhhh = 28;
    public static int hh0068hhhhh = 0;
    public static int hhh0068hhhh = 2;

    public static int h006800680068hhhh() {
        return 1;
    }

    public static int h0068h0068hhhh() {
        return 33;
    }

    public static int hh00680068hhhh() {
        return 2;
    }

    @Override // com.threatmetrix.internal.rl.profiling.jhhhjjj
    public boolean q007100710071007100710071q(int i2) {
        if (i2 < 0) {
            return false;
        }
        if (i2 <= 0 || i2 >= 128) {
            return i2 < 2048;
        }
        int i3 = h0068hhhhhh;
        if (((h00680068hhhhh + i3) * i3) % hhh0068hhhh == hh0068hhhhh) {
            return false;
        }
        h0068hhhhhh = 16;
        hh0068hhhhh = h0068h0068hhhh();
        return false;
    }

    @Override // com.threatmetrix.internal.rl.profiling.jhhhjjj
    public int q0071q0071007100710071q() {
        int i2 = h0068hhhhhh;
        if (((h00680068hhhhh + i2) * i2) % hhh0068hhhh == hh0068hhhhh) {
            return b0062b006200620062b;
        }
        h0068hhhhhh = h0068h0068hhhh();
        hh0068hhhhh = 69;
        return b0062b006200620062b;
    }

    @Override // com.threatmetrix.internal.rl.profiling.jhhhjjj
    public int qq00710071007100710071q(int i2) {
        if (i2 != 0) {
            int i3 = h0068hhhhhh;
            if ((i3 * (h00680068hhhhh + i3)) % hhh0068hhhh != 0) {
                h0068hhhhhh = 94;
                hh0068hhhhh = 95;
            }
            return i2 - 127;
        }
        int i4 = h0068hhhhhh;
        if (((h00680068hhhhh + i4) * i4) % hhh0068hhhh == hh0068hhhhh) {
            return 0;
        }
        h0068hhhhhh = h0068h0068hhhh();
        hh0068hhhhh = 67;
        return 0;
    }

    @Override // com.threatmetrix.internal.rl.profiling.jhhhjjj
    public int qqq0071007100710071q(int i2) {
        int i3 = i2 % b0062b006200620062b;
        if (((h0068hhhhhh + h006800680068hhhh()) * h0068hhhhhh) % hhh0068hhhh != hh0068hhhhh) {
            h0068hhhhhh = h0068h0068hhhh();
            hh0068hhhhh = h0068h0068hhhh();
        }
        if (i3 == 0) {
            return 0;
        }
        if (i3 < 0) {
            i3 += b0062b006200620062b;
            int i4 = h0068hhhhhh;
            if (((h00680068hhhhh + i4) * i4) % hh00680068hhhh() != hh0068hhhhh) {
                h0068hhhhhh = h0068h0068hhhh();
                hh0068hhhhh = 77;
            }
        }
        return i3 + 127;
    }
}