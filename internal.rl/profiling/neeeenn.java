package com.threatmetrix.internal.rl.profiling;

import android.location.Location;
import java.lang.reflect.Method;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public class neeeenn extends vwvvwvw {
    private static final String a0061aaa00610061 = nnnnnen.yy0079y0079y0079(neeeenn.class);

    @Nullable
    private static final Method a0061006100610061a0061 = qqqq007100710071q(Location.class, "isFromMockProvider", new Class[0]);

    @Nullable
    private static final Method aaaaa00610061 = qqqq007100710071q(Location.class, "isMock", new Class[0]);

    public static boolean yy007900790079yy(Location location) {
        if (location == null) {
            nnnnnen.yyy0079y00790079(a0061aaa00610061, "Null context");
            return false;
        }
        Boolean bool = (Boolean) q00710071q007100710071q(location, a0061006100610061a0061, new Object[0]);
        Boolean bool2 = (Boolean) q00710071q007100710071q(location, aaaaa00610061, new Object[0]);
        return (bool2 != null ? bool2.booleanValue() : false) || (bool != null ? bool.booleanValue() : false);
    }
}