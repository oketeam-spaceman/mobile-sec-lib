package com.threatmetrix.internal.rl.tmxprofilingconnections;

/* loaded from: classes8.dex */
public final class ppggppg extends pgggppg {
    private static final int c00630063c006300630063 = 2048;
    private static final int c0063c0063006300630063 = 63488;
    private static final int ccc0063006300630063 = 65536;
    public static int i00690069006900690069i = 0;
    public static int i00690069i00690069i = 52;
    public static int i0069i006900690069i = 2;
    public static int iiiiii0069 = 1;

    public static int i0069iiii0069() {
        return 0;
    }

    public static int ii0069006900690069i() {
        return 53;
    }

    public static int iii006900690069i() {
        return 1;
    }

    private static int rrrrrr0072(int i2, int i3) {
        int i4 = i2 % i3;
        int i5 = i00690069i00690069i;
        if ((i5 * (iii006900690069i() + i5)) % i0069i006900690069i != 0) {
            i00690069i00690069i = ii0069006900690069i();
            i0069i006900690069i = ii0069006900690069i();
        }
        if (i4 >= 0) {
            return i4;
        }
        if (((ii0069006900690069i() + iiiiii0069) * ii0069006900690069i()) % i0069i006900690069i != i00690069006900690069i) {
            i00690069i00690069i = ii0069006900690069i();
            i00690069006900690069i = ii0069006900690069i();
        }
        return i4 + i3;
    }

    @Override // com.threatmetrix.internal.rl.tmxprofilingconnections.pgggppg
    public int r00720072rr0072r(int i2) {
        int i3 = i00690069i00690069i;
        if ((i3 * (iiiiii0069 + i3)) % i0069i006900690069i != 0) {
            i00690069i00690069i = ii0069006900690069i();
            int iIi0069006900690069i = ii0069006900690069i();
            i00690069006900690069i = iIi0069006900690069i;
            int i4 = i00690069i00690069i;
            if (((iiiiii0069 + i4) * i4) % i0069i006900690069i != iIi0069006900690069i) {
                i00690069i00690069i = ii0069006900690069i();
                i00690069006900690069i = ii0069006900690069i();
            }
        }
        return i2 - 2048;
    }

    @Override // com.threatmetrix.internal.rl.tmxprofilingconnections.pgggppg
    public int r0072rrr0072r(int i2) {
        int i3 = i00690069i00690069i;
        if (((iiiiii0069 + i3) * i3) % i0069i006900690069i != i0069iiii0069()) {
            int i4 = i00690069i00690069i;
            if (((iiiiii0069 + i4) * i4) % i0069i006900690069i != i00690069006900690069i) {
                i00690069i00690069i = ii0069006900690069i();
                i00690069006900690069i = ii0069006900690069i();
            }
            i00690069i00690069i = ii0069006900690069i();
            i00690069006900690069i = 75;
        }
        return rrrrrr0072(i2, c0063c0063006300630063) + 2048;
    }

    @Override // com.threatmetrix.internal.rl.tmxprofilingconnections.pgggppg
    public int rr0072rr0072r() {
        return c0063c0063006300630063;
    }

    @Override // com.threatmetrix.internal.rl.tmxprofilingconnections.pgggppg
    public boolean rrr0072r0072r(int i2) {
        if (((ii0069006900690069i() + iiiiii0069) * ii0069006900690069i()) % i0069i006900690069i != i00690069006900690069i) {
            if (((i00690069i00690069i + iii006900690069i()) * i00690069i00690069i) % i0069i006900690069i != i0069iiii0069()) {
                i00690069i00690069i = 89;
                i00690069006900690069i = 2;
            }
            i00690069i00690069i = ii0069006900690069i();
            i00690069006900690069i = ii0069006900690069i();
        }
        return i2 >= 2048 && i2 < 65536;
    }
}