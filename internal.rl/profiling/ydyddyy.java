package com.threatmetrix.internal.rl.profiling;

import android.app.admin.DevicePolicyManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.SparseIntArray;
import com.threatmetrix.internal.rl.profiling.nnnnnen;
import com.threatmetrix.internal.rl.profiling.vwvvwvw;
import com.vnpay.sec.APKKiller$;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.util.Date;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public class ydyddyy {
    private static final String u00750075uuuu = "User refuse granting permission ";
    private static final String uuu0075uuu = "getInstance";
    private static final String uu0075uuuu = nnnnnen.yy0079y0079y0079(ydyddyy.class);

    public static class ydddddy {
        private static final boolean h00680068h0068hh;
        private static final boolean h0068hh0068hh;
        private static final boolean hh0068h0068hh;
        private static final String h006800680068hhh = "elapsedRealtime";
        private static final String hh00680068hhh = "uptimeMillis";
        private static final String hhhh0068hh = "elapsedRealtimeNanos";

        static {
            Class clsQqqqq00710071q = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.SYSTEM_CLOCK);
            h0068hh0068hh = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q, "uptimeMillis", new Class[0]) != null;
            hh0068h0068hh = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q, "elapsedRealtime", new Class[0]) != null;
            h00680068h0068hh = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q, "elapsedRealtimeNanos", new Class[0]) != null;
        }

        private ydddddy() {
        }

        public static boolean c0063cc006300630063() {
            return h00680068h0068hh;
        }

        public static long cc0063c006300630063() {
            if (h0068hh0068hh) {
                return SystemClock.uptimeMillis();
            }
            return 0L;
        }

        public static long cccc006300630063() throws Throwable {
            if (!hh0068h0068hh) {
                return 0L;
            }
            try {
                return ((Long) Class.forName(vvwwwvw.qqqq0071qq0071("CODQMF@\tIL\u0006*OHH8?\u0014<>18", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124141)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266927)))).getMethod(vvwwwvw.qq0071q0071qq0071("}^;\u0016\u0001~g\u001d\u001co\u0007x5%%", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124135)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124055)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124023))), new Class[0]).invoke(null, new Object[0])).longValue();
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            }
        }
    }

    public static class yddddyy {

        @Nullable
        public static final String u0075007500750075uu;

        @Nullable
        public static final Method u007500750075u0075u;

        @Nullable
        public static final String u007500750075uuu;

        @Nullable
        public static final String u00750075u0075uu;

        @Nullable
        public static final String u00750075uu0075u;

        @Nullable
        public static final String u0075u00750075uu;

        @Nullable
        public static final String u0075u0075u0075u;

        @Nullable
        private static final Class<?> u0075uu00750075u;

        @Nullable
        public static final String u0075uu0075uu;

        @Nullable
        public static final String u0075uuu0075u;

        @Nullable
        public static final String uu007500750075uu;

        @Nullable
        public static final String[] uu00750075u0075u;
        public static final long uu00750075uuu;

        @Nullable
        public static final String uu0075u0075uu;

        @Nullable
        public static final String uu0075uu0075u;

        @Nullable
        public static final String uuu00750075uu;

        @Nullable
        public static final String uuu0075u0075u;

        @Nullable
        public static final Field uuuu00750075u;

        @Nullable
        public static final String uuuu0075uu;

        @Nullable
        public static final String uuuuu0075u;

        public static class ydyyydy {
            public static final int u00750075007500750075u;
            public static final int u0075007500750075u0075;
            public static final int u007500750075uu0075;
            public static final int u00750075u0075u0075;
            public static final int u00750075uu00750075;
            public static final int u00750075uuu0075;
            public static final int u0075u00750075u0075;
            public static final int u0075u0075u00750075;
            public static final int u0075u0075uu0075;
            public static final int u0075uu0075u0075;
            public static final int u0075uuu00750075;
            public static final int u0075uuuu0075;
            public static final int uu0075007500750075u;
            public static final int uu007500750075u0075;

            @Nullable
            private static final Class<?> uu00750075u00750075;
            public static final int uu00750075uu0075;
            public static final int uu0075u0075u0075;
            public static final int uu0075uu00750075;
            public static final int uu0075uuu0075;
            public static final int uuu00750075u0075;
            public static final int uuu0075u00750075;
            public static final int uuu0075uu0075;
            public static final int uuuu0075u0075;
            public static final int uuuuu00750075;
            public static final int uuuuuu0075;

            static {
                Class<?> clsQqqqq00710071q = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.VERSION_CODES);
                uu00750075u00750075 = clsQqqqq00710071q;
                vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "FROYO");
                uu0075007500750075u = 8;
                vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "GINGERBREAD");
                u00750075007500750075u = 9;
                vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "GINGERBREAD_MR1");
                uuuuuu0075 = 10;
                vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "HONEYCOMB");
                u0075uuuu0075 = 11;
                vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "HONEYCOMB_MR1");
                uu0075uuu0075 = 12;
                vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "HONEYCOMB_MR2");
                u00750075uuu0075 = 13;
                vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "ICE_CREAM_SANDWICH");
                uuu0075uu0075 = 14;
                vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "ICE_CREAM_SANDWICH_MR1");
                u0075u0075uu0075 = 15;
                vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "JELLY_BEAN");
                uu00750075uu0075 = 16;
                vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "JELLY_BEAN_MR1");
                u007500750075uu0075 = 17;
                vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "JELLY_BEAN_MR2");
                uuuu0075u0075 = 18;
                vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "KITKAT");
                u0075uu0075u0075 = 19;
                vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "KITKAT_WATCH");
                uu0075u0075u0075 = 20;
                vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "LOLLIPOP");
                u00750075u0075u0075 = 21;
                vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "LOLLIPOP_MR1");
                uuu00750075u0075 = 22;
                vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "M");
                u0075u00750075u0075 = 23;
                vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "N");
                uu007500750075u0075 = 24;
                vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "N_MR1");
                u0075007500750075u0075 = 25;
                vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "O");
                uuuuu00750075 = 26;
                vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "O_MR1");
                u0075uuu00750075 = 27;
                vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "P");
                uu0075uu00750075 = 28;
                vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "Q");
                u00750075uu00750075 = 29;
                vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "R");
                uuu0075u00750075 = 30;
                vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "S");
                u0075u0075u00750075 = 31;
            }

            private ydyyydy() {
            }
        }

        public static class yyyyydy {

            @Nullable
            public static final String u00750075u00750075u;
            public static final String u0075u007500750075u;

            @Nullable
            public static final String uu0075u00750075u;
            public static final int uuu007500750075u;

            static {
                Class clsQqqqq00710071q = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.VERSION);
                uu0075u00750075u = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "RELEASE") != null ? Build.VERSION.RELEASE : null;
                uuu007500750075u = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "SDK_INT") != null ? Build.VERSION.SDK_INT : -1;
                u00750075u00750075u = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "CODENAME") != null ? Build.VERSION.CODENAME : null;
                u0075u007500750075u = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "SECURITY_PATCH") != null ? APKKiller$.ExternalSyntheticApiModelOutline0.m() : null;
            }

            private yyyyydy() {
            }
        }

        static {
            Class<?> clsQqqqq00710071q = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.BUILD);
            u0075uu00750075u = clsQqqqq00710071q;
            u007500750075u0075u = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q, "getSerial", new Class[0]);
            Field fieldQq0071qq00710071q = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "SUPPORTED_ABIS");
            uuuu00750075u = fieldQq0071qq00710071q;
            uu00750075uuu = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "TIME") != null ? Build.TIME : Long.MAX_VALUE;
            u007500750075uuu = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "TYPE") != null ? Build.TYPE : null;
            uuuu0075uu = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "TAGS") != null ? Build.TAGS : null;
            u0075uu0075uu = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "HOST") != null ? Build.HOST : null;
            uu0075u0075uu = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "BRAND") != null ? Build.BRAND : null;
            u00750075u0075uu = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "USER") != null ? Build.USER : null;
            uuu00750075uu = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "ID") != null ? Build.ID : null;
            u0075u00750075uu = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "SERIAL") != null ? Build.SERIAL : null;
            uu007500750075uu = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "DEVICE") != null ? Build.DEVICE : null;
            u0075007500750075uu = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "MODEL") != null ? Build.MODEL : null;
            uuuuu0075u = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "DISPLAY") != null ? Build.DISPLAY : null;
            u0075uuu0075u = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "PRODUCT") != null ? Build.PRODUCT : null;
            uu0075uu0075u = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "MANUFACTURER") != null ? Build.MANUFACTURER : null;
            u00750075uu0075u = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "BOARD") != null ? Build.BOARD : null;
            uuu0075u0075u = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "CPU_ABI") != null ? Build.CPU_ABI : null;
            u0075u0075u0075u = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "CPU_ABI2") != null ? Build.CPU_ABI2 : null;
            uu00750075u0075u = fieldQq0071qq00710071q != null ? (String[]) vwvvwvw.qq0071q007100710071q(null, fieldQq0071qq00710071q) : null;
        }

        private yddddyy() {
        }

        public static String c0063ccccc() {
            Object objQ00710071q007100710071q;
            Method method = u007500750075u0075u;
            if (method == null || (objQ00710071q007100710071q = vwvvwvw.q00710071q007100710071q(null, method, new Object[0])) == null) {
                return null;
            }
            return (String) objQ00710071q007100710071q;
        }
    }

    public static class ydddydy {
        private static final boolean n006Ennnn006E;
        private static final boolean nnnnnn006E;

        static {
            Class clsQqqqq00710071q = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.CRITERIA);
            Class clsQqqqq00710071q2 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.LOCATION);
            Class clsQqqqq00710071q3 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.LOCATION_PROVIDER);
            Class clsQqqqq00710071q4 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.LOCATION_LISTENER);
            boolean z = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q, "setAccuracy", Integer.TYPE) != null;
            boolean z2 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q, "setAltitudeRequired", Boolean.TYPE) != null;
            boolean z3 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q, "setBearingAccuracy", Integer.TYPE) != null;
            boolean z4 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q, "setCostAllowed", Boolean.TYPE) != null;
            boolean z5 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q, "setSpeedAccuracy", Integer.TYPE) != null;
            boolean z6 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q, "setSpeedRequired", Boolean.TYPE) != null;
            boolean z7 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q, "setVerticalAccuracy", Integer.TYPE) != null;
            boolean z8 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q, "setPowerRequirement", Integer.TYPE) != null;
            boolean z9 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q2, "getTime", new Class[0]) != null;
            boolean z10 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q2, "getProvider", new Class[0]) != null;
            boolean z11 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q2, "getAccuracy", new Class[0]) != null;
            boolean z12 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q2, "getLatitude", new Class[0]) != null;
            boolean z13 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q2, "getLongitude", new Class[0]) != null;
            boolean z14 = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "NO_REQUIREMENT") != null;
            boolean z15 = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "POWER_LOW") != null;
            boolean z16 = z13;
            boolean z17 = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "ACCURACY_LOW") != null;
            boolean z18 = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "ACCURACY_COARSE") != null;
            boolean z19 = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q3, "AVAILABLE") != null;
            boolean z20 = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q3, "TEMPORARILY_UNAVAILABLE") != null;
            boolean z21 = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q3, "OUT_OF_SERVICE") != null;
            nnnnnn006E = z && z2 && z3 && z4 && z5 && z6 && z7 && z8 && z14 && z15 && z17 && z18;
            n006Ennnn006E = clsQqqqq00710071q4 != null && z9 && z10 && z12 && z16 && z11 && z19 && z20 && z21;
        }

        private ydddydy() {
        }

        public static boolean c006300630063c0063c() {
            return nnnnnn006E;
        }

        public static boolean cccc00630063c() {
            return n006Ennnn006E;
        }
    }

    public static class yddyddy {
        private static final boolean n006E006E006E006En006E;
        private static final boolean nn006E006E006En006E;
        private static final String n006En006E006En006E = "isScreenOn";
        private static final String nnn006E006En006E = "isInteractive";

        static {
            Class clsQqqqq00710071q = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.POWER_MANAGER);
            nn006E006E006En006E = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q, "isInteractive", new Class[0]) != null;
            n006E006E006E006En006E = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q, "isScreenOn", new Class[0]) != null;
        }

        private yddyddy() {
        }

        public static boolean c0063c0063cc0063() {
            return n006E006E006E006En006E;
        }

        public static boolean ccc0063cc0063() {
            return nn006E006E006En006E;
        }
    }

    public static class ydydddy {
        private ydydddy() {
        }

        public static boolean c0063006300630063c0063() {
            return yyddydy.n006E006E006En006En && yyddydy.nnnn006E006En;
        }

        public static long c00630063c0063c0063(@Nonnull SharedPreferences sharedPreferences, String str, long j2) {
            return (yyddydy.n006E006E006En006En && yyddydy.n006E006En006E006En) ? sharedPreferences.getLong(str, j2) : j2;
        }

        public static void c00630063cc00630063(String str, String str2, @Nonnull SharedPreferences.Editor editor) {
            if (yyddydy.nnn006E006E006En) {
                editor.putString(str, str2);
            }
        }

        @Nullable
        public static String c0063c00630063c0063(@Nonnull SharedPreferences sharedPreferences, @Nonnull String str, @Nullable String str2) {
            return (yyddydy.n006E006E006En006En && yyddydy.n006Enn006E006En) ? sharedPreferences.getString(str, str2) : str2;
        }

        public static int c0063cc0063c0063(@Nonnull SharedPreferences sharedPreferences, String str, int i2) {
            return (yyddydy.n006E006E006En006En && yyddydy.nn006En006E006En) ? sharedPreferences.getInt(str, i2) : i2;
        }

        public static void c0063ccc00630063(String str, int i2, @Nonnull SharedPreferences.Editor editor) {
            if (yyddydy.nn006E006E006E006En) {
                editor.putInt(str, i2);
            }
        }

        @Nullable
        public static String cc006300630063c0063(@Nonnull ydydyyd ydydyydVar, @Nonnull String str, @Nonnull String str2, @Nullable String str3) {
            return (yyddydy.n006E006E006En006En && yyddydy.n006Enn006E006En) ? ydydyydVar.h0068h00680068h0068.getSharedPreferences(str, 0).getString(str2, str3) : str3;
        }

        public static int cc0063c0063c0063(@Nonnull ydydyyd ydydyydVar, @Nonnull String str, String str2, int i2) {
            return (yyddydy.n006E006E006En006En && yyddydy.nn006En006E006En) ? ydydyydVar.h0068h00680068h0068.getSharedPreferences(str, 0).getInt(str2, i2) : i2;
        }

        public static void cc0063cc00630063(String str, long j2, @Nonnull SharedPreferences.Editor editor) {
            if (yyddydy.n006En006E006E006En) {
                editor.putLong(str, j2);
            }
        }

        public static long ccc00630063c0063(@Nonnull ydydyyd ydydyydVar, @Nonnull String str, String str2, long j2) {
            return (yyddydy.n006E006E006En006En && yyddydy.n006E006En006E006En) ? ydydyydVar.h0068h00680068h0068.getSharedPreferences(str, 0).getLong(str2, j2) : j2;
        }

        public static void ccc0063c00630063(@Nonnull ydydyyd ydydyydVar, @Nonnull String str, @Nonnull String str2, @Nonnull String str3) {
            SharedPreferences.Editor editorEdit;
            if (yyddydy.n006E006E006En006En && yyddydy.nnnn006E006En && yyddydy.n006E006E006E006E006En && yyddydy.nnn006E006E006En && (editorEdit = ydydyydVar.h0068h00680068h0068.getSharedPreferences(str, 0).edit()) != null) {
                editorEdit.putString(str2, str3);
                editorEdit.apply();
            }
        }

        @Nullable
        public static SharedPreferences.Editor cccc0063c0063(@Nonnull SharedPreferences sharedPreferences) {
            if (yyddydy.n006E006E006En006En && yyddydy.nnnn006E006En && yyddydy.n006E006E006E006E006En) {
                return sharedPreferences.edit();
            }
            return null;
        }

        public static boolean ccccc00630063() {
            return yyddydy.n006Enn006E006En && yyddydy.nnn006E006E006En;
        }
    }

    public static class ydydydy {
        private static final boolean n006E006E006E006Enn;
        private static final boolean n006E006E006Ennn;
        private static final boolean n006E006En006Enn;
        private static final boolean n006En006E006Enn;
        public static final int n006Enn006Enn;
        private static final boolean nn006E006E006Enn;
        private static final String nn006E006Ennn = "checkPermission";
        public static final int nn006En006Enn;
        private static final boolean nnn006E006Enn;
        private static final boolean nnnn006Enn;

        static {
            Class clsQqqqq00710071q = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.PACKAGE_MANAGER);
            n006E006En006Enn = clsQqqqq00710071q != null;
            Class clsQqqqq00710071q2 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.PACKAGE_INFO);
            nnn006E006Enn = clsQqqqq00710071q2 != null;
            n006En006E006Enn = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q, "checkPermission", String.class, String.class) != null;
            nn006E006E006Enn = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q2, "versionCode") != null;
            n006E006E006E006Enn = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q2, "versionName") != null;
            n006E006E006Ennn = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.APPLICATION_INFO) != null;
            nnnn006Enn = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.PACKAGE_ITEM_INFO) != null;
            n006Enn006Enn = 1;
            nn006En006Enn = 128;
        }

        private ydydydy() {
        }
    }

    public class ydyyddy {

        @Nullable
        private PackageInfo nnnn006En006E;

        public ydyyddy(@Nonnull Context context, String str, int i2) throws Throwable {
            this.nnnn006En006E = null;
            if (ydydydy.nnn006E006Enn && ydydydy.n006E006En006Enn) {
                try {
                    try {
                        this.nnnn006En006E = ((PackageManager) Class.forName(vvwwwvw.qqqq0071qq0071("\u001c*!0.)%o&33:,6=w\u000e;;B4HE", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396209), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039557))).getMethod(vvwwwvw.qqqq0071qq0071("|{\fhz}\u0007}\u0005\u0004l\u0002\u0010\u0004\u000b\n\u0018", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039558), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039560)), new Class[0]).invoke(context, new Object[0])).getPackageInfo(str, i2);
                    } catch (PackageManager.NameNotFoundException e2) {
                        nnnnnen.nennnen.y0079y0079y0079y(ydyddyy.uu0075uuuu, "Invalid package name. {} {}", str, e2.toString());
                    } catch (SecurityException e3) {
                        nnnnnen.nennnen.y0079007900790079yy(ydyddyy.uu0075uuuu, "User refuse granting permission " + e3.toString());
                        yyyydyd.g0067g006700670067g(e3);
                    } catch (Exception e4) {
                        nnnnnen.y00790079y0079y0079(ydyddyy.uu0075uuuu, e4.toString());
                    }
                } catch (InvocationTargetException e5) {
                    throw e5.getCause();
                }
            }
        }

        public int c00630063006300630063c() {
            PackageInfo packageInfo;
            if (!ydydydy.nn006E006E006Enn || (packageInfo = this.nnnn006En006E) == null) {
                return -1;
            }
            return packageInfo.versionCode;
        }

        @Nullable
        public String cccccc0063() {
            PackageInfo packageInfo;
            if (!ydydydy.n006E006E006E006Enn || (packageInfo = this.nnnn006En006E) == null) {
                return null;
            }
            return packageInfo.versionName;
        }
    }

    public static class yyddddy {
        private static final boolean h00680068hhhh;
        private static final boolean h0068h0068hhh;
        private static final boolean hhh0068hhh;

        static {
            int i2;
            boolean z;
            Class clsQqqqq00710071q = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.SECRET_KEY_SPEC);
            Class clsQqqqq00710071q2 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.CIPHER);
            Class clsQqqqq00710071q3 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.KEY);
            Class clsQqqqq00710071q4 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.PRIVATE_KEY);
            Class clsQqqqq00710071q5 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.PUBLIC_KEY);
            Class clsQqqqq00710071q6 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.KEY_FACTORY);
            Class clsQqqqq00710071q7 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.KEY_SPEC);
            Class clsQqqqq00710071q8 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.PKCS8_ENC_KEY_SPEC);
            Class clsQqqqq00710071q9 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.X509_ENC_KEY_SPEC);
            Class clsQqqqq00710071q10 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.EC_GEN_KEY_SPEC);
            Class clsQqqqq00710071q11 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.RSA_GEN_KEY_SPEC);
            Class clsQqqqq00710071q12 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.KEY_PAIR);
            Class clsQqqqq00710071q13 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.KEY_PAIR_GENERATOR);
            Class clsQqqqq00710071q14 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.ALG_PARAMETER_SPEC);
            Class clsQqqqq00710071q15 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.SIGNATURE);
            boolean z2 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q2, "getInstance", String.class, String.class) != null;
            boolean z3 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q2, "init", Integer.TYPE, clsQqqqq00710071q3) != null;
            boolean z4 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q2, "doFinal", byte[].class) != null;
            boolean z5 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q6, "getInstance", String.class) != null;
            boolean z6 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q6, "generatePrivate", clsQqqqq00710071q7) != null;
            boolean z7 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q6, "generatePublic", clsQqqqq00710071q7) != null;
            boolean z8 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q12, "getPrivate", new Class[0]) != null;
            boolean z9 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q12, "getPublic", new Class[0]) != null;
            boolean z10 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q13, "getInstance", String.class, String.class) != null;
            boolean z11 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q13, "initialize", clsQqqqq00710071q14) != null;
            boolean z12 = z9;
            if (vwvvwvw.qqqq007100710071q(clsQqqqq00710071q13, "generateKeyPair", new Class[0]) != null) {
                i2 = 1;
                z = true;
            } else {
                i2 = 1;
                z = false;
            }
            Class[] clsArr = new Class[i2];
            clsArr[0] = String.class;
            boolean z13 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q15, "getInstance", clsArr) != null;
            Class[] clsArr2 = new Class[i2];
            clsArr2[0] = clsQqqqq00710071q4;
            boolean z14 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q15, "initSign", clsArr2) != null;
            Class[] clsArr3 = new Class[i2];
            clsArr3[0] = byte[].class;
            boolean z15 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q15, "update", clsArr3) != null;
            boolean z16 = z11;
            boolean z17 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q15, "sign", new Class[0]) != null;
            boolean z18 = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q11, "F0") != null;
            h0068h0068hhh = z13 && z14 && z15 && z17;
            h00680068hhhh = clsQqqqq00710071q != null && clsQqqqq00710071q8 != null && clsQqqqq00710071q9 != null && z2 && z3 && z4 && z5 && z6 && z7;
            hhh0068hhh = (clsQqqqq00710071q10 != null || (clsQqqqq00710071q11 != null && z18)) && clsQqqqq00710071q4 != null && clsQqqqq00710071q5 != null && z10 && z16 && z && z8 && z12 && z3 && z4;
        }

        private yyddddy() {
        }

        public static boolean c006300630063c00630063() {
            return h00680068hhhh;
        }

        public static boolean c0063c0063c00630063() {
            return hhh0068hhh;
        }

        public static boolean cc00630063c00630063() {
            return h0068h0068hhh;
        }
    }

    public static class yydddyy {

        @Nullable
        private ApplicationInfo u0075u0075uuu;

        public yydddyy(@Nonnull ydydyyd ydydyydVar) {
            this.u0075u0075uuu = null;
            if (ydydydy.n006E006E006Ennn && ydydydy.nnnn006Enn) {
                this.u0075u0075uuu = ydydyydVar.h0068h00680068h0068.getApplicationInfo();
            }
        }

        public String t00740074t007400740074() {
            ApplicationInfo applicationInfo = this.u0075u0075uuu;
            return applicationInfo != null ? applicationInfo.nativeLibraryDir : "";
        }

        public String t0074t0074007400740074() {
            ApplicationInfo applicationInfo = this.u0075u0075uuu;
            return applicationInfo != null ? applicationInfo.sourceDir : "";
        }

        public String t0074tt007400740074() {
            ApplicationInfo applicationInfo = this.u0075u0075uuu;
            return applicationInfo != null ? applicationInfo.dataDir : "";
        }

        public int tt00740074007400740074() {
            ApplicationInfo applicationInfo = this.u0075u0075uuu;
            if (applicationInfo != null) {
                return applicationInfo.uid;
            }
            return -1;
        }

        public int tt0074t007400740074() {
            ApplicationInfo applicationInfo = this.u0075u0075uuu;
            if (applicationInfo != null) {
                return applicationInfo.flags;
            }
            return 0;
        }

        public String ttt0074007400740074() {
            ApplicationInfo applicationInfo = this.u0075u0075uuu;
            return applicationInfo != null ? applicationInfo.packageName : "";
        }
    }

    public private static class yyddydy {
        private static final boolean n006E006E006E006E006En;
        private static final boolean n006E006E006En006En;
        private static final boolean n006E006En006E006En;
        private static final boolean n006En006E006E006En;
        private static final boolean n006Enn006E006En;
        private static final boolean nn006E006E006E006En;
        private static final boolean nn006En006E006En;
        private static final boolean nnn006E006E006En;
        private static final boolean nnnn006E006En;
        private static final String nnn006En006En = "putLong";
        private static final String n006E006Enn006En = "putInt";
        private static final String nnnnn006En = "getInt";
        private static final String n006Ennn006En = "getLong";
        private static final String nn006Enn006En = "getString";
        private static final String n006En006En006En = "putString";
        private static final String nn006E006En006En = "apply";

        static {
            Class clsQqqqq00710071q = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.SHARED_PREFERENCES);
            n006E006E006En006En = clsQqqqq00710071q != null;
            Class clsQqqqq00710071q2 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.SHARED_PREFERENCES_EDITOR);
            nnnn006E006En = clsQqqqq00710071q2 != null;
            nn006En006E006En = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q, "getInt", String.class, Integer.TYPE) != null;
            n006E006En006E006En = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q, "getLong", String.class, Long.TYPE) != null;
            n006Enn006E006En = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q, "getString", String.class, String.class) != null;
            nn006E006E006E006En = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q2, "putInt", String.class, Integer.TYPE) != null;
            n006En006E006E006En = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q2, "putLong", String.class, Long.TYPE) != null;
            nnn006E006E006En = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q2, "putString", String.class, String.class) != null;
            n006E006E006E006E006En = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q2, "apply", new Class[0]) != null;
        }

        private yyddydy() {
        }
    }

    public class yydyddy {

        @Nullable
        private PackageManager nn006En006En006E;

        public yydyddy(@Nonnull Context context) throws Throwable {
            this.nn006En006En006E = null;
            if (ydydydy.n006E006En006Enn) {
                try {
                    try {
                        this.nn006En006En006E = (PackageManager) Class.forName(vvwwwvw.qq0071q0071qq0071("\u000b\u0011:rh]yQ~#\f|f+X#GkK\"\u001d>V", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039594), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396187), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039554))).getMethod(vvwwwvw.qqqq0071qq0071("on~[mpypgfOdrfml\u000b", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039561), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124023))), new Class[0]).invoke(context, new Object[0]);
                    } catch (InvocationTargetException e2) {
                        throw e2.getCause();
                    }
                } catch (SecurityException e3) {
                    nnnnnen.nennnen.y0079007900790079yy(ydyddyy.uu0075uuuu, "User refuse granting permission " + e3.toString());
                    yyyydyd.g0067g006700670067g(e3);
                } catch (Exception e4) {
                    nnnnnen.y00790079y0079y0079(ydyddyy.uu0075uuuu, e4.toString());
                }
            }
        }

        public boolean c00630063ccc0063(String str, int i2) throws PackageManager.NameNotFoundException {
            PackageManager packageManager;
            if (!ydydydy.n006E006En006Enn || !ydydydy.nnn006E006Enn || (packageManager = this.nn006En006En006E) == null) {
                return false;
            }
            try {
                packageManager.getPackageInfo(str, i2);
                return true;
            } catch (PackageManager.NameNotFoundException e2) {
                nnnnnen.nennnen.y0079y0079y0079y(ydyddyy.uu0075uuuu, "Invalid package name. {} {}", str, e2);
                return false;
            } catch (SecurityException e3) {
                nnnnnen.nennnen.y0079007900790079yy(ydyddyy.uu0075uuuu, "User refuse granting permission " + e3.toString());
                yyyydyd.g0067g006700670067g(e3);
                return false;
            } catch (Exception e4) {
                nnnnnen.y00790079y0079y0079(ydyddyy.uu0075uuuu, e4.toString());
                return false;
            }
        }

        public boolean c0063cccc0063() {
            return ydydydy.n006E006En006Enn && ydydydy.n006E006E006Ennn && this.nn006En006En006E != null;
        }

        public boolean cc0063ccc0063(String str, String str2) {
            PackageManager packageManager;
            boolean z = false;
            if (ydydydy.n006En006E006Enn && (packageManager = this.nn006En006En006E) != null) {
                try {
                    if (packageManager.checkPermission(str, str2) == 0) {
                        z = true;
                    }
                } catch (SecurityException e2) {
                    nnnnnen.nennnen.y0079007900790079yy(ydyddyy.uu0075uuuu, "User refuse granting permission " + e2.toString());
                    yyyydyd.g0067g006700670067g(e2);
                } catch (Exception e3) {
                    nnnnnen.y00790079y0079y0079(ydyddyy.uu0075uuuu, e3.toString());
                }
            }
            if (!z) {
                yyyydyd.g00670067006700670067g(str);
            }
            return z;
        }
    }

    public static class yydyydy {
        private static final String u007500750075u00750075 = "getStorageEncryptionStatus";

        @Nonnull
        private static final SparseIntArray u0075uu007500750075;
        public static final boolean uuuu007500750075;

        public static class yddyydy {
            public static final int n006Ennnnn = 32;
            public static final int nn006Ennnn = 64;
            public static final int u00750075u007500750075 = 2;
            public static final int u0075u0075007500750075 = 8;
            public static final int uu00750075007500750075 = 16;
            public static final int uu0075u007500750075 = 1;
            public static final int uuu0075007500750075 = 4;
        }

        static {
            SparseIntArray sparseIntArray = new SparseIntArray(6);
            u0075uu007500750075 = sparseIntArray;
            Class clsQqqqq00710071q = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.DEVICE_POLICY_MANAGER);
            uuuu007500750075 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q, "getStorageEncryptionStatus", new Class[0]) != null;
            Object objQ0071q0071q00710071q = vwvvwvw.q0071q0071q00710071q(clsQqqqq00710071q, "ENCRYPTION_STATUS_UNSUPPORTED", null);
            if (objQ0071q0071q00710071q != null) {
                sparseIntArray.put(((Integer) objQ0071q0071q00710071q).intValue(), 1);
            }
            Object objQ0071q0071q00710071q2 = vwvvwvw.q0071q0071q00710071q(clsQqqqq00710071q, "ENCRYPTION_STATUS_INACTIVE", null);
            if (objQ0071q0071q00710071q2 != null) {
                sparseIntArray.put(((Integer) objQ0071q0071q00710071q2).intValue(), 2);
            }
            Object objQ0071q0071q00710071q3 = vwvvwvw.q0071q0071q00710071q(clsQqqqq00710071q, "ENCRYPTION_STATUS_ACTIVATING", null);
            if (objQ0071q0071q00710071q3 != null) {
                sparseIntArray.put(((Integer) objQ0071q0071q00710071q3).intValue(), 4);
            }
            Object objQ0071q0071q00710071q4 = vwvvwvw.q0071q0071q00710071q(clsQqqqq00710071q, "ENCRYPTION_STATUS_ACTIVE", null);
            if (objQ0071q0071q00710071q4 != null) {
                sparseIntArray.put(((Integer) objQ0071q0071q00710071q4).intValue(), 8);
            }
            Object objQ0071q0071q00710071q5 = vwvvwvw.q0071q0071q00710071q(clsQqqqq00710071q, "ENCRYPTION_STATUS_ACTIVE_DEFAULT_KEY", null);
            if (objQ0071q0071q00710071q5 != null) {
                sparseIntArray.put(((Integer) objQ0071q0071q00710071q5).intValue(), 32);
            }
            Object objQ0071q0071q00710071q6 = vwvvwvw.q0071q0071q00710071q(clsQqqqq00710071q, "ENCRYPTION_STATUS_ACTIVE_PER_USER", null);
            if (objQ0071q0071q00710071q6 != null) {
                sparseIntArray.put(((Integer) objQ0071q0071q00710071q6).intValue(), 64);
            }
        }

        private yydyydy() {
        }

        public static int cc0063cccc(Context context) {
            if (!uuuu007500750075) {
                return 16;
            }
            try {
                Object systemService = context.getSystemService("device_policy");
                if (!(systemService instanceof DevicePolicyManager)) {
                    return 16;
                }
                int i2 = u0075uu007500750075.get(((DevicePolicyManager) systemService).getStorageEncryptionStatus());
                if (i2 != 0) {
                    return i2;
                }
                return 16;
            } catch (SecurityException e2) {
                nnnnnen.nennnen.y0079007900790079yy(ydyddyy.uu0075uuuu, "User refuse granting permission " + e2.toString());
                yyyydyd.g0067g006700670067g(e2);
                return 16;
            } catch (Exception e3) {
                nnnnnen.y00790079y0079y0079(ydyddyy.uu0075uuuu, e3.toString());
                return 16;
            }
        }
    }

    public static class yyydddy {
        private static final boolean h0068hhhhh;
        private static final boolean hh0068hhhh;
        private static final boolean n006E006En006E006E006E;
        private static final boolean n006En006E006E006E006E;
        private static final boolean n006Enn006E006E006E;
        private static final boolean nn006E006E006E006E006E;
        private static final boolean nn006En006E006E006E;
        private static final boolean nnn006E006E006E006E;
        public static final String n006En006En006E006E = "android_id";
        private static final String nnn006En006E006E = "DEVELOPMENT_SETTINGS_ENABLED";
        private static final String n006E006Enn006E006E = "ADB_ENABLED";
        private static final String nnnnn006E006E = "getString";
        private static final String nn006Enn006E006E = "ALLOW_MOCK_LOCATION";
        public static final String nnnn006E006E006E = "development_settings_enabled";
        public static final String nn006E006En006E006E = "mock_location";
        private static final String n006Ennn006E006E = "ANDROID_ID";
        public static final String n006E006E006En006E006E = "adb_enabled";

        static {
            Class clsQqqqq00710071q = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.SETTING_SECURE);
            n006Enn006E006E006E = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q, "getString", ContentResolver.class, String.class) != null;
            nn006En006E006E006E = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "ANDROID_ID") != null;
            n006E006En006E006E006E = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "ALLOW_MOCK_LOCATION") != null;
            nnn006E006E006E006E = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "ADB_ENABLED") != null;
            n006En006E006E006E006E = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "DEVELOPMENT_SETTINGS_ENABLED") != null;
            Class clsQqqqq00710071q2 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.SETTING_GLOBAL);
            nn006E006E006E006E006E = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q2, "getString", ContentResolver.class, String.class) != null;
            h0068hhhhh = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q2, "ADB_ENABLED") != null;
            hh0068hhhh = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q2, "DEVELOPMENT_SETTINGS_ENABLED") != null;
        }

        private yyydddy() {
        }

        @Nullable
        public static String c006300630063cc0063(@Nullable ContentResolver contentResolver, String str) {
            if (contentResolver != null && !nenenee.rr00720072r00720072(str) && n006Enn006E006E006E) {
                try {
                    String string = Settings.Secure.getString(contentResolver, str);
                    if (string != null) {
                        return string;
                    }
                    if ("android_id".equals(str) && nn006En006E006E006E) {
                        return Settings.Secure.getString(contentResolver, "android_id");
                    }
                    if ("mock_location".equals(str) && n006E006En006E006E006E) {
                        return Settings.Secure.getString(contentResolver, "mock_location");
                    }
                    if ("adb_enabled".equals(str) && nnn006E006E006E006E) {
                        return Settings.Secure.getString(contentResolver, "adb_enabled");
                    }
                    if ("development_settings_enabled".equals(str) && n006En006E006E006E006E) {
                        return Settings.Secure.getString(contentResolver, "development_settings_enabled");
                    }
                } catch (SecurityException e2) {
                    nnnnnen.nennnen.y0079007900790079yy(ydyddyy.uu0075uuuu, "User refuse granting permission " + e2.toString());
                    yyyydyd.g0067g006700670067g(e2);
                } catch (Exception e3) {
                    nnnnnen.y00790079y0079y0079(ydyddyy.uu0075uuuu, e3.toString());
                }
            }
            return null;
        }

        @Nullable
        public static String cc00630063cc0063(@Nullable ContentResolver contentResolver, String str) {
            if (contentResolver != null && !nenenee.rr00720072r00720072(str) && nn006E006E006E006E006E) {
                try {
                    if ("adb_enabled".equals(str) && h0068hhhhh) {
                        return Settings.Global.getString(contentResolver, "adb_enabled");
                    }
                    if ("development_settings_enabled".equals(str) && hh0068hhhh) {
                        return Settings.Global.getString(contentResolver, "development_settings_enabled");
                    }
                } catch (SecurityException e2) {
                    nnnnnen.nennnen.y0079007900790079yy(ydyddyy.uu0075uuuu, "User refuse granting permission " + e2.toString());
                    yyyydyd.g0067g006700670067g(e2);
                } catch (Exception e3) {
                    nnnnnen.y00790079y0079y0079(ydyddyy.uu0075uuuu, e3.toString());
                }
            }
            return null;
        }
    }

    public static class yyydydy {
        private static final boolean n006E006Ennnn;
        private static final boolean n006En006Ennn;
        private static final boolean nnn006Ennn;

        static {
            int i2;
            boolean z;
            int i3;
            boolean z2;
            int i4;
            boolean z3;
            int i5;
            boolean z4;
            int i6;
            boolean z5;
            int i7;
            boolean z6;
            Class clsQqqqq00710071q = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.CERTIFICATE);
            Class clsQqqqq00710071q2 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.KEY_PAIR);
            Class clsQqqqq00710071q3 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.KEY);
            Class clsQqqqq00710071q4 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.KEY_STORE);
            Class clsQqqqq00710071q5 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.LOAD_STORE_PARAM);
            Class clsQqqqq00710071q6 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.PROTECTION_PARAM);
            Class clsQqqqq00710071q7 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.KEY_ENTRY);
            Class clsQqqqq00710071q8 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.PRIVATE_KEY_ENTRY);
            Class clsQqqqq00710071q9 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.PRIVATE_KEY);
            Class clsQqqqq00710071q10 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.KEY_PAIR_GENERATOR);
            Class clsQqqqq00710071q11 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.ALG_PARAMETER_SPEC);
            Class clsQqqqq00710071q12 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.KEY_CHAIN);
            Class clsQqqqq00710071q13 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.SIGNATURE);
            Class clsQqqqq00710071q14 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.KEY_PROPERTIES);
            Class clsQqqqq00710071q15 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.KEY_PAIR_GEN_SPEC);
            Class clsQqqqq00710071q16 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.KEY_PAIR_GEN_SPEC_BUILDER);
            Class clsQqqqq00710071q17 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.X_500_PRINCIPAL);
            Class clsQqqqq00710071q18 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.KEY_GEN_PARAM_SPEC);
            Class clsQqqqq00710071q19 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.KEY_GEN_PARAM_SPEC_BUILDER);
            Class clsQqqqq00710071q20 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.KEY_FACTORY);
            Class clsQqqqq00710071q21 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.KEY_INFO);
            if (vwvvwvw.qqqq007100710071q(clsQqqqq00710071q4, "getInstance", String.class) != null) {
                i2 = 1;
                z = true;
            } else {
                i2 = 1;
                z = false;
            }
            Class[] clsArr = new Class[i2];
            clsArr[0] = clsQqqqq00710071q5;
            boolean z7 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q4, "load", clsArr) != null;
            boolean z8 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q4, "getEntry", String.class, clsQqqqq00710071q6) != null;
            boolean z9 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q4, "getCertificate", String.class) != null;
            boolean z10 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q4, "getCreationDate", String.class) != null;
            boolean z11 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q8, "getPrivateKey", new Class[0]) != null;
            boolean z12 = z10;
            boolean z13 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q3, "getAlgorithm", new Class[0]) != null;
            boolean z14 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q2, "getPrivate", new Class[0]) != null;
            boolean z15 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q2, "getPublic", new Class[0]) != null;
            boolean z16 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q, "getPublicKey", new Class[0]) != null;
            boolean z17 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q10, "generateKeyPair", new Class[0]) != null;
            boolean z18 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q10, "getInstance", String.class, String.class) != null;
            boolean z19 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q10, "initialize", clsQqqqq00710071q11) != null;
            boolean z20 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q13, "getInstance", String.class) != null;
            boolean z21 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q13, "initSign", clsQqqqq00710071q9) != null;
            boolean z22 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q13, "update", byte[].class) != null;
            boolean z23 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q13, "sign", new Class[0]) != null;
            boolean z24 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q12, "isKeyAlgorithmSupported", String.class) != null;
            if (vwvvwvw.qqqq007100710071q(clsQqqqq00710071q16, "setAlias", String.class) != null) {
                i3 = 1;
                z2 = true;
            } else {
                i3 = 1;
                z2 = false;
            }
            Class[] clsArr2 = new Class[i3];
            clsArr2[0] = clsQqqqq00710071q17;
            boolean z25 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q16, "setSubject", clsArr2) != null;
            if (vwvvwvw.qqqq007100710071q(clsQqqqq00710071q16, "setSerialNumber", BigInteger.class) != null) {
                i4 = 1;
                z3 = true;
            } else {
                i4 = 1;
                z3 = false;
            }
            Class[] clsArr3 = new Class[i4];
            clsArr3[0] = Date.class;
            if (vwvvwvw.qqqq007100710071q(clsQqqqq00710071q16, "setStartDate", clsArr3) != null) {
                i5 = 1;
                z4 = true;
            } else {
                i5 = 1;
                z4 = false;
            }
            Class[] clsArr4 = new Class[i5];
            clsArr4[0] = Date.class;
            if (vwvvwvw.qqqq007100710071q(clsQqqqq00710071q16, "setEndDate", clsArr4) != null) {
                i6 = 1;
                z5 = true;
            } else {
                i6 = 1;
                z5 = false;
            }
            Class[] clsArr5 = new Class[i6];
            clsArr5[0] = String.class;
            if (vwvvwvw.qqqq007100710071q(clsQqqqq00710071q16, "setKeyType", clsArr5) != null) {
                i7 = 1;
                z6 = true;
            } else {
                i7 = 1;
                z6 = false;
            }
            Class[] clsArr6 = new Class[i7];
            clsArr6[0] = String.class;
            boolean z26 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q12, "isBoundKeyAlgorithm", clsArr6) != null;
            boolean z27 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q19, "setDigests", String[].class) != null;
            boolean z28 = z26;
            boolean z29 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q19, "setSignaturePaddings", String[].class) != null;
            boolean z30 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q20, "getInstance", String.class, String.class) != null;
            boolean z31 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q20, "getKeySpec", clsQqqqq00710071q3, Class.class) != null;
            boolean z32 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q21, "isInsideSecureHardware", new Class[0]) != null;
            boolean z33 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q21, "getOrigin", new Class[0]) != null;
            boolean z34 = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q14, "PURPOSE_SIGN") != null;
            boolean z35 = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q14, "PURPOSE_ENCRYPT") != null;
            boolean z36 = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q14, "DIGEST_SHA256") != null;
            boolean z37 = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q14, "SIGNATURE_PADDING_RSA_PKCS1") != null;
            boolean z38 = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q14, "ORIGIN_GENERATED") != null;
            boolean z39 = clsQqqqq00710071q7 != null && clsQqqqq00710071q8 != null && clsQqqqq00710071q9 != null && z && z7 && z8 && z11 && z9 && z12 && z13 && z14 && z15 && z16 && z17 && z18 && z19 && z24;
            n006En006Ennn = z20 && z21 && z22 && z23;
            n006E006Ennnn = z39 && clsQqqqq00710071q15 != null && z2 && z25 && z3 && z4 && z5 && z6 && z28;
            nnn006Ennn = yddddyy.yyyyydy.uuu007500750075u >= 23 && z39 && clsQqqqq00710071q18 != null && z27 && z29 && z30 && z31 && z32 && z33 && z34 && z35 && z36 && z37 && z38;
        }

        private yyydydy() {
        }

        public static boolean c00630063cccc() {
            return n006En006Ennn;
        }

        public static boolean c0063c0063ccc() {
            return nnn006Ennn;
        }

        public static boolean cc00630063ccc() {
            return n006E006Ennnn || nnn006Ennn;
        }

        public static boolean ccc0063ccc() {
            return n006E006Ennnn;
        }
    }

    public static class yyyyddy {
        private static final boolean n006E006E006Enn006E;
        private static final boolean n006E006Ennn006E;
        private static final boolean n006En006Enn006E;
        private static final boolean nn006E006Enn006E;
        private static final boolean nn006Ennn006E;
        private static final boolean nnn006Enn006E;

        static {
            Class clsQqqqq00710071q = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.CONNECTIVITY_MANAGER);
            Class clsQqqqq00710071q2 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.NETWORK_INFO);
            Class clsQqqqq00710071q3 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.WIFI_INFO);
            Class clsQqqqq00710071q4 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.WIFI_MANAGER);
            Class clsQqqqq00710071q5 = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.STATE);
            boolean z = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q, "getActiveNetworkInfo", new Class[0]) != null;
            boolean z2 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q2, "getState", new Class[0]) != null;
            boolean z3 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q2, "getType", new Class[0]) != null;
            boolean z4 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q2, "getExtraInfo", new Class[0]) != null;
            boolean z5 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q3, "getBSSID", new Class[0]) != null;
            boolean z6 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q3, "getSSID", new Class[0]) != null;
            boolean z7 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q3, "getRssi", new Class[0]) != null;
            boolean z8 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q4, "getConnectionInfo", new Class[0]) != null;
            boolean z9 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q2, "isConnectedOrConnecting", new Class[0]) != null;
            boolean z10 = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "CONNECTIVITY_ACTION") != null;
            boolean z11 = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "TYPE_MOBILE") != null;
            boolean z12 = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "TYPE_WIFI") != null;
            boolean z13 = z8;
            boolean z14 = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "TYPE_BLUETOOTH") != null;
            boolean z15 = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q, "TYPE_ETHERNET") != null;
            boolean z16 = z7;
            boolean z17 = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q4, "NETWORK_STATE_CHANGED_ACTION") != null;
            boolean z18 = vwvvwvw.qq0071qq00710071q(clsQqqqq00710071q5, "CONNECTED") != null;
            nn006Ennn006E = z && z9;
            boolean z19 = vwvvwvw.qqqq007100710071q(clsQqqqq00710071q4, "getScanResults", new Class[0]) != null;
            nn006E006Enn006E = z19;
            n006E006E006Enn006E = z19 && vwvvwvw.qqqq007100710071q(clsQqqqq00710071q4, "startScan", new Class[0]) != null;
            n006E006Ennn006E = z10 && z18 && z2 && z4 && z3 && z11 && z12 && z15 && z14;
            nnn006Enn006E = z17 && z18 && z5 && z6 && z16 && z2 && z4;
            n006En006Enn006E = z13 && z5 && z6 && z16;
        }

        private yyyyddy() {
        }

        public static boolean c00630063c00630063c() {
            return n006En006Enn006E;
        }

        public static boolean c0063c006300630063c() {
            return nn006E006Enn006E;
        }

        public static boolean c0063cc00630063c() {
            return n006E006Ennn006E;
        }

        public static boolean cc0063006300630063c() {
            return nn006Ennn006E;
        }

        public static boolean cc0063c00630063c() {
            return nnn006Enn006E;
        }

        public static boolean ccc006300630063c() {
            return n006E006E006Enn006E;
        }
    }

    public static class yyyyyyd {

        @Nullable
        private static final Class<?> h0068006800680068hh;
        private static final boolean h006800680068h0068h;

        @Nullable
        private static final Class<?> h00680068hh0068h;

        @Nullable
        private static final Class<?> h0068h00680068hh;
        private static final boolean h0068h0068h0068h;

        @Nullable
        private static final Class<?> h0068hhh0068h;

        @Nullable
        private static final Class<?> hh006800680068hh;
        private static final boolean hh00680068h0068h;

        @Nullable
        private static final Class<?> hh0068hh0068h;

        @Nullable
        private static final Class<?> hhh00680068hh;
        private static final boolean hhh0068h0068h;
        private static final boolean hhhh00680068h;

        @Nullable
        private static final Class<?> hhhhh0068h;

        static {
            Class<?> clsQqqqq00710071q = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.TELEPHONY_MANAGER);
            hhh00680068hh = clsQqqqq00710071q;
            hhh0068h0068h = c00630063c006300630063(vwvvwvw.vvwvwvw.CELL_INFO_CDMA, vwvvwvw.vvwvwvw.CELL_IDENTITY_CDMA);
            h0068h0068h0068h = c00630063c006300630063(vwvvwvw.vvwvwvw.CELL_INFO_GSM, vwvvwvw.vvwvwvw.CELL_IDENTITY_GSM);
            hh00680068h0068h = c00630063c006300630063(vwvvwvw.vvwvwvw.CELL_INFO_LTE, vwvvwvw.vvwvwvw.CELL_IDENTITY_LTE);
            h006800680068h0068h = c00630063c006300630063(vwvvwvw.vvwvwvw.CELL_INFO_WCDMA, vwvvwvw.vvwvwvw.CELL_IDENTITY_WCDMA);
            h0068h00680068hh = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.CELL_INFO);
            hh006800680068hh = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.CELL_SIGNAL_STRENGTH);
            h0068006800680068hh = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.NEIGHBOR_CELL_INFO);
            hhhhh0068h = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.SUBSCRIPTION_INFO);
            h0068hhh0068h = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.SUBSCRIPTION_MANAGER);
            hh0068hh0068h = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.CDMA_CELL_LOCATION);
            h00680068hh0068h = vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.GSM_CELL_LOCATION);
            boolean z = false;
            if (vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.CELL_LOCATION) != null && vwvvwvw.qqqq007100710071q(clsQqqqq00710071q, "getCellLocation", new Class[0]) != null) {
                z = true;
            }
            hhhh00680068h = z;
        }

        private yyyyyyd() {
        }

        private static boolean c00630063c006300630063(@Nonnull vwvvwvw.vvwvwvw vvwvwvwVar, @Nonnull vwvvwvw.vvwvwvw vvwvwvwVar2) {
            Class clsQqqqq00710071q = vwvvwvw.qqqqq00710071q(vvwvwvwVar);
            return (vwvvwvw.qqqqq00710071q(vvwvwvwVar2) == null || vwvvwvw.q0071qqq00710071q(clsQqqqq00710071q, "getCellSignalStrength", new Class[0]) == null || vwvvwvw.q0071qqq00710071q(clsQqqqq00710071q, "getCellIdentity", new Class[0]) == null) ? false : true;
        }

        public static boolean c0063c0063006300630063() {
            return h0068h0068h0068h;
        }

        public static boolean cc00630063006300630063() {
            return hh00680068h0068h;
        }

        public static boolean ccc0063006300630063() {
            return hhh0068h0068h;
        }

        public static boolean g006700670067ggg() {
            Class<?> cls = hhh00680068hh;
            return (cls == null || vwvvwvw.qqqq007100710071q(cls, "getNetworkOperator", new Class[0]) == null || vwvvwvw.qqqq007100710071q(cls, "getNetworkCountryIso", new Class[0]) == null || vwvvwvw.q0071qqq00710071q(cls, "getNetworkOperatorName", new Class[0]) == null) ? false : true;
        }

        public static boolean g00670067gggg() {
            if (!hhhh00680068h) {
                return false;
            }
            Class<?> cls = h00680068hh0068h;
            return (vwvvwvw.qqqq007100710071q(cls, "getCid", new Class[0]) == null || vwvvwvw.qqqq007100710071q(cls, "getLac", new Class[0]) == null || vwvvwvw.qqqq007100710071q(cls, "getPsc", new Class[0]) == null) ? false : true;
        }

        public static boolean g0067g0067ggg() {
            Class<?> cls = h0068006800680068hh;
            return (cls == null || vwvvwvw.qqqq007100710071q(cls, "getCid", new Class[0]) == null || vwvvwvw.qqqq007100710071q(cls, "getRssi", new Class[0]) == null) ? false : true;
        }

        public static boolean g0067ggggg() {
            return h006800680068h0068h;
        }

        public static boolean gg00670067ggg() {
            Class<?> cls;
            Class<?> cls2 = h0068hhh0068h;
            return (cls2 == null || (cls = hhhhh0068h) == null || vwvvwvw.qqqq007100710071q(cls, "getSimSlotIndex", new Class[0]) == null || vwvvwvw.qqqq007100710071q(cls, "getCarrierName", new Class[0]) == null || vwvvwvw.qqqq007100710071q(cls, "getDisplayName", new Class[0]) == null || vwvvwvw.qqqq007100710071q(cls, "getIccId", new Class[0]) == null || vwvvwvw.qqqq007100710071q(cls, "getNumber", new Class[0]) == null || vwvvwvw.qqqq007100710071q(cls, "getCountryIso", new Class[0]) == null || vwvvwvw.qqqq007100710071q(cls, "getDataRoaming", new Class[0]) == null || vwvvwvw.qqqq007100710071q(cls2, "getActiveSubscriptionInfoList", new Class[0]) == null) ? false : true;
        }

        public static boolean gg0067gggg() {
            if (!hhhh00680068h) {
                return false;
            }
            Class<?> cls = hh0068hh0068h;
            return (vwvvwvw.qqqq007100710071q(cls, "getSystemId", new Class[0]) == null || vwvvwvw.qqqq007100710071q(cls, "getBaseStationId", new Class[0]) == null || vwvvwvw.qqqq007100710071q(cls, "getBaseStationLatitude", new Class[0]) == null || vwvvwvw.qqqq007100710071q(cls, "getBaseStationLongitude", new Class[0]) == null) ? false : true;
        }

        public static boolean ggg0067ggg() {
            Class<?> cls = hhh00680068hh;
            return (cls == null || vwvvwvw.qqqq007100710071q(cls, "getDataState", new Class[0]) == null || vwvvwvw.qq0071qq00710071q(cls, "DATA_CONNECTED") == null || vwvvwvw.qq0071qq00710071q(cls, "DATA_CONNECTING") == null || vwvvwvw.qq0071qq00710071q(cls, "DATA_SUSPENDED") == null) ? false : true;
        }

        public static boolean gggg0067gg() {
            Class<?> cls;
            Class<?> cls2 = hhh00680068hh;
            return (cls2 == null || hh006800680068hh == null || (cls = h0068h00680068hh) == null || vwvvwvw.qqqq007100710071q(cls, "isRegistered", new Class[0]) == null || vwvvwvw.qqqq007100710071q(cls2, "getAllCellInfo", new Class[0]) == null) ? false : true;
        }
    }
}