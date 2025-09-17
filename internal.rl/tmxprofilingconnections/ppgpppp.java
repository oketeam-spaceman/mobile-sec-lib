package com.threatmetrix.internal.rl.tmxprofilingconnections;

import com.threatmetrix.TrustDefender.RL.TMXProfilingConnectionsInterface;
import com.threatmetrix.internal.rl.tmxprofilingconnections.pggpppp;
import java.io.IOException;
import java.util.Map;
import javax.annotation.Nonnull;

/* loaded from: classes8.dex */
public class ppgpppp implements Runnable {
    public static int r0072007200720072r0072 = 2;
    public static int r0072r00720072r0072 = 0;
    public static int rr007200720072r0072 = 1;
    public static int rrr00720072r0072 = 9;
    private static final String sss0073ss0073;

    @Nonnull
    private final TMXProfilingConnectionsInterface.HttpMethod s00730073007300730073s;
    private final int s00730073sss0073;
    private final TMXProfilingConnectionsInterface.TMXCallback s0073ssss0073;

    @Nonnull
    private final ppggppp ss0073007300730073s;
    private final byte[] ss0073sss0073;

    @Nonnull
    private final String ssssss0073;

    static {
        try {
            throw null;
        } catch (Exception unused) {
            rrr00720072r0072 = rrrrr00720072();
            int i2 = 0;
            while (true) {
                try {
                    i2 /= 0;
                } catch (Exception unused2) {
                    rrr00720072r0072 = rrrrr00720072();
                    sss0073ss0073 = pggpppp.b0062b006200620062b(ppgpppp.class);
                    return;
                }
            }
        }
    }

    public ppgpppp(@Nonnull ppggppp ppggpppVar, @Nonnull TMXProfilingConnectionsInterface.HttpMethod httpMethod, @Nonnull String str, Map<String, String> map, byte[] bArr, int i2, TMXProfilingConnectionsInterface.TMXCallback tMXCallback) {
        this.ss0073007300730073s = ppggpppVar;
        if (map != null && !map.isEmpty()) {
            ppggpppVar.bbbbb00620062(map);
        }
        this.s00730073007300730073s = httpMethod;
        this.ss0073sss0073 = bArr;
        this.s0073ssss0073 = tMXCallback;
        this.ssssss0073 = str;
        this.s00730073sss0073 = i2 <= 0 ? 0 : i2;
    }

    private void b00620062bbbb(boolean z) {
        String str;
        char cRrrr0072rr;
        char cR0072007200720072rr;
        int iRrrr0072rr;
        long jNanoTime = System.nanoTime();
        String str2 = sss0073ss0073;
        String str3 = pppppgp.r00720072007200720072r(",-N \u0012 \u001d\u0013\u000e\u001e\b\u0012^C", (char) (ppgpgpp.rrr00720072rr() ^ 1310322611), (char) (ppgpgpp.rrr00720072rr() ^ 1310322491), (char) (ppgpgpp.rrr00720072rr() ^ 1310322458)) + this.ssssss0073;
        if (z) {
            str = "SGWV^OUO";
            cRrrr0072rr = (char) (pgppgpp.rrrr0072rr() ^ 326609947);
            cR0072007200720072rr = (char) (pgppgpp.rrrr0072rr() ^ 326609925);
            iRrrr0072rr = pppggpp.r0072007200720072rr() ^ (-1750979940);
        } else {
            str = "sucuxntn";
            cRrrr0072rr = (char) (pgppgpp.rrrr0072rr() ^ 326610115);
            cR0072007200720072rr = (char) (pppggpp.r0072007200720072rr() ^ (-1750979971));
            iRrrr0072rr = pgppgpp.rrrr0072rr() ^ 326610086;
        }
        pggpppp.pppgppp.b0062b0062bbb(str2, str3, pppppgp.r00720072007200720072r(str, cRrrr0072rr, cR0072007200720072rr, (char) iRrrr0072rr));
        int iBb00620062b00620062 = this.s00730073007300730073s == TMXProfilingConnectionsInterface.HttpMethod.GET ? this.ss0073007300730073s.bb00620062b00620062(this.ssssss0073) : this.s00730073007300730073s == TMXProfilingConnectionsInterface.HttpMethod.POST ? this.ss0073007300730073s.b0062b0062006200620062(this.ssssss0073, this.ss0073sss0073) : -1;
        long jNanoTime2 = (System.nanoTime() - jNanoTime) / 1000000;
        if (iBb00620062b00620062 < 0) {
            pggpppp.bbb0062bb0062(str2, pppppgp.r0072r007200720072r("4\u0004\u0018HO\u001a7Q&[&A\"\u001c|\u0018pO_<\u0002(\u0012:", (char) (pgppgpp.rrrr0072rr() ^ 326610152), (char) (ppgpgpp.rrr00720072rr() ^ 1310322462)) + this.ssssss0073 + pppppgp.r00720072007200720072r("\u0007_R^S\f", (char) (pgppgpp.rrrr0072rr() ^ 326610027), (char) (pggpgpp.rr007200720072rr() ^ (-658436395)), (char) (pppggpp.r0072007200720072rr() ^ (-1750979941))) + this.ss0073007300730073s.bb0062b006200620062().toString() + pppppgp.r0072r007200720072r("u@Fx", (char) (pppggpp.r0072007200720072rr() ^ (-1750979863)), (char) (pggpgpp.rr007200720072rr() ^ (-658436418))) + jNanoTime2 + pppppgp.r0072r007200720072r("I\b", (char) (pgppgpp.rrrr0072rr() ^ 326610047), (char) (ppgpgpp.rrr00720072rr() ^ 1310322462)));
            return;
        }
        StringBuilder sb = new StringBuilder();
        int iR0072007200720072rr = pppggpp.r0072007200720072rr() ^ (-1750979889);
        int i2 = rrr00720072r0072;
        if (((rr007200720072r0072 + i2) * i2) % r0072007200720072r0072 != r0072r00720072r0072) {
            rrr00720072r0072 = 81;
            r0072r00720072r0072 = rrrrr00720072();
        }
        sb.append(pppppgp.r0072r007200720072r("J<JG=8H6D\u0019}", (char) iR0072007200720072rr, (char) (pggpgpp.rr007200720072rr() ^ (-658436428))));
        sb.append(this.ss0073007300730073s.b00620062b006200620062());
        sb.append(pppppgp.r0072r007200720072r("b-3e", (char) (pggpgpp.rr007200720072rr() ^ (-658436484)), (char) (pggpgpp.rr007200720072rr() ^ (-658436417))));
        sb.append(jNanoTime2);
        sb.append(pppppgp.r00720072007200720072r("\u0016]", (char) (ppgpgpp.rrr00720072rr() ^ 1310322547), (char) (pppggpp.r0072007200720072rr() ^ (-1750980070)), (char) (pgppgpp.rrrr0072rr() ^ 326610083)));
        pggpppp.pppgppp.bbb0062bbb(str2, sb.toString());
    }

