package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.ydyyyyd;
import java.util.Map;

/* loaded from: classes8.dex */
public class nennnne extends ydyyyyd {
    public String i0069i0069iii;
    public boolean ii00690069iii;

    public nennnne(long j2, boolean z, boolean z2) {
        super(j2, z, z2);
        this.ii00690069iii = false;
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public ydyyyyd.yydyyyd t00740074ttt0074() {
        return ydyyyyd.yydyyyd.COLLECTOR_TYPE_PLUGIN_DETECTION;
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void tt0074ttt0074(yddyyyd yddyyydVar, Map<String, String> map) throws InterruptedException {
        if (yddyyydVar.g0067ggg0067g() == null) {
            return;
        }
        this.i0069i0069iii = nnnennn.dddd00640064d(yddyyydVar.g0067ggg0067g());
        this.ii00690069iii = true;
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void ttt0074tt0074(Map<String, String> map) {
        if (map == null) {
            return;
        }
        map.put(nnnnnne.PLUGIN_PATH_STR.j006A006A006Ajj006A(), this.ii00690069iii ? this.i0069i0069iii : neeeene.i0069i0069006900690069);
        this.ii00690069iii = false;
    }
}