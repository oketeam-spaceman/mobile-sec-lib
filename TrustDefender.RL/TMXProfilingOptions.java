package com.threatmetrix.TrustDefender.RL;

import android.location.Location;
import com.threatmetrix.internal.rl.profiling.nnnennn;
import com.threatmetrix.internal.rl.profiling.vvvvvwv;
import com.threatmetrix.internal.rl.profiling.ydyddyy;
import java.util.List;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public class TMXProfilingOptions {

    @Nullable
    private vvvvvwv.GenericLocation f0066fffff;
    private String w0077w0077007700770077;
    private List<String> ww00770077007700770077;

    public String k006B006B006B006Bk006B006B() {
        return this.w0077w0077007700770077;
    }

    public List<String> k006Bk006B006Bk006B006B() {
        return this.ww00770077007700770077;
    }

    public vvvvvwv.GenericLocation kk006B006B006Bk006B006B() {
        return this.f0066fffff;
    }

    @Nonnull
    public TMXProfilingOptions setCustomAttributes(List<String> list) {
        this.ww00770077007700770077 = list;
        return this;
    }

    @Nonnull
    public TMXProfilingOptions setLocation(Location location) {
        if (ydyddyy.ydddydy.cccc00630063c()) {
            this.f0066fffff = nnnennn.d006400640064d0064d(location, true);
        }
        return this;
    }

    @Nonnull
    public TMXProfilingOptions setSessionID(String str) {
        this.w0077w0077007700770077 = str;
        return this;
    }
}