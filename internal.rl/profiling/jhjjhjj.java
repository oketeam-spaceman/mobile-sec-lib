package com.threatmetrix.internal.rl.profiling;

/* loaded from: classes8.dex */
public class jhjjhjj {
    public static long b00620062b006200620062 = -1711442881292743202L;
    public static long b0062b0062006200620062 = 1;
    public static Object bb00620062006200620062 = new Object();
    public static boolean bbb0062006200620062;

    public static long q0071007100710071qq0071() {
        long j2 = b00620062b006200620062 - 7046029254386353131L;
        b00620062b006200620062 = j2;
        long j3 = (j2 ^ (j2 >> 30)) * (-4658895280553007687L);
        long j4 = (j3 ^ (j3 >> 27)) * (-7723592293110705685L);
        return j4 ^ (j4 >> 31);
    }

    public static int qqqqq0071q0071() {
        if (!bbb0062006200620062) {
            synchronized (bb00620062006200620062) {
                if (!bbb0062006200620062) {
                    for (long j2 = 0; j2 < 10; j2++) {
                        b0062b0062006200620062 = q0071007100710071qq0071();
                    }
                    bbb0062006200620062 = true;
                }
            }
        }
        return (int) b0062b0062006200620062;
    }
}