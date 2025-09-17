package com.threatmetrix.internal.rl.profiling;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.ProxyInfo;
import android.net.Uri;
import com.threatmetrix.internal.rl.profiling.nnnnnen;
import com.vnpay.sec.APKKiller$;
import javax.annotation.Nonnull;

/* loaded from: classes8.dex */
public class neenenn {
    private static final String a0061a0061aa0061 = nnnnnen.yy0079y0079y0079(neenenn.class);

    private neenenn() {
    }

    public static String y00790079y0079yy(ydydyyd ydydyydVar) {
        Object systemService = ydydyydVar.h0068h00680068h0068.getSystemService("connectivity");
        if (!(systemService instanceof ConnectivityManager)) {
            nnnnnen.nennnen.yyyyyy0079(a0061a0061aa0061, "Service is not valid");
            return null;
        }
        ProxyInfo proxyInfoM = APKKiller$.ExternalSyntheticApiModelOutline0.m((ConnectivityManager) systemService);
        if (proxyInfoM == null) {
            return null;
        }
        String host = proxyInfoM.getHost();
        int port = proxyInfoM.getPort();
        if (!nenenee.r0072r0072r00720072(host) || port <= 0) {
            Uri pacFileUrl = proxyInfoM.getPacFileUrl();
            if (pacFileUrl == null) {
                return null;
            }
            String string = pacFileUrl.toString();
            nnnnnen.nennnen.y0079007900790079yy(a0061a0061aa0061, "proxy information " + string);
            if (nenenee.r0072r0072r00720072(string)) {
                return string;
            }
            return null;
        }
        nnnnnen.nennnen.y0079007900790079yy(a0061a0061aa0061, "proxy information " + host + ":" + port);
        return host + ":" + port;
    }

    public static boolean yyy00790079yy(@Nonnull Context context) {
        NetworkCapabilities networkCapabilities;
        try {
            Object systemService = context.getSystemService("connectivity");
            if (!(systemService instanceof ConnectivityManager)) {
                return false;
            }
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
                return false;
            }
            return networkCapabilities.hasTransport(4);
        } catch (SecurityException e2) {
            nnnnnen.y00790079y0079y0079(a0061a0061aa0061, e2.getMessage());
            yyyydyd.g0067g006700670067g(e2);
            return false;
        } catch (Exception e3) {
            nnnnnen.y00790079y0079y0079(a0061a0061aa0061, e3.toString());
            return false;
        }
    }
}