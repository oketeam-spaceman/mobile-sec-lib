package com.threatmetrix.internal.rl.profiling;

/* loaded from: classes8.dex */
public abstract class jhhhjjj {
    public static final jhhhjjj b00620062bb00620062;
    public static final jhhhjjj b0062b0062b00620062;
    public static final jhhhjjj bbb0062b00620062;
    public static int n006Enn006Ennn = 1;
    public static int nn006En006Ennn = 2;
    public static int nnn006E006Ennn = 0;
    public static int nnnn006Ennn = 80;

    static {
        vvvwwvw vvvwwvwVar = new vvvwwvw();
        int i2 = nnnn006Ennn;
        if (((n006Enn006Ennn + i2) * i2) % nn006En006Ennn != nnn006E006Ennn) {
            int iN006E006En006Ennn = n006E006En006Ennn();
            nnnn006Ennn = iN006E006En006Ennn;
            nnn006E006Ennn = 40;
            if ((iN006E006En006Ennn * (n006Enn006Ennn + iN006E006En006Ennn)) % nn006En006Ennn != 0) {
                nnnn006Ennn = 64;
                nnn006E006Ennn = n006E006En006Ennn();
            }
        }
        b00620062bb00620062 = vvvwwvwVar;
        bbb0062b00620062 = new vwwvwvw();
        b0062b0062b00620062 = new jjhhjjj();
    }

    public static int n006E006En006Ennn() {
        return 85;
    }

    public static jhhhjjj qqq00710071qq0071(int i2) {
        if (i2 == 0) {
            return bbb0062b00620062;
        }
        if ((63488 & i2) != 0) {
            return b0062b0062b00620062;
        }
        int i3 = nnnn006Ennn;
        if ((i3 * (n006Enn006Ennn + i3)) % nn006En006Ennn != 0) {
            nnnn006Ennn = n006E006En006Ennn();
            n006Enn006Ennn = 22;
        }
        int i4 = nnnn006Ennn;
        if (((n006Enn006Ennn + i4) * i4) % nn006En006Ennn != nnn006E006Ennn) {
            nnnn006Ennn = n006E006En006Ennn();
            nnn006E006Ennn = n006E006En006Ennn();
        }
        return (i2 & 1920) != 0 ? bbb0062b00620062 : b00620062bb00620062;
    }

    public abstract boolean q007100710071007100710071q(int i2);

    public abstract int q0071q0071007100710071q();

    public abstract int qq00710071007100710071q(int i2);

    public abstract int qqq0071007100710071q(int i2);
}