package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.ydyyyyd;
import java.util.Map;

/* loaded from: classes8.dex */
public class nenneen extends ydyyyyd {
    private nneneen e0065e00650065e0065;

    public nenneen(long j2) {
        super(j2);
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public ydyyyyd.yydyyyd t00740074ttt0074() {
        return ydyyyyd.yydyyyd.COLLECTOR_TYPE_NETWORK;
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void tt0074ttt0074(yddyyyd yddyyydVar, Map<String, String> map) throws InterruptedException {
        if (yddyyydVar.g0067ggg0067g() == null) {
            return;
        }
        this.e0065e00650065e0065 = nnnennn.d006400640064d00640064(yddyyydVar.g0067ggg0067g());
    }

    @Override // com.threatmetrix.internal.rl.profiling.ydyyyyd
    public void ttt0074tt0074(Map<String, String> map) {
        if (map == null || this.e0065e00650065e0065 == null) {
            return;
        }
        map.put(nnnnnne.NETWORK_INFO_BSSID.j006A006A006Ajj006A(), this.e0065e00650065e0065.jjj006Ajjj() == null ? "" : this.e0065e00650065e0065.jjj006Ajjj());
        map.put(nnnnnne.NETWORK_INFO_SSID_HASH.j006A006A006Ajj006A(), this.e0065e00650065e0065.jj006Aj006Ajj() == null ? "" : nenenee.k006Bkkkkkk(this.e0065e00650065e0065.jj006Aj006Ajj().getBytes()));
        map.put(nnnnnne.NETWORK_INFO_SSID.j006A006A006Ajj006A(), this.e0065e00650065e0065.jj006Aj006Ajj() == null ? "" : this.e0065e00650065e0065.jj006Aj006Ajj());
        map.put(nnnnnne.NETWORK_INFO_RSSI.j006A006A006Ajj006A(), this.e0065e00650065e0065.jjjj006Ajj() == null ? "" : this.e0065e00650065e0065.jjjj006Ajj());
        map.put(nnnnnne.NETWORK_INFO_TYPE.j006A006A006Ajj006A(), this.e0065e00650065e0065.j006A006Aj006Ajj() == null ? "" : this.e0065e00650065e0065.j006A006Aj006Ajj());
        map.put(nnnnnne.NETWORK_INFO_IPV4.j006A006A006Ajj006A(), this.e0065e00650065e0065.j006Aj006Ajjj() == null ? "" : this.e0065e00650065e0065.j006Aj006Ajjj());
        map.put(nnnnnne.NETWORK_INFO_IPV6.j006A006A006Ajj006A(), this.e0065e00650065e0065.jj006A006Ajjj() == null ? "" : this.e0065e00650065e0065.jj006A006Ajjj());
        map.put(nnnnnne.NETWORK_INFO_MAC.j006A006A006Ajj006A(), this.e0065e00650065e0065.j006A006A006Ajjj() == null ? "" : this.e0065e00650065e0065.j006A006A006Ajjj());
        map.put(nnnnnne.NETWORK_INFO_WFS.j006A006A006Ajj006A(), this.e0065e00650065e0065.j006Ajj006Ajj() == null ? "" : this.e0065e00650065e0065.j006Ajj006Ajj());
        map.put(nnnnnne.NETWORK_INFO_VPN.j006A006A006Ajj006A(), this.e0065e00650065e0065.jjj006A006Ajj() != null ? this.e0065e00650065e0065.jjj006A006Ajj() : "");
    }
}