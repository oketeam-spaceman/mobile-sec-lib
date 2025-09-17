package com.threatmetrix.internal.rl.profiling;

import android.content.Context;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.CellSignalStrength;
import android.telephony.TelephonyManager;
import com.threatmetrix.internal.rl.profiling.nnnennn;
import com.threatmetrix.internal.rl.profiling.nnnnnen;
import com.threatmetrix.internal.rl.profiling.ydyddyy;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public class yddydyy {
    private static final String p0070p0070007000700070 = nnnnnen.yy0079y0079y0079(yddydyy.class);
    private static final int pp00700070007000700070 = -1;

    /* renamed from: com.threatmetrix.internal.rl.profiling.yddydyy$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] u0075uuuuu;

        static {
            int[] iArr = new int[nnnennn.nneennn.values().length];
            u0075uuuuu = iArr;
            try {
                iArr[nnnennn.nneennn.WCDMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                u0075uuuuu[nnnennn.nneennn.GSM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                u0075uuuuu[nnnennn.nneennn.LTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                u0075uuuuu[nnnennn.nneennn.CDMA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0015 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Map<String, String> t007400740074t00740074(@Nonnull Context context) {
        CellSignalStrength cellSignalStrength;
        String string;
        HashMap map = new HashMap();
        List<CellInfo> listTt00740074t00740074 = tt00740074t00740074(context);
        if (listTt00740074t00740074 != null && listTt00740074t00740074.size() > 0) {
            for (CellInfo cellInfo : listTt00740074t00740074) {
                if (cellInfo.isRegistered()) {
                    int i2 = AnonymousClass1.u0075uuuuu[ttt0074t00740074(cellInfo).ordinal()];
                    if (i2 == 1) {
                        CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
                        cellSignalStrength = cellInfoWcdma.getCellSignalStrength();
                        string = cellInfoWcdma.getCellIdentity().toString();
                    } else if (i2 == 2) {
                        CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
                        cellSignalStrength = cellInfoGsm.getCellSignalStrength();
                        string = cellInfoGsm.getCellIdentity().toString();
                    } else if (i2 != 3) {
                        if (i2 == 4) {
                            CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
                            cellSignalStrength = cellInfoCdma.getCellSignalStrength();
                            string = cellInfoCdma.getCellIdentity().toString();
                        }
                        if (map.size() >= 3) {
                            return null;
                        }
                    } else {
                        CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
                        cellSignalStrength = cellInfoLte.getCellSignalStrength();
                        string = cellInfoLte.getCellIdentity().toString();
                    }
                    t00740074tt00740074(cellSignalStrength, string, map);
                    if (map.size() >= 3) {
                    }
                }
            }
        }
        return map;
    }

    private static void t00740074tt00740074(@Nonnull CellSignalStrength cellSignalStrength, String str, @Nonnull Map<String, String> map) {
        if (cellSignalStrength.getAsuLevel() != 99) {
            map.put("sl_ASU", String.valueOf(cellSignalStrength.getAsuLevel()));
        }
        map.put("ss_dBm", String.valueOf(cellSignalStrength.getDbm()));
        map.put("sl_int", String.valueOf(cellSignalStrength.getLevel()));
        map.put("cii", str);
    }

    public static String t0074t0074t00740074(@Nonnull Context context) {
        boolean z;
        int cid;
        int mcc;
        int mnc;
        int lac;
        StringBuilder sb = new StringBuilder();
        List<CellInfo> listTt00740074t00740074 = tt00740074t00740074(context);
        nnnennn.nneennn nneennnVar = nnnennn.nneennn.LTE;
        if (listTt00740074t00740074 != null && listTt00740074t00740074.size() > 0) {
            boolean z2 = true;
            for (CellInfo cellInfo : listTt00740074t00740074) {
                if (cellInfo.isRegistered()) {
                    nnnennn.nneennn nneennnVarTtt0074t00740074 = ttt0074t00740074(cellInfo);
                    if (z2) {
                        z = false;
                    } else if (nneennnVar.getPriority() > nneennnVarTtt0074t00740074.getPriority()) {
                        z = z2;
                    }
                    int i2 = AnonymousClass1.u0075uuuuu[nneennnVarTtt0074t00740074.ordinal()];
                    if (i2 == 1) {
                        CellIdentityWcdma cellIdentity = ((CellInfoWcdma) cellInfo).getCellIdentity();
                        cid = cellIdentity.getCid();
                        mcc = cellIdentity.getMcc();
                        mnc = cellIdentity.getMnc();
                        lac = cellIdentity.getLac();
                    } else if (i2 == 2) {
                        CellIdentityGsm cellIdentity2 = ((CellInfoGsm) cellInfo).getCellIdentity();
                        cid = cellIdentity2.getCid();
                        mcc = cellIdentity2.getMcc();
                        mnc = cellIdentity2.getMnc();
                        lac = cellIdentity2.getLac();
                    } else if (i2 != 3) {
                        if (i2 == 4) {
                            CellIdentityCdma cellIdentity3 = ((CellInfoCdma) cellInfo).getCellIdentity();
                            cid = cellIdentity3.getBasestationId();
                            mnc = cellIdentity3.getSystemId();
                            lac = cellIdentity3.getNetworkId();
                            mcc = -1;
                        }
                        nneennnVar = nneennnVarTtt0074t00740074;
                        z2 = z;
                    } else {
                        CellIdentityLte cellIdentity4 = ((CellInfoLte) cellInfo).getCellIdentity();
                        cid = cellIdentity4.getCi();
                        mcc = cellIdentity4.getMcc();
                        mnc = cellIdentity4.getMnc();
                        lac = cellIdentity4.getTac();
                    }
                    tt0074tt00740074(nneennnVarTtt0074t00740074, cid, mnc, mcc, lac, sb);
                    nneennnVar = nneennnVarTtt0074t00740074;
                    z2 = z;
                }
            }
        }
        return sb.toString();
    }

    @Nullable
    private static List<CellInfo> tt00740074t00740074(@Nonnull Context context) {
        if (!ydyddyy.yyyyyyd.gggg0067gg()) {
            return null;
        }
        try {
            Object systemService = context.getSystemService("phone");
            if (systemService instanceof TelephonyManager) {
                return ((TelephonyManager) systemService).getAllCellInfo();
            }
            return null;
        } catch (SecurityException e2) {
            nnnnnen.nennnen.yyyyy0079y(p0070p0070007000700070, "User refuse granting permission {}", e2.toString());
            yyyydyd.g0067g006700670067g(e2);
            return null;
        } catch (Exception e3) {
            nnnnnen.y00790079y0079y0079(p0070p0070007000700070, e3.toString());
            return null;
        }
    }

    private static void tt0074tt00740074(nnnennn.nneennn nneennnVar, int i2, int i3, int i4, int i5, StringBuilder sb) {
        if (tttt007400740074(i2, i3, i4, i5)) {
            sb.append(nneennnVar);
            sb.append(":");
            if (i2 != -1) {
                sb.append(i2);
                sb.append(":");
            }
            if (i4 != -1) {
                sb.append(i4);
                sb.append(":");
            }
            if (i3 != -1) {
                sb.append(i3);
                sb.append(":");
            }
            if (i5 != -1) {
                sb.append(i5);
            }
        }
    }

    @Nonnull
    private static nnnennn.nneennn ttt0074t00740074(CellInfo cellInfo) {
        return (ydyddyy.yyyyyyd.g0067ggggg() && (cellInfo instanceof CellInfoWcdma)) ? nnnennn.nneennn.WCDMA : (ydyddyy.yyyyyyd.c0063c0063006300630063() && (cellInfo instanceof CellInfoGsm)) ? nnnennn.nneennn.GSM : (ydyddyy.yyyyyyd.cc00630063006300630063() && (cellInfo instanceof CellInfoLte)) ? nnnennn.nneennn.LTE : (ydyddyy.yyyyyyd.ccc0063006300630063() && (cellInfo instanceof CellInfoCdma)) ? nnnennn.nneennn.CDMA : nnnennn.nneennn.UNKOWN;
    }

    private static boolean tttt007400740074(int i2, int i3, int i4, int i5) {
        return (i2 == Integer.MAX_VALUE || i4 == Integer.MAX_VALUE || i3 == Integer.MAX_VALUE || i5 == Integer.MAX_VALUE) ? false : true;
    }
}