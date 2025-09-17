package com.threatmetrix.internal.rl.tmxprofilingconnections;

/* loaded from: classes8.dex */
public abstract class pgggppg {
    public static final pgggppg b0062bbbbb;
    public static final pgggppg bb0062bbbb;
    public static final pgggppg cc00630063006300630063 = new ppgggpp();
    public static int i00690069iii0069 = 0;
    public static int i0069i0069ii0069 = 2;
    public static int ii0069iii0069 = 84;
    public static int iii0069ii0069 = 1;

    static {
        pgpggpp pgpggppVar = new pgpggpp();
        int i2 = ii0069iii0069;
        if ((i2 * (iii0069ii0069 + i2)) % i0069i0069ii0069 != 0) {
            ii0069iii0069 = 50;
            i00690069iii0069 = ii00690069ii0069();
            int i3 = ii0069iii0069;
            if ((i3 * (i006900690069ii0069() + i3)) % i0069i0069ii0069 != 0) {
                ii0069iii0069 = ii00690069ii0069();
                i00690069iii0069 = 39;
            }
        }
        b0062bbbbb = pgpggppVar;
        bb0062bbbb = new ppggppg();
    }

    public static int i006900690069ii0069() {
        return 1;
    }

    public static int ii00690069ii0069() {
        return 3;
    }

    public static pgggppg r0072rrrr0072(int i2) {
        return i2 == 0 ? b0062bbbbb : (63488 & i2) != 0 ? bb0062bbbb : (i2 & 1920) != 0 ? b0062bbbbb : cc00630063006300630063;
    }

    public abstract int r00720072rr0072r(int i2);

    public abstract int r0072rrr0072r(int i2);

    public abstract int rr0072rr0072r();

    public abstract boolean rrr0072r0072r(int i2);
}