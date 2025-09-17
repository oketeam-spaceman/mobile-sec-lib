package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.ydyyyyd;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes8.dex */
public class ydydyyy extends ydyyyyd {
    private static final String p00700070p0070p0070 = nnnnnen.yy0079y0079y0079(ydydyyy.class);
    public static final int ppp00700070p0070 = 300;
    public long p0070p00700070p0070;
    public long pp007000700070p0070;

    public ydydyyy(long j2) {
        super(j2);
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public ydyyyyd.yydyyyd t00740074ttt0074() {
        return ydyyyyd.yydyyyd.COLLECTOR_TYPE_APP_INSTALLATION;
    }

    public void t0074t0074tt0074() {
        long j2 = this.p0070p00700070p0070;
        if (j2 <= this.pp007000700070p0070) {
            return;
        }
        this.pp007000700070p0070 = 0L;
        if (j2 - 0 >= 300) {
            nnnnnen.y00790079y0079y0079(p00700070p0070p0070, "App install time is later than modify time: " + String.format(Locale.ENGLISH, "installTime[%d], modifyTime[%d]", Long.valueOf(this.p0070p00700070p0070), Long.valueOf(this.pp007000700070p0070)));
            this.p0070p00700070p0070 = 0L;
        }
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void tt0074ttt0074(yddyyyd yddyyydVar, Map<String, String> map) throws InterruptedException {
        if (yddyyydVar.g0067ggg0067g() != null && this.p0070p00700070p0070 == 0 && this.pp007000700070p0070 == 0) {
            this.p0070p00700070p0070 = nnnennn.d00640064d00640064d(yddyyydVar.g0067ggg0067g());
            this.pp007000700070p0070 = nnnennn.ddd006400640064d(yddyyydVar.g0067ggg0067g());
            t0074t0074tt0074();
        }
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void ttt0074tt0074(Map<String, String> map) {
        if (map == null) {
            return;
        }
        String strJ006A006A006Ajj006A = nnnnnne.APP_INSTALLATION_TIME.j006A006A006Ajj006A();
        long j2 = this.p0070p00700070p0070;
        map.put(strJ006A006A006Ajj006A, j2 == 0 ? null : Long.toString(j2));
        String strJ006A006A006Ajj006A2 = nnnnnne.APP_MODIFICATION_TIME.j006A006A006Ajj006A();
        long j3 = this.pp007000700070p0070;
        map.put(strJ006A006A006Ajj006A2, j3 != 0 ? Long.toString(j3) : null);
    }
}