package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.nnnnnen;
import com.threatmetrix.internal.rl.profiling.ydyyyyd;
import java.util.Map;

/* loaded from: classes8.dex */
public class nenneee extends ydyyyyd {
    private static final String l006Cll006C006C006C = nnnnnen.yy0079y0079y0079(nenneee.class);
    private nneenee ll006Cl006C006C006C;

    public nenneee(long j2, boolean z, boolean z2) {
        super(j2, z, z2);
        this.ll006Cl006C006C006C = null;
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public ydyyyyd.yydyyyd t00740074ttt0074() {
        return ydyyyyd.yydyyyd.COLLECTOR_TYPE_STRONG_ID;
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void tt0074ttt0074(yddyyyd yddyyydVar, Map<String, String> map) throws InterruptedException {
        String str;
        if (map == null || yddyyydVar.g0067g0067g0067g() == null || yddyyydVar.g0067ggg0067g() == null || yddyyydVar.gggg00670067g() == null) {
            return;
        }
        String str2 = map.get(nnnnnne.FIREBASE_PUSH_TOKEN.j006A006A006Ajj006A());
        String strConcat = str2 != null ? "".concat(str2) : "";
        String str3 = map.get(nnnnnne.FINGERPRINT_CAPS.j006A006A006Ajj006A());
        if (str3 != null) {
            strConcat = strConcat.concat(str3);
        }
        if (yddyyydVar.gg0067gg0067g() != null && (str = yddyyydVar.gg0067gg0067g().get(nnnnnne.STRONG_AUTH_STATUS.j006A006A006Ajj006A())) != null) {
            strConcat = strConcat.concat(str);
        }
        yyyydyy yyyydyyVarOo006Fo006Foo = yddyyydVar.g0067g0067g0067g().oo006Fo006Foo();
        if (yyyydyyVarOo006Fo006Foo != null && yyyydyyVarOo006Fo006Foo.t0074t00740074t0074()) {
            this.ll006Cl006C006C006C = yyyydyyVarOo006Fo006Foo.t0074tt0074t0074(yddyyydVar.gggg00670067g().vv0076007600760076v, strConcat, yddyyydVar.g0067ggg0067g().h0068h00680068h0068);
        } else if (neeenee.isAvailable(yddyyydVar.g0067ggg0067g().h0068h00680068h0068)) {
            this.ll006Cl006C006C006C = neeenee.kkk006B006Bkkk(yddyyydVar.gggg00670067g().vv0076007600760076v, yddyyydVar.g0067ggg0067g(), strConcat);
            nnnnnen.nennnen.y0079007900790079yy(l006Cll006C006C006C, "Hardware key is available");
        }
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void ttt0074tt0074(Map<String, String> map) {
        nneenee nneeneeVar;
        if (map == null || (nneeneeVar = this.ll006Cl006C006C006C) == null) {
            return;
        }
        map.putAll(nneeneeVar.k006B006Bk006Bkkk());
    }
}