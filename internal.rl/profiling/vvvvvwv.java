package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.nnnnnen;
import com.threatmetrix.internal.rl.profiling.ydyddyy;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public class vvvvvwv {
    public static final boolean fff0066ff0066 = false;
    public final long f006600660066ff0066;

    @Nonnull
    public final String f00660066f0066f0066;

    @Nullable
    public final String f0066f00660066f0066;
    private final AtomicLong f0066f0066ff0066;

    @Nullable
    public final String f0066ff0066f0066;
    public long ff006600660066f0066;
    private final long ff00660066ff0066;

    @Nullable
    public final String ff0066f0066f0066;

    @Nonnull
    public final String fff00660066f0066;
    public final ydydyyd ffff0066f0066;
    public static final String version = "6.3-82 : RL";
    private static final String f00660066fff0066 = nnnnnen.yy0079y0079y0079(vvvvvwv.class);

    public static class GenericLocation {
        public final double f0066006600660066f0066;
        public final boolean f00660066ff00660066;
        public final Float f0066fff00660066;
        public final boolean ff0066ff00660066;
        public final double fffff00660066;

        public GenericLocation(double d2, double d3, Float f2, boolean z, boolean z2) {
            this.f0066006600660066f0066 = d2;
            this.fffff00660066 = d3;
            this.f0066fff00660066 = f2;
            this.ff0066ff00660066 = z;
            this.f00660066ff00660066 = z2;
        }
    }

    public static class vwvvvwv {
        public final int f006600660066f00660066;
        public final int f0066f0066f00660066;
        public final int ff00660066f00660066;
        public final int fff0066f00660066;
        public final boolean ffff006600660066;

        public vwvvvwv(int i2, int i3, int i4, int i5, boolean z) {
            this.fff0066f00660066 = i2;
            this.f0066f0066f00660066 = i3;
            this.ff00660066f00660066 = i4;
            this.f006600660066f00660066 = i5;
            this.ffff006600660066 = z;
        }
    }

    public vvvvvwv(ydydyyd ydydyydVar, long j2, AtomicLong atomicLong, long j3) {
        this.f006600660066ff0066 = j2;
        this.f0066f0066ff0066 = atomicLong;
        this.ffff0066f0066 = ydydyydVar;
        String strK006Bkkkkk006B = vwvwvvv.k006Bkkkkk006B(ydydyydVar);
        this.f0066ff0066f0066 = strK006Bkkkkk006B;
        this.ff0066f0066f0066 = vwvwvvv.kk006B006B006B006B006Bk(strK006Bkkkkk006B);
        String strGg0067g00670067g = ydydyydVar.gg0067g00670067g();
        strGg0067g00670067g = nenenee.rr00720072r00720072(strGg0067g00670067g) ? "TrustDefenderSDK" : strGg0067g00670067g;
        this.fff00660066f0066 = "http://" + strGg0067g00670067g;
        this.f00660066f0066f0066 = "http://" + strGg0067g00670067g + "/mobile";
        this.f0066f00660066f0066 = nenenee.r0072r0072007200720072(ydyydyy.t0074ttt00740074(ydydyydVar));
        this.ff00660066ff0066 = j3;
        this.ff006600660066f0066 = 0L;
        neennnn.ddd00640064dd().dd006400640064dd();
    }

    private List<String> kk006B006B006B006B006B006B(@Nonnull nnnenen nnnenenVar) {
        String str = this.ffff0066f0066.h0068h00680068h0068.getApplicationInfo().nativeLibraryDir;
        String strConcat = str.concat("/lib".concat("TMXProfiling-RL-6.3-82-jni").concat(".so"));
        ArrayList arrayList = new ArrayList();
        arrayList.add(strConcat);
        String strOoooo006Fo = nnnenenVar.ooooo006Fo("MODULE_TYPE_AUTHENTICATION");
        if (nenenee.r0072r0072r00720072(strOoooo006Fo)) {
            String strConcat2 = str.concat("/lib".concat(strOoooo006Fo).concat(".so"));
            if (nenenee.r0072r0072r00720072(strConcat2)) {
                arrayList.add(strConcat2);
            }
        }
        String strOoooo006Fo2 = nnnenenVar.ooooo006Fo("MODULE_TYPE_DEVICE_SECURITY");
        if (nenenee.r0072r0072r00720072(strOoooo006Fo2)) {
            String strConcat3 = str.concat("/lib".concat(strOoooo006Fo2).concat(".so"));
            if (nenenee.r0072r0072r00720072(strConcat3)) {
                arrayList.add(strConcat3);
            }
        }
        return arrayList;
    }

    public String k006Bk006B006B006B006B006B(Set<String> set, List<String> list, Map<String, String> map) {
        String str;
        String strO006Fooo006F006F;
        String strD0064dd00640064d = nnnennn.d0064dd00640064d(this.ffff0066f0066);
        neennne neennneVarJjj006A006A006A006A = neennne.jjj006A006A006A006A();
        if (map == null || (str = map.get("__orientation")) == null) {
            str = "";
        }
        String str2 = "{\"cpo\":" + this.f006600660066ff0066 + ",\"dyo\":" + this.f0066f0066ff0066.longValue() + ",\"psi\":" + neennneVarJjj006A006A006A006A.rrr0072rrr() + ",\"pri\":" + this.ff006600660066f0066 + ",\"cpi\":" + neennneVarJjj006A006A006A006A.rr0072rrrr() + ",\"ori\":\"" + str + "\"";
        if (neennneVarJjj006A006A006A006A.rrr0072rrr() > 1) {
            str2 = str2 + ",\"lsi\":\"" + neennneVarJjj006A006A006A006A.r0072rrrrr() + "\",\"lps\":\"" + neennneVarJjj006A006A006A006A.jj006A006A006A006A006A() + "\",\"lpi\":" + neennneVarJjj006A006A006A006A.j006Aj006A006A006A006A();
        }
        if ((this.f0066f0066ff0066.get() & 1073741824) != 0) {
            String strY0079yyyyy = nnnennn.y0079yyyyy(this.ffff0066f0066);
            String strY007900790079yyy = nnnennn.y007900790079yyy();
            if (list != null) {
                strO006Fooo006F006F = "";
                for (String str3 : list) {
                    if (!Boolean.parseBoolean(strO006Fooo006F006F)) {
                        strO006Fooo006F006F = neeenen.oo006Fooo006F().o006Fooo006F006F(str3);
                    }
                }
            } else {
                strO006Fooo006F006F = "";
            }
            if (nenenee.r0072r0072r00720072(strY0079yyyyy)) {
                str2 = str2 + ",\"dbg\":" + strY0079yyyyy;
            }
            if (nenenee.r0072r0072r00720072(strY007900790079yyy)) {
                str2 = str2 + ",\"jdwp\":" + strY007900790079yyy;
            }
            if (nenenee.r0072r0072r00720072(strO006Fooo006F006F)) {
                str2 = str2 + ",\"djni\":" + strO006Fooo006F006F;
            }
        }
        if (nenenee.r0072r0072r00720072(strD0064dd00640064d)) {
            str2 = str2 + ",\"adb\":" + strD0064dd00640064d;
        }
        yyyydyd.ggg006700670067g(set);
        String strG0067gggg0067 = yyyydyd.g0067gggg0067();
        if (nenenee.r0072r0072r00720072(strG0067gggg0067)) {
            str2 = str2 + ",\"dper\":" + strG0067gggg0067;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append(",\"mif\":\"");
        long j2 = this.ff00660066ff0066;
        sb.append(j2 > 0 ? Long.toString(j2) : "");
        sb.append("\"");
        String string = sb.toString();
        String str4 = map != null ? map.get(nnnnnne.CRASH_LOG_STRING.j006A006A006Ajj006A()) : "";
        StringBuilder sb2 = new StringBuilder();
        sb2.append(string);
        sb2.append(",\"crs\":\"");
        sb2.append(nenenee.r0072r0072r00720072(str4) ? "1" : "0");
        sb2.append("\"");
        return sb2.toString() + "}";
    }

    public void kkk006B006B006B006B006B(String str, nnennne nnennneVar, @Nullable String str2, boolean z) throws InterruptedException {
        long jCc0063c006300630063 = ydyddyy.ydddddy.cc0063c006300630063();
        neennnn.ddd00640064dd().d0064006400640064dd(this.f0066f0066ff0066.get(), new yddyyyd(this.ffff0066f0066, this.f0066ff0066f0066, str, str2, vvwvvwv.f00660066f006600660066, null, null, null, nnennneVar, new vwvwwvv()), false, z);
        this.ff006600660066f0066 = ydyddyy.ydddddy.cc0063c006300630063() - jCc0063c006300630063;
    }

    @Nonnull
    public yyddddd q0071qqqqqq(@Nonnull neneeee neneeeeVar, @Nonnull String str, @Nonnull String str2, @Nullable GenericLocation genericLocation, @Nullable Map<String, String> map, @Nonnull nnnenen nnnenenVar, boolean z) throws InterruptedException {
        nnnenen nnnenenVar2;
        vwvwwvv vwvwwvvVar = new vwvwwvv();
        neennnn.ddd00640064dd().d0064006400640064dd(this.f0066f0066ff0066.get(), new yddyyyd(this.ffff0066f0066, this.f0066ff0066f0066, "", "", vvwvvwv.f00660066f006600660066, neneeeeVar, genericLocation, map, null, vwvwwvvVar), true, !z);
        Map<String, String> mapD0064d00640064dd = neennnn.ddd00640064dd().d0064d00640064dd(this.f0066f0066ff0066.get(), !z);
        yyddddd yydddddVar = new yyddddd();
        yydddddVar.d006400640064ddd(255);
        yydddddVar.g0067g0067006700670067("w", neneeeeVar.v0076v007600760076v);
        yydddddVar.d0064ddddd("lh", this.f00660066f0066f0066, true);
        yydddddVar.d0064ddddd("dr", this.fff00660066f0066, true);
        yydddddVar.g0067g0067006700670067("hh", nenenee.r0072rr007200720072(str + str2));
        yydddddVar.g0067g0067006700670067("lq", this.f0066f00660066f0066);
        yydddddVar.g0067g0067006700670067("ani", this.f0066ff0066f0066);
        if (map != null && !map.isEmpty()) {
            yydddddVar.dd0064dddd(map);
        }
        if (z) {
            yydddddVar.g0067g0067006700670067("apd", String.valueOf(neennne.jjj006A006A006A006A().rr0072rrrr()));
            nnnenenVar2 = nnnenenVar;
            yydddddVar.gg00670067006700670067("atr", k006Bk006B006B006B006B006B(nnnenenVar.ooo006F006Foo(), kk006B006B006B006B006B006B(nnnenenVar2), mapD0064d00640064dd), 2048);
            String strK006B006Bk006B006B006B006B = vwvwwvv.k006B006Bk006B006B006B006B(neennne.jjj006A006A006A006A().r00720072rrrr());
            if (strK006B006Bk006B006B006B006B != null) {
                yydddddVar.g0067g0067006700670067("sp", strK006B006Bk006B006B006B006B);
            }
            if ((this.f0066f0066ff0066.get() & neeeeen.k006Bkk006B006B006B) != 0) {
                yydddddVar.gg00670067006700670067("rsp", new nenenne().r0072r00720072rr(this.ffff0066f0066.h0068h00680068h0068, str, neneeeeVar.vv0076vvv0076), -1);
            }
        } else {
            nnnenenVar2 = nnnenenVar;
        }
        yyddddd yydddddVar2 = new yyddddd();
        yydddddVar2.g0067g0067006700670067("org_id", str);
        yydddddVar2.g0067g0067006700670067("session_id", str2);
        yydddddVar2.g0067g0067006700670067("nonce", neneeeeVar.vv0076007600760076v);
        yydddddVar2.g0067g0067006700670067("h", "0");
        yydddddVar2.g0067g0067006700670067("m", "2");
        for (Map.Entry<String, String> entry : mapD0064d00640064dd.entrySet()) {
            if (!entry.getKey().startsWith("__")) {
                if (entry.getKey().startsWith("sid_")) {
                    yydddddVar2.g0067g0067006700670067(entry.getKey(), entry.getValue());
                } else {
                    yydddddVar.gg00670067006700670067(entry.getKey(), entry.getValue(), -1);
                }
            }
        }
        Map<String, String> mapOooo006Foo = nnnenenVar2.oooo006Foo(this.f0066f0066ff0066.get());
        if (mapOooo006Foo != null && mapOooo006Foo.containsKey(nnnnnne.APP_HASHES.j006A006A006Ajj006A())) {
            yydddddVar2.g0067g0067006700670067(nnnnnne.APP_HASHES.j006A006A006Ajj006A(), mapOooo006Foo.get(nnnnnne.APP_HASHES.j006A006A006Ajj006A()));
        }
        vwvwwvvVar.kkkk006B006B006B006B("Params without xor", "pwx");
        String strDd00640064ddd = yydddddVar.dd00640064ddd();
        vwvwwvvVar.kkkk006B006B006B006B("URL encoding", "ue");
        nnnnnen.nennnen.y0079007900790079yy(f00660066fff0066, "encoded ja = " + yydddddVar);
        yydddddVar2.g0067g0067006700670067("ja", nenenee.kk006Bk006Bkkk(strDd00640064ddd, str2));
        vwvwwvvVar.kkkk006B006B006B006B("Params xor'd", "pxd");
        return yydddddVar2;
    }
}