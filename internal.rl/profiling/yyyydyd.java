package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.nnnnnen;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes8.dex */
public class yyyydyd {
    private static final String hhh0068h00680068 = "java.lang.SecurityException: ";
    private static final String h00680068hh00680068 = "android.permission.";
    private static Set<String> h0068hhh00680068 = new HashSet();
    private static final Object hh0068hh00680068 = new Object();

    private yyyydyd() {
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x001f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void g00670067006700670067g(String str) {
        int i2;
        if (str.indexOf("android.permission.") != 0) {
            i2 = str.indexOf("java.lang.SecurityException: ") == 0 ? 29 : 19;
            synchronized (hh0068hh00680068) {
                h0068hhh00680068.add("\"" + str + "\"");
            }
            return;
        }
        str = str.substring(i2);
        synchronized (hh0068hh00680068) {
        }
    }

    public static void g0067g006700670067g(Exception exc) {
        if (exc instanceof SecurityException) {
            String strR0072007200720072r0072 = nenenee.r0072007200720072r0072(exc.toString(), "android.permission.", " ", true);
            if (nenenee.r0072r0072r00720072(strR0072007200720072r0072)) {
                g00670067006700670067g(strR0072007200720072r0072);
            }
        }
    }

    public static String g0067gggg0067() {
        synchronized (hh0068hh00680068) {
            if (h0068hhh00680068.isEmpty()) {
                return "";
            }
            return h0068hhh00680068.toString();
        }
    }

    public static void gg0067006700670067g(Exception exc, String str) {
        nnnnnen.nennnen.yyyyy0079y(str, "User refuse granting permission {}", exc.toString());
        g0067g006700670067g(exc);
    }

    public static void gg0067ggg0067() {
        synchronized (hh0068hh00680068) {
            h0068hhh00680068.clear();
        }
    }

    public static void ggg006700670067g(Set<String> set) {
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            g00670067006700670067g(it.next());
        }
    }

    public static void gggggg0067(String str, String str2) {
        nnnnnen.nennnen.yyyyy0079y(str2, "User refuse granting permission {}", str);
        g00670067006700670067g(str);
    }
}