package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.ydyddyy;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public class vwvwwvv {
    private static final boolean f0066f006600660066f = false;
    private static final int fff006600660066f = 1000;
    private long f00660066006600660066f = ydyddyy.ydddddy.cccc006300630063();
    private static final String ff0066f00660066f = nnnnnen.yy0079y0079y0079(vwvwwvv.class);
    private static final Hashtable<String, Long> f00660066f00660066f = new Hashtable<>();
    private static volatile int ff0066006600660066f = 0;

    @Nullable
    public static String k006B006Bk006B006B006B006B(long j2) {
        long jCccc006300630063 = ydyddyy.ydddddy.cccc006300630063() - j2;
        if (ff0066006600660066f <= 0 || jCccc006300630063 <= TimeUnit.MILLISECONDS.convert(ff0066006600660066f, TimeUnit.SECONDS)) {
            return null;
        }
        ArrayList arrayList = new ArrayList(f00660066f00660066f.entrySet());
        Collections.sort(arrayList, new Comparator<Map.Entry<String, Long>>() { // from class: com.threatmetrix.internal.rl.profiling.vwvwwvv.2
            @Override // java.util.Comparator
            public int compare(Map.Entry<String, Long> entry, Map.Entry<String, Long> entry2) {
                return entry2.getValue().compareTo(entry.getValue());
            }
        });
        DecimalFormat decimalFormat = new DecimalFormat("#.###");
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("tt:%s;", decimalFormat.format(jCccc006300630063 / 1000.0d)));
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            Long l2 = (Long) entry.getValue();
            String[] strArrSplit = str.split(":");
            sb.append(String.format("%s:%s;", strArrSplit[strArrSplit.length - 1], decimalFormat.format(l2.doubleValue() / 1000.0d)));
            i2++;
            if (i2 >= 10) {
                break;
            }
        }
        return sb.toString();
    }

    public static void k006Bkk006B006B006B006B() {
        f00660066f00660066f.clear();
    }

    public static void kk006Bk006B006B006B006B(int i2) {
        if (i2 > 0) {
            ff0066006600660066f = i2;
        }
    }

    public void kkkk006B006B006B006B(@Nonnull String str, @Nonnull String str2) {
        long jCccc006300630063 = ydyddyy.ydddddy.cccc006300630063() - this.f00660066006600660066f;
        Hashtable<String, Long> hashtable = f00660066f00660066f;
        hashtable.put(String.format(Locale.getDefault(), "%03d:%s:%s", Integer.valueOf(hashtable.size()), str, str2), Long.valueOf(jCccc006300630063));
        this.f00660066006600660066f = ydyddyy.ydddddy.cccc006300630063();
    }
}