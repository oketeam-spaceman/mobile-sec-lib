package com.threatmetrix.TrustDefender.RL;

import android.content.Context;
import com.threatmetrix.TrustDefender.RL.TMXStrongAuth;
import com.threatmetrix.internal.rl.profiling.neeenne;
import com.threatmetrix.internal.rl.profiling.nnneeee;
import com.threatmetrix.internal.rl.profiling.nnnenen;
import com.threatmetrix.internal.rl.profiling.nnnnnen;
import com.threatmetrix.internal.rl.profiling.vvwvvwv;
import com.threatmetrix.internal.rl.profiling.vwwwvvv;
import com.threatmetrix.internal.rl.profiling.ydydyyd;
import com.threatmetrix.internal.rl.profiling.yyydydd;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public class TMXProfiling extends vvwvvwv {
    private static final String w00770077ww00770077 = nnnnnen.yy0079y0079y0079(TMXProfiling.class);

    @Nullable
    private static volatile TMXProfiling www0077w00770077 = null;
    private int w007700770077w00770077;
    private volatile boolean w0077w0077w00770077;
    private Timer ww00770077w00770077;

    private TMXProfiling() {
        super(new neeenne(), new vwwwvvv(), new yyydydd());
        this.w0077w0077w00770077 = true;
    }

    @Nonnull
    public static TMXProfiling getInstance() {
        TMXProfiling tMXProfiling = www0077w00770077;
        return tMXProfiling != null ? tMXProfiling : k006Bkk006Bk006B006B();
    }

    @Nonnull
    private static synchronized TMXProfiling k006Bkk006Bk006B006B() {
        TMXProfiling tMXProfiling = www0077w00770077;
        if (tMXProfiling != null) {
            return tMXProfiling;
        }
        TMXProfiling tMXProfiling2 = new TMXProfiling();
        www0077w00770077 = tMXProfiling2;
        f00660066f006600660066 = new nnnenen();
        return tMXProfiling2;
    }

    @Override // com.threatmetrix.internal.rl.profiling.vvwvvwv
    public /* bridge */ /* synthetic */ void deregisterUser(@Nonnull String str, @Nullable TMXEndNotifier tMXEndNotifier) {
        super.deregisterUser(str, tMXEndNotifier);
    }

    public void init(Context context, String str) throws IllegalStateException, IllegalArgumentException {
        init(new TMXConfig().setContext(context).setOrgId(str));
    }

    @Override // com.threatmetrix.internal.rl.profiling.vvwvvwv
    public /* bridge */ /* synthetic */ void init(@Nonnull TMXConfig tMXConfig) throws IllegalStateException, IllegalArgumentException {
        super.init(tMXConfig);
    }

    @Override // com.threatmetrix.internal.rl.profiling.vvwvvwv
    public void k006B006B006Bkk006B006B(ydydyyd ydydyydVar) {
        if (this.w007700770077w00770077 > 0) {
            nnneeee.k006B006B006Bk006Bkk(this, ydydyydVar);
        }
    }

    public void k006B006Bk006Bk006B006B() {
        synchronized (this) {
            this.w0077w0077w00770077 = true;
            this.s0073sss0073s = true;
            Timer timer = this.ww00770077w00770077;
            if (timer != null) {
                timer.cancel();
            }
            nnnnnen.y00790079y0079y0079(w00770077ww00770077, "Screen is on profiling is unblocked.");
        }
    }

    public void kk006Bk006Bk006B006B() {
        this.w0077w0077w00770077 = false;
        nnnnnen.y00790079y0079y0079(w00770077ww00770077, "Screen is off, any future profiling will be blocked after " + this.w007700770077w00770077 + " milliseconds.");
        Timer timer = this.ww00770077w00770077;
        if (timer != null) {
            timer.cancel();
        }
        this.ww00770077w00770077 = new Timer();
        this.ww00770077w00770077.schedule(new TimerTask() { // from class: com.threatmetrix.TrustDefender.RL.TMXProfiling.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                synchronized (this) {
                    if (!TMXProfiling.this.w0077w0077w00770077) {
                        TMXProfiling.this.s0073sss0073s = false;
                    }
                }
            }
        }, this.w007700770077w00770077);
    }

    public void kkk006B006Bk006B006B() throws InterruptedException {
        this.s0073s00730073ss.jj006Aj006A006A006A(this.sssss0073s);
        qq0071007100710071qq();
        this.s0073s00730073ss.jjj006Aj006A006A();
        www0077w00770077 = null;
    }

    @Override // com.threatmetrix.internal.rl.profiling.vvwvvwv
    public void kkkk006Bk006B006B(@Nonnull TMXConfig tMXConfig) {
        this.w0077w0077w00770077 = true;
        this.w007700770077w00770077 = q0071q00710071q0071q(tMXConfig.kkk006Bkk006B006B(), TMXConfig.wwww00770077w, "screenOffTimeout");
        Timer timer = this.ww00770077w00770077;
        if (timer != null) {
            timer.cancel();
        }
        qq007100710071q0071q(tMXConfig.kk006B006B006B006Bk006B(), 0L, "LowPowerUpdateTime");
        qq007100710071q0071q(tMXConfig.k006B006Bk006B006Bk006B(), 0L, "HighPowerUpdateTime");
        q0071q00710071q0071q(tMXConfig.k006Bk006B006B006Bk006B(), 2, "location accuracy");
        f00660066f006600660066.o006Fooo006Fo(tMXConfig.kk006B006Bk006Bk006B().h0068h00680068h0068);
    }

    @Override // com.threatmetrix.internal.rl.profiling.vvwvvwv
    public /* bridge */ /* synthetic */ void pauseLocationServices(boolean z) {
        super.pauseLocationServices(z);
    }

    @Override // com.threatmetrix.internal.rl.profiling.vvwvvwv
    @Nullable
    public /* bridge */ /* synthetic */ String processStrongAuthMessage(@Nonnull TMXStrongAuth.StrongAuthConfiguration strongAuthConfiguration, @Nonnull TMXStrongAuth.StrongAuthCallback strongAuthCallback, @Nullable TMXEndNotifier tMXEndNotifier) {
        return super.processStrongAuthMessage(strongAuthConfiguration, strongAuthCallback, tMXEndNotifier);
    }

    @Override // com.threatmetrix.internal.rl.profiling.vvwvvwv
    @Nullable
    public /* bridge */ /* synthetic */ String processStrongAuthMessage(@Nonnull Object obj, @Nonnull TMXStrongAuth.StrongAuthCallback strongAuthCallback, @Nullable TMXEndNotifier tMXEndNotifier) {
        return super.processStrongAuthMessage(obj, strongAuthCallback, tMXEndNotifier);
    }

    @Override // com.threatmetrix.internal.rl.profiling.vvwvvwv
    public /* bridge */ /* synthetic */ TMXProfilingHandle profile(@Nonnull TMXEndNotifier tMXEndNotifier) {
        return super.profile(tMXEndNotifier);
    }

    @Override // com.threatmetrix.internal.rl.profiling.vvwvvwv
    public /* bridge */ /* synthetic */ TMXProfilingHandle profile(@Nonnull TMXProfilingOptions tMXProfilingOptions, @Nonnull TMXEndNotifier tMXEndNotifier) {
        return super.profile(tMXProfilingOptions, tMXEndNotifier);
    }

    @Override // com.threatmetrix.internal.rl.profiling.vvwvvwv
    public /* bridge */ /* synthetic */ TMXProfilingHandle profile(@Nonnull String str, @Nonnull TMXEndNotifier tMXEndNotifier) {
        return super.profile(str, tMXEndNotifier);
    }

    @Override // com.threatmetrix.internal.rl.profiling.vvwvvwv
    @Nullable
    public /* bridge */ /* synthetic */ String registerUser(@Nonnull String str, @Nullable String str2, @Nonnull String str3, @Nonnull TMXStrongAuth.StrongAuthCallback strongAuthCallback, @Nullable TMXEndNotifier tMXEndNotifier) {
        return super.registerUser(str, str2, str3, strongAuthCallback, tMXEndNotifier);
    }

    @Override // com.threatmetrix.internal.rl.profiling.vvwvvwv
    public /* bridge */ /* synthetic */ boolean scanPackages() {
        return super.scanPackages();
    }

    @Override // com.threatmetrix.internal.rl.profiling.vvwvvwv
    public /* bridge */ /* synthetic */ boolean scanPackages(int i2, @Nonnull TimeUnit timeUnit, @Nullable TMXScanEndNotifier tMXScanEndNotifier) {
        return super.scanPackages(i2, timeUnit, tMXScanEndNotifier);
    }

    @Override // com.threatmetrix.internal.rl.profiling.vvwvvwv
    public /* bridge */ /* synthetic */ boolean scanPackages(TMXScanEndNotifier tMXScanEndNotifier) {
        return super.scanPackages(tMXScanEndNotifier);
    }
}