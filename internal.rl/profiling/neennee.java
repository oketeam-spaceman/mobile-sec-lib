package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.vwvvwvw;
import java.lang.reflect.Method;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public class neennee extends vwvvwvw {
    private static final Method l006C006C006C006Cll;
    private static final Class<?> l006C006Cl006Cll;
    private static final Method l006Cl006C006Cll;
    private static final Method l006Clll006Cl;
    private static final Method ll006C006C006Cll;
    private static final Method lll006C006Cll;
    private static final Method lllll006Cl;

    @Nullable
    private final Object ll006Cll006Cl;

    static {
        Class<?> clsQqqqq00710071q = qqqqq00710071q(vwvvwvw.vvwvwvw.STAT_FS);
        l006C006Cl006Cll = clsQqqqq00710071q;
        lll006C006Cll = qqqq007100710071q(clsQqqqq00710071q, "getBlockSize", new Class[0]);
        l006Cl006C006Cll = qqqq007100710071q(clsQqqqq00710071q, "getBlockSizeLong", new Class[0]);
        ll006C006C006Cll = qqqq007100710071q(clsQqqqq00710071q, "getAvailableBlocks", new Class[0]);
        l006C006C006C006Cll = qqqq007100710071q(clsQqqqq00710071q, "getAvailableBlocksLong", new Class[0]);
        lllll006Cl = qqqq007100710071q(clsQqqqq00710071q, "getBlockCount", new Class[0]);
        l006Clll006Cl = qqqq007100710071q(clsQqqqq00710071q, "getBlockCountLong", new Class[0]);
    }

    public neennee(String str) {
        Class<?> cls = l006C006Cl006Cll;
        this.ll006Cll006Cl = cls == null ? null : vwvvwvw.q007100710071q00710071q(cls, new Class[]{String.class}, new Object[]{str});
    }

    public long r00720072rrr0072() {
        Integer num;
        Long l2;
        Method method = l006Cl006C006Cll;
        if (method != null && (l2 = (Long) q00710071q007100710071q(this.ll006Cll006Cl, method, new Object[0])) != null) {
            return l2.longValue();
        }
        Method method2 = lll006C006Cll;
        if (method2 == null || (num = (Integer) q00710071q007100710071q(this.ll006Cll006Cl, method2, new Object[0])) == null) {
            return 0L;
        }
        return num.intValue();
    }

    public long r0072rrrr0072() {
        Integer num;
        Long l2;
        Method method = l006C006C006C006Cll;
        if (method != null && (l2 = (Long) q00710071q007100710071q(this.ll006Cll006Cl, method, new Object[0])) != null) {
            return l2.longValue();
        }
        Method method2 = ll006C006C006Cll;
        if (method2 == null || (num = (Integer) q00710071q007100710071q(this.ll006Cll006Cl, method2, new Object[0])) == null) {
            return 0L;
        }
        return num.intValue();
    }

    public long rr0072rrr0072() {
        Integer num;
        Long l2;
        Method method = l006Clll006Cl;
        if (method != null && (l2 = (Long) q00710071q007100710071q(this.ll006Cll006Cl, method, new Object[0])) != null) {
            return l2.longValue();
        }
        Method method2 = lllll006Cl;
        if (method2 == null || (num = (Integer) q00710071q007100710071q(this.ll006Cll006Cl, method2, new Object[0])) == null) {
            return 0L;
        }
        return num.intValue();
    }
}