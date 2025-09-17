package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.nnnnnen;
import com.threatmetrix.internal.rl.profiling.ydyyyyd;
import java.util.Map;

/* loaded from: classes8.dex */
public class yddyydd extends ydyyyyd {
    private static final String q0071q00710071qq = nnnnnen.yy0079y0079y0079(yddyydd.class);
    private String q0071007100710071qq;
    private String qq007100710071qq;

    public yddyydd(long j2) {
        super(j2);
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public ydyyyyd.yydyyyd t00740074ttt0074() {
        return ydyyyyd.yydyyyd.COLLECTOR_TYPE_FONT;
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void tt0074ttt0074(yddyyyd yddyyydVar, Map<String, String> map) throws InterruptedException {
        if (this.q0071007100710071qq == null || this.qq007100710071qq == null) {
            StringBuilder sb = new StringBuilder();
            String strD0064d00640064d0064 = nnnennn.d0064d00640064d0064(sb);
            this.qq007100710071qq = strD0064d00640064d0064;
            if (strD0064d00640064d0064 != null) {
                this.q0071007100710071qq = sb.toString();
            }
            nnnnnen.nennnen.y0079007900790079yy(q0071q00710071qq, "Got " + this.q0071007100710071qq + " fonts gives: " + this.qq007100710071qq);
        }
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void ttt0074tt0074(Map<String, String> map) {
        if (map == null) {
            return;
        }
        map.put(nnnnnne.DEVICE_FONT_COUNT.j006A006A006Ajj006A(), this.q0071007100710071qq);
        map.put(nnnnnne.DEVICE_FONT_HASH.j006A006A006Ajj006A(), nenenee.k006Bk006Bkkkk(this.qq007100710071qq));
    }
}