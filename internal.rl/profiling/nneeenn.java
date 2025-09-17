package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.ydyyyyd;
import java.util.Map;

/* loaded from: classes8.dex */
public class nneeenn extends ydyyyyd {
    public static final int a0061aa0061a0061 = 2;
    public static final int aa0061a0061a0061 = 4;
    public static final int aaaa0061a0061 = 1;
    private String a00610061a0061a0061;
    private String a0061a00610061a0061;
    private String aa006100610061a0061;
    private String aaa00610061a0061;

    public nneeenn(long j2, boolean z, boolean z2) {
        super(j2, z, z2);
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public ydyyyyd.yydyyyd t00740074ttt0074() {
        return ydyyyyd.yydyyyd.COLLECTOR_TYPE_LOCATION;
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void tt0074ttt0074(yddyyyd yddyyydVar, Map<String, String> map) throws InterruptedException {
        if (yddyyydVar.g0067ggg0067g() == null || yddyyydVar.ggg0067g0067g() == null) {
            return;
        }
        this.a00610061a0061a0061 = String.valueOf(yddyyydVar.ggg0067g0067g().f0066006600660066f0066);
        this.aaa00610061a0061 = String.valueOf(yddyyydVar.ggg0067g0067g().fffff00660066);
        this.a0061a00610061a0061 = yddyyydVar.ggg0067g0067g().f0066fff00660066 == null ? "" : String.valueOf(yddyyydVar.ggg0067g0067g().f0066fff00660066);
        int i2 = nnnennn.y0079y0079yyy(yddyyydVar.g0067ggg0067g()) ? 2 : 0;
        if (yddyyydVar.ggg0067g0067g().ff0066ff00660066) {
            i2 |= 1;
        }
        if (yddyyydVar.ggg0067g0067g().f00660066ff00660066) {
            i2 |= 4;
        }
        this.aa006100610061a0061 = String.valueOf(i2);
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void ttt0074tt0074(Map<String, String> map) {
        if (map == null) {
            return;
        }
        map.put(nnnnnne.LOCATION_LATITUDE.j006A006A006Ajj006A(), this.a00610061a0061a0061);
        map.put(nnnnnne.LOCATION_LONGITUDE.j006A006A006Ajj006A(), this.aaa00610061a0061);
        map.put(nnnnnne.LOCATION_ACCURACY.j006A006A006Ajj006A(), this.a0061a00610061a0061);
        map.put(nnnnnne.LOCATION_MOCK_STATUS.j006A006A006Ajj006A(), this.aa006100610061a0061);
    }
}