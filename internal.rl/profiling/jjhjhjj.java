package com.threatmetrix.internal.rl.profiling;

/* loaded from: classes8.dex */
public class jjhjhjj {
    public static boolean t00740074tttt = false;
    public static Object t0074t0074ttt = new Object();
    public static long t0074ttttt = -992423355508342716L;
    public static long tt0074tttt = 3640616323023173281L;
    public static long ttt0074ttt = 2;

    public static int q00710071qq0071q0071() {
        if (!t00740074tttt) {
            synchronized (t0074t0074ttt) {
                if (!t00740074tttt) {
                    for (long j2 = 0; j2 < 10; j2++) {
                        ttt0074ttt = qq0071qq0071q0071();
                    }
                    t00740074tttt = true;
                }
            }
        }
        return (int) ttt0074ttt;
    }

    public static long q0071qqq0071q0071(long j2, int i2) {
        return (j2 >> (64 - i2)) | (j2 << i2);
    }

    public static long qq0071qq0071q0071() {
        long j2 = t0074ttttt;
        long j3 = tt0074tttt;
        long j4 = j2 + j3;
        long j5 = j3 ^ j2;
        t0074ttttt = (q0071qqq0071q0071(j2, 55) ^ j5) ^ (j5 << 14);
        tt0074tttt = q0071qqq0071q0071(j5, 36);
        return j4;
    }
}