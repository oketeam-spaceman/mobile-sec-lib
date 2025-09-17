package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.TrustDefender.RL.TMXStatusCode;
import com.threatmetrix.internal.rl.profiling.ydyddyy;

/* loaded from: classes8.dex */
public class neennne {
    private static final neennne i006900690069i0069i = new neennne();
    private int i0069iii0069i = 0;
    private long ii0069ii0069i = 0;
    private long i00690069ii0069i = 0;
    private long iii0069i0069i = 0;
    private String i0069i0069i0069i = null;
    private TMXStatusCode ii00690069i0069i = TMXStatusCode.TMX_OK;

    public static neennne jjj006A006A006A006A() {
        return i006900690069i0069i;
    }

    public long j006Aj006A006A006A006A() {
        long j2 = this.iii0069i0069i;
        if (j2 == 0) {
            return 0L;
        }
        return j2 - this.i00690069ii0069i;
    }

    public TMXStatusCode jj006A006A006A006A006A() {
        return this.ii00690069i0069i;
    }

    public void r007200720072rrr(int i2) {
        this.i0069iii0069i = i2;
    }

    public long r00720072rrrr() {
        return this.ii0069ii0069i;
    }

    public void r0072r0072rrr(String str, TMXStatusCode tMXStatusCode) {
        this.i00690069ii0069i = this.ii0069ii0069i;
        this.iii0069i0069i = ydyddyy.ydddddy.cc0063c006300630063();
        this.i0069i0069i0069i = str;
        this.ii00690069i0069i = tMXStatusCode;
    }

    public String r0072rrrrr() {
        return this.i0069i0069i0069i;
    }

    public void rr00720072rrr() {
        this.i0069iii0069i++;
        this.ii0069ii0069i = ydyddyy.ydddddy.cc0063c006300630063();
    }

    public long rr0072rrrr() {
        return ydyddyy.ydddddy.cc0063c006300630063() - this.ii0069ii0069i;
    }

    public int rrr0072rrr() {
        return this.i0069iii0069i;
    }
}