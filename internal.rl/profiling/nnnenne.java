package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.ydyyyyd;
import java.util.Map;

/* loaded from: classes8.dex */
public class nnnenne extends ydyyyyd {
    private String iiii00690069i;

    public nnnenne(long j2, boolean z, boolean z2) {
        super(j2, z, z2);
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public ydyyyyd.yydyyyd t00740074ttt0074() {
        return ydyyyyd.yydyyyd.COLLECTOR_TYPE_PUSH_TOKEN;
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void tt0074ttt0074(yddyyyd yddyyydVar, Map<String, String> map) throws InterruptedException {
        if (nnnennn.yy0079yyyy()) {
            this.iiii00690069i = nnnennn.d00640064d0064d0064();
        }
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void ttt0074tt0074(Map<String, String> map) {
        if (map == null) {
            return;
        }
        map.put(nnnnnne.FIREBASE_PUSH_TOKEN.j006A006A006Ajj006A(), this.iiii00690069i);
    }
}