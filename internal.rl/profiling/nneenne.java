package com.threatmetrix.internal.rl.profiling;

import android.content.pm.PackageManager;
import com.threatmetrix.internal.rl.profiling.ydyyyyd;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public class nneenne extends ydyyyyd {
    public String i0069i006900690069i;
    public String ii0069006900690069i;

    public nneenne(long j2, boolean z, boolean z2) {
        super(j2, z, z2);
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public ydyyyyd.yydyyyd t00740074ttt0074() {
        return ydyyyyd.yydyyyd.COLLECTOR_TYPE_ROOT_DETECTION;
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void tt0074ttt0074(yddyyyd yddyyydVar, Map<String, String> map) throws InterruptedException, PackageManager.NameNotFoundException {
        if (yddyyydVar.g0067ggg0067g() == null || yddyyydVar.gggg00670067g() == null || yddyyydVar.gggg00670067g().vv0076vvv0076.isEmpty()) {
            return;
        }
        List<String> listDd00640064d0064d = nnnennn.dd00640064d0064d(yddyyydVar.g0067ggg0067g(), yddyyydVar.gggg00670067g().vv0076vvv0076);
        this.i0069i006900690069i = String.valueOf(listDd00640064d0064d.size());
        this.ii0069006900690069i = nenenee.rrrr007200720072(listDd00640064d0064d, ";", true);
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void ttt0074tt0074(Map<String, String> map) {
        if (map == null) {
            return;
        }
        map.put(nnnnnne.ROOT_DETECTION_PATH_COUNT.j006A006A006Ajj006A(), this.i0069i006900690069i);
        map.put(nnnnnne.ROOT_DETECTION_PATH_STR.j006A006A006Ajj006A(), nenenee.kk006B006Bkkkk(this.ii0069006900690069i, 2048));
    }
}