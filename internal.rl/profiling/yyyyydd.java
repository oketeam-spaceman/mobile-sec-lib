package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.ydyddyy;
import com.threatmetrix.internal.rl.profiling.ydyyyyd;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes8.dex */
public class yyyyydd extends ydyyyyd {
    public String q0071qq0071qq;
    public String qqqq0071qq;

    public yyyyydd(long j2, boolean z, boolean z2) {
        super(j2, z, z2);
    }

    public String g006700670067gg0067() {
        String[] strArr;
        String str = ydyddyy.yddddyy.uuu0075u0075u;
        if (gggg0067g0067(str)) {
            return str;
        }
        String str2 = ydyddyy.yddddyy.u0075u0075u0075u;
        if (gggg0067g0067(str2)) {
            return str2;
        }
        if (ydyddyy.yddddyy.yyyyydy.uuu007500750075u >= ydyddyy.yddddyy.ydyyydy.u00750075u0075u0075 && (strArr = ydyddyy.yddddyy.uu00750075u0075u) != null && strArr.length != 0) {
            for (String str3 : strArr) {
                if (gggg0067g0067(str3)) {
                    return str3;
                }
            }
        }
        return null;
    }

    public boolean gggg0067g0067(String str) {
        return "x86_64".equals(str) || "x86".equals(str) || "i386".equals(str);
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public ydyyyyd.yydyyyd t00740074ttt0074() {
        return ydyyyyd.yydyyyd.COLLECTOR_TYPE_EMULATOR;
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void tt0074ttt0074(yddyyyd yddyyydVar, Map<String, String> map) throws InterruptedException {
        ArrayList arrayList = new ArrayList(2);
        String strG006700670067gg0067 = g006700670067gg0067();
        if (strG006700670067gg0067 != null) {
            arrayList.add("cpu_abi:" + strG006700670067gg0067);
        }
        String strOo006F006F006F006Fo = neeenen.oo006Fooo006F().oo006F006F006F006Fo();
        if (strOo006F006F006F006Fo != null && gggg0067g0067(strOo006F006F006F006Fo)) {
            arrayList.add("arch:" + strOo006F006F006F006Fo);
        }
        if (yddyyydVar.g0067ggg0067g() != null && yddyyydVar.gggg00670067g() != null && !yddyyydVar.gggg00670067g().v00760076vvv0076.isEmpty()) {
            arrayList.addAll(nnnennn.dd00640064d0064d(yddyyydVar.g0067ggg0067g(), yddyyydVar.gggg00670067g().v00760076vvv0076));
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.qqqq0071qq = String.valueOf(arrayList.size());
        this.q0071qq0071qq = nenenee.rrrr007200720072(arrayList, ";", true);
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void ttt0074tt0074(Map<String, String> map) {
        if (map == null) {
            return;
        }
        map.put(nnnnnne.EM_PATH_COUNT.j006A006A006Ajj006A(), this.qqqq0071qq);
        map.put(nnnnnne.EM_PATH_STR.j006A006A006Ajj006A(), nenenee.kk006B006Bkkkk(this.q0071qq0071qq, 1024));
    }
}