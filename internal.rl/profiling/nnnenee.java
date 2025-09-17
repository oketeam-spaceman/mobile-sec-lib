package com.threatmetrix.internal.rl.profiling;

import android.content.SharedPreferences;
import com.threatmetrix.internal.rl.profiling.ydyddyy;
import javax.annotation.Nonnull;

/* loaded from: classes8.dex */
public class nnnenee {
    private static final String l006C006Cll006Cl = nnnnnen.yy0079y0079y0079(nnnenee.class);

    private nnnenee() {
    }

    public static void r0072r0072rr0072(@Nonnull ydydyyd ydydyydVar, @Nonnull String str, @Nonnull nneeeee nneeeeeVar) throws InterruptedException {
        if (!ydyddyy.ydydddy.c0063006300630063c0063() || ydydyydVar == null) {
            nnnnnen.yyy0079y00790079(l006C006Cll006Cl, "Invalid state, failed to access pref");
            return;
        }
        SharedPreferences.Editor editorCccc0063c0063 = ydyddyy.ydydddy.cccc0063c0063(ydydyydVar.h0068h00680068h0068.getSharedPreferences(str, 0));
        if (editorCccc0063c0063 != null) {
            ydyddyy.ydydddy.cc0063cc00630063("enableOptions", nneeeeeVar.k006Bk006Bkk006Bk(), editorCccc0063c0063);
            ydyddyy.ydydddy.cc0063cc00630063("disableOptions", nneeeeeVar.kkk006Bkk006Bk(), editorCccc0063c0063);
            ydyddyy.ydydddy.c00630063cc00630063("sdkVersion", "6.3-82 : RL", editorCccc0063c0063);
            ydyddyy.ydydddy.c0063ccc00630063("quietPeriod", nneeeeeVar.kk006B006Bkk006Bk(), editorCccc0063c0063);
            editorCccc0063c0063.apply();
        }
    }

    public static nneeeee rrr0072rr0072(@Nonnull ydydyyd ydydyydVar, @Nonnull String str) {
        if (!ydyddyy.ydydddy.c0063006300630063c0063() || ydydyydVar == null) {
            nnnnnen.yyy0079y00790079(l006C006Cll006Cl, "Invalid state, failed to access pref");
            return null;
        }
        SharedPreferences sharedPreferences = ydydyydVar.h0068h00680068h0068.getSharedPreferences(str, 0);
        try {
            nneeeee nneeeeeVar = new nneeeee();
            nneeeeeVar.k006Bkk006Bk006Bk(ydyddyy.ydydddy.c00630063c0063c0063(sharedPreferences, "enableOptions", 0L));
            nneeeeeVar.kkkk006Bk006Bk(ydyddyy.ydydddy.c00630063c0063c0063(sharedPreferences, "disableOptions", 0L));
            nneeeeeVar.k006B006Bk006Bk006Bk(ydyddyy.ydydddy.c0063c00630063c0063(sharedPreferences, "sdkVersion", ""));
            nneeeeeVar.kk006Bk006Bk006Bk(ydyddyy.ydydddy.c0063cc0063c0063(sharedPreferences, "quietPeriod", 0));
            return nneeeeeVar;
        } catch (ClassCastException e2) {
            nnnnnen.yyy00790079y0079(l006C006Cll006Cl, "Found preference of different type", e2);
            return null;
        }
    }
}