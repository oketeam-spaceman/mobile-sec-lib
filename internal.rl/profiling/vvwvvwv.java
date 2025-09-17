package com.threatmetrix.internal.rl.profiling;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.threatmetrix.TrustDefender.RL.IInternalService;
import com.threatmetrix.TrustDefender.RL.InternalService;
import com.threatmetrix.TrustDefender.RL.TMXConfig;
import com.threatmetrix.TrustDefender.RL.TMXEndNotifier;
import com.threatmetrix.TrustDefender.RL.TMXProfilingConnectionsInterface;
import com.threatmetrix.TrustDefender.RL.TMXProfilingHandle;
import com.threatmetrix.TrustDefender.RL.TMXProfilingOptions;
import com.threatmetrix.TrustDefender.RL.TMXScanEndNotifier;
import com.threatmetrix.TrustDefender.RL.TMXStatusCode;
import com.threatmetrix.TrustDefender.RL.TMXStrongAuth;
import com.threatmetrix.internal.rl.profiling.nnnnnen;
import com.threatmetrix.internal.rl.profiling.vvvvvwv;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.lang.Thread;
import java.lang.reflect.Method;
import java.security.PrivateKey;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes8.dex */
public abstract class vvwvvwv {
    public static volatile nnnenen f00660066f006600660066;
    private static final String f0066ff006600660066;
    private static final boolean ff0066f006600660066;
    public static final String version = "6.3-82 : RL";

    @Nullable
    private final vvwwwwv f0066f0066006600660066;

    @Nullable
    private final vvwwvvw ff00660066006600660066;

    @Nullable
    private final vwwwwwv fff0066006600660066;

    @Nullable
    private volatile String s0073sssss = null;

    @Nullable
    private volatile Thread ss0073ssss = null;

    @Nullable
    private volatile Thread s00730073ssss = null;

    @Nullable
    private volatile nneeeee sss0073sss = null;
    private volatile long s0073s0073sss = 0;
    private volatile int ss00730073sss = 0;
    private volatile boolean s007300730073sss = false;
    private int ssss0073ss = 30000;
    private volatile boolean s0073ss0073ss = false;
    private volatile int ss0073s0073ss = 10000;

    @Nullable
    public nneeene s00730073s0073ss = null;

    @Nullable
    public vvvvvwv sss00730073ss = null;
    public final nnennne s0073s00730073ss = new nnennne();

    @Nullable
    public ydydyyd ss007300730073ss = null;

    @Nullable
    public volatile TMXProfilingConnectionsInterface s0073007300730073ss = null;
    public volatile int sssss0073s = 0;
    public volatile boolean s0073sss0073s = true;
    public final AtomicLong ss0073ss0073s = new AtomicLong(0);
    private final vwwwvvw s00730073ss0073s = new vwwwvvw();

    public private final class vvvvvvw implements Runnable {
        private boolean b0062b0062bbb = false;
        private final boolean bb00620062bbb;

        public vvvvvvw(boolean z) {
            this.bb00620062bbb = z;
        }

        public boolean qq0071qqqqq() {
            return this.b0062b0062bbb;
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            try {
                neneeen.j006A006Ajj006Aj(vvwvvwv.this.ss007300730073ss.h0068h00680068h0068);
                vwwwwwv vwwwwwvVar = vvwvvwv.this.fff0066006600660066;
                String advertisingId = (vwwwwwvVar == null || !vvwvvwv.this.s007300730073sss || (vvwvvwv.this.ss0073ss0073s.get() & 131072) == 0) ? null : vwwwwwvVar.getAdvertisingId(vvwvvwv.this.sssss0073s / 10);
                if (vvwvvwv.this.s0073s00730073ss.jj006A006A006Aj006A() || Thread.currentThread().isInterrupted()) {
                    throw new InterruptedException();
                }
                vvwvvwv.this.sss00730073ss.kkk006B006B006B006B006B(advertisingId, vvwvvwv.this.s0073s00730073ss, vvwvvwv.this.s0073sssss, this.bb00620062bbb);
            } catch (InterruptedException unused) {
                this.b0062b0062bbb = true;
            }
        }
    }

    public private class vvvwvvw implements TMXProfilingHandle {
        private final String b0062b00620062bb;

        public vvvwvvw(String str) {
            this.b0062b00620062bb = str;
        }

        @Override // com.threatmetrix.TrustDefender.RL.TMXProfilingHandle
        public void cancel() {
            vvwvvwv.this.qq0071007100710071qq();
        }

        @Override // com.threatmetrix.TrustDefender.RL.TMXProfilingHandle
        public String getSessionID() {
            return this.b0062b00620062bb;
        }
    }

    public class vvvwwwv extends vvwvvvw {

        @Nonnull
        public CountDownLatch s00730073s007300730073;

        @Nonnull
        public String s0073s0073007300730073;

        @Nonnull
        public String ss00730073007300730073;

        @Nonnull
        public neneeee sss0073007300730073;

        public vvvwwwv(@Nonnull String str, @Nonnull CountDownLatch countDownLatch, @Nonnull neneeee neneeeeVar, @Nonnull String str2, @Nonnull String str3) {
            super(str);
            this.s00730073s007300730073 = countDownLatch;
            this.sss0073007300730073 = neneeeeVar;
            this.s0073s0073007300730073 = str2;
            this.ss00730073007300730073 = str3;
        }

        @Override // com.threatmetrix.internal.rl.profiling.vvwvvwv.vvwvvvw, com.threatmetrix.TrustDefender.RL.TMXProfilingConnectionsInterface.TMXCallback
        public boolean onComplete(TMXProfilingConnectionsInterface.TMXHttpResponseCode tMXHttpResponseCode, @Nullable InputStream inputStream) throws XmlPullParserException, IOException {
            String str;
            String str2;
            if (super.onComplete(tMXHttpResponseCode, inputStream)) {
                if (inputStream == null) {
                    str = vvwvvwv.f0066ff006600660066;
                    str2 = "Configure request succeeded but stream is null";
                } else {
                    try {
                        this.sss0073007300730073.kkk006B006B006Bkk(inputStream, this.s0073s0073007300730073, this.ss00730073007300730073);
                        this.s00730073s007300730073.countDown();
                        return true;
                    } catch (InterruptedIOException unused) {
                        str = vvwvvwv.f0066ff006600660066;
                        str2 = "Failed to read the input stream";
                    }
                }
                nnnnnen.y0079yyy00790079(str, str2);
            }
            this.s00730073s007300730073.countDown();
            return false;
        }
    }

    public class vvwvvvw implements TMXProfilingConnectionsInterface.TMXCallback {

        @Nonnull
        public final String b0062bb0062bb;

        @Nonnull
        public TMXProfilingConnectionsInterface.TMXHttpResponseCode bb0062b0062bb = new TMXProfilingConnectionsInterface.TMXHttpResponseCode(-2);

        public vvwvvvw(@Nonnull String str) {
            this.b0062bb0062bb = str;
        }

        @Override // com.threatmetrix.TrustDefender.RL.TMXProfilingConnectionsInterface.TMXCallback
        public boolean onComplete(TMXProfilingConnectionsInterface.TMXHttpResponseCode tMXHttpResponseCode, InputStream inputStream) {
            this.bb0062b0062bb = tMXHttpResponseCode;
            if (tMXHttpResponseCode.succeeded()) {
                return true;
            }
            nnnnnen.y00790079yy00790079(vvwvvwv.f0066ff006600660066, "Failed to request {} with http response {}", this.b0062bb0062bb, tMXHttpResponseCode.toString());
            return false;
        }

        @Nonnull
        public TMXStatusCode q00710071qqqqq() {
            int httpResponseCode = this.bb0062b0062bb.getHttpResponseCode();
            if (httpResponseCode == 200) {
                return TMXStatusCode.TMX_OK;
            }
            switch (httpResponseCode) {
                case -15:
                    return TMXStatusCode.TMX_CRLError;
                case -14:
                    return TMXStatusCode.TMX_CertStoreError;
                case -13:
                    return TMXStatusCode.TMX_CertPathValidatorError;
                case -12:
                    return TMXStatusCode.TMX_CertPathBuilderError;
                case -11:
                    return TMXStatusCode.TMX_CertificateParsingError;
                case -10:
                    return TMXStatusCode.TMX_CertificateNotYetValid;
                case -9:
                    return TMXStatusCode.TMX_CertificateExpired;
                case -8:
                    return TMXStatusCode.TMX_CertificateEncodingError;
                case -7:
                    return TMXStatusCode.TMX_CertificateError;
                case -6:
                    return TMXStatusCode.TMX_Certificate_Mismatch;
                case -5:
                    return TMXStatusCode.TMX_HostVerification_Error;
                case -4:
                    return TMXStatusCode.TMX_NetworkTimeout_Error;
                case -3:
                    return TMXStatusCode.TMX_HostNotFound_Error;
                case -2:
                    return TMXStatusCode.TMX_NotYet;
                default:
                    return TMXStatusCode.TMX_Connection_Error;
            }
        }
    }

    public interface vvwwvvw {
        void attest(ydydyyd ydydyydVar, String str);

        String getNonce();

        String getResult();
    }

    public interface vvwwwwv {
        void config(TMXConfig tMXConfig);

        vvvvvwv.GenericLocation getLocation();

        void pause();

        void resume();

        void setLocation(vvvvvwv.GenericLocation genericLocation);

        void unregister();
    }

    public private final class vwvvvvw extends Thread {

        @Nonnull
        public final Runnable m_runnable;

        public vwvvvvw(@Nonnull Runnable runnable) {
            this.m_runnable = runnable;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            this.m_runnable.run();
        }
    }

    public static class vwvwvvw extends Exception {
        public final TMXStatusCode b0062006200620062bb;

