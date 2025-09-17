package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.nnnnnen;
import com.threatmetrix.internal.rl.profiling.ydyyyyd;
import java.util.Map;

/* loaded from: classes8.dex */
public class yyydyyd extends ydyyyyd {
    private static final String h00680068h0068h0068 = nnnnnen.yy0079y0079y0079(yyydyyd.class);
    public String hhh00680068h0068;

    public yyydyyd(long j2) {
        super(j2);
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public ydyyyyd.yydyyyd t00740074ttt0074() {
        return ydyyyyd.yydyyyd.COLLECTOR_TYPE_CONNECTIONS;
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void tt0074ttt0074(yddyyyd yddyyydVar, Map<String, String> map) throws InterruptedException {
        String str;
        if (yddyyydVar.g0067ggg0067g() == null) {
            return;
        }
        String strO006F006F006F006F006Fo = neeenen.oo006Fooo006F().o006F006F006F006F006Fo(yddyyydVar.g0067ggg0067g());
        this.hhh00680068h0068 = strO006F006F006F006F006Fo;
        String str2 = h00680068h0068h0068;
        if (strO006F006F006F006F006Fo == null) {
            str = "No connections info";
        } else {
            str = "Get connections info" + this.hhh00680068h0068;
        }
        nnnnnen.nennnen.y0079007900790079yy(str2, str);
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void ttt0074tt0074(Map<String, String> map) {
        if (map == null) {
            return;
        }
        map.put(nnnnnne.CONNECTIONS_INFO.j006A006A006Ajj006A(), nenenee.kk006B006Bkkkk(this.hhh00680068h0068, 1024));
    }
}