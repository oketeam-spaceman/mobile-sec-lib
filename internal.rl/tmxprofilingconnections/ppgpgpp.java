package com.threatmetrix.internal.rl.tmxprofilingconnections;

/* loaded from: classes8.dex */
public class ppgpgpp {
    public static long c00630063c00630063c = 2;
    public static long c0063cc00630063c = 1;
    public static boolean cc0063c00630063c = false;
    public static Object ccc006300630063c = new Object();
    public static long cccc00630063c = 0;
    public static int g0067ggggg = 0;
    public static int j006A006Aj006A006A006A = 92;
    public static int j006Aj006A006A006A006A = 2;
    public static int jjj006A006A006A006A = 1;

    static {
        int i2 = j006A006Aj006A006A006A;
        if (((jjj006A006A006A006A + i2) * i2) % j006Aj006A006A006A006A != g0067ggggg) {
            j006A006Aj006A006A006A = 85;
            g0067ggggg = 19;
        }
        cccc00630063c = -1956049458603028847L;
        c0063cc00630063c = 9055867947798607169L;
    }

    public static int jj006A006A006A006A006A() {
        return 81;
    }

    public static long r00720072r0072rr() {
        long j2 = cccc00630063c;
        long j3 = c0063cc00630063c;
        int i2 = j006A006Aj006A006A006A;
        if ((i2 * (jjj006A006A006A006A + i2)) % j006Aj006A006A006A006A != 0) {
            j006A006Aj006A006A006A = 41;
            jjj006A006A006A006A = 19;
        }
        long j4 = j2 + j3;
        long j5 = j3 ^ j2;
        cccc00630063c = (rr0072r0072rr(j2, 55) ^ j5) ^ (j5 << 14);
        c0063cc00630063c = rr0072r0072rr(j5, 36);
        return j4;
    }

    public static long rr0072r0072rr(long j2, int i2) {
        int i3 = j006A006Aj006A006A006A;
        if ((i3 * (jjj006A006A006A006A + i3)) % j006Aj006A006A006A006A != 0) {
            j006A006Aj006A006A006A = jj006A006A006A006A006A();
            jjj006A006A006A006A = jj006A006A006A006A006A();
        }
        return (j2 >> (64 - i2)) | (j2 << i2);
    }

    public static int rrr00720072rr() {
        if (!cc0063c00630063c) {
            synchronized (ccc006300630063c) {
                if (!cc0063c00630063c) {
                    for (long j2 = 0; j2 < 10; j2++) {
                        c00630063c00630063c = r00720072r0072rr();
                    }
                    cc0063c00630063c = true;
                }
            }
        }
        return (int) c00630063c00630063c;
    }
}