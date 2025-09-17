package com.threatmetrix.internal.rl.tmxprofilingconnections;

/* loaded from: classes8.dex */
public final class pgpggpp extends pgggppg {
    private static final int c006300630063cc0063 = 2048;
    private static final int cc00630063cc0063 = 127;
    private static final int cccc0063c0063 = 1921;
    public static int g0067006700670067gg = 2;
    public static int g0067g00670067gg = 0;
    public static int gg006700670067gg = 1;
    public static int ggg00670067gg = 18;

    public static int g0067ggg0067g() {
        return 2;
    }

    public static int gg0067gg0067g() {
        return 0;
    }

    public static int ggggg0067g() {
        return 71;
    }

    @Override // com.threatmetrix.internal.rl.tmxprofilingconnections.pgggppg
    public int r00720072rr0072r(int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = ggg00670067gg;
        if (((gg006700670067gg + i3) * i3) % g0067006700670067gg != g0067g00670067gg) {
            ggg00670067gg = ggggg0067g();
            g0067g00670067gg = ggggg0067g();
        }
        return i2 - 127;
    }

    @Override // com.threatmetrix.internal.rl.tmxprofilingconnections.pgggppg
    public int r0072rrr0072r(int i2) {
        int i3 = i2 % cccc0063c0063;
        if (i3 != 0) {
            if (i3 < 0) {
                i3 += cccc0063c0063;
            }
            return i3 + 127;
        }
        int i4 = ggg00670067gg;
        if (((gg006700670067gg + i4) * i4) % g0067006700670067gg == g0067g00670067gg) {
            return 0;
        }
        ggg00670067gg = 30;
        g0067g00670067gg = ggggg0067g();
        return 0;
    }

    @Override // com.threatmetrix.internal.rl.tmxprofilingconnections.pgggppg
    public int rr0072rr0072r() {
        int i2 = ggg00670067gg;
        if (((gg006700670067gg + i2) * i2) % g0067006700670067gg == g0067g00670067gg) {
            return cccc0063c0063;
        }
        ggg00670067gg = ggggg0067g();
        g0067g00670067gg = ggggg0067g();
        return cccc0063c0063;
    }

    @Override // com.threatmetrix.internal.rl.tmxprofilingconnections.pgggppg
    public boolean rrr0072r0072r(int i2) {
        if (i2 < 0) {
            return false;
        }
        if (i2 <= 0 || i2 >= 128) {
            return i2 < 2048;
        }
        int i3 = ggg00670067gg;
        if (((gg006700670067gg + i3) * i3) % g0067006700670067gg != g0067g00670067gg) {
            ggg00670067gg = ggggg0067g();
            g0067g00670067gg = 40;
        }
        int i4 = ggg00670067gg;
        if (((gg006700670067gg + i4) * i4) % g0067006700670067gg == g0067g00670067gg) {
            return false;
        }
        ggg00670067gg = 49;
        g0067g00670067gg = ggggg0067g();
        return false;
    }
}