package com.threatmetrix.internal.rl.profiling;

/* loaded from: classes8.dex */
public final class vvvwwvw extends jhhhjjj {
    private static final int b00620062006200620062b = 128;
    private static final int bb0062006200620062b = 1;
    private static final int bbbbbb0062 = 127;
    public static int h00680068h0068hhh = 2;
    public static int h0068hh0068hhh = 0;
    public static int hh0068h0068hhh = 1;
    public static int hhhh0068hhh = 61;

    public static int h0068h00680068hhh() {
        return 0;
    }

    public static int hh006800680068hhh() {
        return 2;
    }

    public static int hhh00680068hhh() {
        return 62;
    }

    @Override // com.threatmetrix.internal.rl.profiling.jhhhjjj
    public boolean q007100710071007100710071q(int i2) {
        int i3 = hhhh0068hhh;
        if (((hh0068h0068hhh + i3) * i3) % h00680068h0068hhh != h0068hh0068hhh) {
            hhhh0068hhh = hhh00680068hhh();
            h0068hh0068hhh = 77;
        }
        return i2 >= 1 && i2 < 128;
    }

    @Override // com.threatmetrix.internal.rl.profiling.jhhhjjj
    public int q0071q0071007100710071q() {
        int i2 = hhhh0068hhh;
        int i3 = hh0068h0068hhh;
        int i4 = h00680068h0068hhh;
        int i5 = ((i2 + i3) * i2) % i4;
        int i6 = h0068hh0068hhh;
        if (i5 == i6) {
            return 127;
        }
        if (((i3 + i2) * i2) % i4 != i6) {
            hhhh0068hhh = hhh00680068hhh();
            h0068hh0068hhh = 18;
        }
        hhhh0068hhh = hhh00680068hhh();
        h0068hh0068hhh = hhh00680068hhh();
        return 127;
    }

    @Override // com.threatmetrix.internal.rl.profiling.jhhhjjj
    public int qq00710071007100710071q(int i2) {
        int i3 = hhhh0068hhh;
        if ((i3 * (hh0068h0068hhh + i3)) % h00680068h0068hhh != 0) {
            hhhh0068hhh = 19;
            h0068hh0068hhh = 8;
            int iHhh00680068hhh = hhh00680068hhh();
            if ((iHhh00680068hhh * (hh0068h0068hhh + iHhh00680068hhh)) % h00680068h0068hhh != 0) {
                hhhh0068hhh = 42;
                h0068hh0068hhh = hhh00680068hhh();
            }
        }
        return i2 - 1;
    }

    @Override // com.threatmetrix.internal.rl.profiling.jhhhjjj
    public int qqq0071007100710071q(int i2) {
        int i3 = i2 % 127;
        if (i3 < 0) {
            int i4 = hhhh0068hhh;
            if (((hh0068h0068hhh + i4) * i4) % h00680068h0068hhh != h0068h00680068hhh()) {
                hhhh0068hhh = hhh00680068hhh();
                h0068hh0068hhh = hhh00680068hhh();
            }
            i3 += 127;
        }
        return i3 + 1;
    }
}