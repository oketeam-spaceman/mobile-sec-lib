package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.ydyyyyd;
import java.util.Map;

/* loaded from: classes8.dex */
public class yddydyd extends ydyyyyd {
    private String hhhh006800680068;

    public yddydyd(long j2) {
        super(j2);
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public ydyyyyd.yydyyyd t00740074ttt0074() {
        return ydyyyyd.yydyyyd.COLLECTOR_TYPE_DEVICE_NAME;
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void tt0074ttt0074(yddyyyd yddyyydVar, Map<String, String> map) {
        if (yddyyydVar.g0067ggg0067g() == null) {
            return;
        }
        String strDdd0064d00640064 = nnnennn.ddd0064d00640064(yddyyydVar.g0067ggg0067g());
        this.hhhh006800680068 = strDdd0064d00640064;
        if (strDdd0064d00640064 == null) {
            this.hhhh006800680068 = "";
        }
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void ttt0074tt0074(Map<String, String> map) {
        if (map == null) {
            return;
        }
        map.put(nnnnnne.DEVICE_NAME.j006A006A006Ajj006A(), this.hhhh006800680068);
    }
}