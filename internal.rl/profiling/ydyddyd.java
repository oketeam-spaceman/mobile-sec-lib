package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.ydyyyyd;
import java.util.Map;

/* loaded from: classes8.dex */
public class ydyddyd extends ydyyyyd {
    private long h00680068h006800680068;
    private String h0068h0068006800680068;
    private String hh00680068006800680068;
    private long hh0068h006800680068;
    private long hhh0068006800680068;

    public ydyddyd(long j2) {
        super(j2);
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public ydyyyyd.yydyyyd t00740074ttt0074() {
        return ydyyyyd.yydyyyd.COLLECTOR_TYPE_DEVICE_STATE;
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void tt0074ttt0074(yddyyyd yddyyydVar, Map<String, String> map) throws InterruptedException {
        if (yddyyydVar.g0067ggg0067g() == null) {
            return;
        }
        this.hh00680068006800680068 = nenenee.r0072rr0072r0072(nnnennn.d00640064006400640064d(yddyyydVar.g0067ggg0067g()));
        this.hh0068h006800680068 = nnnennn.dddddd0064();
        this.h00680068h006800680068 = nnnennn.d0064006400640064d0064();
        this.hhh0068006800680068 = nnnennn.dd00640064006400640064();
        this.h0068h0068006800680068 = nnnennn.dd0064d0064d0064(this.h00680068h006800680068, this.hh0068h006800680068);
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void ttt0074tt0074(Map<String, String> map) {
        if (map == null) {
            return;
        }
        map.put(nnnnnne.DEVICE_STATE.j006A006A006Ajj006A(), nenenee.k006Bk006Bkkkk(this.h0068h0068006800680068));
        String strJ006A006A006Ajj006A = nnnnnne.DEVICE_BOOT_TIME.j006A006A006Ajj006A();
        long j2 = this.hh0068h006800680068;
        map.put(strJ006A006A006Ajj006A, j2 == 0 ? "" : String.valueOf(j2));
        String strJ006A006A006Ajj006A2 = nnnnnne.DEVICE_FREE_SPACE.j006A006A006Ajj006A();
        long j3 = this.h00680068h006800680068;
        map.put(strJ006A006A006Ajj006A2, j3 == 0 ? "" : String.valueOf(j3));
        String strJ006A006A006Ajj006A3 = nnnnnne.DEVICE_TOTAL_SPACE.j006A006A006Ajj006A();
        long j4 = this.hhh0068006800680068;
        map.put(strJ006A006A006Ajj006A3, j4 != 0 ? String.valueOf(j4) : "");
        map.put(nnnnnne.DEVICE_BATTERY_STATUS.j006A006A006Ajj006A(), this.hh00680068006800680068);
    }
}