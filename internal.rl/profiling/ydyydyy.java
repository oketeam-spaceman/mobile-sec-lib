package com.threatmetrix.internal.rl.profiling;

import android.content.Context;
import com.threatmetrix.internal.rl.profiling.ydyddyy;
import com.threatmetrix.internal.rl.profiling.ydyddyy.ydyyddy;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import javax.annotation.Nonnull;

/* loaded from: classes8.dex */
public class ydyydyy {

    @Nonnull
    private static final TreeMap<Integer, String> p00700070p007000700070;
    private static final String pp0070p007000700070 = "537.36";
    private static final String pppp007000700070 = "534.13";
    private static final String p007000700070p00700070 = "533.1";
    private static final String p0070pp007000700070 = "534.30";

    static {
        TreeMap<Integer, String> treeMap = new TreeMap<>();
        p00700070p007000700070 = treeMap;
        treeMap.put(Integer.valueOf(ydyddyy.yddddyy.ydyyydy.u00750075007500750075u), "533.1");
        treeMap.put(Integer.valueOf(ydyddyy.yddddyy.ydyyydy.uuuuuu0075), "533.1");
        treeMap.put(Integer.valueOf(ydyddyy.yddddyy.ydyyydy.u0075uuuu0075), "533.1");
        treeMap.put(Integer.valueOf(ydyddyy.yddddyy.ydyyydy.uu0075uuu0075), "533.1");
        treeMap.put(Integer.valueOf(ydyddyy.yddddyy.ydyyydy.u00750075uuu0075), "534.13");
        treeMap.put(Integer.valueOf(ydyddyy.yddddyy.ydyyydy.uuu0075uu0075), "534.30");
        treeMap.put(Integer.valueOf(ydyddyy.yddddyy.ydyyydy.u0075u0075uu0075), "534.30");
        treeMap.put(Integer.valueOf(ydyddyy.yddddyy.ydyyydy.uu00750075uu0075), "534.30");
        treeMap.put(Integer.valueOf(ydyddyy.yddddyy.ydyyydy.u007500750075uu0075), "534.30");
        treeMap.put(Integer.valueOf(ydyddyy.yddddyy.ydyyydy.uuuu0075u0075), "534.30");
        treeMap.put(Integer.valueOf(ydyddyy.yddddyy.ydyyydy.u0075uu0075u0075), "537.36");
        treeMap.put(Integer.valueOf(ydyddyy.yddddyy.ydyyydy.uu0075u0075u0075), "537.36");
        treeMap.put(Integer.valueOf(ydyddyy.yddddyy.ydyyydy.u00750075u0075u0075), "537.36");
        treeMap.put(Integer.valueOf(ydyddyy.yddddyy.ydyyydy.uuu00750075u0075), "537.36");
        treeMap.put(Integer.valueOf(ydyddyy.yddddyy.ydyyydy.u0075u00750075u0075), "537.36");
        treeMap.put(Integer.valueOf(ydyddyy.yddddyy.ydyyydy.uu007500750075u0075), "537.36");
        treeMap.put(Integer.valueOf(ydyddyy.yddddyy.ydyyydy.u0075007500750075u0075), "537.36");
        treeMap.put(Integer.valueOf(ydyddyy.yddddyy.ydyyydy.uu0075uu00750075), "537.36");
        treeMap.put(Integer.valueOf(ydyddyy.yddddyy.ydyyydy.u00750075uu00750075), "537.36");
        treeMap.put(Integer.valueOf(ydyddyy.yddddyy.ydyyydy.uuu0075u00750075), "537.36");
        treeMap.put(Integer.valueOf(ydyddyy.yddddyy.ydyyydy.u0075u0075u00750075), "537.36");
    }

    private ydyydyy() {
    }

    @Nonnull
    public static String t0074ttt00740074(ydydyyd ydydyydVar) {
        String strConcat;
        String str;
        String str2;
        String str3;
        TreeMap<Integer, String> treeMap = p00700070p007000700070;
        String strTtttt00740074 = "";
        if (treeMap.containsKey(Integer.valueOf(ydyddyy.yddddyy.yyyyydy.uuu007500750075u))) {
            strConcat = treeMap.get(Integer.valueOf(ydyddyy.yddddyy.yyyyydy.uuu007500750075u));
        } else {
            Map.Entry<Integer, String> entryLastEntry = treeMap.lastEntry();
            strConcat = entryLastEntry != null ? entryLastEntry.getValue().concat("+") : "";
        }
        String language = Locale.getDefault().getLanguage();
        String country = Locale.getDefault().getCountry();
        if (country.isEmpty()) {
            str = language + "; ";
        } else {
            str = language + "-" + country + "; ";
        }
        if (ydyddyy.yddddyy.yyyyydy.uuu007500750075u >= ydyddyy.yddddyy.ydyyydy.u00750075u0075u0075) {
            str3 = "; wv) AppleWebKit/";
            str2 = "Mozilla/5.0 (Linux; Android ";
            str = "";
        } else {
            str2 = "Mozilla/5.0 (Linux; U; Android ";
            str3 = ") AppleWebKit/";
        }
        if (ydydyydVar != null && ydydyydVar.h0068h00680068h0068 != null) {
            strTtttt00740074 = ttttt00740074(ydydyydVar.h0068h00680068h0068);
        }
        return str2 + ydyddyy.yddddyy.yyyyydy.uu0075u00750075u + "; " + str.toLowerCase(Locale.US) + ydyddyy.yddddyy.u0075007500750075uu + " Build/" + ydyddyy.yddddyy.uuu00750075uu + str3 + strConcat + " (KHTML, like Gecko) Version/4.0" + strTtttt00740074 + " Mobile Safari/" + strConcat + " 6.3-82 : RL";
    }

    private static String ttttt00740074(Context context) {
        String strCccccc0063 = new ydyddyy().new ydyyddy(context, "com.google.android.webview", 128).cccccc0063();
        if (nenenee.r0072r0072r00720072(strCccccc0063)) {
            return " Chrome/".concat(strCccccc0063);
        }
        String strCccccc00632 = new ydyddyy().new ydyyddy(context, "com.android.webview", 128).cccccc0063();
        return nenenee.r0072r0072r00720072(strCccccc00632) ? " Chrome/".concat(strCccccc00632) : "";
    }
}