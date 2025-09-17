package com.threatmetrix.internal.rl.tmxprofilingconnections;

/* loaded from: classes8.dex */
public class pggpgpp {
    public static long c00630063006300630063c = 1;
    public static long c0063c006300630063c = -3786962711981074773L;
    public static boolean cc0063006300630063c = false;
    public static Object cccccc0063 = new Object();
    public static int g00670067gggg = 0;
    public static int g0067g0067ggg = 2;
    public static int gg0067gggg = 56;
    public static int ggg0067ggg = 1;

    public static int gg00670067ggg() {
        return 33;
    }

    public static long r0072r00720072rr() {
        long j2 = c0063c006300630063c - 7046029254386353131L;
        c0063c006300630063c = j2;
        long j3 = (j2 ^ (j2 >> 30)) * (-4658895280553007687L);
        long j4 = (j3 ^ (j3 >> 27)) * (-7723592293110705685L);
        return j4 ^ (j4 >> 31);
    }

    public static int rr007200720072rr() {
        if (!cc0063006300630063c) {
            synchronized (cccccc0063) {
                if (!cc0063006300630063c) {
                    for (long j2 = 0; j2 < 10; j2++) {
                        c00630063006300630063c = r0072r00720072rr();
                    }
                    cc0063006300630063c = true;
                }
            }
        }
        return (int) c00630063006300630063c;
    }
}