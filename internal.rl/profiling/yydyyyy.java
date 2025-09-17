package com.threatmetrix.internal.rl.profiling;

import java.util.HashMap;

/* loaded from: classes8.dex */
public class yydyyyy {
    public static int q00710071qqq00710071 = 2;
    public static int q0071qqqq00710071 = 0;
    public static int qq0071qqq00710071 = 1;
    public static int qqqqqq00710071 = 30;
    private final HashMap<String, String> pppp0070p0070 = new HashMap<>();

    public static int q0071q0071qq00710071() {
        return 0;
    }

    public static int qqq0071qq00710071() {
        return 30;
    }

    public void t0074t007400740074t(String str, String str2) {
        this.pppp0070p0070.put(str, str2);
        if (((qqq0071qq00710071() + qq0071qqq00710071) * qqq0071qq00710071()) % q00710071qqq00710071 != q0071q0071qq00710071()) {
            qqqqqq00710071 = 18;
            q0071qqqq00710071 = 88;
            if ((18 * (qq0071qqq00710071 + 18)) % q00710071qqq00710071 != 0) {
                qqqqqq00710071 = 31;
                q0071qqqq00710071 = 52;
            }
        }
    }

    public HashMap<String, String> tt0074007400740074t() {
        HashMap<String, String> map = this.pppp0070p0070;
        int i2 = qqqqqq00710071;
        if (((qq0071qqq00710071 + i2) * i2) % q00710071qqq00710071 != q0071qqqq00710071) {
            qqqqqq00710071 = qqq0071qq00710071();
            q0071qqqq00710071 = 43;
        }
        return map;
    }
}