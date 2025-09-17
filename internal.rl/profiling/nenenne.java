package com.threatmetrix.internal.rl.profiling;

import android.content.Context;
import android.content.SharedPreferences;
import com.threatmetrix.internal.rl.profiling.nnnnnen;
import com.threatmetrix.internal.rl.profiling.ydyddyy;
import java.util.List;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public class nenenne {
    private static final String i00690069i00690069i = "TMJRS_";
    private static final String ii0069i00690069i = "TMCNG_";
    public static final String iii006900690069i = "trsp";
    private static final String i0069ii00690069i = nnnnnen.yy0079y0079y0079(nenenne.class);

    public static String r0072rr0072rr(@Nonnull String str) {
        return "TMJRS_" + str;
    }

    private static boolean rr0072r0072rr() {
        return (ydyddyy.ydydddy.c0063006300630063c0063() && ydyddyy.ydydddy.ccccc00630063()) ? false : true;
    }

    public static String rrrr0072rr(@Nonnull String str) {
        return "TMCNG_" + str;
    }

    @Nullable
    public String r00720072r0072rr(@Nonnull SharedPreferences sharedPreferences, @Nonnull String str) {
        SharedPreferences.Editor editorCccc0063c0063;
        String strR0072rr0072rr = r0072rr0072rr(str);
        String strC0063c00630063c0063 = ydyddyy.ydydddy.c0063c00630063c0063(sharedPreferences, strR0072rr0072rr, null);
        if (strC0063c00630063c0063 == null || (editorCccc0063c0063 = ydyddyy.ydydddy.cccc0063c0063(sharedPreferences)) == null) {
            return null;
        }
        ydyddyy.ydydddy.c00630063cc00630063(strR0072rr0072rr, null, editorCccc0063c0063);
        editorCccc0063c0063.apply();
        return strC0063c00630063c0063;
    }

    @Nonnull
    public String r0072r00720072rr(@Nonnull Context context, @Nonnull String str, @Nullable List<String> list) {
        if (context == null || nenenee.rr00720072r00720072(str) || rr0072r0072rr()) {
            nnnnnen.nennnen.y0079007900790079yy(i0069ii00690069i, "Invalid SharedPreferences state");
            return "";
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("trsp", 0);
        rrr00720072rr(sharedPreferences, str, list);
        String strR00720072r0072rr = r00720072r0072rr(sharedPreferences, str);
        return strR00720072r0072rr == null ? "" : strR00720072r0072rr;
    }

    public boolean rrr00720072rr(@Nonnull SharedPreferences sharedPreferences, @Nonnull String str, @Nullable List<String> list) {
        String str2;
        String str3;
        if (list == null || list.isEmpty()) {
            str2 = i0069ii00690069i;
            str3 = "Invalid input";
        } else {
            String strJj006Ajjj006A = nneeeen.jj006Ajjj006A(nenenee.rrrr007200720072(list, ";", true), str);
            if (!nenenee.rr00720072r00720072(strJj006Ajjj006A)) {
                SharedPreferences.Editor editorCccc0063c0063 = ydyddyy.ydydddy.cccc0063c0063(sharedPreferences);
                if (editorCccc0063c0063 == null) {
                    return false;
                }
                ydyddyy.ydydddy.c00630063cc00630063(rrrr0072rr(str), strJj006Ajjj006A, editorCccc0063c0063);
                return editorCccc0063c0063.commit();
            }
            str2 = i0069ii00690069i;
            str3 = "Failed to encode paths";
        }
        nnnnnen.nennnen.y00790079yy0079y(str2, str3);
        return false;
    }
}