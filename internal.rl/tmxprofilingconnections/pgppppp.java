package com.threatmetrix.internal.rl.tmxprofilingconnections;

import com.threatmetrix.internal.rl.tmxprofilingconnections.pggpppp;
import java.net.InetAddress;
import java.net.UnknownHostException;

/* loaded from: classes8.dex */
public class pgppppp implements Runnable {
    public static int r007200720072rr0072 = 0;
    public static int r0072rr0072r0072 = 2;
    public static int rr00720072rr0072 = 5;
    public static int rrrr0072r0072 = 1;
    private static final String s0073s007300730073s;
    private final String sss007300730073s;

    static {
        String strB0062b006200620062b = pggpppp.b0062b006200620062b(pgppppp.class);
        int i2 = rr00720072rr0072;
        if ((i2 * (rrrr0072r0072 + i2)) % rr0072r0072r0072() != 0) {
            rr00720072rr0072 = 44;
            r007200720072rr0072 = r00720072r0072r0072();
        }
        s0073s007300730073s = strB0062b006200620062b;
    }

    public pgppppp(String str) {
        this.sss007300730073s = str;
    }

    public static int r00720072r0072r0072() {
        return 9;
    }

    public static int rr0072r0072r0072() {
        return 2;
    }

    @Override // java.lang.Runnable
    public void run() throws UnknownHostException {
        try {
            String str = s0073s007300730073s;
            pggpppp.pppgppp.b0062b00620062bb(str, pppppgp.r0072r007200720072r("Pr`rukqk%JU[)vz{x\u0004\u007f", (char) (ppgpgpp.rrr00720072rr() ^ 1310322661), (char) (ppgpgpp.rrr00720072rr() ^ 1310322459)));
            InetAddress byName = InetAddress.getByName(this.sss007300730073s);
            StringBuilder sb = new StringBuilder();
            sb.append(pppppgp.r00720072007200720072r("\r\u0016\u001ae&('4&32]", (char) (pppggpp.r0072007200720072rr() ^ (-1750980075)), (char) (ppgpgpp.rrr00720072rr() ^ 1310322510), (char) (pppggpp.r0072007200720072rr() ^ (-1750979943))));
            sb.append(byName);
            int i2 = rr00720072rr0072;
            if (((rrrr0072r0072 + i2) * i2) % r0072rr0072r0072 != r007200720072rr0072) {
                rr00720072rr0072 = 67;
                r007200720072rr0072 = 67;
            }
            sb.append(pppppgp.r00720072007200720072r(" H`\u0004\u000f4V\u001d698L\u001fd~4\u0004", (char) (pgppgpp.rrrr0072rr() ^ 326610011), (char) (pgppgpp.rrrr0072rr() ^ 326610093), (char) (pggpgpp.rr007200720072rr() ^ (-658436419))));
            pggpppp.pppgppp.bbb0062bbb(str, sb.toString());
        } catch (UnknownHostException unused) {
            pggpppp.pppgppp.b0062b00620062bb(s0073s007300730073s, pppppgp.r00720072007200720072r("hY9\u001fi 1;\u0017a6F\u001fogH}", (char) (ppgpgpp.rrr00720072rr() ^ 1310322677), (char) (pgppgpp.rrrr0072rr() ^ 326610012), (char) (pgppgpp.rrrr0072rr() ^ 326610083)));
        }
    }
}