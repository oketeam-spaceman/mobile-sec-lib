package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.ydyyyyd;
import java.util.Map;

/* loaded from: classes8.dex */
public class yyddyyd extends ydyyyyd {
    private String h0068006800680068h0068;
    private String hh006800680068h0068;

    public yyddyyd(long j2) {
        super(j2);
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public ydyyyyd.yydyyyd t00740074ttt0074() {
        return ydyyyyd.yydyyyd.COLLECTOR_TYPE_COOKIE;
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void tt0074ttt0074(yddyyyd yddyyydVar, Map<String, String> map) throws InterruptedException {
        if (yddyyydVar.g0067ggg0067g() == null) {
            return;
        }
        if (this.hh006800680068h0068 == null || this.h0068006800680068h0068 == null) {
            String strK006B006Bkkkk006B = vwvwvvv.k006B006Bkkkk006B(yddyyydVar.g0067ggg0067g());
            if (this.hh006800680068h0068 == null) {
                this.hh006800680068h0068 = vwvwvvv.kk006Bkkkk006B(strK006B006Bkkkk006B);
            }
            if (this.h0068006800680068h0068 == null) {
                this.h0068006800680068h0068 = vwvwvvv.k006B006B006B006B006B006Bk(yddyyydVar.g00670067gg0067g(), strK006B006Bkkkk006B);
            }
        }
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void ttt0074tt0074(Map<String, String> map) {
        if (map == null) {
            return;
        }
        map.put(nnnnnne.DEVICE_LOCAL_STORAGE_COOKIE.j006A006A006Ajj006A(), nenenee.k006Bk006Bkkkk(this.hh006800680068h0068));
        map.put(nnnnnne.DEVICE_FLASH_COOKIE.j006A006A006Ajj006A(), nenenee.k006Bk006Bkkkk(this.h0068006800680068h0068));
    }
}