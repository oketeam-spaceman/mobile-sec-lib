package com.threatmetrix.internal.rl.profiling;

import android.content.Context;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes8.dex */
public class neennen {
    private String e0065006500650065ee;
    public Object e006500650065eee;
    public Object e00650065e0065ee;
    private Object e0065e00650065ee;
    public Object e0065ee0065ee;
    private boolean ee006500650065ee;
    public Object ee0065e0065ee;
    public Object eee00650065ee;
    public Object eeee0065ee;
    private String eeeee0065e;
    public static final String e0065e0065eee = "MODULE_TYPE_AUTHENTICATION";
    private static final String ee0065eeee = "TRUE";
    public static final String ee00650065eee = "MODULE_TYPE_DEVICE_SECURITY";
    public static final String eee0065eee = "MODULE_TYPE_BIOMETRICS";
    private static final String e00650065eeee = "NATIVE_BLOCKED";

    public neennen(Object obj, String str) {
        if (obj instanceof Map) {
            Map map = (Map) obj;
            this.e006500650065eee = map.get("moduleInstance");
            this.eeee0065ee = map.get("getTypeHandler");
            this.e0065ee0065ee = map.get("configureHandler");
            this.e0065e00650065ee = map.get("startDataCollectionHandler");
            this.eee00650065ee = map.get("cancelHandler");
            this.e00650065e0065ee = map.get("moduleMetadataHandler");
            this.ee0065e0065ee = map.get("getDeniedPermissionsHandler");
        }
        this.ee006500650065ee = false;
        this.eeeee0065e = str;
    }

    public void o006F006Foooo() {
        this.ee006500650065ee = true;
    }

    public boolean o006Fooooo(Object obj) {
        return obj instanceof Method;
    }

    public boolean oo006Foooo() {
        return this.e0065006500650065ee.equals("NATIVE_BLOCKED");
    }

    public Map<String, String> ooo006Fooo(Map<String, Object> map) {
        HashMap map2 = new HashMap();
        y0079y0079007900790079((Method) this.e0065e00650065ee, map, map2);
        if (map2.isEmpty()) {
            return null;
        }
        return map2;
    }

    public boolean ttt00740074t0074() {
        return this.e006500650065eee != null && o006Fooooo(this.eeee0065ee) && o006Fooooo(this.e0065ee0065ee) && o006Fooooo(this.e0065e00650065ee) && o006Fooooo(this.eee00650065ee) && o006Fooooo(this.e00650065e0065ee) && o006Fooooo(this.ee0065e0065ee);
    }

    public void y007900790079y00790079() {
        y0079y0079007900790079((Method) this.eee00650065ee, new Object[0]);
    }

    public Long y00790079y007900790079(int i2) {
        ArrayList arrayList = new ArrayList(1);
        y0079y0079007900790079((Method) this.e00650065e0065ee, Integer.valueOf(i2), arrayList);
        return Long.valueOf(!arrayList.isEmpty() ? ((Long) arrayList.get(0)).longValue() : 0L);
    }

    public void y0079y0079007900790079(Method method, Object... objArr) {
        Object obj;
        if (method == null || (obj = this.e006500650065eee) == null) {
            return;
        }
        vwvvwvw.q00710071q007100710071q(obj, method, objArr);
    }

    public Set<String> y0079yy007900790079() {
        HashSet hashSet = new HashSet();
        y0079y0079007900790079((Method) this.ee0065e0065ee, hashSet);
        return hashSet;
    }

    public boolean yy00790079007900790079() {
        return this.ee006500650065ee;
    }

    public String yy0079y007900790079() {
        return this.eeeee0065e;
    }

    public String yyy0079007900790079() {
        ArrayList arrayList = new ArrayList(1);
        y0079y0079007900790079((Method) this.eeee0065ee, arrayList);
        return !arrayList.isEmpty() ? (String) arrayList.get(0) : "";
    }

    public boolean yyyy007900790079(Context context, Map<String, Object> map) {
        ArrayList arrayList = new ArrayList(1);
        y0079y0079007900790079((Method) this.e0065ee0065ee, context, map, arrayList);
        if (!arrayList.isEmpty()) {
            String str = (String) arrayList.get(0);
            this.e0065006500650065ee = str;
            if (str.equals("TRUE") || this.e0065006500650065ee.equals("NATIVE_BLOCKED")) {
                return true;
            }
        }
        return false;
    }
}