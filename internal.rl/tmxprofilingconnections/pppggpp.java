package com.threatmetrix.internal.rl.tmxprofilingconnections;

/* loaded from: classes8.dex */
public class pppggpp {
    public static boolean c00630063ccc0063 = false;
    public static Object c0063c0063cc0063 = new Object();
    public static long c0063cccc0063 = -6596967750675878954L;
    public static long cc0063ccc0063 = 1;
    public static long ccc0063cc0063 = 2;
    public static int g006700670067ggg = 84;
    public static int g00670067g0067gg = 0;
    public static int g0067gg0067gg = 2;
    public static int gggg0067gg = 1;

    static {
        int i2 = g006700670067ggg;
        if (((gggg0067gg + i2) * i2) % g0067gg0067gg != g00670067g0067gg) {
            g006700670067ggg = 52;
            g00670067g0067gg = 47;
        }
        cc0063ccc0063 = 3632100035734440599L;
    }

    public static int gg0067g0067gg() {
        return 9;
    }

    public static int r0072007200720072rr() {
        if (!c00630063ccc0063) {
            synchronized (c0063c0063cc0063) {
                if (!c00630063ccc0063) {
                    for (long j2 = 0; j2 < 10; j2++) {
                        ccc0063cc0063 = rrrrr0072r();
                    }
                    c00630063ccc0063 = true;
                }
            }
        }
        return (int) ccc0063cc0063;
    }

    public static long rrrrr0072r() {
        long j2 = c0063cccc0063;
        long j3 = cc0063ccc0063;
        long j4 = j3 + j2;
        c0063cccc0063 = j3;
        long j5 = j2 ^ (j2 << 23);
        int i2 = g006700670067ggg;
        if ((i2 * (gggg0067gg + i2)) % g0067gg0067gg != 0) {
            g006700670067ggg = gg0067g0067gg();
            gggg0067gg = gg0067g0067gg();
        }
        cc0063ccc0063 = ((j5 >> 18) ^ (j5 ^ j3)) ^ (j3 >> 5);
        return j4;
    }
}