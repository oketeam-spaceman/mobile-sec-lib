package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.ydyyyyd;
import java.util.Map;

/* loaded from: classes8.dex */
public class ydyyydd extends ydyyyyd {
    private String qq0071q0071qq;

    public ydyyydd(long j2, boolean z, boolean z2) {
        super(j2, z, z2);
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public ydyyyyd.yydyyyd t00740074ttt0074() {
        return ydyyyyd.yydyyyd.COLLECTOR_TYPE_FINGERPRINT_CAPS;
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void tt0074ttt0074(yddyyyd yddyyydVar, Map<String, String> map) throws InterruptedException {
        yyyydyy yyyydyyVarOo006Fo006Foo;
        if (yddyyydVar.g0067ggg0067g() == null || yddyyydVar.g0067g0067g0067g() == null || (yyyydyyVarOo006Fo006Foo = yddyyydVar.g0067g0067g0067g().oo006Fo006Foo()) == null) {
            return;
        }
        this.qq0071q0071qq = yyyydyyVarOo006Fo006Foo.t00740074t0074t0074(yddyyydVar.g0067ggg0067g().h0068h00680068h0068, yydyydd.gg0067g0067g0067());
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void ttt0074tt0074(Map<String, String> map) {
        if (map == null) {
            return;
        }
        map.put(nnnnnne.FINGERPRINT_CAPS.j006A006A006Ajj006A(), this.qq0071q0071qq);
    }
}