package com.threatmetrix.internal.rl.profiling;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Parcel;
import com.threatmetrix.internal.rl.profiling.nnnnnen;
import com.threatmetrix.internal.rl.profiling.vvwvvwv;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public class yyydydd implements vvwvvwv.vwwwwwv {
    private static final String qqqqq0071q = nnnnnen.yy0079y0079y0079(yyydydd.class);

    @Nonnull
    private final CountDownLatch q0071qqq0071q;

    @Nonnull
    private final ydydydd qq0071qq0071q;

    public private static class ydydydd implements ServiceConnection {

        @Nullable
        private volatile IBinder q00710071qq0071q = null;
        private final CountDownLatch qqq0071q0071q;

        public ydydydd(CountDownLatch countDownLatch) {
            this.qqq0071q0071q = countDownLatch;
        }

        @Nullable
        private static String ggg00670067g0067(@Nonnull IBinder iBinder) {
            String string;
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    string = parcelObtain2.readString();
                } catch (Exception e2) {
                    nnnnnen.nennnen.yyyyy0079y(yyydydd.qqqqq0071q, "Failed to obtain Advertising ID {}", e2.toString());
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    string = null;
                }
                return string;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        @Nullable
        public String g00670067g0067g0067() {
            IBinder iBinder = this.q00710071qq0071q;
            if (iBinder != null) {
                return ggg00670067g0067(iBinder);
            }
            return null;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, @Nullable IBinder iBinder) {
            if (iBinder != null) {
                this.q00710071qq0071q = iBinder;
                this.qqq0071q0071q.countDown();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            this.q00710071qq0071q = null;
        }
    }

    public yyydydd() {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.q0071qqq0071q = countDownLatch;
        this.qq0071qq0071q = new ydydydd(countDownLatch);
    }

    @Override // com.threatmetrix.internal.rl.profiling.vvwvvwv.vwwwwwv
    public boolean bindToGooglePlayService(@Nonnull ydydyyd ydydyydVar) {
        if (ydydyydVar == null || ydydyydVar.h0068h00680068h0068 == null) {
            nnnnnen.yyy0079y00790079(qqqqq0071q, "Null context");
            return false;
        }
        Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
        intent.setPackage("com.google.android.gms");
        return ydydyydVar.h0068h00680068h0068.bindService(intent, this.qq0071qq0071q, 1);
    }

    @Override // com.threatmetrix.internal.rl.profiling.vvwvvwv.vwwwwwv
    @Nullable
    public String getAdvertisingId(int i2) {
        try {
            if (this.q0071qqq0071q.await(i2, TimeUnit.MILLISECONDS)) {
                return this.qq0071qq0071q.g00670067g0067g0067();
            }
            nnnnnen.nennnen.y0079007900790079yy(qqqqq0071q, "Failed to get Google Advertising ID, Time out");
            return null;
        } catch (InterruptedException e2) {
            nnnnnen.nennnen.yyyyy0079y(qqqqq0071q, "Failed to get Google Advertising ID {}", e2.toString());
            return null;
        } catch (Exception e3) {
            nnnnnen.y00790079y0079y0079(qqqqq0071q, e3.toString());
            return null;
        }
    }
}