        public vwvwvvw(TMXStatusCode tMXStatusCode) {
            this.b0062006200620062bb = tMXStatusCode;
        }
    }

    public private final class vwvwwwv implements Runnable {
        public final TMXEndNotifier b00620062bbbb;
        public final TMXProfilingHandle.Result bb0062bbbb;

        public vwvwwwv(TMXProfilingHandle.Result result, TMXEndNotifier tMXEndNotifier) {
            this.bb0062bbbb = result;
            this.b00620062bbbb = tMXEndNotifier;
        }

        @Override // java.lang.Runnable
        public void run() {
            TMXEndNotifier tMXEndNotifier = this.b00620062bbbb;
            if (tMXEndNotifier != null) {
                try {
                    tMXEndNotifier.complete(this.bb0062bbbb);
                } catch (Throwable th) {
                    nnnnnen.y007900790079yy0079(vvwvvwv.f0066ff006600660066, "Unexpected exception occurred when calling EndNotifier " + th.toString());
                }
            }
        }
    }

    public enum vwwvvvw {
        PROFILE,
        SCAN_PACKAGES,
        INIT;

        public static vwwvvvw valueOf(String str) {
            return (vwwvvvw) ydyyyyy.ttt007400740074t(vwwvvvw.class, str);
        }
    }

    public class vwwvwwv extends vvwvvvw {
        public CountDownLatch s0073ss007300730073;

        public vwwvwwv(@Nonnull String str, @Nonnull CountDownLatch countDownLatch) {
            super(str);
            this.s0073ss007300730073 = countDownLatch;
        }

        @Override // com.threatmetrix.internal.rl.profiling.vvwvvwv.vvwvvvw, com.threatmetrix.TrustDefender.RL.TMXProfilingConnectionsInterface.TMXCallback
        public boolean onComplete(TMXProfilingConnectionsInterface.TMXHttpResponseCode tMXHttpResponseCode, @Nullable InputStream inputStream) {
            if (!super.onComplete(tMXHttpResponseCode, inputStream)) {
                nnnnnen.y0079yyy00790079(vvwvvwv.f0066ff006600660066, "profiling will be incomplete");
                this.s0073ss007300730073.countDown();
                return false;
            }
            nnnnnen.y00790079y0079y0079(vvwvvwv.f0066ff006600660066, "profile request complete");
            vvwvvwv.this.s0073s0073sss = System.currentTimeMillis();
            this.s0073ss007300730073.countDown();
            return true;
        }
    }

    public final class vwwwvvw implements ServiceConnection {
        private List<String> b00620062bb0062b;
        private Thread bbb0062b0062b;
        private IInternalService bbbbb0062b = null;
        private boolean b0062bbb0062b = false;
        private final ReentrantLock bb0062bb0062b = new ReentrantLock();

