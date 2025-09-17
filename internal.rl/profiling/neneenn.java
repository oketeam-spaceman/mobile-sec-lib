package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.ydyyyyd;
import java.util.Map;

/* loaded from: classes8.dex */
public class neneenn extends ydyyyyd {
    private String a006100610061aa0061;

    public neneenn(long j2) {
        super(j2);
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public ydyyyyd.yydyyyd t00740074ttt0074() {
        return ydyyyyd.yydyyyd.COLLECTOR_TYPE_LOCALE_INFO;
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void tt0074ttt0074(yddyyyd yddyyydVar, Map<String, String> map) {
        if (this.a006100610061aa0061 == null) {
            this.a006100610061aa0061 = nnnennn.dd0064dd00640064();
        }
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void ttt0074tt0074(Map<String, String> map) {
        if (map == null || this.a006100610061aa0061 == null) {
            return;
        }
        map.put(nnnnnne.AGENT_LOCALE.j006A006A006Ajj006A(), this.a006100610061aa0061);
    }
}