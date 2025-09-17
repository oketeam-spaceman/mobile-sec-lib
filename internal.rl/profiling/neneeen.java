package com.threatmetrix.internal.rl.profiling;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import com.threatmetrix.internal.rl.profiling.nneneen;
import com.threatmetrix.internal.rl.profiling.nnnnnen;
import com.threatmetrix.internal.rl.profiling.vwvvwvw;
import com.threatmetrix.internal.rl.profiling.ydyddyy;
import com.threatmetrix.internal.rl.profiling.ydyddyy.yydyddy;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.List;
import java.util.Locale;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public class neneeen {
    private static final String kk006B006Bkkk = nnnnnen.yy0079y0079y0079(neneeen.class);

    private neneeen() {
    }

    @Nullable
    private static String j006A006A006Aj006Aj(int i2) {
        nneneen.nnneeen nnneeenVar;
        if (i2 == -99) {
            return null;
        }
        if (i2 == 4) {
            nnneeenVar = nneneen.nnneeen.MOBILE_DUN;
        } else if (i2 == 7) {
            nnneeenVar = nneneen.nnneeen.BLUETOOTH;
        } else if (i2 == 9) {
            nnneeenVar = nneneen.nnneeen.ETHERNET;
        } else if (i2 == 0) {
            nnneeenVar = nneneen.nnneeen.CELLULAR;
        } else if (i2 == 1) {
            nnneeenVar = nneneen.nnneeen.WIFI;
        } else {
            if (ydyddyy.yddddyy.yyyyydy.uuu007500750075u < ydyddyy.yddddyy.ydyyydy.u00750075u0075u0075 || !nnenenn.yy0079y0079yy(i2)) {
                Field[] fieldArrQq00710071q00710071q = vwvvwvw.qq00710071q00710071q(vwvvwvw.qqqqq00710071q(vwvvwvw.vvwvwvw.CONNECTIVITY_MANAGER));
                if (fieldArrQq00710071q00710071q == null) {
                    return null;
                }
                for (Field field : fieldArrQq00710071q00710071q) {
                    if (field.getType() == Integer.TYPE && Modifier.isStatic(field.getModifiers())) {
                        try {
                            if (field.getInt(null) == i2) {
                                String name = field.getName();
                                if (nenenee.r0072r0072r00720072(name) && name.startsWith("TYPE_")) {
                                    return jj006Ajj006Aj(name);
                                }
                            } else {
                                continue;
                            }
                        } catch (Throwable unused) {
                            continue;
                        }
                    }
                }
                return null;
            }
            nnneeenVar = nneneen.nnneeen.VPN;
        }
        return nnneeenVar.getValue();
    }

    @Nullable
    private static String j006A006Aj006A006Aj(@Nonnull Context context, @Nullable String str) {
        ydyddyy.yydyddy yydyddyVar = new ydyddyy().new yydyddy(context);
        if (ydyddyy.yyyyddy.c0063c006300630063c() && yydyddyVar.cc0063ccc0063("android.permission.ACCESS_WIFI_STATE", context.getPackageName())) {
            try {
                WifiManager wifiManagerJjj006A006A006Aj = jjj006A006A006Aj(context);
                if (wifiManagerJjj006A006A006Aj == null) {
                    return null;
                }
                List<ScanResult> scanResults = wifiManagerJjj006A006A006Aj.getScanResults();
                StringBuilder sb = new StringBuilder(scanResults.size() * 30);
                boolean z = true;
                for (ScanResult scanResult : scanResults) {
                    String strJ006Ajj006A006Aj = j006Ajj006A006Aj(scanResult.BSSID);
                    if (strJ006Ajj006A006Aj != null && !strJ006Ajj006A006Aj.equals(str)) {
                        if (z) {
                            z = false;
                        } else {
                            sb.append(":");
                        }
                        sb.append(strJ006Ajj006A006Aj.replace(":", ""));
                        sb.append(";");
                        sb.append(scanResult.level);
                    }
                }
                return sb.toString();
            } catch (SecurityException unused) {
                yyyydyd.gggggg0067("android.permission.ACCESS_WIFI_STATE", kk006B006Bkkk);
            } catch (Exception e2) {
                nnnnnen.y00790079y0079y0079(kk006B006Bkkk, e2.toString());
            }
        }
        return null;
    }

    public static void j006A006Ajj006Aj(@Nonnull Context context) {
        ydyddyy.yydyddy yydyddyVar = new ydyddyy().new yydyddy(context);
        if (ydyddyy.yyyyddy.ccc006300630063c() && yydyddyVar.cc0063ccc0063("android.permission.CHANGE_WIFI_STATE", context.getPackageName())) {
            try {
                WifiManager wifiManagerJjj006A006A006Aj = jjj006A006A006Aj(context);
                if (wifiManagerJjj006A006A006Aj != null) {
                    wifiManagerJjj006A006A006Aj.startScan();
                }
            } catch (SecurityException unused) {
                yyyydyd.gggggg0067("android.permission.CHANGE_WIFI_STATE", kk006B006Bkkk);
            } catch (Exception e2) {
                nnnnnen.y00790079y0079y0079(kk006B006Bkkk, e2.toString());
            }
        }
    }

    @Nullable
    public static String[] j006Aj006Aj006Aj(@Nonnull Context context) {
        if (!ydyddyy.yyyyddy.cc0063c00630063c()) {
            return null;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        Intent intentRegisterReceiver = context.registerReceiver(null, intentFilter);
        if (intentRegisterReceiver == null) {
            return null;
        }
        String[] strArr = new String[5];
        WifiInfo wifiInfo = (WifiInfo) intentRegisterReceiver.getParcelableExtra("wifiInfo");
        if (wifiInfo != null) {
            String strJ006Ajj006A006Aj = j006Ajj006A006Aj(wifiInfo.getBSSID());
            String strJj006Aj006A006Aj = jj006Aj006A006Aj(wifiInfo.getSSID());
            int rssi = wifiInfo.getRssi();
            if (strJ006Ajj006A006Aj != null) {
                strArr[0] = strJ006Ajj006A006Aj;
            }
            if (strJj006Aj006A006Aj != null) {
                strArr[1] = strJj006Aj006A006Aj;
            }
            strArr[2] = String.valueOf(rssi);
            strArr[3] = nneneen.nnneeen.WIFI.getValue();
            if (strArr[0] != null && strArr[1] != null) {
                String str = strArr[2];
                return strArr;
            }
        } else {
            Bundle extras = intentRegisterReceiver.getExtras();
            NetworkInfo networkInfo = (NetworkInfo) extras.get("networkInfo");
            if (networkInfo == null) {
                return null;
            }
            if (networkInfo.getState() == NetworkInfo.State.CONNECTED) {
                String strJj006Aj006A006Aj2 = jj006Aj006A006Aj(networkInfo.getExtraInfo());
                String strJ006Ajj006A006Aj2 = j006Ajj006A006Aj((String) extras.get("bssid"));
                if (strJ006Ajj006A006Aj2 != null) {
                    strArr[0] = strJ006Ajj006A006Aj2;
                }
                if (strJj006Aj006A006Aj2 != null) {
                    strArr[1] = strJj006Aj006A006Aj2;
                }
                strArr[3] = nneneen.nnneeen.WIFI.getValue();
            }
        }
        return strArr;
    }

    @Nullable
    public static String j006Ajj006A006Aj(@Nullable String str) {
        if (str == null || str.length() < 17 || "00:00:00:00:00:00".equals(str) || "02:00:00:00:00:00".equals(str)) {
            return null;
        }
        return str.toUpperCase(Locale.US);
    }

    @Nonnull
    public static nneneen jj006A006Aj006Aj(@Nonnull Context context) throws InterruptedException {
        int dataState;
        nneneen nneneenVar = new nneneen();
        boolean z = false;
        if (!nneneenVar.jjjjj006Aj(neeenen.oo006Fooo006F().oo006F006Foo006F()) && !nneneenVar.jjjjj006Aj(jjjj006A006Aj(context))) {
            if (!nneneenVar.jjjjj006Aj(j006Aj006Aj006Aj(context))) {
                nneneenVar.jjjjj006Aj(jjj006Aj006Aj(context));
                z = true;
            }
            if (nneneenVar.j006A006Aj006Ajj() == null) {
                try {
                    if (ydyddyy.yyyyyyd.ggg0067ggg()) {
                        try {
                            try {
                                Object systemService = context.getSystemService("phone");
                                if ((systemService instanceof TelephonyManager) && ((dataState = ((TelephonyManager) systemService).getDataState()) == 2 || dataState == 1 || dataState == 3)) {
                                    nneneenVar.j006A006A006A006Ajj(nneneen.nnneeen.CELLULAR.getValue());
                                }
                            } catch (SecurityException unused) {
                                yyyydyd.gggggg0067("phone", kk006B006Bkkk);
                            }
                        } catch (Exception e2) {
                            nnnnnen.y00790079y0079y0079(kk006B006Bkkk, e2.toString());
                        }
                    }
                } finally {
                    nneneenVar.j006Aj006A006Ajj();
                }
            }
        }
        if (nneneenVar.jjj006A006Ajj() == null && nnnennn.yyyy0079yy(context)) {
            nneneenVar.j006Ajjj006Aj("true");
        }
        if (!z && nneneenVar.jjj006A006Ajj() == null) {
            nneneenVar.jjjjj006Aj(jjj006Aj006Aj(context));
        }
        nneneenVar.jj006A006A006Ajj(j006A006Aj006A006Aj(context, nneneenVar.jjj006Ajjj()));
        nnnnnen.nennnen.y0079007900790079yy(kk006B006Bkkk, "Network Info (Final values) BSSID: " + nneneenVar.jjj006Ajjj() + " SSID: " + nneneenVar.jj006Aj006Ajj() + " RSSI: " + nneneenVar.jjjj006Ajj() + " Type: " + nneneenVar.j006A006Aj006Ajj());
        return nneneenVar;
    }

    @Nullable
    public static String jj006Aj006A006Aj(@Nullable String str) {
        if (str != null && !str.contains("unknown ssid") && str.length() >= 1) {
            if (str.charAt(0) == '\"') {
                str = str.substring(1);
            }
            if (str.length() >= 1 && str.charAt(str.length() - 1) == '\"') {
                str = str.substring(0, str.length() - 1);
            }
            if (!str.isEmpty()) {
                return str;
            }
        }
        return null;
    }

    @Nullable
    public static String jj006Ajj006Aj(String str) {
        if (nenenee.rr00720072r00720072(str)) {
            return null;
        }
        String strTrim = str.trim();
        if (nenenee.rr00720072r00720072(strTrim)) {
            return null;
        }
        String lowerCase = strTrim.toLowerCase(Locale.US);
        if (lowerCase.startsWith("type")) {
            lowerCase = lowerCase.replaceFirst("type", "");
        }
        return lowerCase.replace("_", " ").trim();
    }

    @Nullable
    private static WifiManager jjj006A006A006Aj(@Nonnull Context context) {
        Object systemService = context.getApplicationContext().getSystemService("wifi");
        if (systemService instanceof WifiManager) {
            return (WifiManager) systemService;
        }
        return null;
    }

    @Nullable
    public static String[] jjj006Aj006Aj(@Nonnull Context context) {
        if (!ydyddyy.yyyyddy.c0063cc00630063c()) {
            return null;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        Intent intentRegisterReceiver = context.registerReceiver(null, intentFilter);
        if (intentRegisterReceiver == null) {
            return null;
        }
        String[] strArr = new String[5];
        int intExtra = intentRegisterReceiver.getIntExtra("networkType", -99);
        Bundle extras = intentRegisterReceiver.getExtras();
        if (extras == null) {
            return null;
        }
        NetworkInfo networkInfo = (NetworkInfo) extras.get("networkInfo");
        if (networkInfo != null) {
            if (networkInfo.getState() != NetworkInfo.State.CONNECTED) {
                return null;
            }
            if (intExtra == -99) {
                try {
                    intExtra = networkInfo.getType();
                } catch (SecurityException e2) {
                    yyyydyd.gg0067006700670067g(e2, kk006B006Bkkk);
                    return null;
                } catch (Exception e3) {
                    nnnnnen.y00790079y0079y0079(kk006B006Bkkk, e3.toString());
                    return null;
                }
            }
        }
        String strJ006A006A006Aj006Aj = j006A006A006Aj006Aj(intExtra);
        strArr[3] = strJ006A006A006Aj006Aj;
        if (strJ006A006A006Aj006Aj == null) {
            return null;
        }
        if (strJ006A006A006Aj006Aj.equals(nneneen.nnneeen.WIFI.getValue())) {
            String strJj006Aj006A006Aj = networkInfo != null ? jj006Aj006A006Aj(networkInfo.getExtraInfo()) : null;
            String strJ006Ajj006A006Aj = j006Ajj006A006Aj((String) extras.get("bssid"));
            if (strJ006Ajj006A006Aj != null) {
                strArr[0] = strJ006Ajj006A006Aj;
            }
            if (strJj006Aj006A006Aj != null) {
                strArr[1] = strJj006Aj006A006Aj;
            }
        } else if (strArr[3].equals(nneneen.nnneeen.VPN.getValue())) {
            strArr[4] = "true";
        }
        return strArr;
    }

    @Nullable
    public static String[] jjjj006A006Aj(@Nonnull Context context) {
        String strJj006Aj006A006Aj;
        if (ydyddyy.yyyyddy.c00630063c00630063c() && new ydyddyy().new yydyddy(context).cc0063ccc0063("android.permission.ACCESS_WIFI_STATE", context.getPackageName())) {
            try {
                WifiManager wifiManagerJjj006A006A006Aj = jjj006A006A006Aj(context);
                if (wifiManagerJjj006A006A006Aj == null) {
                    return null;
                }
                WifiInfo connectionInfo = wifiManagerJjj006A006A006Aj.getConnectionInfo();
                String strJ006Ajj006A006Aj = j006Ajj006A006Aj(connectionInfo.getBSSID());
                if (strJ006Ajj006A006Aj == null || (strJj006Aj006A006Aj = jj006Aj006A006Aj(connectionInfo.getSSID())) == null) {
                    return null;
                }
                int rssi = connectionInfo.getRssi();
                String[] strArr = new String[5];
                strArr[0] = strJ006Ajj006A006Aj;
                strArr[1] = strJj006Aj006A006Aj;
                strArr[2] = String.valueOf(rssi);
                strArr[3] = nneneen.nnneeen.WIFI.getValue();
                return strArr;
            } catch (SecurityException unused) {
                yyyydyd.gggggg0067("android.permission.ACCESS_WIFI_STATE", kk006B006Bkkk);
            } catch (Exception e2) {
                nnnnnen.y00790079y0079y0079(kk006B006Bkkk, e2.toString());
            }
        }
        return null;
    }
}