package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.ydyyyyd;
import java.util.Map;

/* loaded from: classes8.dex */
public class nneneee extends ydyyyyd {
    private String l006C006Cl006C006C006C;
    private String lll006C006C006C006C;

    public nneneee(long j2) {
        super(j2);
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public ydyyyyd.yydyyyd t00740074ttt0074() {
        return ydyyyyd.yydyyyd.COLLECTOR_TYPE_SUBSCRIBER;
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void tt0074ttt0074(yddyyyd yddyyydVar, Map<String, String> map) throws InterruptedException {
        if (yddyyydVar.g0067ggg0067g() == null) {
            return;
        }
        this.l006C006Cl006C006C006C = nnnennn.d00640064ddd0064(yddyyydVar.g0067ggg0067g());
        this.lll006C006C006C006C = nnnennn.dd0064ddd0064(yddyyydVar.g0067ggg0067g());
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void ttt0074tt0074(Map<String, String> map) {
        if (map == null) {
            return;
        }
        String strJ006A006A006Ajj006A = nnnnnne.SUBSCRIBER_CELL_INFO.j006A006A006Ajj006A();
        String str = this.l006C006Cl006C006C006C;
        map.put(strJ006A006A006Ajj006A, str == null ? "" : nenenee.kk006B006Bkkkk(str, 2048));
        String strJ006A006A006Ajj006A2 = nnnnnne.SUBSCRIBER_CELL_ID.j006A006A006Ajj006A();
        String str2 = this.lll006C006C006C006C;
        map.put(strJ006A006A006Ajj006A2, str2 != null ? str2 : "");
    }
}