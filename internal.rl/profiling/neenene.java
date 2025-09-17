package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.ydyyyyd;
import java.util.Map;
import javax.annotation.Nonnull;

/* loaded from: classes8.dex */
public class neenene extends ydyyyyd {
    private String i006900690069ii0069;
    private String i0069i0069ii0069;
    private String i0069ii0069i0069;
    private String ii00690069ii0069;
    private String iiii0069i0069;

    public neenene(long j2) {
        super(j2);
    }

    private String r0072rrr0072r(@Nonnull nnnenen nnnenenVar, String str, ydydyyd ydydyydVar) {
        String str2 = ydydyydVar.h0068h00680068h0068.getApplicationInfo().nativeLibraryDir;
        String strOoooo006Fo = nnnenenVar.ooooo006Fo(str);
        return (nenenee.r0072r0072r00720072(str2) && nenenee.r0072r0072r00720072(strOoooo006Fo)) ? str2.concat("/lib".concat(strOoooo006Fo).concat(".so")) : "";
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public ydyyyyd.yydyyyd t00740074ttt0074() {
        return ydyyyyd.yydyyyd.COLLECTOR_TYPE_SELF_HASH;
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void tt0074ttt0074(yddyyyd yddyyydVar, Map<String, String> map) throws InterruptedException {
        if (yddyyydVar.g0067ggg0067g() == null || yddyyydVar.g0067g0067g0067g() == null) {
            return;
        }
        if (this.i0069i0069ii0069 == null) {
            this.i0069i0069ii0069 = yyddyyy.tt00740074tt0074(yddyyydVar.g0067ggg0067g(), ydydddd.MD5);
            this.ii00690069ii0069 = yyddyyy.tt00740074tt0074(yddyyydVar.g0067ggg0067g(), ydydddd.SHA256);
        }
        String strConcat = yddyyydVar.g0067ggg0067g().h0068h00680068h0068.getApplicationInfo().nativeLibraryDir.concat("/lib".concat("TMXProfiling-RL-6.3-82-jni").concat(".so"));
        String strR0072rrr0072r = r0072rrr0072r(yddyyydVar.g0067g0067g0067g(), "MODULE_TYPE_DEVICE_SECURITY", yddyyydVar.g0067ggg0067g());
        String strR0072rrr0072r2 = r0072rrr0072r(yddyyydVar.g0067g0067g0067g(), "MODULE_TYPE_AUTHENTICATION", yddyyydVar.g0067ggg0067g());
        this.i006900690069ii0069 = neeenen.oo006Fooo006F().o006F006Fo006Fo006F(strConcat);
        this.i0069ii0069i0069 = neeenen.oo006Fooo006F().o006F006Fo006Fo006F(strR0072rrr0072r2);
        this.iiii0069i0069 = neeenen.oo006Fooo006F().o006F006Fo006Fo006F(strR0072rrr0072r);
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void ttt0074tt0074(Map<String, String> map) {
        if (map == null) {
            return;
        }
        map.put(nnnnnne.APP_SELF_HASH_MD5.j006A006A006Ajj006A(), this.i0069i0069ii0069);
        map.put(nnnnnne.APP_SELF_HASH_SHA256.j006A006A006Ajj006A(), this.ii00690069ii0069);
        map.put(nnnnnne.SELF_HASH_BASE_MODULE.j006A006A006Ajj006A(), this.i006900690069ii0069);
        map.put(nnnnnne.SELF_HASH_AUTH_MODULE.j006A006A006Ajj006A(), this.i0069ii0069i0069);
        map.put(nnnnnne.SELF_HASH_DSH_MODULE.j006A006A006Ajj006A(), this.iiii0069i0069);
    }
}