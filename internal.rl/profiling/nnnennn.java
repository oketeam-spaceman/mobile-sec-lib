package com.threatmetrix.internal.rl.profiling;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Environment;
import android.os.Looper;
import android.os.PowerManager;
import android.provider.Settings;
import android.telephony.CellLocation;
import android.telephony.NeighboringCellInfo;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import com.threatmetrix.internal.rl.profiling.neeeene;
import com.threatmetrix.internal.rl.profiling.nnnnnen;
import com.threatmetrix.internal.rl.profiling.vvvvvwv;
import com.threatmetrix.internal.rl.profiling.vwvvwvw;
import com.threatmetrix.internal.rl.profiling.ydyddyy;
import com.threatmetrix.internal.rl.profiling.ydyddyy.ydyyddy;
import com.threatmetrix.internal.rl.profiling.ydyddyy.yydyddy;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import org.joda.time.DateTimeConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class nnnennn {
    private static final String aa0061a0061aa = vvwwwvw.qq0071q0071qq0071(")u}", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039736), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266935)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396200));
    public static final String a00610061a0061aa = vvwwwvw.qq0071q0071qq0071(">v\u0017;y\u001fM\u0014Gfk\u0017", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124203)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089395995), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396200));
    private static final String aaa00610061aa = vvwwwvw.qq0071q0071qq0071("\u007f\u0013\u001c\u000e\t\u001br\n\u0018\u0015\u000b\u0019l\u000e\u007f\u0006\b\u007fl\\bui", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266771)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396088), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396201));
    private static final String a0061a00610061aa = vvwwwvw.qqqq0071qq0071("v\u0016\t\u0017E\u0019\r\u000f\u001f\u001e\u0011L\u0015!\u0011\u001f&\u001c\"\u001cU'\u001d+'$/0'..`", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124223)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124022)));
    private static final String a0061aa0061aa = nnnnnen.yy0079y0079y0079(nnnennn.class);

    @Nullable
    private static final Method aa006100610061aa = vwvvwvw.q0071qqq00710071q(vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.SYSTEM_PROPERTIES), vvwwwvw.qq0071q0071qq0071("\u0001}\f", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124043)), (char) (2089396088 ^ jhjjhjj.qqqqq0071q0071()), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124020))), String.class);

    public static class neeennn {
        private neeennn() {
        }

        public static String d0064ddd0064d(neeeene.nnnnnee nnnnneeVar) throws JSONException {
            if (nnnnneeVar == null) {
                return neeeene.i0069i0069006900690069;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("description", nnnnneeVar.l006Clllll);
                if (nnnnneeVar.ll006Cllll) {
                    jSONObject.put("result", "Cloned");
                }
                return jSONObject.toString();
            } catch (JSONException e2) {
                nnnnnen.nennnen.y00790079yy0079y(nnnennn.a0061aa0061aa, "JSON creation failure " + e2.toString());
                return neeeene.ii00690069006900690069;
            }
        }

        public static String dd0064dd0064d(String str) {
            return d0064ddd0064d(ddddd0064d(str));
        }

        public static neeeene.nnnnnee ddddd0064d(String str) {
            if (nenenee.rr00720072r00720072(str)) {
                return neeeene.nnnnnee.COULD_NOT_CHECK;
            }
            try {
                return neeeene.nnnnnee.valueOf(str.toUpperCase());
            } catch (IllegalArgumentException unused) {
                return neeeene.nnnnnee.COULD_NOT_CHECK;
            }
        }
    }

    public static class nenennn {
        public static final int a0061006100610061aa = 3;
        public static final int aaaaa0061a = 99;
        public static final String aa00610061a0061a = "sl_int";
        public static final String aa0061aa0061a = "non";
        public static final String aaa0061a0061a = "ss_dBm";
        public static final String aaaa00610061a = "lac";
        public static final String a006100610061a0061a = "cid";
        public static final String aa0061006100610061a = "bsid";
        public static final String a0061a0061a0061a = "sl_ASU";
        public static final String a00610061a00610061a = "bs_lat";
        public static final String a0061a006100610061a = "sid";
        public static final String a0061aa00610061a = "psc";
        public static final String aaa006100610061a = "bs_lng";
        public static final String a0061aaa0061a = "no";
        public static final String aa0061a00610061a = "cii";
        public static final String a00610061aa0061a = "nc_iso";

        private nenennn() {
        }
    }

    public enum nneennn {
        CDMA("CDMA", 3),
        GSM("GSM", 1),
        LTE("LTE", 0),
        UNKOWN("OTHER", 99),
        WCDMA("UMTS", 2);

        private final String a00610061006100610061a;
        private final int aaaaaa0061;

        nneennn(String str, int i2) {
            this.a00610061006100610061a = str;
            this.aaaaaa0061 = i2;
        }

        public static nneennn valueOf(String str) {
            return (nneennn) ydyyyyy.ttt007400740074t(nneennn.class, str);
        }

        public String getLabel() {
            return this.a00610061006100610061a;
        }

        public int getPriority() {
            return this.aaaaaa0061;
        }
    }

    public static class nnnnenn {
        public int aa0061aaa0061 = 0;
        public int a00610061aaa0061 = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0150  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Map<String, Object> d00640064006400640064d(ydydyyd ydydyydVar) {
        char cQ00710071qq0071q0071;
        char cQ00710071qq0071q00712;
        String str;
        String strQqqq0071qq0071;
        int intExtra;
        char cQ0071q00710071qq0071;
        char cQ0071q00710071qq00712;
        char cQ00710071qq0071q00713;
        String str2;
        HashMap map = new HashMap(2);
        Intent intentRegisterReceiver = ydydyydVar.h0068h00680068h0068.registerReceiver(null, new IntentFilter(vvwwwvw.qq0071q0071qq0071("p|q~zsm6ptyiqv/abrfki(;9KJ:FLQ480<41/", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266883)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039741), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396206))));
        if (intentRegisterReceiver == null) {
            return map;
        }
        int intExtra2 = intentRegisterReceiver.getIntExtra(vvwwwvw.qq0071q0071qq0071("erKR?)", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266786)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266788)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396204)), -1);
        if (intExtra2 == 2) {
            cQ00710071qq0071q0071 = (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124176));
            cQ00710071qq0071q00712 = (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124022));
            str = "cicukntn";
        } else {
            if (intExtra2 != 3 && intExtra2 != 4) {
                if (intExtra2 != 5) {
                    cQ0071q00710071qq0071 = (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266720));
                    cQ0071q00710071qq00712 = (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039620);
                    cQ00710071qq0071q00713 = (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266924));
                    str2 = "j&e+Z%^";
                } else {
                    cQ0071q00710071qq0071 = (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266844));
                    cQ0071q00710071qq00712 = (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266903));
                    cQ00710071qq0071q00713 = (char) ((-1135124022) ^ jjhjhjj.q00710071qq0071q0071());
                    str2 = "^_\u007f\u0012";
                }
                strQqqq0071qq0071 = vvwwwvw.qq0071q0071qq0071(str2, cQ0071q00710071qq0071, cQ0071q00710071qq00712, cQ00710071qq0071q00713);
                int intExtra3 = intentRegisterReceiver.getIntExtra(vvwwwvw.qqqq0071qq0071("VN^LR", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124203)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124024))), -1);
                intExtra = intentRegisterReceiver.getIntExtra(vvwwwvw.qqqq0071qq0071("}5Ex\u001a", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124169)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396207)), 100);
                if (intExtra > 0) {
                    map.put(vvwwwvw.qq0071q0071qq0071("\u000ed\u0013 D", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039584), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039773), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124023))), vvwwwvw.qq0071q0071qq0071("\\LO3\u001b\u0005q", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396007), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266777)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396207)));
                } else {
                    map.put(vvwwwvw.qq0071q0071qq0071("=Pz$D", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124223)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396170), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039558)), Float.valueOf(intExtra3 / intExtra));
                }
                map.put(vvwwwvw.qqqq0071qq0071("\r\rx\u000b\u000b\b", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396062), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039556)), strQqqq0071qq0071);
                return map;
            }
            cQ00710071qq0071q0071 = (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266755));
            cQ00710071qq0071q00712 = (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039557);
            str = "TNQNXKLKK";
        }
        strQqqq0071qq0071 = vvwwwvw.qqqq0071qq0071(str, cQ00710071qq0071q0071, cQ00710071qq0071q00712);
        int intExtra32 = intentRegisterReceiver.getIntExtra(vvwwwvw.qqqq0071qq0071("VN^LR", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124203)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124024))), -1);
        intExtra = intentRegisterReceiver.getIntExtra(vvwwwvw.qqqq0071qq0071("}5Ex\u001a", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124169)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396207)), 100);
        if (intExtra > 0) {
        }
        map.put(vvwwwvw.qqqq0071qq0071("\r\rx\u000b\u000b\b", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396062), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039556)), strQqqq0071qq0071);
        return map;
    }

    public static long d0064006400640064d0064() {
        neennee neenneeVar = new neennee(Environment.getDataDirectory().getPath());
        long jR0072rrrr0072 = neenneeVar.r0072rrrr0072();
        long jR00720072rrr0072 = neenneeVar.r00720072rrr0072();
        long j2 = 0;
        if (jR0072rrrr0072 != 0 && jR00720072rrr0072 != 0) {
            j2 = ((((jR0072rrrr0072 * jR00720072rrr0072) >> 20) << 20) / 10) * 10;
        }
        String str = a0061aa0061aa;
        nnnnnen.y00790079y0079y0079(str, vvwwwvw.qq0071q0071qq0071("v j", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396180), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089395988), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266928))));
        nnnnnen.nennnen.y0079007900790079yy(str, vvwwwvw.qqqq0071qq0071("\u0010;10m@@0%&c24d</?xLCMKE~", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266907)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039561)) + j2);
        return j2;
    }

    @Nonnull
    public static nneneen d006400640064d00640064(@Nonnull ydydyyd ydydyydVar) throws InterruptedException {
        return neneeen.jj006A006Aj006Aj(ydydyydVar.h0068h00680068h0068);
    }

    public static vvvvvwv.GenericLocation d006400640064d0064d(@Nullable Location location, boolean z) {
        if (location == null) {
            return null;
        }
        return new vvvvvwv.GenericLocation(location.getLatitude(), location.getLongitude(), location.hasAccuracy() ? Float.valueOf(location.getAccuracy()) : null, neeeenn.yy007900790079yy(location), z);
    }

    public static String d006400640064dd0064(@Nonnull ydydyyd ydydyydVar) {
        return ydyddyy.yyydddy.cc00630063cc0063(ydydyydVar.h0068h00680068h0068.getContentResolver(), vvwwwvw.qq0071q0071qq0071("\u0014\u0014$\u0012\u0018\u001a\u001a\u0016\r\u0015\u001a\u0004\u0017\b\u0016\u0015\t\r\u0005\u0010z\u007f\byy\u0003zx", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396113), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039760), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396201)));
    }

    @Nonnull
    public static Map<String, String> d00640064d006400640064(@Nullable String str, @Nullable Set<String> set, @Nonnull String str2) throws IOException {
        HashMap map = new HashMap();
        if (str != null && set != null) {
            File file = new File(str);
            if (file.exists()) {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            List<String> listKkk006Bkkkk = nenenee.kkk006Bkkkk(line, str2);
                            if (!listKkk006Bkkkk.isEmpty()) {
                                String strTrim = listKkk006Bkkkk.get(0).trim();
                                if (strTrim.length() != 0 && set.contains(strTrim)) {
                                    map.put(strTrim, listKkk006Bkkkk.size() > 1 ? listKkk006Bkkkk.get(1).trim() : "");
                                }
                            }
                        } finally {
                        }
                    }
                    bufferedReader.close();
                } catch (IOException e2) {
                    nnnnnen.nennnen.yyy0079y0079y(a0061aa0061aa, vvwwwvw.qqqq0071qq0071("\u0013\u0010\u001eH\u0011\u0015\f\u0014C_Af`gia_:\u0015\u0016", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396166), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396201)), e2.toString());
                }
            }
        }
        return map;
    }

    public static long d00640064d00640064d(@Nonnull ydydyyd ydydyydVar) throws InterruptedException {
        long jDd0064006400640064d = dd0064006400640064d(ydydyydVar.h0068h00680068h0068.getApplicationInfo().dataDir);
        return jDd0064006400640064d != 0 ? jDd0064006400640064d : ddd00640064d0064(ydydyydVar);
    }

    public static String d00640064d0064d0064() {
        return yydyydd.g0067gg0067g0067();
    }

    @Nonnull
    public static String d00640064dd00640064() throws IOException {
        HashSet hashSet = new HashSet();
        vvwwwvw.qqqq0071qq0071(" 7>$>B.8", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396154), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266922)));
        Collections.addAll(hashSet, vvwwwvw.qq0071q0071qq0071("\u001e\n\u0015\u0015tA3w", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124223)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089395990), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039557)));
        Map<String, String> mapD00640064d006400640064 = d00640064d006400640064(vvwwwvw.qqqq0071qq0071("\u0003EHF3\u007f?8IFLEG", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266760)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124026))), hashSet, vvwwwvw.qqqq0071qq0071("S", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089395977), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124020))));
        String str = a0061aa0061aa;
        nnnnnen.y00790079y0079y0079(str, vvwwwvw.qq0071q0071qq0071("\u0013\u0018\u0013", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266944)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124109)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039555)));
        nnnnnen.nennnen.y0079007900790079yy(str, vvwwwvw.qqqq0071qq0071("xu\u0004[ryTxow'xjxxtoec8\u001d", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396002), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396202)) + mapD00640064d006400640064);
        String str2 = mapD00640064d006400640064.get(vvwwwvw.qq0071q0071qq0071("\u0003\u001a!\u0007!%\u0011\u001b", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266808)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266754)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396201)));
        return str2 == null ? "" : str2;
    }

    public static String d00640064ddd0064(@Nonnull ydydyyd ydydyydVar) {
        if (!ydyddyy.yyyyyyd.g006700670067ggg()) {
            return null;
        }
        try {
            Object systemService = ydydyydVar.h0068h00680068h0068.getApplicationContext().getSystemService(vvwwwvw.qqqq0071qq0071("3*0.$", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039741), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039555)));
            if (!(systemService instanceof TelephonyManager)) {
                return null;
            }
            TelephonyManager telephonyManager = (TelephonyManager) systemService;
            HashMap map = new HashMap();
            try {
                String networkOperator = telephonyManager.getNetworkOperator();
                String networkCountryIso = telephonyManager.getNetworkCountryIso();
                String networkOperatorName = telephonyManager.getNetworkOperatorName();
                if (networkOperator != null && !"".equals(networkOperator.trim())) {
                    map.put(vvwwwvw.qq0071q0071qq0071("\u000e5", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266756)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266923)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039554)), networkOperator);
                }
                if (networkOperatorName != null && !"".equals(networkOperatorName.trim())) {
                    map.put(vvwwwvw.qqqq0071qq0071("Ft\u0018", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124131)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396207)), networkOperatorName);
                }
                if (networkCountryIso != null && !"".equals(networkCountryIso.trim())) {
                    map.put(vvwwwvw.qqqq0071qq0071("k_Zclg", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396076), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396202)), networkCountryIso);
                }
            } catch (SecurityException e2) {
                nnnnnen.nennnen.y0079007900790079yy(a0061aa0061aa, vvwwwvw.qqqq0071qq0071("f=a\u000bPe@\u0002aog<XU8cLO|yroFO;\u000f{\u001e\u0002ZAO", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039697), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266925))) + e2.toString());
                yyyydyd.g0067g006700670067g(e2);
            } catch (Exception e3) {
                nnnnnen.nennnen.y00790079yy0079y(a0061aa0061aa, e3.toString());
            }
            ydyddyy.yydyddy yydyddyVar = new ydyddyy().new yydyddy(ydydyydVar.h0068h00680068h0068);
            boolean zCc0063ccc0063 = yydyddyVar.cc0063ccc0063(vvwwwvw.qq0071q0071qq0071("BPGVTOK\u0016YO]YVabY``!589<KLYAEKC^LPEDXNUU", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089395992), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266809)), (char) (2089396202 ^ jhjjhjj.qqqqq0071q0071())), ydydyydVar.h0068h00680068h0068.getPackageName());
            boolean zCc0063ccc00632 = yydyddyVar.cc0063ccc0063(vvwwwvw.qq0071q0071qq0071("\".#0,%\u001fg)\u001d)#\u001e'&\u001b \u001e\\nono|{\u0007iteuuf\u007fkm`]ochf", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396148), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039576), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266927))), ydydyydVar.h0068h00680068h0068.getPackageName());
            if (!zCc0063ccc0063 && !zCc0063ccc00632) {
                return ddd0064d0064d(map);
            }
            if (zCc0063ccc0063) {
                dd00640064dd0064(ydydyydVar.h0068h00680068h0068, telephonyManager, map);
            }
            dd00640064d00640064(telephonyManager, map);
            return ddd0064d0064d(map);
        } catch (SecurityException e4) {
            nnnnnen.nennnen.y0079007900790079yy(a0061aa0061aa, vvwwwvw.qq0071q0071qq0071(" =.:f8**85&_&0\u001e*/#'\u001fV&\u001a& \u001b$#\u0018\u001d\u001bK", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266834)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266853)), (char) (1602039555 ^ jhhjhjj.qq00710071q0071q0071())) + e4.toString());
            yyyydyd.g0067g006700670067g(e4);
            return null;
        } catch (Exception e5) {
            nnnnnen.nennnen.y00790079yy0079y(a0061aa0061aa, e5.toString());
            return null;
        }
    }

    public static boolean d0064d0064006400640064(@Nullable nnnnenn nnnnennVar) {
        if (nnnnennVar == null) {
            throw new IllegalArgumentException(vvwwwvw.qqqq0071qq0071("\u0005:7\u0005\u001dZf#G\u0019\u001b6e\u0017m\u000b\u0002f\u0016%A", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124168)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396207)));
        }
        TimeZone timeZone = TimeZone.getDefault();
        if (timeZone == null) {
            nnnnnen.nennnen.yyyyyy0079(a0061aa0061aa, vvwwwvw.qqqq0071qq0071("\b\u0007\u0017w\u000e\u0013\f\u0002\u0018\u0018\u0010t\u001b\u0014\u001eiPws|\u0001zz", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266893)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124023))));
            return false;
        }
        nnnnennVar.aa0061aaa0061 = timeZone.getRawOffset() / DateTimeConstants.MILLIS_PER_MINUTE;
        nnnnennVar.a00610061aaa0061 = timeZone.getDSTSavings() / DateTimeConstants.MILLIS_PER_MINUTE;
        String str = a0061aa0061aa;
        nnnnnen.y00790079y0079y0079(str, vvwwwvw.qqqq0071qq0071("E\u00079U", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396145), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124018))));
        nnnnnen.nennnen.y0079007900790079yy(str, vvwwwvw.qqqq0071qq0071("jguThkbVjh^Ae\\d.\u0013Vdd3WSR(", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124171)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396206)) + nnnnennVar.a00610061aaa0061 + vvwwwvw.qqqq0071qq0071("d-4.\u001801?2B\f", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396174), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039557)) + nnnnennVar.aa0061aaa0061);
        return true;
    }

    public static String d0064d006400640064d(ydydyyd ydydyydVar) {
        vvwwwvw.qqqq0071qq0071("d", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396058), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396204));
        String strTtt0074007400740074 = new ydyddyy.yydddyy(ydydyydVar).ttt0074007400740074();
        ydyddyy.ydyyddy ydyyddyVar = new ydyddyy().new ydyyddy(ydydyydVar.h0068h00680068h0068, strTtt0074007400740074, ydyddyy.ydydydy.nn006En006Enn);
        int iC00630063006300630063c = ydyyddyVar.c00630063006300630063c();
        String strCccccc0063 = ydyyddyVar.cccccc0063();
        StringBuilder sb = new StringBuilder();
        sb.append(strTtt0074007400740074);
        sb.append(vvwwwvw.qqqq0071qq0071("\u0019", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039727), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396200)));
        if (strCccccc0063 == null) {
            strCccccc0063 = vvwwwvw.qq0071q0071qq0071("!", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396202), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266816)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266928)));
        }
        sb.append(strCccccc0063);
        sb.append(vvwwwvw.qqqq0071qq0071("S", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396213), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124017))));
        sb.append(iC00630063006300630063c == -1 ? vvwwwvw.qqqq0071qq0071("W", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266758)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396203)) : Integer.valueOf(iC00630063006300630063c));
        String strOo006F006F006F006Fo = neeenen.oo006Fooo006F().oo006F006F006F006Fo();
        sb.append(vvwwwvw.qq0071q0071qq0071("l", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124105)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266917)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266923))));
        if (strOo006F006F006F006Fo == null) {
            strOo006F006F006F006Fo = vvwwwvw.qq0071q0071qq0071("\u000b", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135123999)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266883)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266926)));
        }
        sb.append(strOo006F006F006F006Fo);
        String str = a0061aa0061aa;
        nnnnnen.y00790079y0079y0079(str, vvwwwvw.qq0071q0071qq0071("\u0007\u0002\u0010\u0019", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266818)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396060), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039552)));
        nnnnnen.nennnen.y0079007900790079yy(str, vvwwwvw.qq0071q0071qq0071("|+*%!\u001a\u0017)\u001d\" Px\u001d\u0014\u001cK", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124004)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396000), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039555)) + sb.toString());
        return sb.toString();
    }

    @Nullable
    public static String d0064d00640064d0064(@Nonnull StringBuilder sb) throws InterruptedException {
        if (!neeenen.oo006Fooo006F().o006F006F006F006Fo006F()) {
            List<String> listDd006400640064d0064 = dd006400640064d0064();
            StringBuilder sb2 = new StringBuilder();
            Iterator<String> it = listDd006400640064d0064.iterator();
            while (it.hasNext()) {
                sb2.append(it.next());
            }
            sb.append(listDd006400640064d0064.size());
            return nenenee.r0072rr007200720072(sb2.toString());
        }
        List<String> listO006Foooo006F = neeenen.oo006Fooo006F().o006Foooo006F(vvwwwvw.qq0071q0071qq0071("\u0010SXQQAH\t?GEJH", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039638), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124216)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039556)));
        if (listO006Foooo006F == null || listO006Foooo006F.isEmpty() || listO006Foooo006F.size() != 2) {
            return null;
        }
        String str = listO006Foooo006F.get(0);
        sb.append(listO006Foooo006F.get(1));
        return str;
    }

    @Nonnull
    public static vvvvvwv.vwvvvwv d0064d0064d00640064() {
        return nnennee.r00720072007200720072r();
    }

    @Nullable
    public static String d0064d0064d0064d() {
        StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
        if (stackTrace.length > 0) {
            String className = stackTrace[stackTrace.length - 1].getClassName();
            if (!className.equals(vvwwwvw.qqqq0071qq0071("x*\\?\rf*3Z\u0013\u000ewab~\u0010Qa~$ \u001cp/7.}W2\u0015X]@1", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266906)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039554))) && !className.equals(vvwwwvw.qq0071q0071qq0071("\" ,7+.q8?:<.7x\u001a.B8F6%G5GJ", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396150), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124142)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396202)))) {
                int iLastIndexOf = className.lastIndexOf(vvwwwvw.qqqq0071qq0071("@", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089395993), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266922))));
                return iLastIndexOf != -1 ? className.substring(iLastIndexOf + 1) : className;
            }
        }
        return null;
    }

    public static int d0064d0064dd0064() {
        int iOooooo006F = neeenen.oo006Fooo006F().oooooo006F();
        return iOooooo006F <= 0 ? Runtime.getRuntime().availableProcessors() : iOooooo006F;
    }

    public static neneene d0064dd006400640064() throws InterruptedException {
        neneene neneeneVarOooo006Fo006F = neeenen.oo006Fooo006F().oooo006Fo006F();
        return neneeneVarOooo006Fo006F != null ? neneeneVarOooo006Fo006F : nnneene.r00720072rr0072r();
    }

    public static String d0064dd00640064d(@Nonnull ydydyyd ydydyydVar) {
        return ydyddyy.yyydddy.cc00630063cc0063(ydydyydVar.h0068h00680068h0068.getContentResolver(), vvwwwvw.qqqq0071qq0071("UYXV]g[]hbb", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396117), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124022))));
    }

    @Nullable
    public static String d0064dd0064d0064(@Nonnull ydydyyd ydydyydVar) throws InterruptedException {
        String str = a0061aa0061aa;
        nnnnnen.nennnen.y0079007900790079yy(str, vvwwwvw.qqqq0071qq0071("HES\"BRD=>\u001e@D<9EBC9=Btt", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039630), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124021))));
        StringBuilder sb = new StringBuilder();
        if (Thread.currentThread().isInterrupted()) {
            return "";
        }
        try {
            Object systemService = ydydyydVar.h0068h00680068h0068.getApplicationContext().getSystemService(vvwwwvw.qqqq0071qq0071("3\u0006\u001b5d", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124209)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266925))));
            if (!(systemService instanceof TelephonyManager)) {
                return "";
            }
            TelephonyManager telephonyManager = (TelephonyManager) systemService;
            String strQqqq0071qq0071 = vvwwwvw.qqqq0071qq0071("\u0005\u001d\u0019\u001b\u001b\"\u0018", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039718), (char) ((-1135124021) ^ jjhjhjj.q00710071qq0071q0071()));
            if (telephonyManager.getPhoneType() == 1) {
                strQqqq0071qq0071 = telephonyManager.getNetworkOperatorName();
            }
            sb.append(strQqqq0071qq0071);
            sb.append(telephonyManager.getSimCountryIso());
            sb.append(((dd00640064006400640064() / 1024.0f) / 1024.0f) / 1024.0f);
            yddddyd yddddydVar = new yddddyd(ydydyydVar);
            int iGg00670067gg0067 = yddddydVar.gg00670067gg0067();
            int iGgg0067gg0067 = yddddydVar.ggg0067gg0067();
            if (iGg00670067gg0067 >= iGgg0067gg0067) {
                sb.append(iGg00670067gg0067);
                sb.append(vvwwwvw.qq0071q0071qq0071("f", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039660), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039673), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039557)));
                sb.append(iGgg0067gg0067);
            } else {
                sb.append(iGgg0067gg0067);
                sb.append(vvwwwvw.qq0071q0071qq0071("\u0003", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039668), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396220), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396204)));
                sb.append(iGg00670067gg0067);
            }
            nnnnnen.nennnen.y0079007900790079yy(str, vvwwwvw.qq0071q0071qq0071("\\{\b\t\u0007\r\u0007@\t\b\u0018gu{p\u0017\u0010\u001a", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089395993), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266895)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039552)));
            sb.append(d0064dddd0064());
            nnnnnen.nennnen.y0079007900790079yy(str, vvwwwvw.qqqq0071qq0071("x\u0016 \u001f\u001b\u001f\u0017N\u0015\u0012 w\u000f\u0016p\u0015\f\u0014", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124217)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396206)));
            sb.append(d00640064dd00640064());
            sb.append(ydyddyy.yddddyy.uu007500750075uu);
            sb.append(vvwwwvw.qqqq0071qq0071("{", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039666), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396197)));
            sb.append(ydyddyy.yddddyy.u0075007500750075uu);
            sb.append(vvwwwvw.qq0071q0071qq0071("p", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266912)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396200), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124020))));
            sb.append(ydyddyy.yddddyy.u0075uuu0075u);
            sb.append(vvwwwvw.qq0071q0071qq0071("\u001f", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266800)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266710)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039552)));
            sb.append(ydyddyy.yddddyy.uu0075uu0075u);
            sb.append(vvwwwvw.qqqq0071qq0071("H", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266764)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039553)));
            sb.append(ydyddyy.yddddyy.yyyyydy.uu0075u00750075u);
            nnnnnen.nennnen.y0079007900790079yy(str, vvwwwvw.qq0071q0071qq0071("@WyCKL8*n\f\u001b\u001bh\n+h}k\u0006d1\b.Z\\~y\u001cAe\t\u0019P!Kx", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266869)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396109), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124022))) + sb.toString() + vvwwwvw.qq0071q0071qq0071("9", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266868)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124127)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124017))));
            return nenenee.r0072rr007200720072(sb.toString());
        } catch (SecurityException e2) {
            nnnnnen.nennnen.y0079007900790079yy(a0061aa0061aa, vvwwwvw.qq0071q0071qq0071("1PCQ\u007fSGIYXK\u0007O[KY`V\\V\u0010aWea^ijahh\u001b", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266927)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396170), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124024))) + e2.toString());
            yyyydyd.g0067g006700670067g(e2);
            return "";
        } catch (Exception e3) {
            nnnnnen.nennnen.y00790079yy0079y(a0061aa0061aa, e3.toString());
            return "";
        }
    }

    public static String d0064ddd00640064() {
        Locale locale = Locale.getDefault();
        StringBuilder sb = new StringBuilder();
        String language = locale.getLanguage();
        if (language != null) {
            sb.append(language);
            String country = locale.getCountry();
            if (country != null) {
                sb.append(vvwwwvw.qq0071q0071qq0071(".", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039627), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266778)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039552)));
                sb.append(country);
            }
        }
        return sb.toString();
    }

    @Nonnull
    public static String d0064dddd0064() throws IOException {
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, vvwwwvw.qqqq0071qq0071("(o\u001d2N*\u0010] ", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124006)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396207)), vvwwwvw.qqqq0071qq0071("\fr\u0014'|;jw", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124016)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266928))), vvwwwvw.qqqq0071qq0071("\"3?5,6", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266781)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124026))));
        Map<String, String> mapD00640064d006400640064 = d00640064d006400640064(vvwwwvw.qq0071q0071qq0071("\u0010\u0007\u007fo\u001bY\u0005\u0005A($OO", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039711), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266716)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124018))), new HashSet(arrayList), vvwwwvw.qqqq0071qq0071("\r", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266750)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396203)));
        String str = a0061aa0061aa;
        nnnnnen.y00790079y0079y0079(str, vvwwwvw.qqqq0071qq0071("[|v", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124149)), (char) ((-989266928) ^ jjjjhjj.q0071q00710071qq0071())));
        nnnnnen.nennnen.y0079007900790079yy(str, vvwwwvw.qqqq0071qq0071("\tTgXwQ\u001b#]\u0005-(i|k\u0011aL\u0006u\u001e", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396163), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124019))) + mapD00640064d006400640064);
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = mapD00640064d006400640064.get((String) it.next());
            if (str2 != null) {
                sb.append(str2);
                sb.append(vvwwwvw.qq0071q0071qq0071(" ", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039577), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039714), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266923))));
            }
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.lastIndexOf(vvwwwvw.qq0071q0071qq0071("{", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396044), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039695), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124021)))));
        }
        return sb.toString().trim();
    }

    public static long dd00640064006400640064() {
        neennee neenneeVar = new neennee(Environment.getDataDirectory().getPath());
        return neenneeVar.rr0072rrr0072() * neenneeVar.r00720072rrr0072();
    }

    public static long dd0064006400640064d(String str) {
        if (str == null) {
            nnnnnen.nennnen.y0079007900790079yy(a0061aa0061aa, vvwwwvw.qqqq0071qq0071("\u0016?Eq4DEuKAF?zBOML\u007fOWOP\u0005VH\\Q", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039631), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124017))));
            return 0L;
        }
        long jO006Fo006F006F006Fo = neeenen.oo006Fooo006F().o006Fo006F006F006Fo(str);
        nnnnnen.nennnen.y0079007900790079yy(a0061aa0061aa, vvwwwvw.qq0071q0071qq0071("\u000b26`!/.\\0$'\u001eW\u001d($!R\u007f\u0012$\u0018$\u0012r\f\u001e\u0011\r\u0019\u000b\u0017C\t\u0011\u0013?\u000f~\u0011\u0004T", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396067), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266880)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396206)) + str + vvwwwvw.qqqq0071qq0071("uh", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266814)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266923))) + jO006Fo006F006F006Fo);
        return jO006Fo006F006F006Fo;
    }

    @Nonnull
    public static List<String> dd006400640064d0064() {
        ArrayList arrayList = new ArrayList();
        File file = new File(vvwwwvw.qqqq0071qq0071("Oc7\u001a\u001b`D^\\\n\u000b+t6", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124192)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396207)));
        String strQq0071q0071qq0071 = vvwwwvw.qq0071q0071qq0071("Y\"^,", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039720), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039629), (char) (2089396207 ^ jhjjhjj.qqqqq0071q0071()));
        String[] list = file.list();
        if (list == null) {
            return arrayList;
        }
        for (String str : list) {
            if (str != null && str.endsWith(strQq0071q0071qq0071)) {
                arrayList.add(new StringBuilder(str).substring(0, r7.length() - 4));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void dd00640064d00640064(TelephonyManager telephonyManager, Map<String, String> map) {
        List<NeighboringCellInfo> list;
        if (ydyddyy.yddddyy.yyyyydy.uuu007500750075u >= ydyddyy.yddddyy.ydyyydy.u0075u00750075u0075 || !ydyddyy.yyyyyyd.g0067g0067ggg()) {
            return;
        }
        try {
            Method methodQ0071qqq00710071q = vwvvwvw.q0071qqq00710071q(TelephonyManager.class, vvwwwvw.qq0071q0071qq0071("\r.r\u0007\b\u000e\fpKuX\fY}!\u00067\u0017\u001e-K[", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396032), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039586), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124019))), new Class[0]);
            if (methodQ0071qqq00710071q != null) {
                Object objQ00710071q007100710071q = vwvvwvw.q00710071q007100710071q(telephonyManager, methodQ0071qqq00710071q, new Object[0]);
                list = objQ00710071q007100710071q instanceof List ? (List) objQ00710071q007100710071q : null;
            }
            if (list == null || list.size() <= 0) {
                return;
            }
            for (NeighboringCellInfo neighboringCellInfo : list) {
                if (neighboringCellInfo.getCid() != -1 && neighboringCellInfo.getRssi() != 99 && (String.valueOf(neighboringCellInfo.getCid()).equalsIgnoreCase(map.get(vvwwwvw.qq0071q0071qq0071("r]\b", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266901)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124184)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124019))))) || String.valueOf(neighboringCellInfo.getCid()).equalsIgnoreCase(map.get(vvwwwvw.qq0071q0071qq0071("HC]\u000f", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039564), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124181)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124019))))))) {
                    map.put(vvwwwvw.qqqq0071qq0071("~xlObe", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266858)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124022))), String.valueOf(neighboringCellInfo.getRssi()));
                }
            }
        } catch (SecurityException e2) {
            nnnnnen.nennnen.y0079007900790079yy(a0061aa0061aa, vvwwwvw.qqqq0071qq0071("]zkw$ugg\u0006\u0003s-s}kw\r\u0001\u0005|4\u0004w\u0004\u000e\t\u0012\u0011\u0006\u000b\t9", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266796)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266924))) + e2.getMessage());
            yyyydyd.g0067g006700670067g(e2);
        } catch (Exception e3) {
            nnnnnen.nennnen.y00790079yy0079y(a0061aa0061aa, e3.toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x01c2, code lost:
    
        if (r10.equalsIgnoreCase(com.threatmetrix.internal.rl.profiling.ydyddyy.yddddyy.yyyyydy.u00750075u00750075u) != false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x01c4, code lost:
    
        r3 = 0;
        r12 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x01f6, code lost:
    
        if (r10.equalsIgnoreCase(java.lang.String.valueOf(com.threatmetrix.internal.rl.profiling.ydyddyy.yddddyy.uu00750075uuu)) != false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0224, code lost:
    
        if (r10.equalsIgnoreCase(com.threatmetrix.internal.rl.profiling.ydyddyy.yddddyy.u007500750075uuu) != false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x024b, code lost:
    
        if (r10.equalsIgnoreCase(com.threatmetrix.internal.rl.profiling.ydyddyy.yddddyy.uuuu0075uu) != false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0273, code lost:
    
        if (r10.equalsIgnoreCase(com.threatmetrix.internal.rl.profiling.ydyddyy.yddddyy.u0075uu0075uu) != false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x02a4, code lost:
    
        if (r10.equalsIgnoreCase(com.threatmetrix.internal.rl.profiling.ydyddyy.yddddyy.u00750075u0075uu) != false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x02d5, code lost:
    
        if (r10.equalsIgnoreCase(com.threatmetrix.internal.rl.profiling.ydyddyy.yddddyy.uuu00750075uu) != false) goto L41;
     */
    @Nonnull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List<String> dd00640064d0064d(@Nonnull ydydyyd ydydyydVar, @Nullable List<String> list) throws InterruptedException, PackageManager.NameNotFoundException {
        int i2;
        boolean zExists;
        boolean zC00630063ccc0063;
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            char c2 = 0;
            String[] strArrOo006Fo006F006Fo = neeenen.oo006Fooo006F().oo006Fo006F006Fo((String[]) list.toArray(new String[0]));
            String str = ydyddyy.yddddyy.uuuu0075uu;
            ydyddyy.yydyddy yydyddyVar = new ydyddyy().new yydyddy(ydydyydVar.h0068h00680068h0068);
            HashMap map = new HashMap();
            int i3 = 0;
            int size = 0;
            while (i3 < list.size()) {
                String str2 = list.get(i3);
                if (Thread.currentThread().isInterrupted()) {
                    throw new InterruptedException();
                }
                if (str2.startsWith(vvwwwvw.qqqq0071qq0071("ace]1%$", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396039), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396202)))) {
                    try {
                        URI uri = new URI(str2);
                        if (uri.getScheme() != null) {
                            zExists = new File(uri).exists();
                            zC00630063ccc0063 = zExists;
                        } else {
                            nnnnnen.nennnen.y0079007900790079yy(a0061aa0061aa, vvwwwvw.qqqq0071qq0071("\u0013/8<66rHDu>=MyPNI}RCIGPI\u0005LYWV$\u000b", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039788), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124025))) + uri);
                            zC00630063ccc0063 = false;
                        }
                    } catch (URISyntaxException e2) {
                        nnnnnen.nennnen.yy00790079y0079y(a0061aa0061aa, vvwwwvw.qqqq0071qq0071("_R\\U]_YPN\tKOKHO\u0003WSL", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039598), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039559)), e2);
                    }
                } else {
                    if (str2.startsWith(vvwwwvw.qq0071q0071qq0071("D29F\u000e\u0004\u0005", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266884)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039585), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039552)))) {
                        String strSubstring = str2.substring(7);
                        if (str != null && nenenee.r0072r0072r00720072(strSubstring)) {
                            zExists = str.contains(strSubstring);
                            zC00630063ccc0063 = zExists;
                        }
                    } else if (str2.startsWith(vvwwwvw.qq0071q0071qq0071("40-\u0001vw", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396116), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266777)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266923))))) {
                        zC00630063ccc0063 = yydyddyVar.c00630063ccc0063(str2.substring(6), ydyddyy.ydydydy.n006Enn006Enn);
                    } else {
                        if (str2.startsWith(vvwwwvw.qqqq0071qq0071("WXXX\u001d\u0011\u0014", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124181)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039558)))) {
                            String[] strArrSplit = str2.substring(7).split(vvwwwvw.qq0071q0071qq0071("=!", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039765), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266841)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266923))), 2);
                            if (strArrSplit.length >= 2) {
                                String str3 = strArrSplit[c2];
                                String str4 = strArrSplit[1];
                                if (!str3.equals(vvwwwvw.qq0071q0071qq0071("$#c\u001a/%*$O\u001a\u000b\u001a\u001d\u0015\u001d\u001e?v\u0005{~\n~\rf", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039631), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396206), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039553)))) {
                                    if (!str3.equals(vvwwwvw.qq0071q0071qq0071("f\u007fd?x\t\u00120 r\u0016/F-\u0019>3", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396127), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124051)), (char) (1602039558 ^ jhhjhjj.qq00710071q0071q0071())))) {
                                        if (!str3.equals(vvwwwvw.qq0071q0071qq0071("hf&[odha,syqg", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039695), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396213), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266923))))) {
                                            if (!str3.equals(vvwwwvw.qqqq0071qq0071("0.m#7,0)s;)0=", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039785), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396197)))) {
                                                if (!str3.equals(vvwwwvw.qqqq0071qq0071("\u0003\u0001@u\n~\u0003{F\u0002\n\u000f\u0011", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266820)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396196)))) {
                                                    if (!str3.equals(vvwwwvw.qq0071q0071qq0071("RP\u0010EYNRK\u0016^]P^", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396014), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396208), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266926))))) {
                                                        if (!str3.equals(vvwwwvw.qq0071q0071qq0071("l.\u001f\u0014Y\u0012G\u007f{{)", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266794)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124214)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124018))))) {
                                                            Map map2 = (Map) map.get(str3);
                                                            if (map2 == null) {
                                                                map2 = new HashMap();
                                                                map.put(str3, map2);
                                                            }
                                                            map2.put(str4, str2);
                                                            c2 = 1;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            c2 = 0;
                        }
                        i3++;
                        c2 = 0;
                    }
                    zC00630063ccc0063 = false;
                }
                if (zC00630063ccc0063) {
                    arrayList.add(str2);
                } else if (c2 == 0) {
                    size++;
                }
                i3++;
                c2 = 0;
            }
            if (!map.isEmpty()) {
                HashMap map3 = new HashMap();
                if (ydyddyy.yddddyy.yyyyydy.uuu007500750075u < ydyddyy.yddddyy.ydyyydy.u00750075uu00750075) {
                    map3.putAll(d00640064d006400640064(vvwwwvw.qqqq0071qq0071("\u001fUWYUjbk&iljl", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266691)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124017))), map.keySet(), vvwwwvw.qq0071q0071qq0071("P", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396096), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266833)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396204))));
                    map3.putAll(d00640064d006400640064(vvwwwvw.qqqq0071qq0071(" elgi[d'[odha,orPR", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039566), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266917))), map.keySet(), vvwwwvw.qq0071q0071qq0071("?", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124020)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396000), (char) (1602039558 ^ jhhjhjj.qq00710071q0071q0071()))));
                }
                for (Map.Entry entry : map.entrySet()) {
                    String strDdddd00640064 = (String) map3.get(entry.getKey());
                    if (strDdddd00640064 == null) {
                        strDdddd00640064 = ddddd00640064((String) entry.getKey());
                    }
                    if (strDdddd00640064 != null) {
                        String str5 = (String) ((Map) entry.getValue()).get(strDdddd00640064);
                        if (str5 != null) {
                            arrayList.add(str5);
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        String str6 = (String) ((Map) entry.getValue()).get(vvwwwvw.qqqq0071qq0071("4.0", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266930)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039556)));
                        if (str6 != null) {
                            i2++;
                            arrayList.add(str6);
                        }
                    } else {
                        i2 = 0;
                    }
                    size += ((Map) entry.getValue()).size() - i2;
                }
            }
            nnnnnen.y00790079y0079y0079(a0061aa0061aa, vvwwwvw.qqqq0071qq0071("Q\u001e~IFf\u0006x", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039779), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039553)) + size + vvwwwvw.qq0071q0071qq0071("M", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039772), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396207), (char) (1602039556 ^ jhhjhjj.qq00710071q0071q0071())) + list.size());
            if (strArrOo006Fo006F006Fo != null && strArrOo006Fo006F006Fo.length > 0) {
                for (String str7 : strArrOo006Fo006F006Fo) {
                    arrayList.add(vvwwwvw.qqqq0071qq0071("y", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089395998), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124021))) + str7);
                }
            }
            Collections.sort(arrayList);
            if (!arrayList.isEmpty() && nnnnnen.yy007900790079y0079()) {
                nnnnnen.nennnen.y0079007900790079yy(a0061aa0061aa, vvwwwvw.qqqq0071qq0071("HRYSJ\u0007", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266701)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396203)) + nenenee.r007200720072r00720072(arrayList, vvwwwvw.qq0071q0071qq0071("l", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266781)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135123983)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266924)))));
            }
        }
        return arrayList;
    }

    private static void dd00640064dd0064(Context context, TelephonyManager telephonyManager, Map<String, String> map) {
        CdmaCellLocation cdmaCellLocation;
        String strQq0071q0071qq0071;
        String strValueOf;
        Map<String, String> mapT007400740074t00740074 = yddydyy.t007400740074t00740074(context);
        if (mapT007400740074t00740074 != null) {
            map.putAll(mapT007400740074t00740074);
        }
        if (ydyddyy.yyyyyyd.gg0067gggg() || ydyddyy.yyyyyyd.g00670067gggg()) {
            try {
                CellLocation cellLocation = telephonyManager.getCellLocation();
                if (cellLocation == null) {
                    return;
                }
                if (cellLocation instanceof GsmCellLocation) {
                    GsmCellLocation gsmCellLocation = (GsmCellLocation) telephonyManager.getCellLocation();
                    if (gsmCellLocation == null) {
                        return;
                    }
                    int lac = gsmCellLocation.getLac();
                    if (lac != -1) {
                        map.put(vvwwwvw.qqqq0071qq0071(",}\u0010", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396179), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124018))), String.valueOf(lac));
                    }
                    int cid = gsmCellLocation.getCid();
                    if (cid != -1) {
                        map.put(vvwwwvw.qqqq0071qq0071("cjf", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039678), (char) ((-1135124022) ^ jjhjhjj.q00710071qq0071q0071())), String.valueOf(cid));
                    }
                    int psc = gsmCellLocation.getPsc();
                    if (psc == -1) {
                        return;
                    }
                    strQq0071q0071qq0071 = vvwwwvw.qq0071q0071qq0071(":>/", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039555), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124087)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039552));
                    strValueOf = String.valueOf(psc);
                } else {
                    if (!(cellLocation instanceof CdmaCellLocation) || (cdmaCellLocation = (CdmaCellLocation) telephonyManager.getCellLocation()) == null) {
                        return;
                    }
                    int systemId = cdmaCellLocation.getSystemId();
                    if (systemId != -1) {
                        map.put(vvwwwvw.qq0071q0071qq0071("\u001d\u0014\u0010", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039610), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266689)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124017))), String.valueOf(systemId));
                    }
                    int baseStationId = cdmaCellLocation.getBaseStationId();
                    if (baseStationId != -1) {
                        map.put(vvwwwvw.qq0071q0071qq0071("Z9*5", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266715)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089395998), (char) ((-1135124022) ^ jjhjhjj.q00710071qq0071q0071())), String.valueOf(baseStationId));
                    }
                    int baseStationLatitude = cdmaCellLocation.getBaseStationLatitude();
                    if (baseStationLatitude != Integer.MAX_VALUE) {
                        map.put(vvwwwvw.qq0071q0071qq0071("uQGt \u0003", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039570), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396118), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266921))), String.valueOf(baseStationLatitude));
                    }
                    int baseStationLongitude = cdmaCellLocation.getBaseStationLongitude();
                    if (baseStationLongitude == Integer.MAX_VALUE) {
                        return;
                    }
                    strQq0071q0071qq0071 = vvwwwvw.qq0071q0071qq0071("VfQ]^V", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266701)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396037), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124021)));
                    strValueOf = String.valueOf(baseStationLongitude);
                }
                map.put(strQq0071q0071qq0071, strValueOf);
            } catch (SecurityException e2) {
                nnnnnen.nennnen.y0079007900790079yy(a0061aa0061aa, vvwwwvw.qqqq0071qq0071("d\u0004v\u00053\u0007z|\r\f~:\u0003\u000f~\r\u0014\n\u0010\nC\u0015\u000b\u0019\u0015\u0012\u001d\u001e\u0015\u001c\u001cN", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396201), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396197)) + e2.toString());
                yyyydyd.g0067g006700670067g(e2);
            } catch (Exception e3) {
                nnnnnen.nennnen.y00790079yy0079y(a0061aa0061aa, e3.toString());
            }
        }
    }

    public static String dd0064d006400640064(ydydyyd ydydyydVar) {
        return new ydyddyy.yydddyy(ydydyydVar).t0074t0074007400740074();
    }

    public static String dd0064d00640064d(ydydyyd ydydyydVar) {
        return yyddydd.g0067g0067g00670067(ydydyydVar.h0068h00680068h0068);
    }

    @Nullable
    public static String dd0064d0064d0064(long j2, long j3) throws InterruptedException {
        String strR0072rr007200720072 = nenenee.r0072rr007200720072(j2 + vvwwwvw.qqqq0071qq0071("[", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396162), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266926))) + j3);
        String str = a0061aa0061aa;
        nnnnnen.y00790079y0079y0079(str, vvwwwvw.qq0071q0071qq0071("\u000f\r\u001d", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396145), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396004), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396205)));
        nnnnnen.nennnen.y0079007900790079yy(str, vvwwwvw.qq0071q0071qq0071("76F\u00179K?:=,N<PB\u0018~", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039566), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266900)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039559)) + strR0072rr007200720072);
        return strR0072rr007200720072;
    }

    public static String dd0064dd00640064() {
        Locale locale = Locale.getDefault();
        StringBuilder sb = new StringBuilder();
        String language = locale.getLanguage();
        if (language != null) {
            sb.append(language);
            String country = locale.getCountry();
            if (country != null) {
                sb.append(vvwwwvw.qq0071q0071qq0071("X", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124013)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266693)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396201)));
                sb.append(country);
            }
        }
        return sb.toString();
    }

    public static String dd0064ddd0064(@Nonnull ydydyyd ydydyydVar) {
        if (!ydyddyy.yyyyyyd.g006700670067ggg() || !new ydyddyy().new yydyddy(ydydyydVar.h0068h00680068h0068).cc0063ccc0063(vvwwwvw.qqqq0071qq0071("y\b~\u000e\f\u0007\u0003M\u0011\u0007\u0015\u0011\u000e\u0019\u001a\u0011\u0018\u0018Xlops\u0003\u0004\u0011x|\u0003z\u0016\u0004\b|{\u0010\u0006\r\r", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396071), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266921))), ydydyydVar.h0068h00680068h0068.getPackageName())) {
            return null;
        }
        String strT0074t0074t00740074 = yddydyy.t0074t0074t00740074(ydydyydVar.h0068h00680068h0068);
        if (nenenee.rr00720072r00720072(strT0074t0074t00740074) && (ydyddyy.yyyyyyd.gg0067gggg() || ydyddyy.yyyyyyd.g00670067gggg())) {
            try {
                Object systemService = ydydyydVar.h0068h00680068h0068.getApplicationContext().getSystemService(vvwwwvw.qq0071q0071qq0071("|>/wP", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266913)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124073)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039558)));
                if (!(systemService instanceof TelephonyManager)) {
                    return null;
                }
                TelephonyManager telephonyManager = (TelephonyManager) systemService;
                CellLocation cellLocation = telephonyManager.getCellLocation();
                StringBuilder sb = new StringBuilder();
                Object objValueOf = "";
                if (cellLocation instanceof GsmCellLocation) {
                    GsmCellLocation gsmCellLocation = (GsmCellLocation) telephonyManager.getCellLocation();
                    int cid = gsmCellLocation.getCid();
                    int lac = gsmCellLocation.getLac();
                    if (cid == -1 && lac == -1) {
                        return null;
                    }
                    sb.append(vvwwwvw.qqqq0071qq0071("jwr`", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396157), (char) ((-989266921) ^ jjjjhjj.q0071q00710071qq0071())));
                    sb.append(cid == -1 ? "" : Integer.valueOf(cid));
                    sb.append(vvwwwvw.qq0071q0071qq0071("\n\u000b\f", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266758)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039768), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124024))));
                    if (lac != -1) {
                        objValueOf = Integer.valueOf(lac);
                    }
                    sb.append(objValueOf);
                    return sb.toString();
                }
                if (cellLocation instanceof CdmaCellLocation) {
                    CdmaCellLocation cdmaCellLocation = (CdmaCellLocation) telephonyManager.getCellLocation();
                    int baseStationId = cdmaCellLocation.getBaseStationId();
                    int systemId = cdmaCellLocation.getSystemId();
                    int networkId = cdmaCellLocation.getNetworkId();
                    if (baseStationId == -1 && systemId == -1 && networkId == -1) {
                        return null;
                    }
                    sb.append(vvwwwvw.qqqq0071qq0071("egqf`", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124050)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266918))));
                    sb.append(baseStationId == -1 ? "" : Integer.valueOf(baseStationId));
                    sb.append(vvwwwvw.qq0071q0071qq0071("C", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124154)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266693)), (char) (1602039558 ^ jhhjhjj.qq00710071q0071q0071())));
                    sb.append(systemId == -1 ? "" : Integer.valueOf(systemId));
                    sb.append(vvwwwvw.qq0071q0071qq0071("j", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266877)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124175)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039555)));
                    if (networkId != -1) {
                        objValueOf = Integer.valueOf(networkId);
                    }
                    sb.append(objValueOf);
                    return sb.toString();
                }
            } catch (SecurityException e2) {
                nnnnnen.nennnen.y0079007900790079yy(a0061aa0061aa, vvwwwvw.qqqq0071qq0071("2QDR\u0001THJZYL\bP\\LZaW]W\u0011bXfb_jkbii\u001c", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039624), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124025))) + e2.getMessage());
                yyyydyd.g0067g006700670067g(e2);
            } catch (Exception e3) {
                nnnnnen.nennnen.y0079007900790079yy(a0061aa0061aa, e3.toString());
            }
        }
        return strT0074t0074t00740074;
    }

    public static String ddd0064006400640064(@Nonnull ydydyyd ydydyydVar) {
        String strY00790079y0079yy;
        if (ydyddyy.yddddyy.yyyyydy.uuu007500750075u >= ydyddyy.yddddyy.ydyyydy.u0075u00750075u0075 && (strY00790079y0079yy = neenenn.y00790079y0079yy(ydydyydVar)) != null) {
            return strY00790079y0079yy;
        }
        try {
            String property = System.getProperty(vvwwwvw.qqqq0071qq0071("\u001d*+(^\"%#57\u0007/,.", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135123974)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039558)), null);
            String property2 = System.getProperty(vvwwwvw.qq0071q0071qq0071("*54/k-.*22\b&()", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266931)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039775), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266927))), null);
            if (nenenee.r0072r0072r00720072(property) && nenenee.r0072r0072r00720072(property2)) {
                String str = a0061aa0061aa;
                nnnnnen.nennnen.y0079007900790079yy(str, vvwwwvw.qq0071q0071qq0071("aj0\u000en\u0003Z1%6l_AB[\u001d\rX", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124034)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396187), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039557)) + property + vvwwwvw.qqqq0071qq0071("\u001e", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266703)), (char) (1602039558 ^ jhhjhjj.qq00710071q0071q0071())) + property2);
                if (!vvwwwvw.qqqq0071qq0071("DG", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039757), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266923))).equals(property2) && !vvwwwvw.qqqq0071qq0071("ik^[e`fii", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039552), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039559)).equals(property.toLowerCase())) {
                    return property + vvwwwvw.qqqq0071qq0071("^", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089395968), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266922))) + property2;
                }
                nnnnnen.nennnen.y0079007900790079yy(str, vvwwwvw.qq0071q0071qq0071("-LTVZRXR\fV\\eQ][W\u0014ehfpr", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266941)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124196)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124017))));
                return null;
            }
        } catch (SecurityException unused) {
            nnnnnen.nennnen.y00790079yy0079y(a0061aa0061aa, vvwwwvw.qqqq0071qq0071("\u0004\u0017\u0016)'\u001f+1\u0006\u001b)#\"0^\"-1&/8e(+,/>?lB>oADBD:HKA>M", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396035), (char) (1602039552 ^ jhhjhjj.qq00710071q0071q0071())));
        }
        return null;
    }

    public static long ddd006400640064d(@Nonnull ydydyyd ydydyydVar) throws InterruptedException {
        long jDd0064006400640064d = dd0064006400640064d(ydydyydVar.h0068h00680068h0068.getApplicationInfo().sourceDir);
        return jDd0064006400640064d != 0 ? jDd0064006400640064d : ddd00640064d0064(ydydyydVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long ddd00640064d0064(@Nonnull ydydyyd ydydyydVar) throws InterruptedException {
        long jCurrentTimeMillis;
        SharedPreferences sharedPreferences = ydydyydVar.h0068h00680068h0068.getSharedPreferences(vvwwwvw.qq0071q0071qq0071("nXje)D%E\u001c21\bd\u000f\nVer,!4L\r", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266806)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039670), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266924))), 0);
        try {
            jCurrentTimeMillis = ydyddyy.ydydddy.c00630063c0063c0063(sharedPreferences, vvwwwvw.qq0071q0071qq0071("\u0017,7+(<\u0016/?>6F\u001c?3;?9(\u001a\"7-", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124069)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039661), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039552)), 0L);
            try {
            } catch (ClassCastException unused) {
                nnnnnen.nennnen.y0079007900790079yy(a0061aa0061aa, vvwwwvw.qqqq0071qq0071("\u0006,\"/.2$8.(3-h>D<2m5?Cq\u0014$%5+!&\u001f", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039573), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266918))));
                if (jCurrentTimeMillis == 0) {
                }
                nnnnnen.nennnen.y0079007900790079yy(a0061aa0061aa, vvwwwvw.qqqq0071qq0071("^CxB\u0002kECd\u0010\u0018kR!3\rA\u007fi\u0005:y<9\u001e\u0012a){uB(\u0007]qj\u0002lv\u0010]e+\u007fe\b8\u007f\bH?\u0013sg\bL\u0019C\b\u001bw\u0010U6\u0003\r;\\l", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396219), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266925))) + jCurrentTimeMillis);
                return jCurrentTimeMillis;
            }
        } catch (ClassCastException unused2) {
            jCurrentTimeMillis = 0;
        }
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        if (jCurrentTimeMillis == 0) {
            nnnnnen.nennnen.y0079007900790079yy(a0061aa0061aa, vvwwwvw.qqqq0071qq0071(")-~UA \u0011GqWX=g\u0014W<I\tC\"x1\u0010EkG\u0016f?c\tp\u0017: _z&y\u0015\u0006f8Q(Ge\u0013I]", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039651), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124018))));
            jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            SharedPreferences.Editor editorCccc0063c0063 = ydyddyy.ydydddy.cccc0063c0063(sharedPreferences);
            if (editorCccc0063c0063 != null) {
                ydyddyy.ydydddy.cc0063cc00630063(vvwwwvw.qqqq0071qq0071("1DM?:L$;IF<J\u001e?1791\u001e\u000e\u0014'\u001b", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396186), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266923))), jCurrentTimeMillis, editorCccc0063c0063);
                editorCccc0063c0063.apply();
            }
        }
        nnnnnen.nennnen.y0079007900790079yy(a0061aa0061aa, vvwwwvw.qqqq0071qq0071("^CxB\u0002kECd\u0010\u0018kR!3\rA\u007fi\u0005:y<9\u001e\u0012a){uB(\u0007]qj\u0002lv\u0010]e+\u007fe\b8\u007f\bH?\u0013sg\bL\u0019C\b\u001bw\u0010U6\u0003\r;\\l", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396219), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266925))) + jCurrentTimeMillis);
        return jCurrentTimeMillis;
    }

    @Nullable
    public static String ddd0064d00640064(@Nonnull ydydyyd ydydyydVar) {
        try {
            String string = Settings.System.getString(ydydyydVar.h0068h00680068h0068.getContentResolver(), vvwwwvw.qqqq0071qq0071("WYk_Z]Xh\\ib", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039792), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124017))));
            if (string != null) {
                return string;
            }
        } catch (RuntimeException e2) {
            nnnnnen.nennnen.yyyyy0079y(a0061aa0061aa, vvwwwvw.qq0071q0071qq0071("\u0019K56@C7<:j37g()()65*.&]0!/.\"&\u001e)T\u001a\"$P\u0014\u0014$\u0016\u000f\u0010I\u0017\t\u0014\u000bD\u001f ", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396038), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124173)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039555)), e2.toString());
        }
        try {
            String string2 = Settings.Secure.getString(ydydyydVar.h0068h00680068h0068.getContentResolver(), vvwwwvw.qq0071q0071qq0071("\u0012\u001d'\u0018($%+ \u0018(\u001c)\"", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396003), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396205), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396204)));
            if (string2 != null) {
                return string2;
            }
        } catch (RuntimeException e3) {
            nnnnnen.nennnen.yyyyy0079y(a0061aa0061aa, vvwwwvw.qqqq0071qq0071("X\u000btu\b\u000b~\u0004\n:\u0003\u0007?\u007f\u0001\u007fhutium%wp~}q}u\u0001,\u001a\"$P\u001a#+\u001a0*)-(^,\u001e\u0011\bA\u001c%", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124062)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396196)), e3.toString());
        }
        try {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            if (defaultAdapter != null) {
                return defaultAdapter.getName();
            }
            return null;
        } catch (Exception e4) {
            nnnnnen.nennnen.yyyyy0079y(a0061aa0061aa, vvwwwvw.qq0071q0071qq0071("'\\IMZ`W_`\u0014_f\u001a]ac'79183m2>I;LIKRHA\b\u000b\u001e\u0013\u000f\u0013O-1", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396210), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396206), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266925))), e4.toString());
            return null;
        }
    }

    private static String ddd0064d0064d(Map<String, String> map) {
        if (map.size() >= 3) {
            return map.toString();
        }
        return null;
    }

    public static String ddd0064dd0064() {
        return vvwwwvw.qq0071q0071qq0071("DPERNGA", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124004)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396120), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266927)));
    }

    public static String dddd006400640064() {
        return vvwwwvw.qqqq0071qq0071("\u001cJAPNIE", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266742)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396205));
    }

    @Nullable
    public static String dddd00640064d(@Nonnull ydydyyd ydydyydVar) throws Throwable {
        neeeene.nnnnnee nnnnneeVar;
        ydyddyy.yydddyy yydddyyVar = new ydyddyy.yydddyy(ydydyydVar);
        String strT0074tt007400740074 = yydddyyVar.t0074tt007400740074();
        String strO006F006Fo006F006F006F = neeenen.oo006Fooo006F().o006F006Fo006F006F006F(strT0074tt007400740074);
        if (strO006F006Fo006F006F006F != null) {
            return neeennn.dd0064dd0064d(strO006F006Fo006F006F006F);
        }
        String[] strArrSplit = strT0074tt007400740074.split(vvwwwvw.qqqq0071qq0071("/", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089395986), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396196)));
        int length = strArrSplit.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                String str = strArrSplit[i2];
                if (str.contains(vvwwwvw.qq0071q0071qq0071("C", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396017), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039732), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396205))) && !str.equalsIgnoreCase(ydydyydVar.h0068h00680068h0068.getPackageName())) {
                    nnnnneeVar = neeeene.nnnnnee.INCONSISTENT_PATH;
                    break;
                }
                i2++;
            } else {
                try {
                    String[] packagesForUid = ((PackageManager) Class.forName(vvwwwvw.qq0071q0071qq0071("JXO^\\WS\u001eTaahZdk&<iipbvs", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039754), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039650), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266923)))).getMethod(vvwwwvw.qq0071q0071qq0071("\"<\u00132_R\u0018/\t|D\u001d}\u0016PWm", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124105)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266702)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396200)), new Class[0]).invoke(ydydyydVar.h0068h00680068h0068, new Object[0])).getPackagesForUid(yydddyyVar.tt00740074007400740074());
                    nnnnneeVar = (packagesForUid == null || packagesForUid.length <= 1) ? neeeene.nnnnnee.NOT_CLONED : neeeene.nnnnnee.MULTIPLE_PID;
                } catch (InvocationTargetException e2) {
                    throw e2.getCause();
                }
            }
        }
        return neeennn.d0064ddd0064d(nnnnneeVar);
    }

    public static int dddd0064d0064(ydydyyd ydydyydVar) {
        return ydyddyy.yydyydy.cc0063cccc(ydydyydVar.h0068h00680068h0068);
    }

    public static String ddddd00640064(String str) {
        String str2 = (String) vwvvwvw.q00710071q007100710071q(null, aa006100610061aa, str);
        if (nenenee.r0072r0072r00720072(str2)) {
            return str2;
        }
        return null;
    }

    public static long dddddd0064() {
        long jCurrentTimeMillis = (System.currentTimeMillis() - ydyddyy.ydddddy.cccc006300630063()) / 1000;
        String str = a0061aa0061aa;
        nnnnnen.y00790079y0079y0079(str, vvwwwvw.qqqq0071qq0071("\u001c\u0016'", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124182)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266922))));
        nnnnnen.nennnen.y0079007900790079yy(str, vvwwwvw.qq0071q0071qq0071("u<9G\u0014@?C\"690\u0004h", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039573), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124133)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124021))) + jCurrentTimeMillis);
        return jCurrentTimeMillis;
    }

    public static String y007900790079yyy() {
        try {
            return String.valueOf(((Boolean) Class.forName(vvwwwvw.qqqq0071qq0071(">}&OTq\r}t\\\u0015\r[ZyQ", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039770), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266925)))).getMethod(vvwwwvw.qq0071q0071qq0071("w\rl\u0019Ecdq\u001b7\u0013Nx\u0006\f\u0015UQ_", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039692), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039701), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124023))), new Class[0]).invoke(null, new Object[0])).booleanValue());
        } catch (InvocationTargetException e2) {
            throw e2.getCause();
        }
    }

    public static boolean y00790079yyyy(ydydyyd ydydyydVar) {
        return yyddydd.g0067gg006700670067(ydydyydVar.h0068h00680068h0068);
    }

    public static boolean y0079y0079yyy(@Nonnull ydydyyd ydydyydVar) {
        String strC006300630063cc0063 = ydyddyy.yyydddy.c006300630063cc0063(ydydyydVar.h0068h00680068h0068.getContentResolver(), vvwwwvw.qq0071q0071qq0071("7Ft3\u000bhZ\u001ej\rvR7", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039753), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396159), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266921))));
        return strC006300630063cc0063 != null && strC006300630063cc0063.equals(vvwwwvw.qqqq0071qq0071("/", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396205), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124021))));
    }

    public static String y0079yyyyy(@Nonnull ydydyyd ydydyydVar) {
        return String.valueOf((new ydyddyy.yydddyy(ydydyydVar).tt0074t007400740074() & 2) != 0);
    }

    public static boolean yy00790079yyy(@Nonnull ydydyyd ydydyydVar) {
        Context context = ydydyydVar.h0068h00680068h0068;
        if (ydyddyy.yddddyy.yyyyydy.uuu007500750075u >= ydyddyy.yddddyy.ydyyydy.uu0075u0075u0075) {
            return nennenn.y0079yy0079yy(context);
        }
        if (!ydyddyy.yddyddy.c0063c0063cc0063()) {
            return true;
        }
        try {
            Object systemService = context.getSystemService(vvwwwvw.qqqq0071qq0071("nlwdl", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124020)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039561)));
            if (systemService instanceof PowerManager) {
                return ((PowerManager) systemService).isScreenOn();
            }
            return true;
        } catch (SecurityException e2) {
            nnnnnen.nennnen.y0079007900790079yy(a0061aa0061aa, vvwwwvw.qq0071q0071qq0071("\u000b*\u001d+Y-!#32%`)5%3:060i;1?;8CD;BBt", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124002)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396021), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039559)) + e2.toString());
            yyyydyd.g0067g006700670067g(e2);
            return true;
        } catch (Exception e3) {
            nnnnnen.nennnen.y00790079yy0079y(a0061aa0061aa, e3.toString());
            return true;
        }
    }

    public static boolean yy0079yyyy() {
        return yydyydd.gg0067g0067g0067();
    }

    public static boolean yyy0079yyy() {
        return true;
    }

    public static boolean yyyy0079yy(@Nonnull Context context) {
        if (ydyddyy.yddddyy.yyyyydy.uuu007500750075u >= ydyddyy.yddddyy.ydyyydy.u0075u00750075u0075) {
            return neenenn.yyy00790079yy(context);
        }
        return false;
    }
}