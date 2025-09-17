package com.threatmetrix.internal.rl.tmxprofilingconnections;

/* loaded from: classes8.dex */
public class pgppgpp {
    public static long c0063006300630063cc = 0;
    public static Object c006300630063c0063c = null;
    public static long c006300630063ccc = 3;
    public static long c00630063c0063cc = 7;
    public static long c00630063cc0063c = 0;
    public static long c0063c00630063cc = 0;
    public static long c0063c0063c0063c = 0;
    public static long c0063c0063ccc = 1;
    public static long c0063cc0063cc = 5;
    public static long c0063ccc0063c = 0;
    public static long cc006300630063cc = 0;
    public static int cc00630063c0063c = 0;
    public static long cc00630063ccc = 2;
    public static long cc0063c0063cc = 6;
    public static long cc0063cc0063c = 0;
    public static long ccc00630063cc = 0;
    public static boolean ccc0063c0063c = false;
    public static long ccc0063ccc = 0;
    public static long cccc0063cc = 4;
    public static long ccccc0063c = 0;
    public static int j006A006A006Aj006A006A = 1;
    public static int j006Aj006Aj006A006A = 49;
    public static int jj006Aj006A006A006A = 0;
    public static int jjjj006A006A006A = 2;

    static {
        int i2 = j006Aj006Aj006A006A;
        if (((j006A006A006Aj006A006A + i2) * i2) % jjjj006A006A006A != jj006A006Aj006A006A()) {
            j006Aj006Aj006A006A = j006Ajj006A006A006A();
            jj006Aj006A006A006A = 2;
        }
        ccc00630063cc = 8L;
        c0063c00630063cc = 9L;
        cc006300630063cc = 10L;
        c0063006300630063cc = 11L;
        ccccc0063c = 12L;
        c0063ccc0063c = 13L;
        cc0063cc0063c = 14L;
        c00630063cc0063c = 15L;
        ccc0063c0063c = false;
        c0063c0063c0063c = 16L;
        cc00630063c0063c = 0;
        c006300630063c0063c = new Object();
        ccc0063ccc = -7357897664172705808L;
        c0063c0063ccc = -4890182207582853964L;
        cc00630063ccc = -5926195242205477974L;
        c006300630063ccc = 4004266000900822445L;
        cccc0063cc = -8593139702517319442L;
        c0063cc0063cc = 8168856476002558228L;
        cc0063c0063cc = -7932214359089920172L;
        c00630063c0063cc = 840149449299954863L;
        ccc00630063cc = -6811151255680252421L;
        c0063c00630063cc = -8733085869495891862L;
        cc006300630063cc = 7755470063809601180L;
        c0063006300630063cc = 3049161930928169357L;
        ccccc0063c = 3198662146746389980L;
        c0063ccc0063c = -5299154352739617487L;
        cc0063cc0063c = -7799679035128904480L;
        c00630063cc0063c = -7184333465723726352L;
    }

    public static int j006Ajj006A006A006A() {
        return 79;
    }

    public static int jj006A006Aj006A006A() {
        return 0;
    }

    public static long r007200720072rrr(int i2) {
        switch (i2) {
            case 0:
                return ccc0063ccc;
            case 1:
                return c0063c0063ccc;
            case 2:
                return cc00630063ccc;
            case 3:
                return c006300630063ccc;
            case 4:
                long j2 = cccc0063cc;
                int i3 = j006Aj006Aj006A006A;
                if (((j006A006A006Aj006A006A + i3) * i3) % jjjj006A006A006A != jj006A006Aj006A006A()) {
                    j006Aj006Aj006A006A = j006Ajj006A006A006A();
                    j006A006A006Aj006A006A = 1;
                }
                return j2;
            case 5:
                return c0063cc0063cc;
            case 6:
                return cc0063c0063cc;
            case 7:
                return c00630063c0063cc;
            case 8:
                return ccc00630063cc;
            case 9:
                return c0063c00630063cc;
            case 10:
                return cc006300630063cc;
            case 11:
                return c0063006300630063cc;
            case 12:
                return ccccc0063c;
            case 13:
                return c0063ccc0063c;
            case 14:
                return cc0063cc0063c;
            case 15:
                return c00630063cc0063c;
            default:
                return 0L;
        }
    }

    public static long r0072rr0072rr() {
        long jR007200720072rrr = r007200720072rrr(cc00630063c0063c);
        int i2 = (cc00630063c0063c + 1) & 15;
        cc00630063c0063c = i2;
        long jR007200720072rrr2 = r007200720072rrr(i2);
        long j2 = jR007200720072rrr2 ^ (jR007200720072rrr2 << 31);
        int i3 = j006Aj006Aj006A006A;
        if (((j006A006A006Aj006A006A + i3) * i3) % jjjj006A006A006A != jj006Aj006A006A006A) {
            j006Aj006Aj006A006A = 10;
            jj006Aj006A006A006A = j006Ajj006A006A006A();
        }
        long j3 = j2 ^ jR007200720072rrr;
        rr00720072rrr(cc00630063c0063c, (jR007200720072rrr >> 30) ^ ((j2 >> 11) ^ j3));
        return r007200720072rrr(cc00630063c0063c) * 1181783497276652981L;
    }

    public static void rr00720072rrr(int i2, long j2) {
        switch (i2) {
            case 0:
                ccc0063ccc = j2;
                break;
            case 1:
                c0063c0063ccc = j2;
                break;
            case 2:
                cc00630063ccc = j2;
                break;
            case 3:
                c006300630063ccc = j2;
                break;
            case 4:
                cccc0063cc = j2;
                break;
            case 5:
                c0063cc0063cc = j2;
                break;
            case 6:
                cc0063c0063cc = j2;
                break;
            case 7:
                c00630063c0063cc = j2;
                break;
            case 8:
                ccc00630063cc = j2;
                break;
            case 9:
                c0063c00630063cc = j2;
                break;
            case 10:
                cc006300630063cc = j2;
                break;
            case 11:
                c0063006300630063cc = j2;
                break;
            case 12:
                ccccc0063c = j2;
                int i3 = j006Aj006Aj006A006A;
                if ((i3 * (j006A006A006Aj006A006A + i3)) % jjjj006A006A006A != 0) {
                    j006Aj006Aj006A006A = 99;
                    j006A006A006Aj006A006A = j006Ajj006A006A006A();
                    break;
                }
                break;
            case 13:
                c0063ccc0063c = j2;
                break;
            case 14:
                cc0063cc0063c = j2;
                break;
            case 15:
                c00630063cc0063c = j2;
                break;
        }
    }

    public static int rrrr0072rr() {
        if (!ccc0063c0063c) {
            synchronized (c006300630063c0063c) {
                if (!ccc0063c0063c) {
                    for (long j2 = 0; j2 < 10; j2++) {
                        c0063c0063c0063c = r0072rr0072rr();
                    }
                    ccc0063c0063c = true;
                }
            }
        }
        return (int) c0063c0063c0063c;
    }
}