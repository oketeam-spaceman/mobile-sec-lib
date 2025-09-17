package com.threatmetrix.internal.rl.profiling;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import com.threatmetrix.internal.rl.profiling.nnnnnen;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public class vvwwvvv implements LocationListener {
    private static final String w00770077wwww = nnnnnen.yy0079y0079y0079(vvwwvvv.class);
    private static final int www0077www = 120000;

    @Nullable
    private Location w0077w0077www = null;

    private boolean k006B006B006Bkkk006B(@Nonnull Location location, @Nullable Location location2) {
        if (location2 == null) {
            return true;
        }
        long time = location.getTime() - location2.getTime();
        boolean z = time > 120000;
        boolean z2 = time < -120000;
        boolean z3 = time > 0;
        if (z) {
            return true;
        }
        if (z2) {
            return false;
        }
        int accuracy = (int) (location.getAccuracy() - location2.getAccuracy());
        boolean z4 = accuracy > 0;
        boolean z5 = accuracy < 0;
        boolean z6 = accuracy > 200;
        boolean zKkkk006Bkk006B = kkkk006Bkk006B(location.getProvider(), location2.getProvider());
        if (z5) {
            return true;
        }
        return (z3 && !z4) || (z3 && !z6 && zKkkk006Bkk006B);
    }

    private boolean kkkk006Bkk006B(@Nullable String str, @Nullable String str2) {
        return str == null ? str2 == null : str.equals(str2);
    }

    @Nullable
    public Location kk006B006Bkkk006B() {
        if (this.w0077w0077www != null) {
            return new Location(this.w0077w0077www);
        }
        return null;
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(Location location) {
        if (location == null) {
            nnnnnen.y00790079y0079y0079(w00770077wwww, "location is null, possibly provided by a mock location provider");
            return;
        }
        String str = w00770077wwww;
        nnnnnen.y00790079y0079y0079(str, "olc");
        nnnnnen.nennnen.y0079007900790079yy(str, "onLocationChanged() : " + location.getProvider() + ":" + location.getLatitude() + ":" + location.getLongitude() + ":" + location.getAccuracy());
        if (k006B006B006Bkkk006B(location, this.w0077w0077www)) {
            this.w0077w0077www = location;
        }
    }

    @Override // android.location.LocationListener
    public void onProviderDisabled(String str) {
        nnnnnen.nennnen.y0079007900790079yy(w00770077wwww, "onProviderDisabled: " + str);
    }

    @Override // android.location.LocationListener
    public void onProviderEnabled(String str) {
        nnnnnen.nennnen.y0079007900790079yy(w00770077wwww, "onProviderEnabled: " + str);
    }

    @Override // android.location.LocationListener
    public void onStatusChanged(String str, int i2, Bundle bundle) {
        String str2 = w00770077wwww;
        StringBuilder sb = new StringBuilder("onStatusChanged: ");
        sb.append(str);
        sb.append(" status: ");
        sb.append(i2 == 2 ? "available " : i2 == 1 ? "temporarily unavailable" : i2 == 0 ? "Out of Service" : "unknown");
        nnnnnen.nennnen.y0079007900790079yy(str2, sb.toString());
    }
}