package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.nnnennn;
import com.threatmetrix.internal.rl.profiling.ydyyyyd;
import java.util.Map;
import java.util.TimeZone;

/* loaded from: classes8.dex */
public class vwwwwvv extends ydyyyyd {
    private int f0066ffff0066;
    private String ff0066fff0066;
    private int ffffff0066;

    public vwwwwvv(long j2) {
        super(j2);
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public ydyyyyd.yydyyyd t00740074ttt0074() {
        return ydyyyyd.yydyyyd.COLLECTOR_TYPE_TIMEZONE_INFO;
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void tt0074ttt0074(yddyyyd yddyyydVar, Map<String, String> map) {
        this.f0066ffff0066 = 0;
        this.ffffff0066 = 0;
        this.ff0066fff0066 = null;
        nnnennn.nnnnenn nnnnennVar = new nnnennn.nnnnenn();
        if (nnnennn.d0064d0064006400640064(nnnnennVar)) {
            this.f0066ffff0066 = nnnnennVar.a00610061aaa0061;
            this.ffffff0066 = nnnnennVar.aa0061aaa0061;
        }
        this.ff0066fff0066 = TimeZone.getDefault().getID();
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void ttt0074tt0074(Map<String, String> map) {
        if (map == null) {
            return;
        }
        map.put(nnnnnne.TIMEZONE_GMT_OFFSET.j006A006A006Ajj006A(), String.valueOf(this.ffffff0066));
        map.put(nnnnnne.TIMEZONE_DST_DIFF.j006A006A006Ajj006A(), String.valueOf(this.f0066ffff0066));
        map.put(nnnnnne.TIMEZONE_NAME.j006A006A006Ajj006A(), this.ff0066fff0066);
    }
}