    public static int rrrrr00720072() {
        return 78;
    }

    @Override // java.lang.Runnable
    public void run() {
        TMXProfilingConnectionsInterface.TMXHttpResponseCode tMXHttpResponseCodeBb0062b006200620062 = this.ss0073007300730073s.bb0062b006200620062();
        int i2 = 0;
        while (i2 <= this.s00730073sss0073 && !tMXHttpResponseCodeBb0062b006200620062.succeeded() && tMXHttpResponseCodeBb0062b006200620062.getHttpResponseCode() != -6 && tMXHttpResponseCodeBb0062b006200620062.getHttpResponseCode() != -5) {
            b00620062bbbb(i2 != 0);
            i2++;
            tMXHttpResponseCodeBb0062b006200620062 = this.ss0073007300730073s.bb0062b006200620062();
            if (!tMXHttpResponseCodeBb0062b006200620062.succeeded()) {
                pggpppp.bbb0062bb0062(sss0073ss0073, pppppgp.r0072r007200720072r("DRSQU\u0004\r", (char) (ppgpgpp.rrr00720072rr() ^ 1310322667), (char) (pggpgpp.rr007200720072rr() ^ (-658436418))) + tMXHttpResponseCodeBb0062b006200620062.getHttpResponseCode() + pppppgp.r00720072007200720072r("6.\u0003\u0005r\u0007\t\b5\u0006\u00068\f\u007f\r\u0012\u0003\u0012\u0014@\u0016\u0012C", (char) (pppggpp.r0072007200720072rr() ^ (-1750979964)), (char) (pggpgpp.rr007200720072rr() ^ (-658436526)), (char) (ppgpgpp.rrr00720072rr() ^ 1310322460)) + this.ssssss0073);
            }
        }
        try {
            try {
                if (this.s0073ssss0073 != null) {
                    this.s0073ssss0073.onComplete(tMXHttpResponseCodeBb0062b006200620062, tMXHttpResponseCodeBb0062b006200620062.getHttpResponseCode() == 200 ? this.ss0073007300730073s.b0062bb006200620062() : null);
                }
            } catch (IOException unused) {
                String str = sss0073ss0073;
                StringBuilder sb = new StringBuilder();
                sb.append(pppppgp.r00720072007200720072r("LSJ~jmy~t{{.7", (char) (ppgpgpp.rrr00720072rr() ^ 1310322592), (char) (pppggpp.r0072007200720072rr() ^ (-1750979887)), (char) (pggpgpp.rr007200720072rr() ^ (-658436423))));
                sb.append(tMXHttpResponseCodeBb0062b006200620062.toString());
                int iRrr00720072rr = ppgpgpp.rrr00720072rr() ^ 1310322687;
                int i3 = rrr00720072r0072;
                if (((rr007200720072r0072 + i3) * i3) % r0072007200720072r0072 != r0072r00720072r0072) {
                    rrr00720072r0072 = rrrrr00720072();
                    r0072r00720072r0072 = 37;
                }
                sb.append(pppppgp.r00720072007200720072r("@6\t\tt\u0007\u0007\u0004/}{,}oz}lyy$wq!", (char) iRrr00720072rr, (char) (pppggpp.r0072007200720072rr() ^ (-1750979865)), (char) (pppggpp.r0072007200720072rr() ^ (-1750979942))));
                sb.append(this.ss0073007300730073s.bbbb006200620062());
                pggpppp.bb0062b00620062b(str, sb.toString());
            }
            this.ss0073007300730073s.bbb0062b00620062();
        } catch (Throwable th) {
            this.ss0073007300730073s.bbb0062b00620062();
            throw th;
        }
    }
}