package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.vvvvvwv;
import com.threatmetrix.internal.rl.profiling.ydyyyyd;
import java.util.Map;

/* loaded from: classes8.dex */
public class nennnee extends ydyyyyd {
    private vvvvvwv.vwvvvwv lll006Clll;

    public nennnee(long j2, boolean z, boolean z2) {
        super(j2, z, z2);
    }

    private String r0072r007200720072r() {
        boolean z;
        if (this.lll006Clll == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder("{");
        boolean z2 = false;
        if (this.lll006Clll.ff00660066f00660066 >= 0) {
            sb.append("\"mlc\":");
            sb.append(this.lll006Clll.ff00660066f00660066);
            z = false;
        } else {
            z = true;
        }
        if (this.lll006Clll.f006600660066f00660066 >= 0) {
            if (z) {
                z = false;
            } else {
                sb.append(",");
            }
            sb.append("\"mls\":");
            sb.append(this.lll006Clll.f006600660066f00660066);
        }
        if (this.lll006Clll.fff0066f00660066 >= 0) {
            if (z) {
                z = false;
            } else {
                sb.append(",");
            }
            sb.append("\"slc\":");
            sb.append(this.lll006Clll.fff0066f00660066);
        }
        if (this.lll006Clll.f0066f0066f00660066 >= 0) {
            if (!z) {
                sb.append(",");
                z2 = z;
            }
            sb.append("\"sls\":");
            sb.append(this.lll006Clll.f0066f0066f00660066);
            z = z2;
        }
        if (this.lll006Clll.ffff006600660066 || this.lll006Clll.ff00660066f00660066 >= 0 || this.lll006Clll.f006600660066f00660066 >= 0) {
            if (!z) {
                sb.append(",");
            }
            sb.append("\"tda\":");
            sb.append(this.lll006Clll.ffff006600660066);
        }
        sb.append("}");
        return sb.length() > 2 ? sb.toString() : "";
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public ydyyyyd.yydyyyd t00740074ttt0074() {
        return ydyyyyd.yydyyyd.COLLECTOR_TYPE_SHARED_LIB;
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void tt0074ttt0074(yddyyyd yddyyydVar, Map<String, String> map) throws InterruptedException {
        if (this.lll006Clll == null) {
            this.lll006Clll = nnnennn.d0064d0064d00640064();
        }
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void ttt0074tt0074(Map<String, String> map) {
        if (map == null) {
            return;
        }
        map.put(nnnnnne.SHARED_LIB_INFO.j006A006A006Ajj006A(), r0072r007200720072r());
    }
}