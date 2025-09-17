package com.threatmetrix.internal.rl.tmxprofilingconnections;

/* loaded from: classes8.dex */
public final class ppgggpp extends pgggppg {
    private static final int c00630063c0063c0063 = 127;
    private static final int c0063cc0063c0063 = 1;
    private static final int cc0063c0063c0063 = 128;
    public static int g00670067gg0067g = 8;
    public static int g0067g0067g0067g = 1;
    public static int g0067gg00670067g = 2;
    public static int ggg0067g0067g;

    public static int g006700670067g0067g() {
        return 93;
    }

    public static int gg00670067g0067g() {
        return 2;
    }

    public static int gg0067g00670067g() {
        return 0;
    }

    public static int gggg00670067g() {
        return 1;
    }

    @Override // com.threatmetrix.internal.rl.tmxprofilingconnections.pgggppg
    public int r00720072rr0072r(int i2) {
        int i3 = g00670067gg0067g;
        if (((g0067g0067g0067g + i3) * i3) % g0067gg00670067g != 0) {
            g00670067gg0067g = g006700670067g0067g();
            ggg0067g0067g = 56;
        }
        if ((i3 * (g0067g0067g0067g + i3)) % g0067gg00670067g != 0) {
            g00670067gg0067g = g006700670067g0067g();
            ggg0067g0067g = g006700670067g0067g();
        }
        return i2 - 1;
    }

    @Override // com.threatmetrix.internal.rl.tmxprofilingconnections.pgggppg
    public int r0072rrr0072r(int i2) {
        int i3 = i2 % 127;
        int i4 = g00670067gg0067g;
        if (((g0067g0067g0067g + i4) * i4) % g0067gg00670067g != ggg0067g0067g) {
            g00670067gg0067g = g006700670067g0067g();
            ggg0067g0067g = 77;
        }
        if (i3 < 0) {
            i3 += 127;
            if (((g006700670067g0067g() + g0067g0067g0067g) * g006700670067g0067g()) % g0067gg00670067g != gg0067g00670067g()) {
                g00670067gg0067g = g006700670067g0067g();
                ggg0067g0067g = g006700670067g0067g();
            }
        }
        return i3 + 1;
    }

    @Override // com.threatmetrix.internal.rl.tmxprofilingconnections.pgggppg
    public int rr0072rr0072r() {
        int i2 = g00670067gg0067g;
        if (((g0067g0067g0067g + i2) * i2) % gg00670067g0067g() == ggg0067g0067g) {
            return 127;
        }
        g00670067gg0067g = 57;
        ggg0067g0067g = g006700670067g0067g();
        if (((g00670067gg0067g + gggg00670067g()) * g00670067gg0067g) % g0067gg00670067g == ggg0067g0067g) {
            return 127;
        }
        g00670067gg0067g = 9;
        ggg0067g0067g = g006700670067g0067g();
        return 127;
    }

    @Override // com.threatmetrix.internal.rl.tmxprofilingconnections.pgggppg
    public boolean rrr0072r0072r(int i2) {
        int i3 = g00670067gg0067g;
        int i4 = g0067g0067g0067g;
        int i5 = (i3 + i4) * i3;
        int i6 = g0067gg00670067g;
        if (i5 % i6 != ggg0067g0067g) {
            g00670067gg0067g = 56;
            ggg0067g0067g = 21;
            if (((i4 + 56) * 56) % i6 != 21) {
                g00670067gg0067g = g006700670067g0067g();
                ggg0067g0067g = g006700670067g0067g();
            }
        }
        return i2 >= 1 && i2 < 128;
    }
}