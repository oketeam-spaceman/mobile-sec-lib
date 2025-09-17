package com.threatmetrix.internal.rl.profiling;

import java.util.HashMap;

/* loaded from: classes8.dex */
public class yddyyyy {
    public static int q007100710071qq00710071 = 0;
    public static int q0071qq0071q00710071 = 2;
    public static int qq00710071qq00710071 = 86;
    public static int qqqq0071q00710071 = 1;
    private final HashMap<String, yydyyyy> p0070pp0070p0070 = new HashMap<>();

    public static int q00710071q0071q00710071() {
        return 0;
    }

    public static int q0071q00710071q00710071() {
        return 1;
    }

    public static int qq0071q0071q00710071() {
        return 37;
    }

    public static int qqq00710071q00710071() {
        return 2;
    }

    public yydyyyy t00740074007400740074t(String str) {
        int i2 = qq00710071qq00710071;
        int i3 = qqqq0071q00710071;
        if (((i2 + i3) * i2) % q0071qq0071q00710071 != q007100710071qq00710071) {
            if (((i3 + i2) * i2) % qqq00710071q00710071() != q00710071q0071q00710071()) {
                qq00710071qq00710071 = qq0071q0071q00710071();
                q007100710071qq00710071 = 73;
            }
            qq00710071qq00710071 = 32;
            q007100710071qq00710071 = qq0071q0071q00710071();
        }
        return this.p0070pp0070p0070.get(str);
    }

    public void t0074tttt0074(String str, String str2, String str3) {
        if (!this.p0070pp0070p0070.containsKey(str)) {
            yydyyyy yydyyyyVar = new yydyyyy();
            yydyyyyVar.t0074t007400740074t(str2, str3);
            this.p0070pp0070p0070.put(str, yydyyyyVar);
            return;
        }
        yydyyyy yydyyyyVar2 = this.p0070pp0070p0070.get(str);
        int i2 = qq00710071qq00710071;
        if (((qqqq0071q00710071 + i2) * i2) % q0071qq0071q00710071 != q007100710071qq00710071) {
            qq00710071qq00710071 = 51;
            q007100710071qq00710071 = qq0071q0071q00710071();
        }
        yydyyyyVar2.t0074t007400740074t(str2, str3);
        int i3 = qq00710071qq00710071;
        if (((qqqq0071q00710071 + i3) * i3) % q0071qq0071q00710071 != q007100710071qq00710071) {
            qq00710071qq00710071 = 36;
            q007100710071qq00710071 = qq0071q0071q00710071();
        }
    }

    public HashMap<String, yydyyyy> tttttt0074() {
        HashMap<String, yydyyyy> map = this.p0070pp0070p0070;
        int i2 = qq00710071qq00710071;
        if ((i2 * (q0071q00710071q00710071() + i2)) % q0071qq0071q00710071 != 0) {
            qq00710071qq00710071 = 27;
            q007100710071qq00710071 = qq0071q0071q00710071();
            if (((qq0071q0071q00710071() + qqqq0071q00710071) * qq0071q0071q00710071()) % q0071qq0071q00710071 != q007100710071qq00710071) {
                qq00710071qq00710071 = 60;
                q007100710071qq00710071 = 50;
            }
        }
        return map;
    }
}