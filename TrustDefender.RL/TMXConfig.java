package com.threatmetrix.TrustDefender.RL;

import android.content.Context;
import com.threatmetrix.internal.rl.profiling.neeeeen;
import com.threatmetrix.internal.rl.profiling.nnnnnen;
import com.threatmetrix.internal.rl.profiling.ydydyyd;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public class TMXConfig {
    private static final int w00770077007700770077w = 1;

    @Nullable
    private Context w0077007700770077w0077;
    private long w007700770077ww0077;
    private boolean w00770077w0077w0077;
    private boolean w00770077www0077;
    private String w0077w00770077w0077;
    private int w0077w0077ww0077;
    private boolean w0077ww0077w0077;
    private int w0077www00770077;
    private boolean w0077wwww0077;

    @Nullable
    private String ww007700770077w0077;
    private long ww00770077ww0077;
    private boolean ww0077w0077w0077;
    private int ww0077www0077;

    @Nullable
    private String www00770077w0077;
    private int www0077ww0077;
    private long wwww0077w0077;

    @Nullable
    private TMXProfilingConnectionsInterface wwwww00770077;
    private int wwwwww0077;
    public static final String w00770077w00770077w = "h-sdk.online-metrix.net";
    public static final int wwww00770077w = (int) TimeUnit.MINUTES.toMillis(30);
    public static final int w0077ww00770077w = (int) TimeUnit.MINUTES.toMillis(3);
    public static final int ww0077w00770077w = (int) TimeUnit.SECONDS.toMillis(30);
    private static final int www007700770077w = (int) TimeUnit.SECONDS.toMillis(30);
    private static final long w0077w007700770077w = TimeUnit.MINUTES.toMillis(15);
    private static final long ww0077007700770077w = TimeUnit.MINUTES.toMillis(60);

    public TMXConfig() {
        int i2 = www007700770077w;
        this.wwwwww0077 = i2;
        this.w0077wwww0077 = false;
        this.ww0077www0077 = i2;
        this.w00770077www0077 = false;
        this.www0077ww0077 = w0077ww00770077w;
        this.w0077w0077ww0077 = 1;
        this.ww00770077ww0077 = neeeeen.OPTION_ALL;
        this.w007700770077ww0077 = w0077w007700770077w;
        this.wwww0077w0077 = ww0077007700770077w;
        this.w0077ww0077w0077 = false;
        this.ww0077w0077w0077 = false;
        this.w00770077w0077w0077 = false;
        this.www00770077w0077 = null;
        this.w0077w00770077w0077 = "h-sdk.online-metrix.net";
        this.ww007700770077w0077 = null;
        this.w0077007700770077w0077 = null;
        this.wwwww00770077 = null;
        this.w0077www00770077 = ww0077w00770077w;
    }

    @Nonnull
    public TMXConfig disableInitPackageScanTimeLimit() {
        this.wwwwww0077 = 0;
        return this;
    }

    @Nonnull
    public TMXConfig disableNonfatalLogs() {
        nnnnnen.yyyyy00790079(true);
        return this;
    }

    @Nonnull
    public TMXConfig disableOption(long j2) {
        this.ww00770077ww0077 = (~j2) & this.ww00770077ww0077;
        return this;
    }

    @Nonnull
    public TMXConfig disablePackageScanTimeLimit() {
        this.ww0077www0077 = 0;
        return this;
    }

    @Nonnull
    public TMXConfig enableOption(long j2) {
        this.ww00770077ww0077 = j2 | this.ww00770077ww0077;
        return this;
    }

    public long k006B006B006B006B006Bk006B() {
        long j2 = this.ww00770077ww0077;
        return this.w00770077w0077w0077 ? j2 & (-12289) : j2;
    }

    public boolean k006B006B006Bk006Bk006B() {
        return this.w0077wwww0077;
    }

    public long k006B006Bk006B006Bk006B() {
        return this.wwww0077w0077;
    }

    @Nullable
    public TMXProfilingConnectionsInterface k006B006Bkkk006B006B() {
        return this.wwwww00770077;
    }

    public int k006Bk006B006B006Bk006B() {
        return this.w0077w0077ww0077;
    }

    @Nullable
    public String k006Bk006Bk006Bk006B() {
        return this.www00770077w0077;
    }

    public boolean k006Bk006Bkk006B006B() {
        return this.w0077ww0077w0077;
    }

    public boolean k006Bkk006B006Bk006B() {
        return this.w00770077www0077;
    }

    public int k006Bkkkk006B006B() {
        return this.ww0077www0077;
    }

    public long kk006B006B006B006Bk006B() {
        return this.w007700770077ww0077;
    }

    @Nullable
    public ydydyyd kk006B006Bk006Bk006B() {
        Context context = this.w0077007700770077w0077;
        if (context == null) {
            return null;
        }
        return new ydydyyd(context.getApplicationContext());
    }

    public String kk006Bk006B006Bk006B() {
        return this.w0077w00770077w0077;
    }

    public int kk006Bkkk006B006B() {
        return this.w0077www00770077;
    }

    public int kkk006B006B006Bk006B() {
        return this.wwwwww0077;
    }

    public int kkk006Bkk006B006B() {
        return this.www0077ww0077;
    }

    public boolean kkkk006B006Bk006B() {
        return this.ww0077w0077w0077;
    }

    @Nullable
    public String kkkkkk006B006B() {
        return this.ww007700770077w0077;
    }

    @Nonnull
    public TMXConfig setApiKey(String str) {
        this.www00770077w0077 = str;
        return this;
    }

    @Nonnull
    public TMXConfig setContext(Context context) {
        this.w0077007700770077w0077 = context;
        return this;
    }

    @Nonnull
    public TMXConfig setDisableAppHashing(boolean z) {
        this.w00770077w0077w0077 = z;
        return this;
    }

    @Nonnull
    public TMXConfig setDisableAuthenticationModule(boolean z) {
        long j2 = this.ww00770077ww0077;
        this.ww00770077ww0077 = z ? j2 & (-2097153) : j2 | 2097152;
        return this;
    }

    @Nonnull
    public TMXConfig setDisableInitPackageScan(boolean z) {
        this.w0077wwww0077 = z;
        return this;
    }

    @Nonnull
    public TMXConfig setDisableLocSerOnBatteryLow(boolean z) {
        this.ww0077w0077w0077 = z;
        return this;
    }

    @Nonnull
    public TMXConfig setDisableProfilePackageScan(boolean z) {
        this.w00770077www0077 = z;
        return this;
    }

    @Nonnull
    public TMXConfig setFPServer(String str) {
        this.w0077w00770077w0077 = str;
        return this;
    }

    @Nonnull
    public TMXConfig setHighPowerUpdateTime(long j2, @Nonnull TimeUnit timeUnit) {
        this.wwww0077w0077 = timeUnit.toMillis(j2);
        return this;
    }

    @Nonnull
    public TMXConfig setInitPackageScanTimeLimit(int i2, @Nonnull TimeUnit timeUnit) {
        int millis = (int) timeUnit.toMillis(i2);
        this.wwwwww0077 = millis;
        if (millis == 0 && i2 != 0) {
            this.wwwwww0077 = 1;
        }
        return this;
    }

    @Nonnull
    public TMXConfig setLocationAccuracy(int i2) {
        this.w0077w0077ww0077 = i2;
        return this;
    }

    @Nonnull
    public TMXConfig setLowPowerUpdateTime(long j2, @Nonnull TimeUnit timeUnit) {
        this.w007700770077ww0077 = timeUnit.toMillis(j2);
        return this;
    }

    @Nonnull
    public TMXConfig setOrgId(String str) {
        this.ww007700770077w0077 = str;
        return this;
    }

    @Nonnull
    public TMXConfig setPackageScanTimeLimit(int i2, @Nonnull TimeUnit timeUnit) {
        int millis = (int) timeUnit.toMillis(i2);
        this.ww0077www0077 = millis;
        if (millis == 0 && i2 != 0) {
            this.ww0077www0077 = 1;
        }
        return this;
    }

    @Nonnull
    public TMXConfig setProfileTimeout(int i2, @Nonnull TimeUnit timeUnit) {
        this.w0077www00770077 = (int) timeUnit.toMillis(i2);
        return this;
    }

    @Nonnull
    public TMXConfig setProfilingConnections(TMXProfilingConnectionsInterface tMXProfilingConnectionsInterface) {
        this.wwwww00770077 = tMXProfilingConnectionsInterface;
        return this;
    }

    @Nonnull
    public TMXConfig setRegisterForLocationServices(boolean z) {
        this.w0077ww0077w0077 = z;
        return this;
    }

    @Nonnull
    public TMXConfig setScreenOffTimeout(int i2, @Nonnull TimeUnit timeUnit) {
        this.www0077ww0077 = (int) timeUnit.toMillis(i2);
        return this;
    }
}