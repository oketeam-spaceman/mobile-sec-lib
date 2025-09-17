package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.nnnnnen;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;
import java.util.Map;
import java.util.TreeMap;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public class nneneen {
    public static final int e0065006500650065e0065 = 1;
    public static final int e00650065ee00650065 = 5;
    private static final String e0065e0065e00650065 = nnnnnen.yy0079y0079y0079(nneneen.class);
    public static final int e0065eee00650065 = 3;
    public static final int ee006500650065e0065 = 0;
    public static final int ee0065ee00650065 = 4;
    public static final int eee0065e00650065 = -99;
    public static final int eeeee00650065 = 2;

    @Nullable
    private String e00650065e006500650065;

    @Nullable
    private String ee0065e006500650065;

    @Nullable
    private String eee0065006500650065;

    @Nullable
    private String ee00650065e00650065 = null;

    @Nullable
    private String e006500650065e00650065 = null;

    @Nullable
    private String eeee006500650065 = null;

    @Nullable
    private String e0065ee006500650065 = null;

    @Nullable
    private String e0065e0065006500650065 = null;

    @Nullable
    private String ee00650065006500650065 = null;

    public static class neeneen {

        @Nonnull
        public final InetAddress[] k006B006Bkkkk;

        @Nonnull
        public final String k006Bkkkkk;

        @Nullable
        public final String kk006Bkkkk;

        public neeneen(@Nonnull String str, @Nullable String str2, @Nonnull InetAddress[] inetAddressArr) {
            this.k006Bkkkkk = str;
            this.kk006Bkkkk = str2;
            this.k006B006Bkkkk = inetAddressArr;
        }
    }

    public enum nnneeen {
        BLUETOOTH("bluetooth tethering"),
        CELLULAR("cellular"),
        MOBILE("mobile"),
        WIFI("wifi"),
        ETHERNET("ethernet"),
        VPN("vpn"),
        MOBILE_DUN("mobile_dun");

        public final String kkk006Bkkk;

        nnneeen(String str) {
            this.kkk006Bkkk = str;
        }

        public static nnneeen valueOf(String str) {
            return (nnneeen) ydyyyyy.ttt007400740074t(nnneeen.class, str);
        }

        public String getValue() {
            return this.kkk006Bkkk;
        }
    }

    public nneneen() {
        this.ee0065e006500650065 = null;
        this.e00650065e006500650065 = null;
        this.eee0065006500650065 = null;
        TreeMap treeMap = new TreeMap();
        TreeMap treeMap2 = new TreeMap();
        TreeMap treeMap3 = new TreeMap();
        neeneen[] neeneenVarArrOoo006F006F006Fo = neeenen.ooo006F006F006Fo();
        if (neeneenVarArrOoo006F006F006Fo == null || neeneenVarArrOoo006F006F006Fo.length <= 0) {
            try {
                Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
                if (networkInterfaces != null) {
                    while (networkInterfaces.hasMoreElements()) {
                        NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                        String name = networkInterfaceNextElement.getName();
                        if (networkInterfaceNextElement.getHardwareAddress() != null) {
                            String strRrrr0072r0072 = nenenee.rrrr0072r0072(networkInterfaceNextElement.getHardwareAddress());
                            if (nenenee.rrr0072r00720072(strRrrr0072r0072)) {
                                treeMap3.put(strRrrr0072r0072, name);
                            }
                        }
                        if (!name.startsWith("dummy")) {
                            jj006Ajjjj(networkInterfaceNextElement.getInetAddresses(), name, treeMap, treeMap2);
                        }
                    }
                }
            } catch (SocketException e2) {
                nnnnnen.nennnen.yyy0079y0079y(e0065e0065e00650065, "Declared exception: Can't get IP Addresses due to SocketException :{} ", e2.toString());
            } catch (Throwable th) {
                nnnnnen.nennnen.y00790079yy0079y(e0065e0065e00650065, "Unexpected exception happened " + th.toString());
            }
        } else {
            for (neeneen neeneenVar : neeneenVarArrOoo006F006F006Fo) {
                if (nenenee.rrr0072r00720072(neeneenVar.kk006Bkkkk)) {
                    treeMap3.put(neeneenVar.kk006Bkkkk, neeneenVar.k006Bkkkkk);
                }
                if (!neeneenVar.k006Bkkkkk.startsWith("dummy")) {
                    j006A006Ajjjj(neeneenVar.k006B006Bkkkk, neeneenVar.k006Bkkkkk, treeMap, treeMap2);
                }
            }
        }
        this.ee0065e006500650065 = nenenee.r0072rr0072r0072(treeMap);
        this.e00650065e006500650065 = nenenee.r00720072r0072r0072(treeMap2, false, -1);
        this.eee0065006500650065 = nenenee.r0072rr0072r0072(treeMap3);
    }

    private void j006A006Ajjjj(InetAddress[] inetAddressArr, String str, Map<String, Object> map, Map<String, Object> map2) {
        if (inetAddressArr == null || inetAddressArr.length == 0) {
            return;
        }
        for (InetAddress inetAddress : inetAddressArr) {
            j006Ajjjjj(inetAddress, str, map, map2);
        }
    }

    private void j006Ajjjjj(InetAddress inetAddress, String str, Map<String, Object> map, Map<String, Object> map2) {
        if (inetAddress.isLoopbackAddress()) {
            return;
        }
        if (inetAddress instanceof Inet4Address) {
            map.put(inetAddress.getHostAddress(), str);
            return;
        }
        if (inetAddress instanceof Inet6Address) {
            String hostAddress = inetAddress.getHostAddress();
            int iIndexOf = hostAddress.indexOf("%");
            if (iIndexOf > 0) {
                hostAddress = hostAddress.substring(0, iIndexOf);
            }
            map2.put(hostAddress, str);
        }
    }

    private void jj006Ajjjj(Enumeration<InetAddress> enumeration, String str, Map<String, Object> map, Map<String, Object> map2) {
        if (enumeration == null) {
            return;
        }
        while (enumeration.hasMoreElements()) {
            j006Ajjjjj(enumeration.nextElement(), str, map, map2);
        }
    }

    public void j006A006A006A006Ajj(String str) {
        this.eeee006500650065 = str;
    }

    @Nullable
    public String j006A006A006Ajjj() {
        return this.eee0065006500650065;
    }

    @Nullable
    public String j006A006Aj006Ajj() {
        return this.eeee006500650065;
    }

    public void j006Aj006A006Ajj() {
        this.e006500650065e00650065 = null;
        this.ee00650065e00650065 = null;
        this.e0065ee006500650065 = null;
    }

    @Nullable
    public String j006Aj006Ajjj() {
        return this.ee0065e006500650065;
    }

    @Nullable
    public String j006Ajj006Ajj() {
        return this.e0065e0065006500650065;
    }

    public void j006Ajjj006Aj(String str) {
        this.ee00650065006500650065 = str;
    }

    public void jj006A006A006Ajj(String str) {
        this.e0065e0065006500650065 = str;
    }

    @Nullable
    public String jj006A006Ajjj() {
        return this.e00650065e006500650065;
    }

    @Nullable
    public String jj006Aj006Ajj() {
        return this.ee00650065e00650065;
    }

    @Nullable
    public String jjj006A006Ajj() {
        return this.ee00650065006500650065;
    }

    @Nullable
    public String jjj006Ajjj() {
        return this.e006500650065e00650065;
    }

    @Nullable
    public String jjjj006Ajj() {
        return this.e0065ee006500650065;
    }

    public boolean jjjjj006Aj(@Nullable String[] strArr) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        if (strArr != null && strArr.length >= 5) {
            if (this.e006500650065e00650065 == null && (str5 = strArr[0]) != null) {
                this.e006500650065e00650065 = neneeen.j006Ajj006A006Aj(str5);
            }
            if (this.ee00650065e00650065 == null && (str4 = strArr[1]) != null) {
                this.ee00650065e00650065 = neneeen.jj006Aj006A006Aj(str4);
            }
            if (this.e0065ee006500650065 == null && (str3 = strArr[2]) != null) {
                this.e0065ee006500650065 = str3;
            }
            if (this.eeee006500650065 == null && (str2 = strArr[3]) != null) {
                this.eeee006500650065 = str2;
            }
            if (this.ee00650065006500650065 == null && (str = strArr[4]) != null) {
                this.ee00650065006500650065 = str;
            }
        }
        return (this.e006500650065e00650065 == null || this.ee00650065e00650065 == null || this.e0065ee006500650065 == null || this.eeee006500650065 == null) ? false : true;
    }
}