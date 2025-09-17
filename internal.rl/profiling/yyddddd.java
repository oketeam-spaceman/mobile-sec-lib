package com.threatmetrix.internal.rl.profiling;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public class yyddddd extends HashMap<String, String> {
    private static final String mm006D006Dm006D006D = nnnnnen.yy0079y0079y0079(yyddddd.class);
    private int m006D006D006Dm006D006D = 0;

    @Nonnull
    private final HashMap<String, Integer> mmmm006D006D006D = new HashMap<>();

    private static byte[] d00640064dddd(String str) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(str.length());
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        try {
            gZIPOutputStream.write(str.getBytes());
            gZIPOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            try {
                gZIPOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public void d006400640064ddd(int i2) {
        this.m006D006D006Dm006D006D = i2;
    }

    public int d0064d0064ddd() {
        return this.m006D006D006Dm006D006D;
    }

    @Nonnull
    public yyddddd d0064ddddd(String str, @Nullable String str2, boolean z) {
        if (!z || !nenenee.r0072r0072r00720072(str2)) {
            if (nenenee.r0072r0072r00720072(str2)) {
            }
            return this;
        }
        str2 = str2.toLowerCase(Locale.US);
        put(str, str2);
        return this;
    }

    @Nonnull
    public String dd00640064ddd() {
        StringBuilder sb = new StringBuilder();
        for (String str : keySet()) {
            String strSubstring = (String) get(str);
            if (strSubstring != null && !strSubstring.isEmpty()) {
                if (sb.length() > 0) {
                    sb.append("&");
                }
                sb.append(str);
                Integer num = this.mmmm006D006D006D.get(str);
                if (num != null && num.intValue() != -1 && strSubstring.length() > num.intValue()) {
                    strSubstring = strSubstring.substring(0, num.intValue());
                }
                if (num == null && this.m006D006D006Dm006D006D != 0) {
                    int length = strSubstring.length();
                    int i2 = this.m006D006D006Dm006D006D;
                    if (length > i2) {
                        strSubstring = strSubstring.substring(0, i2);
                    }
                }
                sb.append("=");
                sb.append(nenenee.k006B006B006Bkkkk(strSubstring));
            }
        }
        return sb.toString();
    }

    @Nonnull
    public yyddddd dd0064dddd(Map<String, String> map) {
        if (map instanceof yyddddd) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                Integer numDdd0064ddd = ((yyddddd) map).ddd0064ddd(entry.getKey());
                if (numDdd0064ddd != null) {
                    gg00670067006700670067(entry.getKey(), entry.getValue(), numDdd0064ddd);
                } else {
                    g0067g0067006700670067(entry.getKey(), entry.getValue());
                }
            }
        } else {
            putAll(map);
        }
        return this;
    }

    public Integer ddd0064ddd(String str) {
        return this.mmmm006D006D006D.get(str);
    }

    public byte[] dddd0064dd() {
        byte[] bArrD00640064dddd;
        String strDd00640064ddd = dd00640064ddd();
        try {
            bArrD00640064dddd = d00640064dddd(strDd00640064ddd);
        } catch (IOException e2) {
            nnnnnen.yyyy0079y0079(mm006D006Dm006D006D, "Cannot compress!", e2);
            bArrD00640064dddd = null;
        }
        return bArrD00640064dddd == null ? strDd00640064ddd.getBytes() : bArrD00640064dddd;
    }

    @Nonnull
    public yyddddd g0067g0067006700670067(String str, @Nullable String str2) {
        d0064ddddd(str, str2, false);
        return this;
    }

    @Nonnull
    public yyddddd gg00670067006700670067(String str, @Nullable String str2, Integer num) {
        this.mmmm006D006D006D.put(str, num);
        d0064ddddd(str, str2, false);
        return this;
    }
}