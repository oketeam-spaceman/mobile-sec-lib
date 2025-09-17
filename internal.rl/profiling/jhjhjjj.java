package com.threatmetrix.internal.rl.profiling;

/* loaded from: classes8.dex */
public final class jhjhjjj extends jhhhjjj {
    private static final int b0062006200620062b0062 = 1048576;
    private static final int b0062b00620062b0062 = 65536;
    private static final int bb006200620062b0062 = 1114112;
    public static int h006800680068h006800680068 = 8;
    public static int h0068hh0068006800680068 = 1;
    public static int hh0068h0068006800680068 = 2;
    public static int hhhh0068006800680068;

    public static int h00680068h0068006800680068() {
        return 43;
    }

    public static int h0068h00680068006800680068() {
        return 2;
    }

    public static int hhh00680068006800680068() {
        return 0;
    }

    @Override // com.threatmetrix.internal.rl.profiling.jhhhjjj
    public boolean q007100710071007100710071q(int i2) {
        if (i2 < 65536 || i2 >= bb006200620062b0062) {
            return false;
        }
        int i3 = h006800680068h006800680068;
        int i4 = h0068hh0068006800680068;
        int i5 = i3 * (i3 + i4);
        int i6 = hh0068h0068006800680068;
        if (i5 % i6 != 0) {
            h006800680068h006800680068 = 85;
            hhhh0068006800680068 = 56;
            if ((85 * (i4 + 85)) % i6 != 0) {
                h006800680068h006800680068 = 70;
                hhhh0068006800680068 = 60;
            }
        }
        return true;
    }

    @Override // com.threatmetrix.internal.rl.profiling.jhhhjjj
    public int q0071q0071007100710071q() {
        int i2 = h006800680068h006800680068;
        int i3 = h0068hh0068006800680068;
        int i4 = (i2 + i3) * i2;
        int i5 = hh0068h0068006800680068;
        int i6 = i4 % i5;
        int i7 = hhhh0068006800680068;
        if (i6 == i7) {
            return 1048576;
        }
        h006800680068h006800680068 = 3;
        if (((i3 + 3) * 3) % i5 != i7) {
            h006800680068h006800680068 = h00680068h0068006800680068();
            hhhh0068006800680068 = 80;
        }
        hhhh0068006800680068 = 93;
        return 1048576;
    }

    @Override // com.threatmetrix.internal.rl.profiling.jhhhjjj
    public int qq00710071007100710071q(int i2) {
        int i3 = i2 - 65536;
        if (((h00680068h0068006800680068() + h0068hh0068006800680068) * h00680068h0068006800680068()) % hh0068h0068006800680068 != hhhh0068006800680068) {
            int i4 = h006800680068h006800680068;
            if (((h0068hh0068006800680068 + i4) * i4) % h0068h00680068006800680068() != hhh00680068006800680068()) {
                h006800680068h006800680068 = h00680068h0068006800680068();
                hhhh0068006800680068 = 33;
            }
            h006800680068h006800680068 = h00680068h0068006800680068();
            hhhh0068006800680068 = h00680068h0068006800680068();
        }
        return i3;
    }

    @Override // com.threatmetrix.internal.rl.profiling.jhhhjjj
    public int qqq0071007100710071q(int i2) {
        int i3 = i2 % 1048576;
        if (i3 < 0) {
            i3 += 1048576;
            int i4 = h006800680068h006800680068;
            if ((i4 * (h0068hh0068006800680068 + i4)) % hh0068h0068006800680068 != 0) {
                h006800680068h006800680068 = h00680068h0068006800680068();
                hhhh0068006800680068 = 25;
            }
        }
        int i5 = i3 + 65536;
        int iH00680068h0068006800680068 = h00680068h0068006800680068();
        if ((iH00680068h0068006800680068 * (h0068hh0068006800680068 + iH00680068h0068006800680068)) % hh0068h0068006800680068 != 0) {
            h006800680068h006800680068 = 97;
            hhhh0068006800680068 = h00680068h0068006800680068();
        }
        return i5;
    }
}