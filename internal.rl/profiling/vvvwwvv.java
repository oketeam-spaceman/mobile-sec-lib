package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.ydyyyyd;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public class vvvwwvv extends ydyyyyd {
    private final Map<String, String> f0066ff00660066f;

    public vvvwwvv(long j2, boolean z, boolean z2) {
        super(j2, z, z2);
        this.f0066ff00660066f = new HashMap();
    }

    public int k006B006B006Bk006B006B006B(String str) {
        int iRr007200720072r0072 = nenenee.rr007200720072r0072(str);
        return (iRr007200720072r0072 % 20) + ((iRr007200720072r0072 % 3) * 21);
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public ydyyyyd.yydyyyd t00740074ttt0074() {
        return ydyyyyd.yydyyyd.COLLECTOR_TYPE_TAMPER_CODE;
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void tt0074ttt0074(yddyyyd yddyyydVar, Map<String, String> map) throws InterruptedException {
        if (yddyyydVar.g0067ggg0067g() == null || yddyyydVar.g0067g0067g0067g() == null || yddyyydVar.gggg00670067g() == null) {
            return;
        }
        int iK006B006B006Bk006B006B006B = k006B006B006Bk006B006B006B(yddyyydVar.gggg00670067g().vv0076007600760076v);
        this.f0066ff00660066f.put(nnnnnne.TAMPER_CODE_BASE_MODULE.j006A006A006Ajj006A(), Long.toString(neeenen.oo006Fooo006F().oo006Fo006Fo006F(iK006B006B006Bk006B006B006B)));
        this.f0066ff00660066f.put(nnnnnne.TAMPER_CODE_AUTH_MODULE.j006A006A006Ajj006A(), Long.toString(yddyyydVar.g0067g0067g0067g().o006F006F006F006Foo("MODULE_TYPE_AUTHENTICATION", iK006B006B006Bk006B006B006B).longValue()));
        this.f0066ff00660066f.put(nnnnnne.TAMPER_CODE_BB_MODULE.j006A006A006Ajj006A(), Long.toString(yddyyydVar.g0067g0067g0067g().o006F006F006F006Foo("MODULE_TYPE_BIOMETRICS", iK006B006B006Bk006B006B006B).longValue()));
        this.f0066ff00660066f.put(nnnnnne.TAMPER_CODE_DSH_MODULE.j006A006A006Ajj006A(), Long.toString(yddyyydVar.g0067g0067g0067g().o006F006F006F006Foo("MODULE_TYPE_DEVICE_SECURITY", iK006B006B006Bk006B006B006B).longValue()));
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void ttt0074tt0074(Map<String, String> map) {
        if (map == null) {
            return;
        }
        map.put(nnnnnne.TAMPER_CODE_BASE_MODULE.j006A006A006Ajj006A(), this.f0066ff00660066f.get(nnnnnne.TAMPER_CODE_BASE_MODULE.j006A006A006Ajj006A()));
        map.put(nnnnnne.TAMPER_CODE_AUTH_MODULE.j006A006A006Ajj006A(), this.f0066ff00660066f.get(nnnnnne.TAMPER_CODE_AUTH_MODULE.j006A006A006Ajj006A()));
        map.put(nnnnnne.TAMPER_CODE_BB_MODULE.j006A006A006Ajj006A(), this.f0066ff00660066f.get(nnnnnne.TAMPER_CODE_BB_MODULE.j006A006A006Ajj006A()));
        map.put(nnnnnne.TAMPER_CODE_DSH_MODULE.j006A006A006Ajj006A(), this.f0066ff00660066f.get(nnnnnne.TAMPER_CODE_DSH_MODULE.j006A006A006Ajj006A()));
    }
}