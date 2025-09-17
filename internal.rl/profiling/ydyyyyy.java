package com.threatmetrix.internal.rl.profiling;

/* loaded from: classes8.dex */
public class ydyyyyy {
    private static final yddyyyy p007000700070pp0070 = new yddyyyy();
    public static int q0071q007100710071q0071 = 0;
    public static int q0071qq00710071q0071 = 1;
    public static int qq0071q00710071q0071 = 2;
    public static int qqqq00710071q0071 = 58;

    static {
        if (((q00710071q00710071q0071() + q0071qq00710071q0071) * q00710071q00710071q0071()) % qq0071q00710071q0071 != q00710071007100710071q0071()) {
            int i2 = qqqq00710071q0071;
            if ((i2 * (q0071qq00710071q0071 + i2)) % qq0071q00710071q0071 != 0) {
                qqqq00710071q0071 = 53;
                q0071q007100710071q0071 = 52;
            }
            qqqq00710071q0071 = 91;
            q0071q007100710071q0071 = q00710071q00710071q0071();
        }
    }

    public static int q00710071007100710071q0071() {
        return 0;
    }

    public static int q00710071q00710071q0071() {
        return 18;
    }

    public static int qq0071007100710071q0071() {
        return 2;
    }

    public static int qqq007100710071q0071() {
        return 1;
    }

    public static String t00740074t00740074t(String str, int i2, int i3, int i4) {
        char c2 = (char) i2;
        if (i3 != -1) {
            return vvwwwvw.qq0071q0071qq0071(str, c2, (char) i3, (char) i4);
        }
        String strQqqq0071qq0071 = vvwwwvw.qqqq0071qq0071(str, c2, (char) i4);
        int i5 = qqqq00710071q0071;
        if (((q0071qq00710071q0071 + i5) * i5) % qq0071007100710071q0071() == q0071q007100710071q0071) {
            return strQqqq0071qq0071;
        }
        int i6 = qqqq00710071q0071;
        if (((q0071qq00710071q0071 + i6) * i6) % qq0071q00710071q0071 != q00710071007100710071q0071()) {
            qqqq00710071q0071 = q00710071q00710071q0071();
            q0071q007100710071q0071 = q00710071q00710071q0071();
        }
        qqqq00710071q0071 = q00710071q00710071q0071();
        q0071q007100710071q0071 = q00710071q00710071q0071();
        return strQqqq0071qq0071;
    }

    private static void tt0074t00740074t(String str, String str2, String str3) {
        p007000700070pp0070.t0074tttt0074(str, str2, str3);
    }

    public static <T extends Enum<T>> T ttt007400740074t(Class<T> cls, String str) {
        try {
            return (T) Enum.valueOf(cls, str);
        } catch (IllegalArgumentException e2) {
            yydyyyy yydyyyyVarT00740074007400740074t = p007000700070pp0070.t00740074007400740074t(cls.getName());
            int i2 = qqqq00710071q0071;
            int i3 = i2 * (q0071qq00710071q0071 + i2);
            int i4 = qq0071q00710071q0071;
            int i5 = qqqq00710071q0071;
            if ((i5 * (q0071qq00710071q0071 + i5)) % qq0071q00710071q0071 != 0) {
                qqqq00710071q0071 = 19;
                q0071q007100710071q0071 = q00710071q00710071q0071();
            }
            if (i3 % i4 != 0) {
                qqqq00710071q0071 = q00710071q00710071q0071();
                q0071q007100710071q0071 = 67;
            }
            String str2 = yydyyyyVarT00740074007400740074t.tt0074007400740074t().get(str);
            if (str2 != null) {
                return (T) Enum.valueOf(cls, str2);
            }
            throw e2;
        }
    }
}