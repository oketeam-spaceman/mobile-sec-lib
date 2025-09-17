package com.threatmetrix.internal.rl.profiling;

import android.content.Context;
import android.os.PowerManager;
import com.threatmetrix.internal.rl.profiling.nnnnnen;
import com.threatmetrix.internal.rl.profiling.ydyddyy;
import javax.annotation.Nonnull;

/* loaded from: classes8.dex */
public class nennenn {
    private static final String aaa0061aa0061 = nnnnnen.yy0079y0079y0079(nennenn.class);

    private nennenn() {
    }

    public static boolean y0079yy0079yy(@Nonnull Context context) {
        if (ydyddyy.yddyddy.ccc0063cc0063() && ydyddyy.yddddyy.yyyyydy.uuu007500750075u >= ydyddyy.yddddyy.ydyyydy.uu0075u0075u0075) {
            try {
                Object systemService = context.getSystemService("power");
                if (systemService instanceof PowerManager) {
                    return ((PowerManager) systemService).isInteractive();
                }
                return true;
            } catch (SecurityException e2) {
                nnnnnen.nennnen.yyyyy0079y(aaa0061aa0061, "User refuse granting permission {}", e2.toString());
                yyyydyd.g0067g006700670067g(e2);
            } catch (Exception e3) {
                nnnnnen.y00790079y0079y0079(aaa0061aa0061, e3.toString());
            }
        }
        return true;
    }
}