package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.nnnnnen;
import com.threatmetrix.internal.rl.profiling.ydyyyyd;
import java.util.Map;
import javax.annotation.Nonnull;

/* loaded from: classes8.dex */
public class nnennen extends ydyyyyd {
    private static final int a0061aa006100610061 = 2;
    private static final int aa0061a006100610061 = 4;
    private static final int aaaa006100610061 = 1;
    public int e0065eeeee;
    private static final String a0061a0061006100610061 = "SHENASE_S";
    private static final String a00610061a006100610061 = "SHENASE_D";
    private static final String aaa0061006100610061 = "SHENASE_H";
    private static final String aa00610061006100610061 = "SHENASE_A";
    private static final String a006100610061a00610061 = nnnnnen.yy0079y0079y0079(nnennen.class);

    public nnennen(long j2, boolean z, boolean z2) {
        super(j2, z, z2);
    }

    private int yy00790079y00790079(@Nonnull ydydyyd ydydyydVar, String str, String str2, String str3) {
        int i2;
        String strD0064d0064d0064d = nnnennn.d0064d0064d0064d();
        if (strD0064d0064d0064d != null) {
            nnnnnen.nennnen.y00790079yy0079y(a006100610061a00610061, "Hooking application detected " + strD0064d0064d0064d);
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (!neeenen.oo006Fooo006F().o006F006F006F006Fo006F() && neeenen.oo006Fooo006F().ooooo006F006F()) {
            i2 |= 2;
        }
        if (nenenee.r00720072rr00720072(str2) && new nennnnn(ydydyydVar, str, "SHENASE_A", str2, null, false).d0064dd0064dd(ydydyydVar)) {
            i2 |= 4;
        }
        return new nennnnn(ydydyydVar, str, "SHENASE_D", str3, vwvwvvv.k006Bkkkkk006B(ydydyydVar), true).d0064dd0064dd(ydydyydVar) ? i2 | 4 : i2;
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public ydyyyyd.yydyyyd t00740074ttt0074() {
        return ydyyyyd.yydyyyd.COLLECTOR_TYPE_MALICIOUS_APPS;
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void tt0074ttt0074(yddyyyd yddyyydVar, Map<String, String> map) throws InterruptedException {
        if (yddyyydVar.g0067ggg0067g() == null || yddyyydVar.g0067g0067g0067g() == null || map == null || this.e0065eeeee != 0) {
            return;
        }
        this.e0065eeeee = yy00790079y00790079(yddyyydVar.g0067ggg0067g(), yddyyydVar.gg00670067g0067g(), map.get(nnnnnne.ADVERTISING_ID.j006A006A006Ajj006A()), yddyyydVar.g00670067gg0067g());
        if (yddyyydVar.g0067g0067g0067g().oo006Foo006Fo()) {
            this.e0065eeeee |= 2;
        }
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void ttt0074tt0074(Map<String, String> map) {
        if (map == null || this.e0065eeeee == 0) {
            return;
        }
        map.put(nnnnnne.MALICIOUS_APP_STATUS.j006A006A006Ajj006A(), String.valueOf(this.e0065eeeee));
    }
}