package com.threatmetrix.internal.rl.profiling;

import android.content.Context;
import android.location.Location;
import android.os.Handler;
import android.os.HandlerThread;
import com.threatmetrix.internal.rl.profiling.ydyddyy;
import com.threatmetrix.internal.rl.profiling.ydyddyy.yydyddy;
import com.threatmetrix.internal.rl.profiling.yyddydd;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public class vwvvvvv implements yyddydd.yyyyddd {
    private static final int v007600760076v00760076 = 1;
    private static final int v0076v0076v00760076 = -1;
    private static final int v0076vv007600760076 = 3;
    private static final String vv007600760076v0076 = nnnnnen.yy0079y0079y0079(vwvvvvv.class);
    private static final int vv00760076v00760076 = 0;
    private static final int vv0076v007600760076 = 4;
    private static final int vvvv007600760076 = 2;
    private vvwwvvv v0076007600760076v0076;
    private Context v00760076vv00760076;
    private yyddydd.ydyyddd v0076vvv00760076;
    private vwwwvvv vvvvv00760076;
    private HandlerThread vv0076vv00760076 = null;
    private volatile boolean vvv0076v00760076 = false;
    private final AtomicInteger v00760076v007600760076 = new AtomicInteger(0);

    public private class vvvwvvv implements InvocationHandler {
        public final boolean v0076v0076007600760076;

        public vvvwvvv(boolean z) {
            this.v0076v0076007600760076 = z;
        }

        private void k006Bk006B006Bk006Bk(boolean z) {
            AtomicInteger atomicInteger;
            int i2;
            int i3;
            if (vwvvvvv.this.kkkk006B006B006Bk()) {
                if (z) {
                    atomicInteger = vwvvvvv.this.v00760076v007600760076;
                    i2 = 2;
                    i3 = 1;
                } else {
                    atomicInteger = vwvvvvv.this.v00760076v007600760076;
                    i2 = 4;
                    i3 = 3;
                }
                atomicInteger.compareAndSet(i2, i3);
            }
        }

        private void kk006B006B006Bk006Bk(boolean z) {
            if (vwvvvvv.this.kkkk006B006B006Bk()) {
                if (!z) {
                    vwvvvvv.this.v00760076v007600760076.compareAndSet(4, 1);
                } else if (vwvvvvv.this.v00760076v007600760076.compareAndSet(2, 3)) {
                    vwvvvvv.this.vvvvv00760076.kk006Bk006Bkk006B();
                }
                vwvvvvv.this.kkk006Bk006B006Bk();
            }
        }

        @Override // java.lang.reflect.InvocationHandler
        @Nullable
        public Object invoke(Object obj, @Nonnull Method method, @Nullable Object[] objArr) throws Throwable {
            if (!"onResult".equals(method.getName())) {
                return yyddydd.g006700670067g00670067(this, method, objArr);
            }
            if (objArr == null || objArr.length <= 0) {
                return null;
            }
            if (yyddydd.g00670067g006700670067(objArr[0])) {
                kk006B006B006Bk006Bk(this.v0076v0076007600760076);
                return null;
            }
            k006Bk006B006Bk006Bk(this.v0076v0076007600760076);
            return null;
        }
    }

    public private class vwwvvvv implements InvocationHandler {
        private vwwvvvv() {
        }

        @Override // java.lang.reflect.InvocationHandler
        @Nullable
        public Object invoke(Object obj, @Nonnull Method method, @Nullable Object[] objArr) throws Throwable {
            if (!"onLocationChanged".equals(method.getName())) {
                return yyddydd.g006700670067g00670067(this, method, objArr);
            }
            if (vwvvvvv.this.kkkk006B006B006Bk() && objArr != null && objArr.length > 0) {
                vwvvvvv.this.v0076007600760076v0076.onLocationChanged((Location) objArr[0]);
            }
            return null;
        }
    }

    private void k006Bkk006B006B006Bk() {
        if (kkkk006B006B006Bk() && this.v00760076v007600760076.compareAndSet(3, 4)) {
            this.v0076vvv00760076.g0067006700670067g0067(new vvvwvvv(false));
        }
    }

    private void kk006Bk006B006B006Bk() {
        if (kkkk006B006B006Bk()) {
            ydyddyy.yydyddy yydyddyVar = new ydyddyy().new yydyddy(this.v00760076vv00760076);
            boolean zCc0063ccc0063 = yydyddyVar.cc0063ccc0063("android.permission.ACCESS_FINE_LOCATION", this.v00760076vv00760076.getPackageName());
            boolean zCc0063ccc00632 = yydyddyVar.cc0063ccc0063("android.permission.ACCESS_COARSE_LOCATION", this.v00760076vv00760076.getPackageName());
            if ((zCc0063ccc0063 || zCc0063ccc00632) && this.v00760076v007600760076.compareAndSet(1, 2)) {
                this.v0076vvv00760076.ggggg00670067(new vvvwvvv(true), this.vv0076vv00760076.getLooper());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kkk006Bk006B006Bk() {
        if (this.vvv0076v00760076) {
            k006Bkk006B006B006Bk();
        } else {
            kk006Bk006B006B006Bk();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean kkkk006B006B006Bk() {
        return (this.v0076vvv00760076 == null || this.v0076007600760076v0076 == null || this.vvvvv00760076 == null) ? false : true;
    }

    public boolean k006B006B006Bk006B006Bk() {
        return this.v00760076v007600760076.get() > 0;
    }

    public void k006B006Bk006B006B006Bk(boolean z) {
        this.vvv0076v00760076 = z;
        kkk006Bk006B006Bk();
    }

    public void k006Bk006Bk006B006Bk() {
        if (this.v0076vvv00760076 != null) {
            this.v00760076v007600760076.set(-1);
            this.v0076vvv00760076.gg006700670067g0067();
            this.v0076vvv00760076 = null;
        }
    }

    public boolean kk006B006Bk006B006Bk(Context context, long j2, long j3, int i2, vvwwvvv vvwwvvvVar, vwwwvvv vwwwvvvVar, HandlerThread handlerThread) {
        if (context == null) {
            nnnnnen.yyy0079y00790079(vv007600760076v0076, "Null context");
            return false;
        }
        this.vvvvv00760076 = vwwwvvvVar;
        this.v0076007600760076v0076 = vvwwvvvVar;
        this.vv0076vv00760076 = handlerThread;
        this.v00760076vv00760076 = context;
        this.v00760076v007600760076.set(0);
        yyddydd.ydyyddd ydyydddVarGggg006700670067 = yyddydd.gggg006700670067(context, j2, j3, i2, this, new vwwvvvv(), new vwwvvvv(), new Handler(handlerThread.getLooper()));
        this.v0076vvv00760076 = ydyydddVarGggg006700670067;
        return ydyydddVarGggg006700670067 != null;
    }

    @Override // com.threatmetrix.internal.rl.profiling.yyddydd.yyyyddd
    public void onConnectionFailed() {
        this.v00760076v007600760076.set(-1);
    }

    @Override // com.threatmetrix.internal.rl.profiling.yyddydd.yyyyddd
    public void onServiceConnected() {
        if (this.v00760076v007600760076.compareAndSet(0, 1)) {
            kkk006Bk006B006Bk();
        }
    }
}