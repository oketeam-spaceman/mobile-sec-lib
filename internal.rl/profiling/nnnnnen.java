package com.threatmetrix.internal.rl.profiling;

import android.util.Log;
import java.security.InvalidParameterException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public final class nnnnnen {
    private static final String a00610061aa00610061 = "TrustDefender";
    private static final Pattern a0061a0061a00610061 = Pattern.compile("\\{\\}");
    private static boolean aa00610061a00610061 = false;
    private static final int aa0061aa00610061 = 23;
    private static final boolean aaa0061a00610061 = false;

    public static class nennnen {
        private nennnen() {
        }

        public static void y00790079007900790079y(String str, String str2, Throwable th) {
        }

        public static void y0079007900790079yy(String str, String str2) {
        }

        @Nonnull
        private static String y007900790079y0079y(String str) {
            return str + ".DEV";
        }

        public static void y00790079y00790079y(String str, String str2, Throwable th) {
        }

        public static void y00790079yy0079y(String str, String str2) {
        }

        public static void y00790079yyy0079(String str, String str2, Throwable th) {
        }

        public static void y0079y007900790079y(String str, String str2, Object obj) {
            yyy007900790079y(str, nnnnnen.yy00790079yy0079(str2, obj));
        }

        public static void y0079y0079y0079y(String str, String str2, Object obj, Object obj2) {
            y00790079yy0079y(str, nnnnnen.yy00790079yy0079(str2, obj, obj2));
        }

        public static void y0079yy00790079y(String str, String str2, Object obj) {
            yyyy00790079y(str, nnnnnen.yy00790079yy0079(str2, obj));
        }

        public static void y0079yyy0079y(String str, String str2, Object obj, Object obj2) {
            y0079007900790079yy(str, nnnnnen.yy00790079yy0079(str2, obj, obj2));
        }

        public static void y0079yyyy0079(String str, String str2, Object obj) {
            yyyyyy0079(str, nnnnnen.yy00790079yy0079(str2, obj));
        }

        public static void yy0079007900790079y(String str, String str2, Object obj, Object obj2) {
            yyy007900790079y(str, nnnnnen.yy00790079yy0079(str2, obj, obj2));
        }

        public static void yy00790079y0079y(String str, String str2, Throwable th) {
        }

        public static void yy0079y00790079y(String str, String str2, Object obj, Object obj2) {
            yyyy00790079y(str, nnnnnen.yy00790079yy0079(str2, obj, obj2));
        }

        public static void yy0079yy0079y(String str, String str2, Throwable th) {
        }

        public static void yy0079yyy0079(String str, String str2, Object obj, Object obj2) {
            yyyyyy0079(str, nnnnnen.yy00790079yy0079(str2, obj, obj2));
        }

        public static void yyy007900790079y(String str, String str2) {
        }

        public static void yyy0079y0079y(String str, String str2, Object obj) {
            y00790079yy0079y(str, nnnnnen.yy00790079yy0079(str2, obj));
        }

        public static void yyyy00790079y(String str, String str2) {
        }

        public static void yyyyy0079y(String str, String str2, Object obj) {
            y0079007900790079yy(str, nnnnnen.yy00790079yy0079(str2, obj));
        }

        public static void yyyyyy0079(String str, String str2) {
        }
    }

    private nnnnnen() {
    }

    private static boolean y0079007900790079y0079(String str, int i2) {
        return !aa00610061a00610061 && Log.isLoggable(str, i2);
    }

    public static void y007900790079yy0079(String str, String str2) {
        if (Log.isLoggable(str, 6)) {
        }
    }

    public static void y00790079y0079y0079(String str, String str2) {
        if (y0079007900790079y0079(str, 4)) {
        }
    }

    public static void y00790079yy00790079(String str, String str2, String... strArr) {
        y0079yyy00790079(str, yy00790079yy0079(str2, strArr));
    }

    public static void y0079y00790079y0079(String str, String str2, String... strArr) {
        if (y0079007900790079y0079(str, 4)) {
            yy00790079yy0079(str2, strArr);
        }
    }

    public static void y0079y0079y00790079(String str, String str2, String... strArr) {
        yy00790079yy0079("Unexpected ERROR: " + str2, strArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    public static boolean y0079y0079yy0079() {
        ?? r1;
        neeenen neeenenVarOo006Fooo006F;
        if (y0079007900790079y0079("TrustDefender", 2)) {
            r1 = 1;
            neeenenVarOo006Fooo006F = neeenen.oo006Fooo006F();
        } else {
            r1 = 0;
            neeenenVarOo006Fooo006F = neeenen.oo006Fooo006F();
        }
        neeenenVarOo006Fooo006F.o006F006Foo006F006F(r1);
        return r1;
    }

    public static void y0079yy0079y0079(String str, String str2, String... strArr) {
        y007900790079yy0079(str, yy00790079yy0079(str2, strArr));
    }

    public static void y0079yyy00790079(String str, String str2) {
        if (y0079007900790079y0079(str, 5)) {
        }
    }

    public static boolean yy007900790079y0079() {
        return false;
    }

    public static String yy00790079yy0079(@Nullable String str, @Nullable Object... objArr) {
        if (str == null || objArr == null) {
            return "";
        }
        Matcher matcher = a0061a0061a00610061.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        int length = objArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            Object obj = objArr[i2];
            if (!matcher.find()) {
                throw new InvalidParameterException("Incorrect number of arguments for this format string");
            }
            matcher.appendReplacement(stringBuffer, obj != null ? String.valueOf(obj) : "null");
        }
        if (matcher.find()) {
            throw new InvalidParameterException("Incorrect number of arguments for this format string");
        }
        return matcher.appendTail(stringBuffer).toString();
    }

    @Nonnull
    public static String yy0079y0079y0079(@Nonnull Class cls) {
        String str = "c.t.tdm." + cls.getSimpleName();
        return str.length() > 23 ? str.substring(0, 23) : str;
    }

    public static void yy0079yy00790079(String str, String str2, Throwable th) {
        if (y0079007900790079y0079(str, 5)) {
        }
    }

    public static void yyy00790079y0079(String str, String str2, Throwable th) {
        if (y0079007900790079y0079(str, 4)) {
        }
    }

    public static void yyy0079y00790079(String str, String str2) {
        String str3 = "Unexpected ERROR: " + str2;
    }

    public static boolean yyy0079yy0079() {
        return !aa00610061a00610061;
    }

    public static void yyyy0079y0079(String str, String str2, Throwable th) {
        if (Log.isLoggable(str, 6)) {
        }
    }

    public static void yyyyy00790079(boolean z) {
        aa00610061a00610061 = z;
    }
}