        public vwwwvvw() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void q0071q00710071qqq(Context context) {
            this.bb0062bb0062b.lock();
            try {
            } finally {
                try {
                } finally {
                }
            }
            if (this.b0062bbb0062b) {
                context.unbindService(this);
                this.b0062bbb0062b = false;
                this.bbbbb0062b = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean qq0071q0071qqq(Context context) {
            if ((vvwvvwv.f00660066f006600660066.o006Fo006F006Foo() & 4) == 0) {
                return false;
            }
            Intent intent = new Intent(context, (Class<?>) InternalService.class);
            this.bb0062bb0062b.lock();
            try {
                return context.bindService(intent, this, 1);
            } catch (SecurityException e2) {
                nnnnnen.nennnen.y0079007900790079yy(vvwvvwv.f0066ff006600660066, "Filed to bind the service " + e2.toString());
                return false;
            } finally {
                this.bb0062bb0062b.unlock();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            this.bb0062bb0062b.lock();
            try {
                this.bbbbb0062b = IInternalService.Stub.asInterface(iBinder);
                this.b0062bbb0062b = true;
            } finally {
                this.bb0062bb0062b.unlock();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            this.bb0062bb0062b.lock();
            try {
                this.b0062bbb0062b = false;
                this.bbbbb0062b = null;
            } finally {
                this.bb0062bb0062b.unlock();
            }
        }

        @Nullable
        public List<String> q00710071q0071qqq() throws InterruptedException {
            Thread thread = this.bbb0062b0062b;
            if (thread == null) {
                return null;
            }
            if (thread.isAlive()) {
                try {
                    this.bbb0062b0062b.join(Math.abs(vvwvvwv.this.sssss0073s - neennne.jjj006A006A006A006A().rr0072rrrr()));
                } catch (InterruptedException e2) {
                    nnnnnen.nennnen.y00790079yy0079y(vvwvvwv.f0066ff006600660066, "Interrupted while joining serviceThread " + e2.toString());
                }
            }
            return new ArrayList(this.b00620062bb0062b);
        }

        public void qqq00710071qqq(final List<String> list) {
            if (list == null || list.isEmpty()) {
                return;
            }
            this.bb0062bb0062b.lock();
            try {
                if (this.b0062bbb0062b) {
                    this.bb0062bb0062b.unlock();
                    this.b00620062bb0062b = new ArrayList(list.size());
                    Thread thread = new Thread(new Runnable() { // from class: com.threatmetrix.internal.rl.profiling.vvwvvwv.vwwwvvw.1
                        @Override // java.lang.Runnable
                        public void run() {
                            vwwwvvw.this.bb0062bb0062b.lock();
                            try {
                                try {
                                    if (vwwwvvw.this.b0062bbb0062b && vwwwvvw.this.bbbbb0062b != null) {
                                        vwwwvvw.this.b00620062bb0062b.addAll(vwwwvvw.this.bbbbb0062b.getResults(list));
                                    }
                                } catch (RemoteException e2) {
                                    nnnnnen.nennnen.y00790079yy0079y(vvwvvwv.f0066ff006600660066, "Failed to use the service " + e2.toString());
                                }
                            } finally {
                                vwwwvvw.this.bb0062bb0062b.unlock();
                            }
                        }
                    });
                    this.bbb0062b0062b = thread;
                    thread.start();
                }
            } finally {
                this.bb0062bb0062b.unlock();
            }
        }
    }

    public interface vwwwwwv {
        boolean bindToGooglePlayService(@Nonnull ydydyyd ydydyydVar);

        String getAdvertisingId(int i2);
    }

    static {
        String strYy0079y0079y0079 = nnnnnen.yy0079y0079y0079(vvwvvwv.class);
        f0066ff006600660066 = strYy0079y0079y0079;
        f00660066f006600660066 = null;
        String property = System.getProperty("java.vm.version");
        boolean z = property != null && property.equals("2.0.0");
        ff0066f006600660066 = z;
        if (z) {
            nnnnnen.y00790079y0079y0079(strYy0079y0079y0079, "Broken join() detected, activating fallback routine");
        }
    }

    public vvwvvwv(@Nullable vvwwvvw vvwwvvwVar, @Nullable vvwwwwv vvwwwwvVar, @Nullable vwwwwwv vwwwwwvVar) {
        this.ff00660066006600660066 = vvwwvvwVar;
        this.f0066f0066006600660066 = vvwwwwvVar;
        this.fff0066006600660066 = vwwwwwvVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q00710071007100710071qq(@Nonnull String str, @Nonnull TMXProfilingOptions tMXProfilingOptions, @Nonnull TMXEndNotifier tMXEndNotifier, @Nonnull vvvwvvw vvvwvvwVar) {
        TMXStatusCode tMXStatusCodeQqqq0071q0071q;
        TMXProfilingHandle.Result result;
        String str2;
        boolean zOo006F006Fo006Fo;
        TMXStatusCode tMXStatusCode = TMXStatusCode.TMX_NotYet;
        try {
            try {
                str2 = f0066ff006600660066;
                nnnnnen.y00790079y0079y0079(str2, "continuing profile request ".concat(this.s0073s00730073ss.j006Ajjj006A006A() ? "inited already" : " needs init"));
            } catch (vwvwvvw e2) {
                tMXStatusCodeQqqq0071q0071q = e2.b0062006200620062bb;
                this.s00730073ss0073s.q0071q00710071qqq(this.ss007300730073ss.h0068h00680068h0068);
                vwvwwvv.k006Bkk006B006B006B006B();
                if (this.s0073s00730073ss.jj006A006A006Aj006A()) {
                    tMXStatusCodeQqqq0071q0071q = TMXStatusCode.TMX_Interrupted_Error;
                    Thread.interrupted();
                }
                this.s00730073ssss = null;
                result = new TMXProfilingHandle.Result(str, tMXStatusCodeQqqq0071q0071q);
            } catch (InterruptedException e3) {
                if (this.s0073s00730073ss.jj006A006A006Aj006A()) {
                    nnnnnen.y00790079y0079y0079(f0066ff006600660066, "profile request interrupted due to cancel");
                } else {
                    nnnnnen.yyy00790079y0079(f0066ff006600660066, "profile request interrupted", e3);
                    TMXStatusCode tMXStatusCode2 = TMXStatusCode.TMX_Internal_Error;
                }
                tMXStatusCodeQqqq0071q0071q = TMXStatusCode.TMX_Interrupted_Error;
                this.s00730073ss0073s.q0071q00710071qqq(this.ss007300730073ss.h0068h00680068h0068);
                vwvwwvv.k006Bkk006B006B006B006B();
                if (this.s0073s00730073ss.jj006A006A006Aj006A()) {
                    tMXStatusCodeQqqq0071q0071q = TMXStatusCode.TMX_Interrupted_Error;
                    Thread.interrupted();
                }
                this.s00730073ssss = null;
                result = new TMXProfilingHandle.Result(str, tMXStatusCodeQqqq0071q0071q);
            } catch (Throwable th) {
                TMXStatusCode tMXStatusCode3 = TMXStatusCode.TMX_Internal_Error;
                nnnnnen.yy0079yy00790079(f0066ff006600660066, "profile request failed", th);
                return;
            }
            if (this.s0073s00730073ss.jj006A006A006Aj006A() || Thread.currentThread().isInterrupted()) {
                throw new InterruptedException();
            }
            if (!this.s0073s00730073ss.j006Ajjj006A006A()) {
                nnnnnen.y00790079y0079y0079(str2, "Not inited");
                throw new IllegalArgumentException("Not inited");
            }
            if (!this.s0073s00730073ss.jj006Aj006A006A006A(this.sssss0073s)) {
                throw new InterruptedException();
            }
            nnnnnen.nennnen.y0079007900790079yy(str2, "Result of binding service " + this.s00730073ss0073s.qq0071q0071qqq(this.ss007300730073ss.h0068h00680068h0068));
            yyyydyd.gg0067ggg0067();
            if (!this.s0073s00730073ss.j006A006A006A006Aj006A() || this.s0073ss0073ss) {
                nnnnnen.y007900790079yy0079(str2, "scanPackages(profile): aborted! not inited or disabled");
                zOo006F006Fo006Fo = false;
            } else {
                zOo006F006Fo006Fo = f00660066f006600660066.oo006F006Fo006Fo(this.ss007300730073ss, this.s0073s00730073ss, vwwvvvw.PROFILE, 0L, this.ss0073s0073ss, null);
            }
            vwvvvvw vwvvvvwVar = new vwvvvvw(new vvvvvvw(false));
            this.s00730073ssss = vwvvvvwVar;
            vwvvvvwVar.start();
            if (this.s0073s00730073ss.jj006A006A006Aj006A() || Thread.currentThread().isInterrupted()) {
                throw new InterruptedException();
            }
            neneeee neneeeeVarQ00710071qqq0071q = q00710071qqq0071q(str);
            if (this.s0073s00730073ss.jj006A006A006Aj006A() || Thread.currentThread().isInterrupted()) {
                throw new InterruptedException();
            }
            q00710071q0071q0071q(neneeeeVarQ00710071qqq0071q, str);
            String str3 = neneeeeVarQ00710071qqq0071q.vvvvvv0076;
            q007100710071qq0071q(neneeeeVarQ00710071qqq0071q, str);
            yyddddd yydddddVarQq0071qqq0071q = qq0071qqq0071q(str, zOo006F006Fo006Fo, tMXProfilingOptions, neneeeeVarQ00710071qqq0071q);
            if (this.s0073s00730073ss.jj006A006A006Aj006A() || Thread.currentThread().isInterrupted()) {
                throw new InterruptedException();
            }
            tMXStatusCodeQqqq0071q0071q = qqqq0071q0071q(str3, yydddddVarQq0071qqq0071q);
            this.s00730073ss0073s.q0071q00710071qqq(this.ss007300730073ss.h0068h00680068h0068);
            vwvwwvv.k006Bkk006B006B006B006B();
            if (this.s0073s00730073ss.jj006A006A006Aj006A()) {
                tMXStatusCodeQqqq0071q0071q = TMXStatusCode.TMX_Interrupted_Error;
                Thread.interrupted();
            }
            this.s00730073ssss = null;
            result = new TMXProfilingHandle.Result(str, tMXStatusCodeQqqq0071q0071q);
            q0071qqqq0071q(result, tMXEndNotifier, vvvwvvwVar);
            neennne.jjj006A006A006A006A().r0072r0072rrr(str, tMXStatusCodeQqqq0071q0071q);
        } finally {
            this.s00730073ss0073s.q0071q00710071qqq(this.ss007300730073ss.h0068h00680068h0068);
            vwvwwvv.k006Bkk006B006B006B006B();
            if (this.s0073s00730073ss.jj006A006A006Aj006A()) {
                tMXStatusCode = TMXStatusCode.TMX_Interrupted_Error;
                Thread.interrupted();
            }
            this.s00730073ssss = null;
            q0071qqqq0071q(new TMXProfilingHandle.Result(str, tMXStatusCode), tMXEndNotifier, vvvwvvwVar);
            neennne.jjj006A006A006A006A().r0072r0072rrr(str, tMXStatusCode);
        }
    }

    public static boolean q0071007100710071q0071q(@Nonnull Thread thread, boolean z, int i2) throws InterruptedException {
        int i3;
        String str = f0066ff006600660066;
        nnnnnen.y00790079y0079y0079(str, "wift");
        nnnnnen.nennnen.y0079007900790079yy(str, "waiting for thread to complete - " + thread.getId());
        if (ff0066f006600660066) {
            i3 = i2 / 100;
            if (i3 < 100) {
                i3 = 100;
            }
        } else {
            i3 = i2;
        }
        int i4 = 0;
        boolean z2 = false;
        do {
            try {
                thread.join(i3);
            } catch (InterruptedException e2) {
                if (z) {
                    nnnnnen.yyy00790079y0079(f0066ff006600660066, "thread join", e2);
                }
                z2 = true;
            }
            i4 += i3;
            if (!thread.isAlive() || i4 >= i2) {
                break;
            }
        } while (!z2);
        if (!thread.isAlive()) {
            return true;
        }
        if (!z2) {
            Exception exc = new Exception();
            exc.setStackTrace(thread.getStackTrace());
            nnnnnen.yy0079yy00790079(f0066ff006600660066, "join() timeout expired, but thread is still alive (!). Stack trace of TID " + thread.getId(), exc);
        }
        return false;
    }

    private void q007100710071qq0071q(@Nonnull final neneeee neneeeeVar, final String str) {
        new Thread(new Runnable() { // from class: com.threatmetrix.internal.rl.profiling.vvwvvwv.7
            @Override // java.lang.Runnable
            public void run() {
                if ((vvwvvwv.this.ss0073ss0073s.get() & 1024) != 0) {
                    vwvwwvv vwvwwvvVar = new vwvwwvv();
                    if (!neneeeeVar.vvv0076vv0076.isEmpty()) {
                        Iterator<String> it = neneeeeVar.vvv0076vv0076.iterator();
                        while (it.hasNext()) {
                            vvwvvwv.this.s0073007300730073ss.resolveHostByName(vvwvvwv.this.s00730073s0073ss.r007200720072r0072r(str, neneeeeVar.vv0076007600760076v, it.next()));
                        }
                    }
                    vwvwwvvVar.kkkk006B006B006B006B("Started DNS request", "sdr");
                }
                if ((vvwvvwv.this.ss0073ss0073s.get() & neeeeen.kk006B006Bk006B006B) == 0 || !nenenee.r0072r0072r00720072(neneeeeVar.v0076vvvv0076)) {
                    return;
                }
                yyddddd yydddddVar = new yyddddd();
                yydddddVar.g0067g0067006700670067("org_id", vvwvvwv.this.s00730073s0073ss.i006900690069i00690069);
                yydddddVar.g0067g0067006700670067("session_id", str);
                yydddddVar.g0067g0067006700670067("nonce", neneeeeVar.vv0076007600760076v);
                yydddddVar.g0067g0067006700670067("i", "1");
                byte[] bArrDddd0064dd = yydddddVar.dddd0064dd();
                vvwvvwv.this.s0073007300730073ss.httpRequest(TMXProfilingConnectionsInterface.HttpMethod.POST, vvwvvwv.this.s00730073s0073ss.r00720072r00720072r(neneeeeVar.v0076vvvv0076, neneeeeVar.vvvvvv0076, "clear.png"), nneeene.rrrr00720072r(vvwvvwv.this.sss00730073ss, null, bArrDddd0064dd == null ? 0 : bArrDddd0064dd.length), bArrDddd0064dd, new TMXProfilingConnectionsInterface.TMXCallback() { // from class: com.threatmetrix.internal.rl.profiling.vvwvvwv.7.1
                    @Override // com.threatmetrix.TrustDefender.RL.TMXProfilingConnectionsInterface.TMXCallback
                    public boolean onComplete(TMXProfilingConnectionsInterface.TMXHttpResponseCode tMXHttpResponseCode, @Nullable InputStream inputStream) {
                        if (tMXHttpResponseCode.succeeded()) {
                            return true;
                        }
                        nnnnnen.y00790079y0079y0079(vvwvvwv.f0066ff006600660066, "secondary post request failed: " + tMXHttpResponseCode.toString());
                        return true;
                    }
                });
            }
        }).start();
    }

    private void q00710071q0071q0071q(neneeee neneeeeVar, String str) throws InterruptedException {
        HashMap map = new HashMap(4);
        TMXProfilingConnectionsInterface tMXProfilingConnectionsInterface = this.s0073007300730073ss;
        HashMap map2 = new HashMap(3);
        map2.put("org_id", this.s00730073s0073ss.i006900690069i00690069);
        map2.put("session_id", str);
        map2.put("nonce", neneeeeVar.vv0076007600760076v);
        map.put("connectionInstance", tMXProfilingConnectionsInterface);
        map.put("requestFixedPayload", map2);
        map.put("requestHeader", nneeene.rrrr00720072r(this.sss00730073ss, null, 0));
        nneeene nneeeneVar = this.s00730073s0073ss;
        map.put("requestUrl", nneeeneVar.r00720072r00720072r(nneeeneVar.ii00690069i00690069, neneeeeVar.vvvvvv0076, "clear3.png"));
        f00660066f006600660066.o006F006F006Fo006Fo(neneeeeVar, this.ss0073ss0073s.get(), map);
    }

    private neneeee q00710071qqq0071q(@Nonnull String str) throws InterruptedException, vwvwvvw {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        neneeee neneeeeVar = new neneeee();
        byte[] bArrDddd0064dd = this.s00730073s0073ss.r0072rr00720072r(str, this.sss00730073ss.ff0066f0066f0066).dddd0064dd();
        Map<String, String> mapRrrr00720072r = nneeene.rrrr00720072r(this.sss00730073ss, null, bArrDddd0064dd == null ? 0 : bArrDddd0064dd.length);
        vvvwwwv vvvwwwvVar = new vvvwwwv(this.s00730073s0073ss.rr0072r00720072r(), countDownLatch, neneeeeVar, this.s00730073s0073ss.i006900690069i00690069, str);
        this.s0073007300730073ss.httpRequest(TMXProfilingConnectionsInterface.HttpMethod.POST, this.s00730073s0073ss.rr0072r00720072r(), mapRrrr00720072r, bArrDddd0064dd, vvvwwwvVar);
        if (!countDownLatch.await(this.sssss0073s, TimeUnit.MILLISECONDS)) {
            throw new vwvwvvw(TMXStatusCode.TMX_NetworkTimeout_Error);
        }
        if (vvvwwwvVar.q00710071qqqqq() != TMXStatusCode.TMX_OK) {
            throw new vwvwvvw(vvvwwwvVar.q00710071qqqqq());
        }
        if (neneeeeVar.kk006Bk006B006Bkk()) {
            return neneeeeVar;
        }
        throw new vwvwvvw(TMXStatusCode.TMX_ConfigurationError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TMXStatusCode q0071q007100710071qq(final String str, final TMXStatusCode tMXStatusCode, @Nullable final TMXEndNotifier tMXEndNotifier) {
        if (tMXEndNotifier != null) {
            Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.threatmetrix.internal.rl.profiling.vvwvvwv.6
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        tMXEndNotifier.complete(new TMXProfilingHandle.Result(str, tMXStatusCode));
                    } catch (Throwable th) {
                        nnnnnen.y007900790079yy0079(vvwvvwv.f0066ff006600660066, "Unexpected exception occurred when calling StepUpNotifier " + th.toString());
                    }
                }
            });
        }
        return tMXStatusCode;
    }

    public static int q0071q00710071q0071q(int i2, int i3, String str) {
        return (int) qq007100710071q0071q(i2, i3, str);
    }

    private boolean q0071q0071qq0071q() {
        ydydyyd ydydyydVar = this.ss007300730073ss;
        boolean z = ydydyydVar == null || nnnennn.yy00790079yyy(ydydyydVar);
        return this.s0073s0073sss == 0 ? z : z || this.s0073sss0073s;
    }

    private String q0071qq0071q0071q(@Nullable final String str, @Nullable final String str2, @Nullable final String str3, @Nonnull final String str4, @Nullable final String str5, @Nullable String str6, @Nullable String str7, @Nonnull final TMXStrongAuth.StrongAuthCallback strongAuthCallback, @Nullable final TMXEndNotifier tMXEndNotifier) {
        String str8;
        String str9;
        if (nenenee.rr00720072r00720072(str7) || nenenee.rr00720072r00720072(str5) || nenenee.rr00720072r00720072(str4) || nenenee.rr00720072r00720072(str2) || nenenee.rr00720072r00720072(str)) {
            str8 = f0066ff006600660066;
            str9 = "Stepup Failed: Invalid parameter";
        } else {
            String str10 = nenenee.rr00720072r00720072(str6) ? TMXStrongAuth.AuthMethod.TMX_USER_PRESENCE.name : str6;
            if ("stepup".equals(str7)) {
                final TMXStrongAuth.AuthMethod authMethodKkkkk006B006B006B = TMXStrongAuth.AuthMethod.kkkkk006B006B006B(str10);
                new Thread(new Runnable() { // from class: com.threatmetrix.internal.rl.profiling.vvwvvwv.5
                    @Override // java.lang.Runnable
                    public void run() {
                        vvwvvwv.this.qqqqqq0071q(str, str2, str3, str4, str5, authMethodKkkkk006B006B006B, false, strongAuthCallback, tMXEndNotifier, false);
                    }
                }).start();
                return str;
            }
            str8 = f0066ff006600660066;
            str9 = "Stepup Failed: auth_action is invalid, can't proceed";
        }
        nnnnnen.y00790079y0079y0079(str8, str9);
        q0071q007100710071qq(null, TMXStatusCode.TMX_StrongAuth_Failed, tMXEndNotifier);
        return null;
    }

    private TMXProfilingHandle q0071qqqq0071q(@Nonnull TMXProfilingHandle.Result result, TMXEndNotifier tMXEndNotifier, @Nonnull TMXProfilingHandle tMXProfilingHandle) {
        this.s0073s00730073ss.j006A006Aj006Aj006A();
        return qqq007100710071qq(result, tMXEndNotifier, tMXProfilingHandle);
    }

    public static long qq007100710071q0071q(long j2, long j3, String str) {
        if (j2 >= 0 && (j3 == 0 || j2 <= j3)) {
            return j2;
        }
        nnnnnen.y0079yy0079y0079(f0066ff006600660066, "Invalid value for {}, {}", str, String.valueOf(j2));
        throw new IllegalArgumentException("Invalid value for {" + str + "}");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0060  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public nneeeee qq00710071qq0071q() {
        nneeeee nneeeeeVarRrr0072rr0072;
        String strO006Foo006Fo006F;
        ydydyyd ydydyydVar = this.ss007300730073ss;
        String str = this.s0073sssss;
        if (neeenen.oo006Fooo006F().o006F006F006F006Fo006F()) {
            nneeeeeVarRrr0072rr0072 = new nneeeee();
            try {
                long jOoo006Foo006F = neeenen.oo006Fooo006F().ooo006Foo006F(ydydyydVar, str, "enableOptions");
                if (jOoo006Foo006F != -1) {
                    nneeeeeVarRrr0072rr0072.k006Bkk006Bk006Bk(jOoo006Foo006F);
                }
                long jOoo006Foo006F2 = neeenen.oo006Fooo006F().ooo006Foo006F(ydydyydVar, str, "disableOptions");
                if (jOoo006Foo006F2 != -1) {
                    nneeeeeVarRrr0072rr0072.kkkk006Bk006Bk(jOoo006Foo006F2);
                }
                int iO006F006Fooo006F = neeenen.oo006Fooo006F().o006F006Fooo006F(ydydyydVar, str, "quietPeriod");
                if (iO006F006Fooo006F != -1) {
                    nneeeeeVarRrr0072rr0072.kk006Bk006Bk006Bk(iO006F006Fooo006F);
                }
                strO006Foo006Fo006F = neeenen.oo006Fooo006F().o006Foo006Fo006F(ydydyydVar, str, "sdkVersion");
            } catch (NumberFormatException e2) {
                nnnnnen.yyy00790079y0079(f0066ff006600660066, "Options/QuietPeriod are not a number", e2);
            }
            if (strO006Foo006Fo006F != null) {
                nneeeeeVarRrr0072rr0072.k006B006Bk006Bk006Bk(strO006Foo006Fo006F);
            } else {
                nneeeeeVarRrr0072rr0072 = null;
            }
        }
        if ((nneeeeeVarRrr0072rr0072 == null || !nneeeeeVarRrr0072rr0072.k006B006B006Bkk006Bk().equals("6.3-82 : RL")) && ydydyydVar != null && str != null) {
            nneeeeeVarRrr0072rr0072 = nnnenee.rrr0072rr0072(ydydyydVar, str);
        }
        if (nneeeeeVarRrr0072rr0072 == null || !nneeeeeVarRrr0072rr0072.k006B006B006Bkk006Bk().equals("6.3-82 : RL")) {
            return null;
        }
        return nneeeeeVarRrr0072rr0072;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qq0071q0071q0071q(long j2, long j3) {
        this.ss0073ss0073s.set(((~j2) & this.sss00730073ss.f006600660066ff0066) | j3);
    }

    private yyddddd qq0071qqq0071q(@Nonnull String str, boolean z, @Nonnull TMXProfilingOptions tMXProfilingOptions, neneeee neneeeeVar) throws InterruptedException, vwvwvvw {
        vwvwwvv vwvwwvvVar = new vwvwwvv();
        vvwwvvw vvwwvvwVar = this.ff00660066006600660066;
        if ((this.ss0073ss0073s.get() & neeeeen.k006Bkkkk006B) != 0 && vvwwvvwVar != null) {
            vvwwvvwVar.attest(this.ss007300730073ss, neneeeeVar.v00760076007600760076v);
        }
        waitForInfoCollectionAndUpdateDefaultOptions(neneeeeVar);
        this.s0073s00730073ss.j006A006Aj006A006A006A(true, z ? Long.valueOf(this.sssss0073s - neennne.jjj006A006A006A006A().rr0072rrrr()) : null);
        vwvwwvvVar.kkkk006B006B006B006B("Scan packages finished", "spf");
        yyddddd yydddddVar = new yyddddd();
        if (tMXProfilingOptions.k006Bk006B006Bk006B006B() != null) {
            int i2 = 0;
            for (String str2 : tMXProfilingOptions.k006Bk006B006Bk006B006B()) {
                StringBuilder sb = new StringBuilder("aca");
                int i3 = i2 + 1;
                sb.append(i2);
                yydddddVar.d0064ddddd(sb.toString(), str2, true);
                if (i3 >= 5) {
                    break;
                }
                i2 = i3;
            }
        }
        String result = vvwwvvwVar == null ? null : this.ff00660066006600660066.getResult();
        String nonce = vvwwvvwVar == null ? null : this.ff00660066006600660066.getNonce();
        if (nenenee.r0072r0072r00720072(result) && nenenee.r0072r0072r00720072(nonce)) {
            yydddddVar.gg00670067006700670067("snet", result, 5000);
            yydddddVar.g0067g0067006700670067("snetn", nonce);
        }
        vvwwwwv vvwwwwvVar = this.f0066f0066006600660066;
        yyddddd yydddddVarQ0071qqqqqq = this.sss00730073ss.q0071qqqqqq(neneeeeVar, this.s00730073s0073ss.i006900690069i00690069, str, vvwwwwvVar == null ? null : vvwwwwvVar.getLocation(), yydddddVar, f00660066f006600660066, true);
        vwvwwvvVar.kkkk006B006B006B006B("Risk Body formed", "rbf");
        return yydddddVarQ0071qqqqqq;
    }

    private TMXProfilingHandle qqq007100710071qq(TMXProfilingHandle.Result result, @Nullable TMXEndNotifier tMXEndNotifier, @Nonnull TMXProfilingHandle tMXProfilingHandle) {
        if (tMXEndNotifier != null) {
            Executors.newSingleThreadExecutor().execute(new vwvwwwv(result, tMXEndNotifier));
        }
        return tMXProfilingHandle;
    }

    private boolean qqq00710071q0071q(@Nonnull neneeee neneeeeVar) throws InterruptedException {
        StringBuilder sb;
        nneeeee nneeeeeVar = this.sss0073sss;
        ydydyyd ydydyydVar = this.ss007300730073ss;
        String str = this.s0073sssss;
        if (nneeeeeVar != null && !nneeeeeVar.kkk006B006Bk006Bk(neneeeeVar.v00760076v0076vv, neneeeeVar.vvv00760076vv, "6.3-82 : RL", neneeeeVar.v0076v00760076vv)) {
            return false;
        }
        vwvwwvv vwvwwvvVar = new vwvwwvv();
        String str2 = f0066ff006600660066;
        if (nneeeeeVar != null) {
            sb = new StringBuilder("dynamic enableOptions / disableOptions (");
            sb.append(neneeeeVar.v00760076v0076vv);
            sb.append(" / ");
            sb.append(neneeeeVar.vvv00760076vv);
            sb.append(") != saved: m_default values enableOptions / disableOptions / sdk_version / quietPeriod (");
            sb.append(nneeeeeVar.k006Bk006Bkk006Bk());
            sb.append(" / ");
            sb.append(nneeeeeVar.kkk006Bkk006Bk());
            sb.append(" / ");
            sb.append(nneeeeeVar.k006B006B006Bkk006Bk());
            sb.append(" / ");
            sb.append(nneeeeeVar.kk006B006Bkk006Bk());
            sb.append(")");
            nnnnnen.nennnen.y0079007900790079yy(str2, sb.toString());
        } else {
            sb = new StringBuilder("dynamic enableOptions / disableOptions (");
            sb.append(neneeeeVar.v00760076v0076vv);
            sb.append(" / ");
            sb.append(neneeeeVar.vvv00760076vv);
            sb.append(") != saved: m_default is null");
            nnnnnen.nennnen.y0079007900790079yy(str2, sb.toString());
            nneeeeeVar = new nneeeee();
            this.sss0073sss = nneeeeeVar;
        }
        nneeeeeVar.k006Bkk006Bk006Bk(neneeeeVar.v00760076v0076vv);
        nneeeeeVar.kkkk006Bk006Bk(neneeeeVar.vvv00760076vv);
        nneeeeeVar.k006B006Bk006Bk006Bk("6.3-82 : RL");
        nneeeeeVar.kk006Bk006Bk006Bk(neneeeeVar.v0076v00760076vv);
        if (neeenen.oo006Fooo006F().o006F006F006F006Fo006F()) {
            neeenen.oo006Fooo006F().o006Fo006Fo006F006F(this.ss007300730073ss, str, "enableOptions", neneeeeVar.v00760076v0076vv);
            neeenen.oo006Fooo006F().o006Fo006Fo006F006F(this.ss007300730073ss, str, "disableOptions", neneeeeVar.vvv00760076vv);
            neeenen.oo006Fooo006F().oo006F006Fo006F006F(this.ss007300730073ss, str, "sdkVersion", "6.3-82 : RL");
            neeenen.oo006Fooo006F().ooo006Fo006F006F(this.ss007300730073ss, str, "quietPeriod", neneeeeVar.v0076v00760076vv);
        } else if (ydydyydVar != null && str != null) {
            nnnenee.r0072r0072rr0072(ydydyydVar, str, nneeeeeVar);
        }
        vwvwwvvVar.kkkk006B006B006B006B("Processed stored options", "pso");
        return true;
    }

    private boolean qqq0071qq0071q() {
        return (this.s0073s0073sss == 0 || this.ss00730073sss == 0 || this.s0073s0073sss + TimeUnit.MILLISECONDS.convert((long) this.ss00730073sss, TimeUnit.MINUTES) <= System.currentTimeMillis()) ? false : true;
    }

    private TMXStatusCode qqqq0071q0071q(String str, yyddddd yydddddVar) throws InterruptedException, vwvwvvw {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        nneeene nneeeneVar = this.s00730073s0073ss;
        String strR00720072r00720072r = nneeeneVar.r00720072r00720072r(nneeeneVar.ii00690069i00690069, str, "clear.png");
        vwwvwwv vwwvwwvVar = new vwwvwwv(strR00720072r00720072r, countDownLatch);
        byte[] bArrDddd0064dd = yydddddVar.dddd0064dd();
        this.s0073007300730073ss.httpRequest(TMXProfilingConnectionsInterface.HttpMethod.POST, strR00720072r00720072r, nneeene.rrrr00720072r(this.sss00730073ss, null, bArrDddd0064dd == null ? 0 : bArrDddd0064dd.length), bArrDddd0064dd, vwwvwwvVar);
        if (!countDownLatch.await(this.sssss0073s, TimeUnit.MILLISECONDS)) {
            throw new vwvwvvw(TMXStatusCode.TMX_NetworkTimeout_Error);
        }
        if (vwwvwwvVar.q00710071qqqqq() == TMXStatusCode.TMX_OK) {
            return TMXStatusCode.TMX_OK;
        }
        throw new vwvwvvw(TMXStatusCode.TMX_PartialProfile);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qqqqqq0071q(@Nonnull String str, @Nullable String str2, @Nullable String str3, @Nonnull String str4, @Nonnull String str5, @Nonnull TMXStrongAuth.AuthMethod authMethod, boolean z, @Nonnull TMXStrongAuth.StrongAuthCallback strongAuthCallback, @Nullable TMXEndNotifier tMXEndNotifier, boolean z2) {
        TMXStatusCode tMXStatusCode;
        neneeee neneeeeVar;
        int i2;
        TMXStrongAuth.AuthParamResult authParamResultT0074007400740074t0074;
        try {
            try {
                try {
                    try {
                        if (!this.s0073s00730073ss.j006Ajjj006A006A()) {
                            nnnnnen.y00790079y0079y0079(f0066ff006600660066, "StrongAuth Failed: init() is not called");
                            q0071q007100710071qq(str, TMXStatusCode.TMX_Internal_Error, tMXEndNotifier);
                            return;
                        }
                        if (!this.s0073s00730073ss.jj006Aj006A006A006A(this.sssss0073s)) {
                            nnnnnen.y00790079y0079y0079(f0066ff006600660066, "StrongAuth Failed: Timeout while waiting for init to finish");
                            q0071q007100710071qq(str, TMXStatusCode.TMX_Internal_Error, tMXEndNotifier);
                            return;
                        }
                        yyyydyy yyyydyyVarOo006Fo006Foo = f00660066f006600660066.oo006Fo006Foo();
                        if ((this.ss0073ss0073s.get() & 2097152) != 0 && yyyydyyVarOo006Fo006Foo != null) {
                            ydydyyd ydydyydVar = this.ss007300730073ss;
                            if (ydydyydVar == null) {
                                q0071q007100710071qq(str, TMXStatusCode.TMX_Internal_Error, tMXEndNotifier);
                                return;
                            }
                            new vwvvvvw(new vvvvvvw(true)).start();
                            neneeee neneeeeVarQ00710071qqq0071q = q00710071qqq0071q(str);
                            String str6 = neneeeeVarQ00710071qqq0071q.vvvvvv0076;
                            if (!neneeeeVarQ00710071qqq0071q.vv0076v0076vv) {
                                nnnnnen.y007900790079yy0079(f0066ff006600660066, "StrongAuth Failed: Authentication module is not enabled, please contact ThreatMetrix support.");
                                q0071q007100710071qq(str, TMXStatusCode.TMX_StrongAuth_Failed, tMXEndNotifier);
                                return;
                            }
                            waitForInfoCollectionAndUpdateDefaultOptions(neneeeeVarQ00710071qqq0071q);
                            String str7 = str3 == null ? "" : str3;
                            byte[] bArrRr0072rr00720072 = nenenee.rr0072rr00720072(neneeeeVarQ00710071qqq0071q.vv0076007600760076v);
                            if (z2) {
                                str6 = str6;
                                authParamResultT0074007400740074t0074 = yyyydyyVarOo006Fo006Foo.tt007400740074t0074(ydydyydVar.h0068h00680068h0068, str7, str4, str5, bArrRr0072rr00720072, strongAuthCallback);
                                neneeeeVar = neneeeeVarQ00710071qqq0071q;
                                i2 = 1;
                            } else {
                                boolean zIsAvailable = neeenee.isAvailable(ydydyydVar.h0068h00680068h0068);
                                PrivateKey privateKey = zIsAvailable ? neeenee.l006Cl006Cl006C006C : null;
                                long j2 = zIsAvailable ? neeenee.ll006Cll006C006C : 0L;
                                Context context = ydydyydVar.h0068h00680068h0068;
                                neneeeeVar = neneeeeVarQ00710071qqq0071q;
                                i2 = 1;
                                authParamResultT0074007400740074t0074 = yyyydyyVarOo006Fo006Foo.t0074007400740074t0074(context, authMethod, str7, str4, str5, bArrRr0072rr00720072, strongAuthCallback, zIsAvailable, privateKey, j2);
                            }
                            yyddddd yydddddVar = new yyddddd();
                            if (nenenee.r0072r0072r00720072(str2)) {
                                yydddddVar.g0067g0067006700670067("sarq", str2);
                            }
                            if (authParamResultT0074007400740074t0074 == null) {
                                nnnnnen.y00790079y0079y0079(f0066ff006600660066, "StrongAuth Failed: ");
                                q0071q007100710071qq(str, TMXStatusCode.TMX_StrongAuth_Failed, tMXEndNotifier);
                                return;
                            }
                            if (!z) {
                                yydddddVar.put("sa_st", authParamResultT0074007400740074t0074.f0066ff0066ff.f00660066f0066ff);
                            } else if (authParamResultT0074007400740074t0074.f0066ff0066ff.fff00660066ff != TMXStatusCode.TMX_OK) {
                                TMXStatusCode tMXStatusCode2 = authParamResultT0074007400740074t0074.f0066ff0066ff.fff00660066ff;
                                nnnnnen.y00790079y0079y0079(f0066ff006600660066, "StrongAuth Failed: " + tMXStatusCode2);
                                q0071q007100710071qq(str, tMXStatusCode2, tMXEndNotifier);
                                return;
                            }
                            if (authParamResultT0074007400740074t0074.ff0066f0066ff != null) {
                                yydddddVar.gg00670067006700670067(z2 ? "sa_pk" : "sa_sig", authParamResultT0074007400740074t0074.ff0066f0066ff, Integer.valueOf(authParamResultT0074007400740074t0074.ff0066f0066ff.length() + i2));
                                nnnnnen.nennnen.y0079007900790079yy(f0066ff006600660066, "Generated registration credential is:" + authParamResultT0074007400740074t0074.ff0066f0066ff);
                            }
                            TMXStatusCode tMXStatusCodeQqqq0071q0071q = qqqq0071q0071q(str6, this.sss00730073ss.q0071qqqqqq(neneeeeVar, this.s00730073s0073ss.i006900690069i00690069, str, null, yydddddVar, f00660066f006600660066, false));
                            if (tMXStatusCodeQqqq0071q0071q == TMXStatusCode.TMX_OK) {
                                tMXStatusCodeQqqq0071q0071q = authParamResultT0074007400740074t0074.f0066ff0066ff.fff00660066ff;
                            }
                            nnnnnen.y00790079y0079y0079(f0066ff006600660066, "StrongAuth request complete");
                            q0071q007100710071qq(str, tMXStatusCodeQqqq0071q0071q, tMXEndNotifier);
                            return;
                        }
                        nnnnnen.y007900790079yy0079(f0066ff006600660066, "StrongAuth Failed: TMXAuthentication is disabled or module is not valid. Please make sure the correct version of TMXAuthentication module is included in the app.");
                        q0071q007100710071qq(str, TMXStatusCode.TMX_StrongAuth_Failed, tMXEndNotifier);
                    } catch (vwvwvvw e2) {
                        tMXStatusCode = e2.b0062006200620062bb;
                        q0071q007100710071qq(str, tMXStatusCode, tMXEndNotifier);
                    } catch (InterruptedException e3) {
                        nnnnnen.yyy00790079y0079(f0066ff006600660066, "StrongAuth request interrupted: ", e3);
                        tMXStatusCode = TMXStatusCode.TMX_StrongAuth_Cancelled;
                        q0071q007100710071qq(str, tMXStatusCode, tMXEndNotifier);
                    }
                } catch (IllegalArgumentException unused) {
                    tMXStatusCode = TMXStatusCode.TMX_StrongAuth_Unsupported;
                    q0071q007100710071qq(str, tMXStatusCode, tMXEndNotifier);
                }
            } catch (Throwable th) {
                nnnnnen.yyy00790079y0079(f0066ff006600660066, "StrongAuth request failed", th);
                tMXStatusCode = TMXStatusCode.TMX_StrongAuth_Failed;
                q0071q007100710071qq(str, tMXStatusCode, tMXEndNotifier);
            }
        } catch (Throwable th2) {
            q0071q007100710071qq(str, null, tMXEndNotifier);
            throw th2;
        }
    }

    public void deregisterUser(@Nonnull final String str, @Nullable final TMXEndNotifier tMXEndNotifier) {
        if (nenenee.rr00720072r00720072(str)) {
            nnnnnen.y00790079y0079y0079(f0066ff006600660066, "De-registration Failed: Invalid parameter is passed to deregister method");
            q0071q007100710071qq(null, TMXStatusCode.TMX_StrongAuth_Failed, tMXEndNotifier);
        }
        if (this.s0073s00730073ss.j006Ajjj006A006A()) {
            new Thread(new Runnable() { // from class: com.threatmetrix.internal.rl.profiling.vvwvvwv.4
                @Override // java.lang.Runnable
                public void run() {
                    TMXStatusCode tMXStatusCode;
                    TMXStatusCode tMXStatusCode2;
                    try {
                        try {
                        } catch (IllegalArgumentException unused) {
                            tMXStatusCode = TMXStatusCode.TMX_StrongAuth_Unsupported;
                            vvwvvwv.this.q0071q007100710071qq(null, tMXStatusCode, tMXEndNotifier);
                            return;
                        } catch (Throwable th) {
                            nnnnnen.yyy00790079y0079(vvwvvwv.f0066ff006600660066, "StrongAuth request failed", th);
                            tMXStatusCode = TMXStatusCode.TMX_StrongAuth_Failed;
                            vvwvvwv.this.q0071q007100710071qq(null, tMXStatusCode, tMXEndNotifier);
                            return;
                        }
                        if (vvwvvwv.this.s0073s00730073ss.jj006Aj006A006A006A(vvwvvwv.this.sssss0073s)) {
                            yyyydyy yyyydyyVarOo006Fo006Foo = vvwvvwv.f00660066f006600660066.oo006Fo006Foo();
                            if ((vvwvvwv.this.ss0073ss0073s.get() & 2097152) == 0 || yyyydyyVarOo006Fo006Foo == null) {
                                nnnnnen.y007900790079yy0079(vvwvvwv.f0066ff006600660066, "StrongAuth Failed: TMXAuthentication module is not valid. Please make sure the correct version of TMXAuthentication module is included in the app.");
                            } else {
                                TMXStrongAuth.AuthParamResult authParamResultTt0074t0074t0074 = yyyydyyVarOo006Fo006Foo.tt0074t0074t0074(str);
                                if (authParamResultTt0074t0074t0074 != null) {
                                    tMXStatusCode = authParamResultTt0074t0074t0074.f0066ff0066ff.fff00660066ff;
                                    vvwvvwv.this.q0071q007100710071qq(null, tMXStatusCode, tMXEndNotifier);
                                    return;
                                }
                                nnnnnen.y00790079y0079y0079(vvwvvwv.f0066ff006600660066, "StrongAuth Failed");
                            }
                            tMXStatusCode2 = TMXStatusCode.TMX_StrongAuth_Failed;
                        } else {
                            nnnnnen.y00790079y0079y0079(vvwvvwv.f0066ff006600660066, "StrongAuth Failed: Timeout while waiting for init to finish");
                            tMXStatusCode2 = TMXStatusCode.TMX_Internal_Error;
                        }
                        vvwvvwv.this.q0071q007100710071qq(null, tMXStatusCode2, tMXEndNotifier);
                    } catch (Throwable th2) {
                        vvwvvwv.this.q0071q007100710071qq(null, null, tMXEndNotifier);
                        throw th2;
                    }
                }
            }).start();
        } else {
            nnnnnen.y00790079y0079y0079(f0066ff006600660066, "StrongAuth Failed: init() is not called");
            q0071q007100710071qq(null, TMXStatusCode.TMX_StrongAuth_Failed, tMXEndNotifier);
        }
    }

    public void init(@Nonnull final TMXConfig tMXConfig) throws IllegalStateException, IllegalArgumentException {
        final ydydyyd ydydyydVarKk006B006Bk006Bk006B = tMXConfig.kk006B006Bk006Bk006B();
        if (ydydyydVarKk006B006Bk006Bk006B == null) {
            throw new IllegalArgumentException("Failed to init: Invalid Context");
        }
        if (nnnnnen.yyy0079yy0079() && (tMXConfig.k006B006B006B006B006Bk006B() & neeeeen.k006Bk006Bkk006B) == 0) {
            nnnnnen.yyyyy00790079(true);
        }
        if (!this.s0073s00730073ss.j006A006A006Aj006A006A()) {
            nnnnnen.y00790079y0079y0079(f0066ff006600660066, "Already init'd");
            return;
        }
        yyyydyd.gg0067ggg0067();
        try {
            this.s0073ss0073ss = tMXConfig.k006Bkk006B006Bk006B();
            this.ss0073s0073ss = q0071q00710071q0071q(tMXConfig.k006Bkkkk006B006B(), 0, "package scan timeout");
            this.ssss0073ss = q0071q00710071q0071q(tMXConfig.kkk006B006B006Bk006B(), 0, "init package scan timeout");
            kkkk006Bk006B006B(tMXConfig);
            if (!nneeene.rr00720072r0072r(tMXConfig.kkkkkk006B006B())) {
                this.s0073s00730073ss.jj006Aj006Aj006A(false);
                throw new IllegalArgumentException("Failed to init: Invalid format for org id");
            }
            if (nneeene.rrr007200720072r(tMXConfig.kk006Bk006B006Bk006B())) {
                this.s0073s00730073ss.jj006Aj006Aj006A(false);
                throw new IllegalArgumentException("Failed to init: Invalid format for fingerprint server");
            }
            this.s00730073s0073ss = new nneeene(tMXConfig.kk006Bk006B006Bk006B(), tMXConfig.kkkkkk006B006B(), tMXConfig.k006Bk006Bk006Bk006B());
            this.sssss0073s = q0071q00710071q0071q(tMXConfig.kk006Bkkk006B006B(), Integer.MAX_VALUE, "profileTimeout");
            if (this.sssss0073s == 0) {
                this.sssss0073s = TMXConfig.ww0077w00770077w;
            }
            this.s0073007300730073ss = tMXConfig.k006B006Bkkk006B006B();
            if (this.s0073007300730073ss == null) {
                String str = f0066ff006600660066;
                nnnnnen.nennnen.yyyy00790079y(str, "No profilingConnections instance being passed in by setProfilingConnections, try initialising one if connection module is available.");
                this.s0073007300730073ss = nnnenen.o006Fo006Fo006Fo();
                if (this.s0073007300730073ss == null) {
                    this.s0073s00730073ss.jj006Aj006Aj006A(false);
                    nnnnnen.y007900790079yy0079(str, "Failed to instantiate http client");
                    throw new IllegalStateException("Failed to init: failed to instantiate http client");
                }
            }
            nnnnnen.y00790079y0079y0079(f0066ff006600660066, "Starting init()");
            this.s0073sss0073s = true;
            final vvwwwwv vvwwwwvVar = this.f0066f0066006600660066;
            if (vvwwwwvVar != null) {
                vvwwwwvVar.pause();
            }
            this.ss007300730073ss = ydydyydVarKk006B006Bk006Bk006B;
            this.s0073sssss = ydydyydVarKk006B006Bk006Bk006B.gg0067g00670067g() + "TDM" + tMXConfig.kkkkkk006B006B();
            this.ss0073ss0073s.set(tMXConfig.k006B006B006B006B006Bk006B());
            final long jO006Fo006F006Foo = f00660066f006600660066.o006Fo006F006Foo();
            new Thread(new Runnable() { // from class: com.threatmetrix.internal.rl.profiling.vvwvvwv.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        nnnnnen.y00790079y0079y0079(vvwvvwv.f0066ff006600660066, "Doing slow init stuff");
                        vvwwwwv vvwwwwvVar2 = vvwwwwvVar;
                        if (vvwwwwvVar2 != null) {
                            vvwwwwvVar2.config(tMXConfig);
                        }
                        neeenen.oo006Fooo006F().o006Fo006F006Fo006F(ydydyydVarKk006B006Bk006Bk006B, "TMXProfiling-RL-6.3-82-jni", nnnnnen.y0079y0079yy0079(), nnnnnen.yyy0079yy0079());
                        nnnnnen.y0079yyy00790079(vvwvvwv.f0066ff006600660066, "Native libs: ".concat(neeenen.oo006Fooo006F().o006F006F006F006Fo006F() ? "available" : "unavailable"));
                        vvwvvwv.this.sss00730073ss = new vvvvvwv(tMXConfig.kk006B006Bk006Bk006B(), tMXConfig.k006B006B006B006B006Bk006B(), vvwvvwv.this.ss0073ss0073s, jO006Fo006F006Foo);
                        nneeeee nneeeeeVarQq00710071qq0071q = vvwvvwv.this.qq00710071qq0071q();
                        if (nneeeeeVarQq00710071qq0071q != null) {
                            nnnnnen.nennnen.y0079007900790079yy(vvwvvwv.f0066ff006600660066, "applying saved options (" + nneeeeeVarQq00710071qq0071q.k006Bk006Bkk006Bk() + " / " + nneeeeeVarQq00710071qq0071q.kkk006Bkk006Bk() + ") to " + vvwvvwv.this.ss0073ss0073s.get());
                            vvwvvwv.this.qq0071q0071q0071q(nneeeeeVarQq00710071qq0071q.kkk006Bkk006Bk(), nneeeeeVarQq00710071qq0071q.k006Bk006Bkk006Bk());
                            nnnnnen.nennnen.yyyyy0079y(vvwvvwv.f0066ff006600660066, "Got quiet period from saved preferences {}", Integer.valueOf(nneeeeeVarQq00710071qq0071q.kk006B006Bkk006Bk()));
                            vvwvvwv.this.sss0073sss = nneeeeeVarQq00710071qq0071q;
                            vvwvvwv.this.ss00730073sss = nneeeeeVarQq00710071qq0071q.kk006B006Bkk006Bk();
                        }
                        if ((vvwvvwv.this.ss0073ss0073s.get() & 1048576) == 0) {
                            vvwvvwv.this.k006B006B006Bkk006B006B(ydydyydVarKk006B006Bk006Bk006B);
                        }
                        vwwwwwv vwwwwwvVar = vvwvvwv.this.fff0066006600660066;
                        if ((vvwvvwv.this.ss0073ss0073s.get() & 131072) != 0 && vwwwwwvVar != null) {
                            vvwvvwv.this.s007300730073sss = vwwwwwvVar.bindToGooglePlayService(ydydyydVarKk006B006Bk006Bk006B);
                        }
                        nenenee.r0072rr007200720072(null);
                        if (!tMXConfig.k006B006B006Bk006Bk006B()) {
                            vvwvvwv.f00660066f006600660066.oo006F006Fo006Fo(tMXConfig.kk006B006Bk006Bk006B(), vvwvvwv.this.s0073s00730073ss, vwwvvvw.INIT, 0L, vvwvvwv.this.ssss0073ss, null);
                        }
                        vvwvvwv.this.s0073s00730073ss.jj006Aj006Aj006A(true);
                        nnnnnen.y00790079y0079y0079(vvwvvwv.f0066ff006600660066, "init completed successfully");
                    } catch (Throwable th) {
                        vvwvvwv.this.s0073s00730073ss.jj006Aj006Aj006A(false);
                        nnnnnen.y00790079y0079y0079(vvwvvwv.f0066ff006600660066, "Exception in init" + th.toString());
                    }
                }
            }).start();
        } catch (RuntimeException e2) {
            this.s0073s00730073ss.jj006Aj006Aj006A(false);
            throw e2;
        }
    }

    public abstract void k006B006B006Bkk006B006B(ydydyyd ydydyydVar);

    public abstract void kkkk006Bk006B006B(@Nonnull TMXConfig tMXConfig) throws IllegalStateException, IllegalArgumentException;

    public void pauseLocationServices(boolean z) {
        vvwwwwv vvwwwwvVar = this.f0066f0066006600660066;
        if (vvwwwwvVar == null) {
            return;
        }
        if (z) {
            vvwwwwvVar.pause();
        } else {
            vvwwwwvVar.resume();
        }
    }

    @Nullable
    public String processStrongAuthMessage(@Nonnull TMXStrongAuth.StrongAuthConfiguration strongAuthConfiguration, @Nonnull TMXStrongAuth.StrongAuthCallback strongAuthCallback, @Nullable TMXEndNotifier tMXEndNotifier) {
        String strRr0072r007200720072 = nenenee.rr0072r007200720072();
        String str = strongAuthConfiguration.fff0066f0066f;
        String str2 = strongAuthConfiguration.f00660066ff0066f;
        return q0071qq0071q0071q(strRr0072r007200720072, str, strongAuthConfiguration.f006600660066f0066f, strongAuthConfiguration.ff00660066f0066f, strongAuthConfiguration.f0066f0066f0066f, strongAuthConfiguration.ffff00660066f, str2, strongAuthCallback, tMXEndNotifier);
    }

    @Nullable
    public String processStrongAuthMessage(@Nonnull Object obj, @Nonnull TMXStrongAuth.StrongAuthCallback strongAuthCallback, @Nullable TMXEndNotifier tMXEndNotifier) {
        String str;
        String str2;
        if (obj instanceof Bundle) {
            Bundle bundle = (Bundle) obj;
            TMXStrongAuth.StrongAuthConfiguration strongAuthConfiguration = new TMXStrongAuth.StrongAuthConfiguration();
            strongAuthConfiguration.setAuthMethod(bundle.getString("auth_method"));
            strongAuthConfiguration.setAuthAction(bundle.getString("auth_action"));
            strongAuthConfiguration.setAuthContext(bundle.getString("auth_context"));
            strongAuthConfiguration.setAuthRequestId(bundle.getString("auth_request_id"));
            strongAuthConfiguration.setAuthPrompt(bundle.getString("auth_prompt"));
            strongAuthConfiguration.setAuthTitle(bundle.getString("title"));
            return processStrongAuthMessage(strongAuthConfiguration, strongAuthCallback, tMXEndNotifier);
        }
        Method methodQqqq007100710071q = vwvvwvw.qqqq007100710071q(obj.getClass(), "getData", new Class[0]);
        if (methodQqqq007100710071q == null) {
            str = f0066ff006600660066;
            str2 = "Stepup Failed: Message parameter does not have \"getData\" method";
        } else {
            Object objQ00710071q007100710071q = vwvvwvw.q00710071q007100710071q(obj, methodQqqq007100710071q, new Object[0]);
            if (objQ00710071q007100710071q instanceof Map) {
                Map map = (Map) objQ00710071q007100710071q;
                String strRr0072r007200720072 = nenenee.rr0072r007200720072();
                String str3 = (String) map.get("auth_request_id");
                String str4 = (String) map.get("auth_action");
                String str5 = (String) map.get("auth_context");
                return q0071qq0071q0071q(strRr0072r007200720072, str3, (String) map.get("title"), (String) map.get("auth_prompt"), str5, (String) map.get("auth_method"), str4, strongAuthCallback, tMXEndNotifier);
            }
            str = f0066ff006600660066;
            str2 = "Stepup Failed: \"getData\" returns wrong type";
        }
        nnnnnen.y00790079y0079y0079(str, str2);
        q0071q007100710071qq(null, TMXStatusCode.TMX_StrongAuth_Failed, tMXEndNotifier);
        return null;
    }

    public TMXProfilingHandle profile(@Nonnull TMXEndNotifier tMXEndNotifier) {
        return profile(new TMXProfilingOptions(), tMXEndNotifier);
    }

    public TMXProfilingHandle profile(@Nonnull final TMXProfilingOptions tMXProfilingOptions, @Nonnull final TMXEndNotifier tMXEndNotifier) {
        neennne.jjj006A006A006A006A().rr00720072rrr();
        if (!this.s0073s00730073ss.j006Ajjj006A006A()) {
            return qqq007100710071qq(new TMXProfilingHandle.Result(null, TMXStatusCode.TMX_Internal_Error), tMXEndNotifier, new vvvwvvw(null));
        }
        if (!this.s0073s00730073ss.jjjj006A006A006A()) {
            return qqq007100710071qq(new TMXProfilingHandle.Result(null, TMXStatusCode.TMX_NotYet), tMXEndNotifier, new vvvwvvw(null));
        }
        if ((this.ss0073ss0073s.get() & 1048576) == 0 && !q0071q0071qq0071q()) {
            this.s0073s00730073ss.j006A006Aj006Aj006A();
            return qqq007100710071qq(new TMXProfilingHandle.Result(null, TMXStatusCode.TMX_Blocked), tMXEndNotifier, new vvvwvvw(null));
        }
        if (qqq0071qq0071q()) {
            this.s0073s00730073ss.j006A006Aj006Aj006A();
            return qqq007100710071qq(new TMXProfilingHandle.Result(null, TMXStatusCode.TMX_In_Quiet_Period), tMXEndNotifier, new vvvwvvw(null));
        }
        if (tMXEndNotifier == null) {
            this.s0073s00730073ss.j006A006Aj006Aj006A();
            return qqq007100710071qq(new TMXProfilingHandle.Result(null, TMXStatusCode.TMX_EndNotifier_NotFound), null, new vvvwvvw(null));
        }
        final String strR00720072r007200720072 = nenenee.r0072r0072r00720072(tMXProfilingOptions.k006B006B006B006Bk006B006B()) ? nenenee.r00720072r007200720072(tMXProfilingOptions.k006B006B006B006Bk006B006B()) : nenenee.rr0072r007200720072();
        if (nenenee.rr00720072r00720072(strR00720072r007200720072)) {
            this.s0073s00730073ss.j006A006Aj006Aj006A();
            nnnnnen.y007900790079yy0079(f0066ff006600660066, "Failed to start profiling: Invalid session id");
            return qqq007100710071qq(new TMXProfilingHandle.Result(null, TMXStatusCode.TMX_Internal_Error), tMXEndNotifier, new vvvwvvw(null));
        }
        nnnnnen.y0079y0079yy0079();
        nnnnnen.y00790079y0079y0079(f0066ff006600660066, "starting profile request using - 6.3-82 : RL options " + this.ss0073ss0073s.get() + " profileTimeout " + this.sssss0073s + "ms java.vm.version " + System.getProperty("java.vm.version"));
        final vvvwvvw vvvwvvwVar = new vvvwvvw(strR00720072r007200720072);
        this.s0073007300730073ss.cancelProfiling();
        vvwwwwv vvwwwwvVar = this.f0066f0066006600660066;
        if (vvwwwwvVar != null) {
            vvwwwwvVar.setLocation(tMXProfilingOptions.kk006B006B006Bk006B006B());
        }
        this.ss0073ssss = new Thread(new Runnable() { // from class: com.threatmetrix.internal.rl.profiling.vvwvvwv.2
            @Override // java.lang.Runnable
            public void run() {
                vvwvvwv.this.q00710071007100710071qq(strR00720072r007200720072, tMXProfilingOptions, tMXEndNotifier, vvvwvvwVar);
            }
        });
        this.ss0073ssss.start();
        return vvvwvvwVar;
    }

    public TMXProfilingHandle profile(@Nonnull String str, @Nonnull TMXEndNotifier tMXEndNotifier) {
        return profile(new TMXProfilingOptions().setSessionID(str), tMXEndNotifier);
    }

    public synchronized void qq0071007100710071qq() {
        String str = f0066ff006600660066;
        nnnnnen.y00790079y0079y0079(str, "cancel()");
        if (this.s0073s00730073ss.j006Ajjj006A006A()) {
            f00660066f006600660066.o006F006F006Fooo();
            if (this.s0073s00730073ss.jj006Ajj006A006A()) {
                if (!this.s0073s00730073ss.j006Aj006Aj006A006A()) {
                    nnnnnen.y0079yyy00790079(str, "Cancel already happened");
                    return;
                }
                if (this.s0073s00730073ss.jj006Ajj006A006A()) {
                    nnnnnen.y00790079y0079y0079(str, "cancelling any outstanding JNI calls");
                    neeenen.oo006Fooo006F().o006Foo006F006Fo();
                    TMXProfilingConnectionsInterface tMXProfilingConnectionsInterface = this.s0073007300730073ss;
                    if (tMXProfilingConnectionsInterface != null) {
                        nnnnnen.y00790079y0079y0079(str, "cancelling active profiling request");
                        tMXProfilingConnectionsInterface.cancelProfiling();
                    }
                    Thread thread = this.ss0073ssss;
                    if (thread != null) {
                        nnnnnen.y00790079y0079y0079(str, "sending interrupt to profile thread TID: " + thread.getId());
                        thread.interrupt();
                    }
                    Thread thread2 = this.s00730073ssss;
                    if (thread2 != null) {
                        thread2.interrupt();
                    }
                    if (thread != null && thread.isAlive()) {
                        nnnnnen.y00790079y0079y0079(str, "waiting for profile thread to complete");
                        q0071007100710071q0071q(thread, false, this.sssss0073s);
                    }
                    nnnnnen.y00790079y0079y0079(str, "Waiting for any outstanding JNI calls");
                    neeenen.oo006Fooo006F().ooo006F006F006F006F();
                }
                this.s0073s00730073ss.jjjj006Aj006A();
            }
            if (this.s0073s00730073ss.jj006A006Aj006A006A()) {
                nnnnnen.nennnen.yyyy00790079y(str, "Waiting for package scan");
                this.s0073s00730073ss.j006A006Aj006A006A006A(false, null);
            }
            this.s0073s00730073ss.j006Ajj006Aj006A();
            nnnnnen.y00790079y0079y0079(str, "Cancelled");
        }
    }

    @Nullable
    public String registerUser(@Nonnull final String str, @Nullable final String str2, @Nonnull final String str3, @Nonnull final TMXStrongAuth.StrongAuthCallback strongAuthCallback, @Nullable final TMXEndNotifier tMXEndNotifier) {
        final String strRr0072r007200720072 = nenenee.rr0072r007200720072();
        if (!nenenee.rr00720072r00720072(str) && !nenenee.rr00720072r00720072(str3) && !nenenee.rr00720072r00720072(strRr0072r007200720072)) {
            new Thread(new Runnable() { // from class: com.threatmetrix.internal.rl.profiling.vvwvvwv.3
                @Override // java.lang.Runnable
                public void run() {
                    vvwvvwv.this.qqqqqq0071q(strRr0072r007200720072, null, str2, str3, str, TMXStrongAuth.AuthMethod.TMX_USER_PRESENCE, true, strongAuthCallback, tMXEndNotifier, true);
                }
            }).start();
            return strRr0072r007200720072;
        }
        nnnnnen.y00790079y0079y0079(f0066ff006600660066, "Registration Failed: Invalid parameter is passed to register method");
        q0071q007100710071qq(null, TMXStatusCode.TMX_StrongAuth_Failed, tMXEndNotifier);
        return null;
    }

    public boolean scanPackages() {
        return scanPackages(0, TimeUnit.SECONDS, null);
    }

    public boolean scanPackages(int i2, @Nonnull TimeUnit timeUnit, @Nullable TMXScanEndNotifier tMXScanEndNotifier) {
        int millis = (int) timeUnit.toMillis(i2);
        int i3 = (millis != 0 || i2 == 0) ? millis : 1;
        if (this.s0073s00730073ss.j006A006A006A006Aj006A()) {
            return f00660066f006600660066.oo006F006Fo006Fo(this.ss007300730073ss, this.s0073s00730073ss, vwwvvvw.SCAN_PACKAGES, this.ss0073ss0073s.get(), i3, tMXScanEndNotifier);
        }
        nnnnnen.y007900790079yy0079(f0066ff006600660066, "scanPackages(scanPackages): aborted! init method is not called");
        return false;
    }

    public boolean scanPackages(TMXScanEndNotifier tMXScanEndNotifier) {
        return scanPackages(0, TimeUnit.SECONDS, tMXScanEndNotifier);
    }

    public void waitForInfoCollectionAndUpdateDefaultOptions(neneeee neneeeeVar) throws InterruptedException, vwvwvvw {
        vwvvvvw vwvvvvwVar = (vwvvvvw) this.s00730073ssss;
        if (vwvvvvwVar != null) {
            vwvvvvwVar.join(this.sssss0073s);
            if (vwvvvvwVar.getState() != Thread.State.TERMINATED) {
                nnnnnen.y007900790079yy0079(f0066ff006600660066, "ScanData hasn't completed before the timeout expired, aborting");
                vwvvvvwVar.interrupt();
                throw new vwvwvvw(TMXStatusCode.TMX_ProfileTimeout_Error);
            }
            if (((vvvvvvw) vwvvvvwVar.m_runnable).qq0071qqqqq()) {
                throw new InterruptedException();
            }
        }
        if (qqq00710071q0071q(neneeeeVar)) {
            qq0071q0071q0071q(neneeeeVar.vvv00760076vv & neeeeen.ii0069iiii, neeeeen.ii0069iiii & neneeeeVar.v00760076v0076vv);
        }
        this.ss00730073sss = neneeeeVar.v0076v00760076vv;
        vwvwwvv.kk006Bk006B006B006B006B(neneeeeVar.vv007600760076vv);
    }
}