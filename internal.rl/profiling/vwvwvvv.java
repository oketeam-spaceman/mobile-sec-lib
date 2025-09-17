package com.threatmetrix.internal.rl.profiling;

import android.content.SharedPreferences;
import com.threatmetrix.internal.rl.profiling.nnnnnen;
import com.threatmetrix.internal.rl.profiling.ydyddyy;
import java.util.Locale;
import java.util.UUID;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public class vwvwvvv {
    private static final String ww0077wwww = "ThreatMetrixMobileSDK";
    private static final String w0077wwwww = nnnnnen.yy0079y0079y0079(vwvwvvv.class);

    private vwvwvvv() {
    }

    @Nullable
    public static String k006B006B006B006B006B006Bk(String str, String str2) throws InterruptedException {
        return nenenee.r0072rr007200720072(kkk006B006B006B006Bk(str, str2));
    }

    @Nullable
    public static String k006B006Bkkkk006B(ydydyyd ydydyydVar) throws InterruptedException {
        if (!ydyddyy.ydydddy.c0063006300630063c0063()) {
            nnnnnen.nennnen.y0079007900790079yy(w0077wwwww, "SharedPreferences wasn't found, generating GUID");
            return UUID.randomUUID().toString().replace("-", "").toLowerCase(Locale.US);
        }
        SharedPreferences sharedPreferences = ydydyydVar.h0068h00680068h0068.getSharedPreferences("ThreatMetrixMobileSDK", 0);
        String lowerCase = null;
        try {
            lowerCase = ydyddyy.ydydddy.c0063c00630063c0063(sharedPreferences, "ThreatMetrixMobileSDK", null);
        } catch (ClassCastException unused) {
            nnnnnen.nennnen.y0079007900790079yy(w0077wwwww, "Incompatible type for GUID");
        }
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        if (lowerCase == null) {
            nnnnnen.nennnen.y0079007900790079yy(w0077wwwww, "Found nothing in shared prefs, generating GUID");
            lowerCase = UUID.randomUUID().toString().replace("-", "").toLowerCase(Locale.US);
            SharedPreferences.Editor editorCccc0063c0063 = ydyddyy.ydydddy.cccc0063c0063(sharedPreferences);
            if (editorCccc0063c0063 != null) {
                ydyddyy.ydydddy.c00630063cc00630063("ThreatMetrixMobileSDK", lowerCase, editorCccc0063c0063);
                editorCccc0063c0063.apply();
            }
        }
        return lowerCase;
    }

    @Nullable
    public static String k006Bk006B006B006B006Bk(@Nullable String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (str.length() == 32) {
            return str;
        }
        if (str.length() >= 32) {
            return nenenee.r0072rr007200720072(str);
        }
        String strR0072rr007200720072 = nenenee.r0072rr007200720072(str);
        if (strR0072rr007200720072 == null) {
            return null;
        }
        int length = 32 - str.length();
        if (length > strR0072rr007200720072.length()) {
            length = strR0072rr007200720072.length();
        }
        return str + strR0072rr007200720072.substring(0, length);
    }

    public static void k006Bk006Bkkk006B(@Nonnull ydydyyd ydydyydVar, @Nonnull String str, @Nonnull String str2, @Nonnull String str3) {
        ydyddyy.ydydddy.ccc0063c00630063(ydydyydVar, str, str2, str3);
    }

    public static String k006Bkkkkk006B(@Nonnull ydydyyd ydydyydVar) {
        return ydyddyy.yyydddy.c006300630063cc0063(ydydyydVar.h0068h00680068h0068.getContentResolver(), "android_id");
    }

    @Nullable
    public static String kk006B006B006B006B006Bk(String str) {
        if (kkk006Bkkk006B(str)) {
            return null;
        }
        nnnnnen.nennnen.y0079007900790079yy(w0077wwwww, "using ANDROID_ID for TPC:" + str);
        return k006Bk006B006B006B006Bk(str);
    }

    @Nullable
    public static String kk006Bkkkk006B(String str) throws InterruptedException {
        nnnnnen.nennnen.y0079007900790079yy(w0077wwwww, "using generated ID for LSC:" + str);
        return k006Bk006B006B006B006Bk(str);
    }

    @Nonnull
    private static String kkk006B006B006B006Bk(String str, String str2) {
        return !kkk006Bkkk006B(str) ? str : nenenee.r0072r0072r00720072(str2) ? str2 : "";
    }

    private static boolean kkk006Bkkk006B(String str) {
        if (str != null && !str.equals("9774d56d682e549c") && str.length() >= 15) {
            return false;
        }
        nnnnnen.nennnen.y0079007900790079yy(w0077wwwww, "ANDROID_ID contains nothing useful: " + str);
        return true;
    }

    public static String kkkkkkk006B(@Nonnull ydydyyd ydydyydVar, @Nonnull String str, @Nonnull String str2) {
        try {
            return ydyddyy.ydydddy.cc006300630063c0063(ydydyydVar, str, str2, null);
        } catch (ClassCastException e2) {
            nnnnnen.yyy00790079y0079(w0077wwwww, "Found preference of different type", e2);
            return null;
        }
    }
}