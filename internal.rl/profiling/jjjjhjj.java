package com.threatmetrix.internal.rl.profiling;

/* loaded from: classes8.dex */
public class jjjjhjj {
    public static long b006200620062b00620062 = 3917234435900489178L;
    public static long b0062bb006200620062 = 2;
    public static long bb00620062b00620062 = 1819757963213962346L;
    public static Object bb0062b006200620062 = new Object();
    public static boolean bbbb006200620062;

    public static int q0071q00710071qq0071() {
        if (!bbbb006200620062) {
            synchronized (bb0062b006200620062) {
                if (!bbbb006200620062) {
                    for (long j2 = 0; j2 < 10; j2++) {
                        b0062bb006200620062 = qq007100710071qq0071();
                    }
                    bbbb006200620062 = true;
                }
            }
        }
        return (int) b0062bb006200620062;
    }

    public static long qq007100710071qq0071() {
        long j2 = bb00620062b00620062;
        long j3 = b006200620062b00620062;
        long j4 = j3 + j2;
        bb00620062b00620062 = j3;
        long j5 = j2 ^ (j2 << 23);
        b006200620062b00620062 = ((j5 >> 18) ^ (j5 ^ j3)) ^ (j3 >> 5);
        return j4;
    }
}