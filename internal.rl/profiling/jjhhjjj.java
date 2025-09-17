package com.threatmetrix.internal.rl.profiling;

/* loaded from: classes8.dex */
public final class jjhhjjj extends jhhhjjj {
    private static final int b0062bbb00620062 = 65536;
    private static final int bb0062bb00620062 = 63488;
    private static final int bbbbb00620062 = 2048;
    public static int hh006800680068006800680068 = 27;
    public static int n006Ennnnnn = 1;
    public static int nn006Ennnnn = 2;
    public static int nnn006Ennnn;

    public static int n006E006E006Ennnn() {
        return 2;
    }

    public static int n006E006Ennnnn() {
        return 76;
    }

    public static int n006En006Ennnn() {
        return 1;
    }

    public static int nn006E006Ennnn() {
        return 0;
    }

    private static int q00710071q0071qq0071(int i2, int i3) {
        int i4 = i2 % i3;
        int i5 = hh006800680068006800680068;
        if ((i5 * (n006Ennnnnn + i5)) % nn006Ennnnn != 0) {
            hh006800680068006800680068 = n006E006Ennnnn();
            n006Ennnnnn = 19;
        }
        if (i4 < 0) {
            return i4 + i3;
        }
        int i6 = hh006800680068006800680068;
        if (((n006Ennnnnn + i6) * i6) % nn006Ennnnn == nnn006Ennnn) {
            return i4;
        }
        hh006800680068006800680068 = n006E006Ennnnn();
        nnn006Ennnn = n006E006Ennnnn();
        return i4;
    }

    @Override // com.threatmetrix.internal.rl.profiling.jhhhjjj
    public boolean q007100710071007100710071q(int i2) {
        if (((hh006800680068006800680068 + n006En006Ennnn()) * hh006800680068006800680068) % nn006Ennnnn != nnn006Ennnn) {
            hh006800680068006800680068 = n006E006Ennnnn();
            nnn006Ennnn = 86;
        }
        int i3 = hh006800680068006800680068;
        if (((n006Ennnnnn + i3) * i3) % nn006Ennnnn != nnn006Ennnn) {
            hh006800680068006800680068 = n006E006Ennnnn();
            nnn006Ennnn = n006E006Ennnnn();
        }
        return i2 >= 2048 && i2 < 65536;
    }

    @Override // com.threatmetrix.internal.rl.profiling.jhhhjjj
    public int q0071q0071007100710071q() {
        int i2 = hh006800680068006800680068;
        if (((n006Ennnnnn + i2) * i2) % nn006Ennnnn == nnn006Ennnn) {
            return bb0062bb00620062;
        }
        hh006800680068006800680068 = n006E006Ennnnn();
        nnn006Ennnn = n006E006Ennnnn();
        if (((hh006800680068006800680068 + n006En006Ennnn()) * hh006800680068006800680068) % nn006Ennnnn == nnn006Ennnn) {
            return bb0062bb00620062;
        }
        hh006800680068006800680068 = 0;
        nnn006Ennnn = 14;
        return bb0062bb00620062;
    }

    @Override // com.threatmetrix.internal.rl.profiling.jhhhjjj
    public int qq00710071007100710071q(int i2) {
        int i3 = hh006800680068006800680068;
        if ((i3 * (n006Ennnnnn + i3)) % nn006Ennnnn != 0) {
            hh006800680068006800680068 = n006E006Ennnnn();
            nnn006Ennnn = 55;
        }
        int i4 = i2 - 2048;
        int i5 = hh006800680068006800680068;
        if (((n006Ennnnnn + i5) * i5) % nn006Ennnnn != nn006E006Ennnn()) {
            hh006800680068006800680068 = n006E006Ennnnn();
            nnn006Ennnn = n006E006Ennnnn();
        }
        return i4;
    }

    @Override // com.threatmetrix.internal.rl.profiling.jhhhjjj
    public int qqq0071007100710071q(int i2) {
        int i3 = hh006800680068006800680068;
        if (((n006Ennnnnn + i3) * i3) % nn006Ennnnn != nnn006Ennnn) {
            hh006800680068006800680068 = n006E006Ennnnn();
            nnn006Ennnn = n006E006Ennnnn();
        }
        return q00710071q0071qq0071(i2, bb0062bb00620062) + 2048;
    }
}