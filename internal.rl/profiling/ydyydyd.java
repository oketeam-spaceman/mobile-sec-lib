package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.ydyyyyd;
import java.util.Map;

/* loaded from: classes8.dex */
public class ydyydyd extends ydyyyyd {
    private int h0068h0068h00680068;
    private String hh00680068h00680068;

    public ydyydyd(long j2, boolean z, boolean z2) {
        super(j2, z, z2);
        this.h0068h0068h00680068 = 0;
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public ydyyyyd.yydyyyd t00740074ttt0074() {
        return ydyyyyd.yydyyyd.COLLECTOR_TYPE_DEVICE_ENCRYPT_AND_STATUS;
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void tt0074ttt0074(yddyyyd yddyyydVar, Map<String, String> map) throws InterruptedException {
        if (yddyyydVar.g0067ggg0067g() == null) {
            return;
        }
        this.h0068h0068h00680068 = nnnennn.dddd0064d0064(yddyyydVar.g0067ggg0067g());
        String strD006400640064dd0064 = nnnennn.d006400640064dd0064(yddyyydVar.g0067ggg0067g());
        this.hh00680068h00680068 = strD006400640064dd0064;
        if (strD006400640064dd0064 != null) {
            this.hh00680068h00680068 = String.valueOf(strD006400640064dd0064.compareTo("1") == 0);
        }
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void ttt0074tt0074(Map<String, String> map) {
        if (map == null) {
            return;
        }
        map.put(nnnnnne.DEVICE_ENCRYPTION_STATUS.j006A006A006Ajj006A(), String.valueOf(this.h0068h0068h00680068));
        map.put(nnnnnne.DEVICE_DEV_ENABLED_STATUS.j006A006A006Ajj006A(), this.hh00680068h00680068);
    }
}