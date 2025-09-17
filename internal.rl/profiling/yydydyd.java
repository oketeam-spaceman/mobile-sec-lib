package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.ydyyyyd;
import java.util.Map;

/* loaded from: classes8.dex */
public class yydydyd extends ydyyyyd {
    private String h006800680068h00680068;

    public yydydyd(long j2) {
        super(j2);
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public ydyyyyd.yydyyyd t00740074ttt0074() {
        return ydyyyyd.yydyyyd.COLLECTOR_TYPE_FINGERPRINT;
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void tt0074ttt0074(yddyyyd yddyyydVar, Map<String, String> map) throws InterruptedException {
        if (yddyyydVar.g0067ggg0067g() != null && this.h006800680068h00680068 == null) {
            this.h006800680068h00680068 = nnnennn.d0064dd0064d0064(yddyyydVar.g0067ggg0067g());
        }
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void ttt0074tt0074(Map<String, String> map) {
        if (map == null) {
            return;
        }
        map.put(nnnnnne.DEVICE_FINGERPRINT.j006A006A006Ajj006A(), nenenee.k006Bk006Bkkkk(this.h006800680068h00680068));
    }
}