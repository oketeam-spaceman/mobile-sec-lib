package com.threatmetrix.internal.rl.profiling;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public abstract class ydyyyyd {
    private static final String h0068hh00680068h = nnnnnen.yy0079y0079y0079(ydyyyyd.class);
    private final boolean h00680068h00680068h;
    private List<ydyyyyd> h0068h006800680068h;
    private String hh0068006800680068h;
    private final long hh0068h00680068h;
    private final boolean hhh006800680068h;

    public enum yydyyyd {
        COLLECTOR_TYPE_LOCALE_INFO("li"),
        COLLECTOR_TYPE_TIMEZONE_INFO("ti"),
        COLLECTOR_TYPE_DEVICE_NAME("dn"),
        COLLECTOR_TYPE_COOKIE("ci"),
        COLLECTOR_TYPE_SIM("si"),
        COLLECTOR_TYPE_DISPLAY("di"),
        COLLECTOR_TYPE_FINGERPRINT("dfi"),
        COLLECTOR_TYPE_SELF_HASH("shi"),
        COLLECTOR_TYPE_FONT("fi"),
        COLLECTOR_TYPE_DEVICE_STATE("dsi"),
        COLLECTOR_TYPE_NETWORK("ni"),
        COLLECTOR_TYPE_SUBSCRIBER("sin"),
        COLLECTOR_TYPE_ADVERTISING_ID("ai"),
        COLLECTOR_TYPE_SELINUX_MODE("sm"),
        COLLECTOR_TYPE_SHARED_LIB("sli"),
        COLLECTOR_TYPE_CONNECTIONS("cin"),
        COLLECTOR_TYPE_APP_INSTALLATION("ini"),
        COLLECTOR_TYPE_SYSTEM_PROXY("pi"),
        COLLECTOR_TYPE_CPU_CORE("cpi"),
        COLLECTOR_TYPE_MALICIOUS_APPS("mai"),
        COLLECTOR_TYPE_DEVICE("dei"),
        COLLECTOR_TYPE_DEVICE_ENCRYPT_AND_STATUS("den"),
        COLLECTOR_TYPE_PLUGIN_DETECTION("pdi"),
        COLLECTOR_TYPE_TAMPER_CODE("tc"),
        COLLECTOR_TYPE_EMULATOR("epi"),
        COLLECTOR_TYPE_LOCATION("loi"),
        COLLECTOR_TYPE_ROOT_DETECTION("rdi"),
        COLLECTOR_TYPE_PUSH_TOKEN("pti"),
        COLLECTOR_TYPE_FINGERPRINT_CAPS("fci"),
        COLLECTOR_TYPE_STRONG_ID("sii"),
        COLLECTOR_TYPE_PHONE_CALL("pci");

        private final String h00680068006800680068h;

        yydyyyd(String str) {
            this.h00680068006800680068h = str;
        }

        public static yydyyyd valueOf(String str) {
            return (yydyyyd) ydyyyyy.ttt007400740074t(yydyyyd.class, str);
        }

        public String gg0067g0067gg() {
            return this.h00680068006800680068h;
        }
    }

    public ydyyyyd(long j2) {
        this(j2, false, true);
    }

    public ydyyyyd(long j2, boolean z, boolean z2) {
        this.hh0068h00680068h = j2;
        this.h00680068h00680068h = z;
        this.hhh006800680068h = z2;
    }

    private void ggg00670067gg(@Nullable nnennne nnennneVar) throws InterruptedException {
        if (nnennneVar != null && nnennneVar.jj006A006A006Aj006A()) {
            throw new InterruptedException();
        }
    }

    public void g0067006700670067gg(long j2, Map<String, String> map, boolean z) {
        if (map == null) {
            return;
        }
        List<ydyyyyd> list = this.h0068h006800680068h;
        if (list != null && !list.isEmpty()) {
            Iterator<ydyyyyd> it = this.h0068h006800680068h.iterator();
            while (it.hasNext()) {
                it.next().g0067006700670067gg(j2, map, z);
            }
        }
        if (!z || this.hhh006800680068h) {
            long j3 = this.hh0068h00680068h;
            if (j3 == 0 || (j2 & j3) != 0) {
                ttt0074tt0074(map);
            }
        }
    }

    public void g00670067g0067gg(ydyyyyd ydyyyydVar) {
        if (ydyyyydVar == null) {
            return;
        }
        if (this.h0068h006800680068h == null) {
            this.h0068h006800680068h = new ArrayList();
        }
        this.h0068h006800680068h.add(ydyyyydVar);
    }

    public void g0067g00670067gg(long j2, yddyyyd yddyyydVar, boolean z, boolean z2) throws InterruptedException {
        HashMap map;
        if (yddyyydVar == null) {
            return;
        }
        this.hh0068006800680068h = "";
        try {
            List<ydyyyyd> list = this.h0068h006800680068h;
            if (list == null || list.isEmpty()) {
                map = null;
            } else {
                map = new HashMap();
                for (ydyyyyd ydyyyydVar : this.h0068h006800680068h) {
                    if (ydyyyydVar != null) {
                        ydyyyydVar.g0067g00670067gg(j2, yddyyydVar, z, z2);
                        ydyyyydVar.g0067006700670067gg(j2, map, z2);
                        if (nenenee.r0072r0072r00720072(ydyyyydVar.gg006700670067gg())) {
                            this.hh0068006800680068h += ydyyyydVar.gg006700670067gg();
                        }
                    }
                }
            }
            boolean z3 = this.h00680068h00680068h == z;
            if (z2) {
                z3 &= this.hhh006800680068h;
            }
            if (z3) {
                ggg00670067gg(yddyyydVar.g006700670067g0067g());
                long j3 = this.hh0068h00680068h;
                if (j3 == 0 || (j2 & j3) != 0) {
                    tt0074ttt0074(yddyyydVar, map);
                    if (yddyyydVar.g0067gg00670067g() != null) {
                        yddyyydVar.g0067gg00670067g().kkkk006B006B006B006B(t00740074ttt0074().name(), t00740074ttt0074().gg0067g0067gg());
                    }
                }
            }
        } catch (InterruptedException e2) {
            throw e2;
        } catch (Throwable th) {
            this.hh0068006800680068h += th.toString() + "(" + t00740074ttt0074().gg0067g0067gg() + ");";
            nnnnnen.y007900790079yy0079(h0068hh00680068h, "exception occurred: " + th.toString());
        }
    }

    public String gg006700670067gg() {
        return this.hh0068006800680068h;
    }

    public abstract yydyyyd t00740074ttt0074();

    public abstract void tt0074ttt0074(yddyyyd yddyyydVar, Map<String, String> map) throws InterruptedException;

    public abstract void ttt0074tt0074(Map<String, String> map);
}