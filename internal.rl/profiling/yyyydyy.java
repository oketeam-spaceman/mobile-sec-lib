package com.threatmetrix.internal.rl.profiling;

import android.content.Context;
import com.threatmetrix.TrustDefender.RL.TMXStrongAuth;
import java.lang.reflect.Method;
import java.security.PrivateKey;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public final class yyyydyy extends neennen {
    private Object p00700070pp00700070;
    private Object p0070p0070p00700070;
    private Object p0070ppp00700070;
    private Object pp00700070p00700070;
    private Object pp0070pp00700070;
    private Object ppp0070p00700070;

    public yyyydyy(Object obj, String str) {
        super(obj, str);
        if (obj instanceof Map) {
            Map map = (Map) obj;
            this.p0070ppp00700070 = map.get("registerHandler");
            this.pp0070pp00700070 = map.get("deregisterHandler");
            this.p00700070pp00700070 = map.get("stepUpHandler");
            this.ppp0070p00700070 = map.get("getFingerprintCapsHandler");
            this.p0070p0070p00700070 = map.get("attestStrongIdHandler");
            this.pp00700070p00700070 = map.get("isNativeLibAvailableHandler");
        }
    }

    public TMXStrongAuth.AuthParamResult t0074007400740074t0074(@Nonnull Context context, @Nonnull TMXStrongAuth.AuthMethod authMethod, @Nonnull String str, @Nonnull String str2, @Nonnull String str3, @Nonnull byte[] bArr, @Nullable TMXStrongAuth.StrongAuthCallback strongAuthCallback, boolean z, PrivateKey privateKey, long j2) {
        ArrayList arrayList = new ArrayList();
        y0079y0079007900790079((Method) this.p00700070pp00700070, context, authMethod, str, str2, str3, bArr, strongAuthCallback, Boolean.valueOf(z), privateKey, Long.valueOf(j2), arrayList);
        if (arrayList.isEmpty()) {
            return null;
        }
        return (TMXStrongAuth.AuthParamResult) arrayList.get(0);
    }

    public String t00740074t0074t0074(@Nonnull Context context, boolean z) {
        ArrayList arrayList = new ArrayList();
        y0079y0079007900790079((Method) this.ppp0070p00700070, context, Boolean.valueOf(z), arrayList);
        return arrayList.isEmpty() ? "" : (String) arrayList.get(0);
    }

    public boolean t0074t00740074t0074() {
        ArrayList arrayList = new ArrayList();
        y0079y0079007900790079((Method) this.pp00700070p00700070, arrayList);
        return !arrayList.isEmpty() && ((String) arrayList.get(0)).compareTo("TRUE") == 0;
    }

    public nneenee t0074tt0074t0074(String str, String str2, Context context) {
        nneenee nneeneeVar = new nneenee();
        HashMap map = new HashMap();
        y0079y0079007900790079((Method) this.p0070p0070p00700070, str, str2, context, map);
        if (map.containsKey("signature")) {
            nneeneeVar.ll006C006Cll006C = (String) map.get("signature");
        }
        if (map.containsKey("random")) {
            nneeneeVar.l006C006C006Cll006C = (String) map.get("random");
        }
        if (map.containsKey("type")) {
            nneeneeVar.l006Cll006Cl006C = (String) map.get("type");
        }
        if (map.containsKey("date")) {
            nneeneeVar.ll006Cl006Cl006C = (String) map.get("date");
        }
        if (map.containsKey("key")) {
            nneeneeVar.l006C006Cl006Cl006C = (String) map.get("key");
        }
        if (map.containsKey("imported")) {
            nneeneeVar.lll006C006Cl006C = (String) map.get("imported");
        }
        if (map.containsKey("error")) {
            nneeneeVar.llll006Cl006C = (String) map.get("error");
        }
        return nneeneeVar;
    }

    public TMXStrongAuth.AuthParamResult tt007400740074t0074(@Nonnull Context context, @Nonnull String str, @Nonnull String str2, @Nonnull String str3, @Nonnull byte[] bArr, @Nullable TMXStrongAuth.StrongAuthCallback strongAuthCallback) {
        ArrayList arrayList = new ArrayList();
        y0079y0079007900790079((Method) this.p0070ppp00700070, context, str, str2, str3, bArr, strongAuthCallback, arrayList);
        if (arrayList.isEmpty()) {
            return null;
        }
        return (TMXStrongAuth.AuthParamResult) arrayList.get(0);
    }

    public TMXStrongAuth.AuthParamResult tt0074t0074t0074(@Nonnull String str) {
        ArrayList arrayList = new ArrayList();
        y0079y0079007900790079((Method) this.pp0070pp00700070, str, arrayList);
        if (arrayList.isEmpty()) {
            return null;
        }
        return (TMXStrongAuth.AuthParamResult) arrayList.get(0);
    }

    @Override // com.threatmetrix.internal.rl.profiling.neennen
    public boolean ttt00740074t0074() {
        return (this.e006500650065eee == null || this.eeee0065ee == null || this.eee00650065ee == null || this.e0065ee0065ee == null || this.ee0065e0065ee == null || this.p0070ppp00700070 == null || this.pp0070pp00700070 == null || this.p00700070pp00700070 == null || this.ppp0070p00700070 == null || this.p0070p0070p00700070 == null || this.pp00700070p00700070 == null || this.e00650065e0065ee == null) ? false : true;
    }
}