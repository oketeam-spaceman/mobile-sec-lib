package com.threatmetrix.internal.rl.tmxprofilingconnections;

/* loaded from: classes8.dex */
public final class pgpgppg extends pgggppg {
    private static final int c0063cc006300630063 = 1114112;
    private static final int cc0063c006300630063 = 1048576;
    private static final int cccc006300630063 = 65536;
    public static int i006900690069i0069i = 78;
    public static int i0069i0069i0069i = 1;
    public static int ii00690069i0069i = 2;
    public static int iiii00690069i;

    public static int i00690069ii0069i() {
        return 58;
    }

    public static int i0069ii00690069i() {
        return 1;
    }

    public static int ii0069i00690069i() {
        return 2;
    }

    public static int iii0069i0069i() {
        return 0;
    }

    @Override // com.threatmetrix.internal.rl.tmxprofilingconnections.pgggppg
    public int r00720072rr0072r(int i2) {
        int i3 = i2 - 65536;
        int i4 = i006900690069i0069i;
        int i5 = i0069i0069i0069i;
        if (((i4 + i5) * i4) % ii00690069i0069i != iiii00690069i) {
            if (((i5 + i4) * i4) % ii0069i00690069i() != iiii00690069i) {
                i006900690069i0069i = i00690069ii0069i();
                iiii00690069i = i00690069ii0069i();
            }
            i006900690069i0069i = i00690069ii0069i();
            iiii00690069i = i00690069ii0069i();
        }
        return i3;
    }

    @Override // com.threatmetrix.internal.rl.tmxprofilingconnections.pgggppg
    public int r0072rrr0072r(int i2) {
        int iI00690069ii0069i = i00690069ii0069i();
        if ((iI00690069ii0069i * (i0069i0069i0069i + iI00690069ii0069i)) % ii0069i00690069i() != 0) {
            i006900690069i0069i = i00690069ii0069i();
            iiii00690069i = 26;
        }
        int iI00690069ii0069i2 = i00690069ii0069i();
        if ((iI00690069ii0069i2 * (i0069i0069i0069i + iI00690069ii0069i2)) % ii00690069i0069i != 0) {
            i006900690069i0069i = 44;
            iiii00690069i = 73;
        }
        int i3 = i2 % 1048576;
        if (i3 < 0) {
            i3 += 1048576;
        }
        return i3 + 65536;
    }

    @Override // com.threatmetrix.internal.rl.tmxprofilingconnections.pgggppg
    public int rr0072rr0072r() {
        int iI00690069ii0069i = i00690069ii0069i() + i0069i0069i0069i;
        int iI00690069ii0069i2 = i00690069ii0069i();
        int iI0069ii00690069i = (i006900690069i0069i + i0069ii00690069i()) * i006900690069i0069i;
        int i2 = ii00690069i0069i;
        if (iI0069ii00690069i % i2 != iiii00690069i) {
            i006900690069i0069i = 89;
            iiii00690069i = 51;
        }
        if ((iI00690069ii0069i * iI00690069ii0069i2) % i2 == iii0069i0069i()) {
            return 1048576;
        }
        i0069i0069i0069i = i00690069ii0069i();
        return 1048576;
    }

    @Override // com.threatmetrix.internal.rl.tmxprofilingconnections.pgggppg
    public boolean rrr0072r0072r(int i2) {
        if (i2 < 65536 || i2 >= c0063cc006300630063) {
            return false;
        }
        int i3 = i006900690069i0069i;
        int i4 = ((i0069i0069i0069i + i3) * i3) % ii00690069i0069i;
        if (((i3 + i0069ii00690069i()) * i006900690069i0069i) % ii00690069i0069i != iiii00690069i) {
            i006900690069i0069i = i00690069ii0069i();
            iiii00690069i = i00690069ii0069i();
        }
        if (i4 != 0) {
            i006900690069i0069i = 42;
            iiii00690069i = 14;
        }
        return true;
    }
}