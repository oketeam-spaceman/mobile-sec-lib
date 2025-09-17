package com.threatmetrix.internal.rl.profiling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.HandlerThread;
import android.os.Looper;
import androidx.camera.video.AudioStats;
import com.threatmetrix.TrustDefender.RL.TMXConfig;
import com.threatmetrix.internal.rl.profiling.nnnnnen;
import com.threatmetrix.internal.rl.profiling.vvvvvwv;
import com.threatmetrix.internal.rl.profiling.vvwvvwv;
import com.threatmetrix.internal.rl.profiling.ydyddyy;
import com.threatmetrix.internal.rl.profiling.ydyddyy.yydyddy;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public class vwwwvvv implements vvwvvwv.vvwwwwv {
    private static final String w007700770077www = "Failed to register locationServices: ";
    private static final String ww00770077www = nnnnnen.yy0079y0079y0079(vwwwvvv.class);

    @Nullable
    private vvvvvwv.GenericLocation w0077007700770077ww;
    private long w0077ww0077ww;

    @Nullable
    private vvwwvvv w0077www0077w;
    private Context ww007700770077ww;
    private long ww0077w0077ww;

    @Nullable
    private vwvvvvv ww0077ww0077w;
    private int wwww0077ww;

    @Nullable
    private LocationManager wwwww0077w;
    private boolean w00770077w0077ww = false;
    private boolean www00770077ww = false;
    private boolean w0077w00770077ww = false;

    @Nonnull
    private vvvvwvv w00770077ww0077w = vvvvwvv.NONE;
    private final HandlerThread www0077w0077w = new HandlerThread("THMLocationHandler");

    public private enum vvvvwvv {
        NONE,
        FINE,
        COARSE;

        public static vvvvwvv valueOf(String str) {
            return (vvvvwvv) ydyyyyy.ttt007400740074t(vvvvwvv.class, str);
        }
    }

    public class vvwvwvv extends BroadcastReceiver {
        public vvwvwvv() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@Nonnull Context context, Intent intent) {
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction()) && ydyddyy.yyyyddy.cc0063006300630063c()) {
                try {
                    Object systemService = context.getSystemService("connectivity");
                    if (systemService instanceof ConnectivityManager) {
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
                        if (activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting()) {
                            vwwwvvv.this.resume();
                        } else {
                            vwwwvvv.this.pause();
                        }
                    }
                } catch (SecurityException e2) {
                    yyyydyd.gg0067006700670067g(e2, vwwwvvv.ww00770077www);
                } catch (Exception e3) {
                    nnnnnen.y00790079y0079y0079(vwwwvvv.ww00770077www, e3.toString());
                }
            }
        }
    }

    public class vwvvwvv extends BroadcastReceiver {
        public vwvvwvv() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, @Nonnull Intent intent) {
            if ("android.intent.action.BATTERY_LOW".equals(intent.getAction())) {
                vwwwvvv.this.pause();
            } else {
                vwwwvvv.this.resume();
            }
        }
    }

    private void k006B006B006B006Bkk006B() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        this.ww007700770077ww.registerReceiver(new vvwvwvv(), intentFilter);
        if (this.www00770077ww) {
            IntentFilter intentFilter2 = new IntentFilter();
            intentFilter2.addAction("android.intent.action.BATTERY_LOW");
            intentFilter2.addAction("android.intent.action.BATTERY_OKAY");
            intentFilter2.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            this.ww007700770077ww.registerReceiver(new vwvvwvv(), intentFilter2);
        }
    }

    private Location k006B006Bk006Bkk006B() {
        String str = ww00770077www;
        nnnnnen.y00790079y0079y0079(str, "gll");
        nnnnnen.nennnen.y0079007900790079yy(str, "Attempting to find an existing location to prime things");
        LocationManager locationManager = this.wwwww0077w;
        Location location = null;
        if (locationManager == null) {
            return null;
        }
        try {
            long j2 = 0;
            float f2 = Float.MAX_VALUE;
            for (String str2 : locationManager.getAllProviders()) {
                if (str2 == null) {
                    nnnnnen.nennnen.y00790079yy0079y(ww00770077www, "null provider (wut?)");
                } else {
                    String str3 = ww00770077www;
                    nnnnnen.nennnen.y0079007900790079yy(str3, "getLastLocation() : " + str2);
                    if (this.w00770077ww0077w != vvvvwvv.COARSE || str2.equals("network")) {
                        Location lastKnownLocation = locationManager.getLastKnownLocation(str2);
                        if (lastKnownLocation != null) {
                            nnnnnen.y00790079y0079y0079(str3, "gllnn");
                            nnnnnen.nennnen.y0079007900790079yy(str3, "getLastLocation() : " + lastKnownLocation.getProvider() + ":" + lastKnownLocation.getLatitude() + ":" + lastKnownLocation.getLongitude() + ":" + lastKnownLocation.getAccuracy());
                            float accuracy = lastKnownLocation.getAccuracy();
                            long time = lastKnownLocation.getTime();
                            long j3 = this.w0077ww0077ww;
                            if (time > j3 && accuracy < f2) {
                                location = lastKnownLocation;
                                f2 = accuracy;
                            } else if (time < j3 && f2 == Float.MAX_VALUE && time > j2) {
                                location = lastKnownLocation;
                            }
                            j2 = time;
                        }
                    }
                }
            }
        } catch (SecurityException e2) {
            nnnnnen.nennnen.yyyyy0079y(ww00770077www, "User refuse granting permission {}", e2.toString());
            yyyydyd.g0067g006700670067g(e2);
        } catch (Exception e3) {
            nnnnnen.y00790079y0079y0079(ww00770077www, e3.toString());
        }
        return location;
    }

    private boolean k006Bk006B006Bkk006B() {
        return (this.wwwww0077w == null || this.w0077www0077w == null) ? false : true;
    }

    private void k006Bkkk006Bk006B(Context context, long j2, long j3, int i2) {
        if (!ydyddyy.ydddydy.cccc00630063c()) {
            this.w0077w00770077ww = false;
        }
        if (this.w0077w00770077ww) {
            this.www0077w0077w.start();
            this.ww007700770077ww = context;
            this.w0077ww0077ww = j2;
            this.ww0077w0077ww = j3;
            this.wwww0077ww = i2;
            this.w0077www0077w = new vvwwvvv();
            ydyddyy.yydyddy yydyddyVar = new ydyddyy().new yydyddy(context);
            if (yydyddyVar.cc0063ccc0063("android.permission.ACCESS_COARSE_LOCATION", context.getPackageName())) {
                this.w00770077ww0077w = vvvvwvv.COARSE;
            }
            if (yydyddyVar.cc0063ccc0063("android.permission.ACCESS_FINE_LOCATION", context.getPackageName())) {
                this.w00770077ww0077w = vvvvwvv.FINE;
            }
            try {
                vwvvvvv vwvvvvvVar = new vwvvvvv();
                this.ww0077ww0077w = vwvvvvvVar;
                boolean zKk006B006Bk006B006Bk = vwvvvvvVar.kk006B006Bk006B006Bk(this.ww007700770077ww, this.ww0077w0077ww, this.w0077ww0077ww, this.wwww0077ww, this.w0077www0077w, this, this.www0077w0077w);
                kkkkk006Bk006B();
                if (zKk006B006Bk006B006Bk || k006Bk006B006Bkk006B()) {
                    k006B006B006B006Bkk006B();
                }
            } catch (SecurityException e2) {
                yyyydyd.gg0067006700670067g(e2, ww00770077www);
                this.w0077w00770077ww = false;
            } catch (Exception e3) {
                nnnnnen.y00790079y0079y0079(ww00770077www, e3.toString());
                this.w0077w00770077ww = false;
            }
        }
    }

    private boolean kk006Bkk006Bk006B(LocationManager locationManager, String str, long j2, Criteria criteria, Looper looper) {
        if (looper == null) {
            return false;
        }
        try {
            if (str != null) {
                locationManager.requestLocationUpdates(str, this.ww0077w0077ww, j2, this.w0077www0077w, looper);
            } else {
                locationManager.requestLocationUpdates(this.ww0077w0077ww, j2, criteria, this.w0077www0077w, looper);
            }
            String str2 = ww00770077www;
            nnnnnen.y00790079y0079y0079(str2, "rlu");
            nnnnnen.nennnen.y0079007900790079yy(str2, "GenericLocationManager created: " + locationManager.getBestProvider(criteria, true));
            return true;
        } catch (IllegalArgumentException e2) {
            nnnnnen.y0079yyy00790079(ww00770077www, "Failed to register locationServices: " + e2.toString());
            return false;
        } catch (SecurityException e3) {
            nnnnnen.y0079yyy00790079(ww00770077www, "Failed to register locationServices: " + e3.toString());
            yyyydyd.g0067g006700670067g(e3);
            return false;
        }
    }

    private boolean kkk006B006Bkk006B() {
        vwvvvvv vwvvvvvVar = this.ww0077ww0077w;
        return vwvvvvvVar != null && vwvvvvvVar.k006B006B006Bk006B006Bk();
    }

    private void kkkkk006Bk006B() {
        if (!this.w0077w00770077ww || this.w0077www0077w == null || kkk006B006Bkk006B()) {
            return;
        }
        String str = ww00770077www;
        nnnnnen.y00790079y0079y0079(str, "rls");
        nnnnnen.nennnen.yyyy00790079y(str, "registerLocationServices: low power " + this.w0077ww0077ww + " high power " + this.ww0077w0077ww + " with accuracy " + this.wwww0077ww);
        try {
            Object systemService = this.ww007700770077ww.getSystemService("location");
            if (!(systemService instanceof LocationManager)) {
                nnnnnen.y007900790079yy0079(str, "Location Manager is not available");
                return;
            }
            LocationManager locationManager = (LocationManager) systemService;
            this.wwwww0077w = locationManager;
            locationManager.removeUpdates(this.w0077www0077w);
            Criteria criteria = new Criteria();
            criteria.setAccuracy(this.wwww0077ww);
            criteria.setAltitudeRequired(false);
            criteria.setBearingAccuracy(0);
            criteria.setCostAllowed(false);
            criteria.setSpeedAccuracy(0);
            criteria.setSpeedRequired(false);
            criteria.setVerticalAccuracy(0);
            Criteria criteria2 = new Criteria();
            criteria2.setPowerRequirement(1);
            criteria2.setAccuracy(2);
            String bestProvider = locationManager.getBestProvider(criteria, true);
            if (bestProvider != null) {
                nnnnnen.nennnen.y0079007900790079yy(str, "fine provider: " + bestProvider);
            }
            String bestProvider2 = locationManager.getBestProvider(criteria2, true);
            if (bestProvider2 != null) {
                nnnnnen.nennnen.y0079007900790079yy(str, "course provider: " + bestProvider2);
            }
            if (bestProvider == null && bestProvider2 == null) {
                this.wwwww0077w = null;
                nnnnnen.y007900790079yy0079(str, "Unable to find location provider, possibly incorrect permissions. Check that android.permission.ACCESS_COARSE_LOCATION or android.permission.ACCESS_FINE_LOCATION is set");
                return;
            }
            Location locationK006B006Bk006Bkk006B = k006B006Bk006Bkk006B();
            boolean zEquals = (bestProvider == null || bestProvider2 == null) ? false : bestProvider.equals(bestProvider2);
            if (locationK006B006Bk006Bkk006B != null) {
                this.w0077www0077w.onLocationChanged(locationK006B006Bk006Bkk006B);
            }
            boolean zKk006Bkk006Bk006B = this.w00770077ww0077w != vvvvwvv.NONE ? kk006Bkk006Bk006B(locationManager, bestProvider2, 0L, criteria2, this.www0077w0077w.getLooper()) : false;
            if (!zEquals && !zKk006Bkk006Bk006B && this.w00770077ww0077w != vvvvwvv.NONE) {
                zKk006Bkk006Bk006B = kk006Bkk006Bk006B(locationManager, bestProvider, 0L, criteria, this.www0077w0077w.getLooper());
            }
            if (zKk006Bkk006Bk006B) {
                return;
            }
            this.wwwww0077w = null;
        } catch (SecurityException e2) {
            yyyydyd.gg0067006700670067g(e2, ww00770077www);
            this.wwwww0077w = null;
        } catch (Exception e3) {
            nnnnnen.y00790079y0079y0079(ww00770077www, e3.toString());
            this.wwwww0077w = null;
        }
    }

    @Override // com.threatmetrix.internal.rl.profiling.vvwvvwv.vvwwwwv
    public void config(@Nonnull TMXConfig tMXConfig) {
        kkk006Bk006Bk006B(tMXConfig.k006Bk006Bkk006B006B());
        k006B006Bkk006Bk006B(tMXConfig.kkkk006B006Bk006B());
        long jKk006B006B006B006Bk006B = tMXConfig.kk006B006B006B006Bk006B();
        long jK006B006Bk006B006Bk006B = tMXConfig.k006B006Bk006B006Bk006B();
        int iK006Bk006B006B006Bk006B = tMXConfig.k006Bk006B006B006Bk006B();
        ydydyyd ydydyydVarKk006B006Bk006Bk006B = tMXConfig.kk006B006Bk006Bk006B();
        if (ydydyydVarKk006B006Bk006Bk006B == null || ydydyydVarKk006B006Bk006Bk006B.h0068h00680068h0068 == null) {
            return;
        }
        k006Bkkk006Bk006B(ydydyydVarKk006B006Bk006Bk006B.h0068h00680068h0068, jKk006B006B006B006Bk006B, jK006B006Bk006B006Bk006B, iK006Bk006B006B006Bk006B);
    }

    @Override // com.threatmetrix.internal.rl.profiling.vvwvvwv.vvwwwwv
    @Nullable
    public vvvvvwv.GenericLocation getLocation() {
        Location locationKk006B006Bkkk006B;
        vvvvvwv.GenericLocation genericLocation = this.w0077007700770077ww;
        if (genericLocation != null) {
            return genericLocation;
        }
        vvwwvvv vvwwvvvVar = this.w0077www0077w;
        if (vvwwvvvVar == null || !this.w0077w00770077ww || (locationKk006B006Bkkk006B = vvwwvvvVar.kk006B006Bkkk006B()) == null || (locationKk006B006Bkkk006B.getLatitude() == AudioStats.AUDIO_AMPLITUDE_NONE && locationKk006B006Bkkk006B.getLongitude() == AudioStats.AUDIO_AMPLITUDE_NONE)) {
            return null;
        }
        return nnnennn.d006400640064d0064d(locationKk006B006Bkkk006B, false);
    }

    public void k006B006Bkk006Bk006B(boolean z) {
        this.www00770077ww = z;
    }

    public boolean kk006B006B006Bkk006B() {
        return this.w0077w00770077ww;
    }

    public void kk006Bk006Bkk006B() {
        LocationManager locationManager = this.wwwww0077w;
        if (!k006Bk006B006Bkk006B() || locationManager == null) {
            return;
        }
        try {
            locationManager.removeUpdates(this.w0077www0077w);
        } catch (SecurityException e2) {
            nnnnnen.nennnen.yyyyy0079y(ww00770077www, "User refuse granting permission {}", e2.toString());
            yyyydyd.g0067g006700670067g(e2);
        } catch (Exception e3) {
            nnnnnen.y00790079y0079y0079(ww00770077www, e3.toString());
        }
    }

    public void kkk006Bk006Bk006B(boolean z) {
        if (!ydyddyy.ydddydy.c006300630063c0063c() || !ydyddyy.ydddydy.cccc00630063c()) {
            this.w0077w00770077ww = false;
        }
        this.w0077w00770077ww = z;
    }

    @Override // com.threatmetrix.internal.rl.profiling.vvwvvwv.vvwwwwv
    public void pause() {
        String str;
        String str2;
        if (!this.w0077w00770077ww || this.w00770077w0077ww) {
            return;
        }
        if (kkk006B006Bkk006B()) {
            this.ww0077ww0077w.k006B006Bk006B006B006Bk(true);
            str = ww00770077www;
            str2 = "paused FUSED location services";
        } else {
            kk006Bk006Bkk006B();
            str = ww00770077www;
            str2 = "paused NON-FUSED location services";
        }
        nnnnnen.y00790079y0079y0079(str, str2);
        this.w00770077w0077ww = true;
    }

    @Override // com.threatmetrix.internal.rl.profiling.vvwvvwv.vvwwwwv
    public void resume() {
        if (this.w0077w00770077ww && this.w00770077w0077ww) {
            if (kkk006B006Bkk006B()) {
                nnnnnen.y00790079y0079y0079(ww00770077www, "resuming FUSED location services");
                this.ww0077ww0077w.k006B006Bk006B006B006Bk(false);
            } else {
                nnnnnen.y00790079y0079y0079(ww00770077www, "resuming NON-FUSED location services");
                kkkkk006Bk006B();
            }
            this.w00770077w0077ww = false;
        }
    }

    @Override // com.threatmetrix.internal.rl.profiling.vvwvvwv.vvwwwwv
    public void setLocation(vvvvvwv.GenericLocation genericLocation) {
        if (genericLocation == null) {
            genericLocation = null;
        }
        this.w0077007700770077ww = genericLocation;
    }

    @Override // com.threatmetrix.internal.rl.profiling.vvwvvwv.vvwwwwv
    public void unregister() {
        if (this.w0077w00770077ww) {
            kk006Bk006Bkk006B();
            this.w0077www0077w = null;
            vwvvvvv vwvvvvvVar = this.ww0077ww0077w;
            if (!kkk006B006Bkk006B() || vwvvvvvVar == null) {
                return;
            }
            vwvvvvvVar.k006Bk006Bk006B006Bk();
        }
    }
}