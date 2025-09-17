package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.vwvvwvw;
import java.lang.reflect.Method;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public class yydyydd {

    @Nullable
    private static final Method q00710071q0071qq;

    @Nullable
    private static final Method qqq00710071qq;

    static {
        Class clsQqqqq00710071q = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.FIREBASE_INSTANCE_ID);
        q00710071q0071qq = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q, "getInstance", new Class[0]);
        qqq00710071qq = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q, "getToken", new Class[0]);
    }

    private yydyydd() {
    }

    public static String g0067gg0067g0067() {
        Method method;
        Object objQ00710071q007100710071q;
        Method method2 = q00710071q0071qq;
        if (method2 == null || (method = qqq00710071qq) == null || (objQ00710071q007100710071q = vwvvwvw.q00710071q007100710071q(null, method2, new Object[0])) == null) {
            return null;
        }
        return (String) vwvvwvw.q00710071q007100710071q(objQ00710071q007100710071q, method, new Object[0]);
    }

    public static boolean gg0067g0067g0067() {
        return (q00710071q0071qq == null || qqq00710071qq == null) ? false : true;
    }
}