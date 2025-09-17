package com.threatmetrix.internal.rl.profiling;

/* loaded from: classes8.dex */
public class jhhjhjj {
    public static long t0074007400740074tt = -7802124622837493311L;
    public static long t007400740074t0074t = 16;
    public static long t007400740074ttt = 2200297278429750731L;
    public static long t00740074t0074tt = -1216422938241209641L;
    public static long t00740074tt0074t = -6437854812440433287L;
    public static long t0074t00740074tt = -2922246921815168633L;
    public static long t0074t0074t0074t = 1912639852345946662L;
    public static Object t0074tt00740074t = new Object();
    public static long t0074tt0074tt = -3809210411024978452L;
    public static long t0074ttt0074t = -7741100768514212911L;
    public static long tt007400740074tt = -6005755054246726122L;
    public static boolean tt00740074t0074t = false;
    public static long tt00740074ttt = 8121223348815597229L;
    public static long tt0074t0074tt = -4280309829754001614L;
    public static long tt0074tt0074t = 8912635688007471216L;
    public static long ttt00740074tt = -329165571067305045L;
    public static long ttt0074t0074t = 1539921741867280928L;
    public static int tttt00740074t = 0;
    public static long tttt0074tt = 3113384696573377749L;
    public static long ttttt0074t = 421428346490960329L;

    public static long q007100710071q0071q0071() {
        long jQ0071q0071q0071q0071 = q0071q0071q0071q0071(tttt00740074t);
        int i2 = (tttt00740074t + 1) & 15;
        tttt00740074t = i2;
        long jQ0071q0071q0071q00712 = q0071q0071q0071q0071(i2);
        long j2 = jQ0071q0071q0071q00712 ^ (jQ0071q0071q0071q00712 << 31);
        long j3 = j2 ^ jQ0071q0071q0071q0071;
        qqq0071q0071q0071(tttt00740074t, (jQ0071q0071q0071q0071 >> 30) ^ ((j2 >> 11) ^ j3));
        return q0071q0071q0071q0071(tttt00740074t) * 1181783497276652981L;
    }

    public static long q0071q0071q0071q0071(int i2) {
        switch (i2) {
            case 0:
                return tt00740074ttt;
            case 1:
                return t007400740074ttt;
            case 2:
                return tttt0074tt;
            case 3:
                return t0074tt0074tt;
            case 4:
                return tt0074t0074tt;
            case 5:
                return t00740074t0074tt;
            case 6:
                return ttt00740074tt;
            case 7:
                return t0074t00740074tt;
            case 8:
                return tt007400740074tt;
            case 9:
                return t0074007400740074tt;
            case 10:
                return ttttt0074t;
            case 11:
                return t0074ttt0074t;
            case 12:
                return tt0074tt0074t;
            case 13:
                return t00740074tt0074t;
            case 14:
                return ttt0074t0074t;
            case 15:
                return t0074t0074t0074t;
            default:
                return 0L;
        }
    }

    public static int qq00710071q0071q0071() {
        if (!tt00740074t0074t) {
            synchronized (t0074tt00740074t) {
                if (!tt00740074t0074t) {
                    for (long j2 = 0; j2 < 10; j2++) {
                        t007400740074t0074t = q007100710071q0071q0071();
                    }
                    tt00740074t0074t = true;
                }
            }
        }
        return (int) t007400740074t0074t;
    }

    public static void qqq0071q0071q0071(int i2, long j2) {
        switch (i2) {
            case 0:
                tt00740074ttt = j2;
                break;
            case 1:
                t007400740074ttt = j2;
                break;
            case 2:
                tttt0074tt = j2;
                break;
            case 3:
                t0074tt0074tt = j2;
                break;
            case 4:
                tt0074t0074tt = j2;
                break;
            case 5:
                t00740074t0074tt = j2;
                break;
            case 6:
                ttt00740074tt = j2;
                break;
            case 7:
                t0074t00740074tt = j2;
                break;
            case 8:
                tt007400740074tt = j2;
                break;
            case 9:
                t0074007400740074tt = j2;
                break;
            case 10:
                ttttt0074t = j2;
                break;
            case 11:
                t0074ttt0074t = j2;
                break;
            case 12:
                tt0074tt0074t = j2;
                break;
            case 13:
                t00740074tt0074t = j2;
                break;
            case 14:
                ttt0074t0074t = j2;
                break;
            case 15:
                t0074t0074t0074t = j2;
                break;
        }
    }
}