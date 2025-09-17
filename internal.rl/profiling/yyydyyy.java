package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.ydyyyyd;
import java.util.Map;

/* loaded from: classes8.dex */
public class yyydyyy extends ydyyyyd {
    private String pp0070p0070p0070;

    public yyydyyy(long j2) {
        super(j2);
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public ydyyyyd.yydyyyd t00740074ttt0074() {
        return ydyyyyd.yydyyyd.COLLECTOR_TYPE_ADVERTISING_ID;
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void tt0074ttt0074(yddyyyd yddyyydVar, Map<String, String> map) throws InterruptedException {
        if (yddyyydVar.g0067ggg0067g() == null) {
            return;
        }
        if (nenenee.r0072r0072r00720072(yddyyydVar.ggggg0067g())) {
            this.pp0070p0070p0070 = yddyyydVar.ggggg0067g();
        } else if (nenenee.rr00720072r00720072(this.pp0070p0070p0070)) {
            this.pp0070p0070p0070 = nnnennn.dd0064d00640064d(yddyyydVar.g0067ggg0067g());
        }
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void ttt0074tt0074(Map<String, String> map) {
        if (map == null || !nenenee.r00720072rr00720072(this.pp0070p0070p0070)) {
            return;
        }
        map.put(nnnnnne.ADVERTISING_ID.j006A006A006Ajj006A(), this.pp0070p0070p0070);
    }
}