package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.ydyyyyd;
import java.util.Map;

/* loaded from: classes8.dex */
public class yydddyd extends ydyyyyd {
    private int q0071qqqqq;
    private int qq0071qqqq;

    public yydddyd(long j2) {
        super(j2);
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public ydyyyyd.yydyyyd t00740074ttt0074() {
        return ydyyyyd.yydyyyd.COLLECTOR_TYPE_DISPLAY;
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void tt0074ttt0074(yddyyyd yddyyydVar, Map<String, String> map) throws InterruptedException {
        if (yddyyydVar.g0067ggg0067g() == null) {
            return;
        }
        yddddyd yddddydVar = new yddddyd(yddyyydVar.g0067ggg0067g());
        this.q0071qqqqq = yddddydVar.gg00670067gg0067();
        this.qq0071qqqq = yddddydVar.ggg0067gg0067();
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void ttt0074tt0074(Map<String, String> map) {
        if (map == null) {
            return;
        }
        map.put(nnnnnne.DEVICE_DISPLAY_RESOLUTION.j006A006A006Ajj006A(), Math.max(this.q0071qqqqq, this.qq0071qqqq) + "x" + Math.min(this.q0071qqqqq, this.qq0071qqqq));
        map.put("__orientation", this.q0071qqqqq >= this.qq0071qqqq ? "landscape" : "portrait");
    }
}