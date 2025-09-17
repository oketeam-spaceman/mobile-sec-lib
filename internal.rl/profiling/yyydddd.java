package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.nnnnnen;
import com.threatmetrix.internal.rl.profiling.ydyddyy;
import com.threatmetrix.internal.rl.profiling.ydyyyyd;
import java.util.Map;

/* loaded from: classes8.dex */
public class yyydddd extends ydyyyyd {
    private static final String m006Dmmm006D006D = nnnnnen.yy0079y0079y0079(ydyddyd.class);
    private String mm006Dmm006D006D;

    public yyydddd(long j2) {
        super(j2);
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public ydyyyyd.yydyyyd t00740074ttt0074() {
        return ydyyyyd.yydyyyd.COLLECTOR_TYPE_DEVICE;
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void tt0074ttt0074(yddyyyd yddyyydVar, Map<String, String> map) throws InterruptedException {
        if (yddyyydVar.g0067ggg0067g() == null || this.mm006Dmm006D006D != null) {
            return;
        }
        this.mm006Dmm006D006D = nnnennn.d0064d006400640064d(yddyyydVar.g0067ggg0067g());
        nnnnnen.nennnen.y0079007900790079yy(m006Dmmm006D006D, "got agent_app_info: " + this.mm006Dmm006D006D);
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void ttt0074tt0074(Map<String, String> map) {
        if (map == null) {
            return;
        }
        map.put(nnnnnne.AGENT_OS_VERSION.j006A006A006Ajj006A(), nenenee.k006Bk006Bkkkk(ydyddyy.yddddyy.yyyyydy.uu0075u00750075u));
        map.put(nnnnnne.AGENT_SECURITY_PATCH_LEVEL.j006A006A006Ajj006A(), nenenee.k006Bk006Bkkkk(ydyddyy.yddddyy.yyyyydy.u0075u007500750075u));
        map.put(nnnnnne.AGENT_LANGUAGE.j006A006A006Ajj006A(), nenenee.k006Bk006Bkkkk(nneeene.iii0069i00690069));
        map.put(nnnnnne.AGENT_BRAND.j006A006A006Ajj006A(), nenenee.k006Bk006Bkkkk(ydyddyy.yddddyy.uu0075u0075uu + ", " + ydyddyy.yddddyy.uu0075uu0075u));
        map.put(nnnnnne.AGENT_DEVICE.j006A006A006Ajj006A(), nenenee.k006Bk006Bkkkk(ydyddyy.yddddyy.uu007500750075uu));
        map.put(nnnnnne.AGENT_MODEL.j006A006A006Ajj006A(), nenenee.k006Bk006Bkkkk(ydyddyy.yddddyy.u0075007500750075uu));
        map.put(nnnnnne.AGENT_OS.j006A006A006Ajj006A(), nenenee.k006Bk006Bkkkk(nnnennn.dddd006400640064()));
        map.put(nnnnnne.AGENT_CONF_OS.j006A006A006Ajj006A(), nnnennn.ddd0064dd0064());
        map.put(nnnnnne.AGENT_TYPE.j006A006A006Ajj006A(), "agent_mobile");
        map.put(nnnnnne.AGENT_VERSION.j006A006A006Ajj006A(), "6.3-82 : RL");
        map.put(nnnnnne.AGENT_APP_INFO.j006A006A006Ajj006A(), this.mm006Dmm006D006D);
    }
}