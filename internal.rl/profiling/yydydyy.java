package com.threatmetrix.internal.rl.profiling;

import android.media.AudioManager;
import com.threatmetrix.internal.rl.profiling.ydyyyyd;
import java.util.Map;

/* loaded from: classes8.dex */
public class yydydyy extends ydyyyyd {
    public int ppp0070007000700070;

    public yydydyy(long j2) {
        super(j2);
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public ydyyyyd.yydyyyd t00740074ttt0074() {
        return ydyyyyd.yydyyyd.COLLECTOR_TYPE_PHONE_CALL;
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void tt0074ttt0074(yddyyyd yddyyydVar, Map<String, String> map) throws InterruptedException {
        if (yddyyydVar.g0067ggg0067g() == null) {
            return;
        }
        this.ppp0070007000700070 = 0;
        Object systemService = yddyyydVar.g0067ggg0067g().h0068h00680068h0068.getSystemService("audio");
        if (systemService instanceof AudioManager) {
            int mode = ((AudioManager) systemService).getMode();
            if (mode == 2 || mode == 3) {
                this.ppp0070007000700070 = 1;
            }
        }
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void ttt0074tt0074(Map<String, String> map) {
        if (map == null) {
            return;
        }
        map.put(nnnnnne.IN_CALL_STATUS.j006A006A006Ajj006A(), String.valueOf(this.ppp0070007000700070));
    }
}