package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.nnnnnen;
import com.threatmetrix.internal.rl.profiling.ydyddyy;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public class nneeene {
    public static final Map<String, String> i00690069ii00690069;
    private static final Map<String, String> ii0069ii00690069;

    @Nonnull
    public static final String iii0069i00690069;
    public final String i006900690069i00690069;
    private final String i0069i0069i00690069;
    public final String ii00690069i00690069;
    private static final String i0069iii00690069 = "https://";
    private static final String i0069006900690069i0069 = nnnnnen.yy0079y0079y0079(nneeene.class);
    private static final Pattern iiiii00690069 = Pattern.compile("^[a-zA-Z0-9]{8}$");

    static {
        HashMap map = new HashMap();
        map.put("Cache-Control", "no-cache, no-store, must-revalidate, no-transform");
        i00690069ii00690069 = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap(map);
        String strD0064ddd00640064 = nnnennn.d0064ddd00640064();
        iii0069i00690069 = strD0064ddd00640064;
        map2.put("Accept-Language", strD0064ddd00640064);
        ii0069ii00690069 = Collections.unmodifiableMap(map2);
    }

    public nneeene(String str, String str2, String str3) {
        this.i0069i0069i00690069 = str3;
        this.i006900690069i00690069 = str2;
        this.ii00690069i00690069 = str;
    }

    public static boolean rr00720072r0072r(@Nullable String str) {
        if (str != null && !str.isEmpty() && iiiii00690069.matcher(str).find()) {
            return true;
        }
        nnnnnen.y007900790079yy0079(i0069006900690069i0069, "Invalid org_id");
        return false;
    }

    public static boolean rrr007200720072r(@Nullable String str) {
        if (str == null) {
            str = "h-sdk.online-metrix.net";
        }
        try {
            new URL("https://" + str);
            return false;
        } catch (MalformedURLException e2) {
            nnnnnen.yyyy0079y0079(i0069006900690069i0069, "Invalid hostname " + str, e2);
            return true;
        }
    }

    @Nonnull
    public static Map<String, String> rrrr00720072r(@Nullable vvvvvwv vvvvvwvVar, String str, int i2) {
        HashMap map = new HashMap(ii0069ii00690069);
        if (!nenenee.r0072r0072r00720072(str)) {
            str = null;
        }
        if (vvvvvwvVar != null) {
            map.put("Referer", vvvvvwvVar.fff00660066f0066);
            if (str == null && nenenee.r0072r0072r00720072(vvvvvwvVar.f0066f00660066f0066)) {
                str = vvvvvwvVar.f0066f00660066f0066;
            }
            map.put("Cookie", "thx_guid=" + vvvvvwvVar.ff0066f0066f0066);
        }
        if (str != null) {
            map.put("User-Agent", str);
        }
        if (i2 > 0) {
            map.put("Content-Type", "application/x-www-form-urlencoded");
            map.put("Content-Encoding", "gzip");
            map.put("Content-Length", Integer.toString(i2));
        }
        return map;
    }

    @Nullable
    public String r007200720072r0072r(@Nonnull String str, @Nullable String str2, @Nullable String str3) {
        String str4;
        String str5;
        StringBuilder sb = new StringBuilder(this.i006900690069i00690069);
        if (nenenee.rr00720072r00720072(str2) || nenenee.rr00720072r00720072(str3)) {
            str4 = i0069006900690069i0069;
            str5 = "Failed to generate DNS domain: invalid nonce or dnsDomain";
        } else {
            String strRr00720072007200720072 = nenenee.rr00720072007200720072(str.getBytes());
            int iIndexOf = str3.indexOf(".");
            int length = this.i006900690069i00690069.length() + (strRr00720072007200720072 != null ? strRr00720072007200720072.length() : 0) + str2.length();
            if (iIndexOf < 0) {
                iIndexOf = str3.length();
            }
            if (length + iIndexOf < 64) {
                sb.append(strRr00720072007200720072);
                sb.append(str2);
                sb.append(str3);
                nnnnnen.nennnen.y0079007900790079yy(i0069006900690069i0069, "FQDN is " + sb.toString());
                return sb.toString();
            }
            str4 = i0069006900690069i0069;
            str5 = "Combined org id, session id, nonce (optional) and postfix is too long for host name fragment";
        }
        nnnnnen.nennnen.y0079007900790079yy(str4, str5);
        return null;
    }

    @Nonnull
    public String r00720072r00720072r(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder("https://");
        sb.append(str);
        sb.append("/fp/");
        sb.append(str3);
        if (nenenee.r0072r0072r00720072(str2)) {
            sb.append(";CIS3SID=");
            sb.append(str2);
        }
        return sb.toString();
    }

    @Nonnull
    public yyddddd r0072rr00720072r(@Nonnull String str, @Nullable String str2) {
        yyddddd yydddddVar = new yyddddd();
        yydddddVar.g0067g0067006700670067("org_id", this.i006900690069i00690069);
        yydddddVar.g0067g0067006700670067("session_id", str);
        yydddddVar.g0067g0067006700670067("os", nnnennn.ddd0064dd0064());
        yydddddVar.g0067g0067006700670067("osVersion", ydyddyy.yddddyy.yyyyydy.uu0075u00750075u);
        yydddddVar.g0067g0067006700670067("sdk_version", "6.3-82 : RL");
        String str3 = this.i0069i0069i00690069;
        if (str3 != null && !str3.isEmpty()) {
            yydddddVar.g0067g0067006700670067("api_key", this.i0069i0069i00690069);
        }
        if (nenenee.r0072r0072r00720072(str2)) {
            yydddddVar.g0067g0067006700670067("thx", str2);
        }
        return yydddddVar;
    }

    @Nonnull
    public String rr0072r00720072r() {
        return "https://" + this.ii00690069i00690069 + "/fp/mobile/conf";
    }
}