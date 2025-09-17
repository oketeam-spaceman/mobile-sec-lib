package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.ydyyyyd;
import java.util.Map;

/* loaded from: classes8.dex */
public class nnenene extends ydyyyyd {
    private neneene iii0069ii0069;

    public nnenene(long j2) {
        super(j2);
        this.iii0069ii0069 = neneene.NOT_CHECKED;
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public ydyyyyd.yydyyyd t00740074ttt0074() {
        return ydyyyyd.yydyyyd.COLLECTOR_TYPE_SELINUX_MODE;
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void tt0074ttt0074(yddyyyd yddyyydVar, Map<String, String> map) throws InterruptedException {
        this.iii0069ii0069 = nnnennn.d0064dd006400640064();
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void ttt0074tt0074(Map<String, String> map) {
        if (map == null) {
            return;
        }
        String strJ006A006A006Ajj006A = nnnnnne.SELINUX_MODE.j006A006A006Ajj006A();
        neneene neneeneVar = this.iii0069ii0069;
        map.put(strJ006A006A006Ajj006A, neneeneVar == null ? null : neneeneVar.identifier());
    }
}