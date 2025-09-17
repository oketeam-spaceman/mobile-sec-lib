package com.threatmetrix.internal.rl.profiling;

import android.content.Context;
import android.util.Pair;
import androidx.databinding.ObservableArrayList;
import com.threatmetrix.TrustDefender.RL.TMXModuleClassLoader;
import com.threatmetrix.TrustDefender.RL.TMXModuleInitializerInterface;
import com.threatmetrix.TrustDefender.RL.TMXModuleMetadataProviderInterface;
import com.threatmetrix.TrustDefender.RL.TMXProfilingConnectionsInterface;
import com.threatmetrix.TrustDefender.RL.TMXScanEndNotifier;
import com.threatmetrix.internal.rl.profiling.nnnnnen;
import com.threatmetrix.internal.rl.profiling.vvwvvwv;
import com.threatmetrix.internal.rl.profiling.ydyddyy;
import com.threatmetrix.internal.rl.profiling.ydyddyy.yydyddy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public class nnnenen {
    public static final long e00650065ee0065e = 4;
    private static final Map<String, Long> e0065e0065e0065e;
    private static final long e0065eee0065e = 1;
    private static final long ee0065ee0065e = 2;
    private static final String eee0065e0065e = nnnnnen.yy0079y0079y0079(nnnenen.class);
    private long e006500650065e0065e;
    private Map<String, neennen> ee00650065e0065e = new TreeMap();

    static {
        HashMap map = new HashMap();
        e0065e0065e0065e = map;
        map.put("MODULE_TYPE_AUTHENTICATION", 1L);
        map.put("MODULE_TYPE_BIOMETRICS", 2L);
        map.put("MODULE_TYPE_DEVICE_SECURITY", 4L);
    }

    private Map<String, Object> o006F006Fo006Foo(String str, Context context) {
        HashMap map;
        Boolean boolValueOf;
        String str2;
        map = new HashMap();
        str.hashCode();
        switch (str) {
            case "MODULE_TYPE_BIOMETRICS":
                map.put("androidVersion", Integer.valueOf(ydyddyy.yddddyy.yyyyydy.uuu007500750075u));
                boolValueOf = Boolean.valueOf(ydyddyy.ydddddy.c0063cc006300630063());
                str2 = "hasElapsedRealtimeNanos";
                break;
            case "MODULE_TYPE_AUTHENTICATION":
                map.put("androidVersion", Integer.valueOf(ydyddyy.yddddyy.yyyyydy.uuu007500750075u));
                map.put("isHardwareStrongIDCanSign", Boolean.valueOf(ydyddyy.yyydydy.c00630063cccc()));
                map.put("isHardwareStrongIDApi18Available", Boolean.valueOf(ydyddyy.yyydydy.ccc0063ccc()));
                boolValueOf = Boolean.valueOf(ydyddyy.yyydydy.c0063c0063ccc());
                str2 = "isHardwareStrongIDApi23Available";
                break;
            case "MODULE_TYPE_DEVICE_SECURITY":
                map.put("infoLoggingStatus", Boolean.valueOf(nnnnnen.y0079y0079yy0079()));
                map.put("nonFatalLoggingStatus", Boolean.valueOf(nnnnnen.yyy0079yy0079()));
                map.put("androidVersion", Integer.valueOf(ydyddyy.yddddyy.yyyyydy.uuu007500750075u));
                boolValueOf = Boolean.valueOf(new ydyddyy().new yydyddy(context).c0063cccc0063());
                str2 = "canCallGetInstalledApplications";
                break;
            default:
                return map;
        }
        map.put(str2, boolValueOf);
        return map;
    }

    public static boolean o006F006Foo006Fo(String str, neennen neennenVar) {
        if (neennenVar == null) {
            return false;
        }
        str.hashCode();
        switch (str) {
        }
        return false;
    }

    public static TMXProfilingConnectionsInterface o006Fo006Fo006Fo() {
        ArrayList arrayListOoo006Fo006Fo = ooo006Fo006Fo(TMXProfilingConnectionsInterface.class);
        if (arrayListOoo006Fo006Fo == null || arrayListOoo006Fo006Fo.isEmpty()) {
            return null;
        }
        return (TMXProfilingConnectionsInterface) arrayListOoo006Fo006Fo.get(0);
    }

    public static neennen o006Foo006Foo(String str, Object obj, String str2) {
        str.hashCode();
        switch (str) {
            case "MODULE_TYPE_BIOMETRICS":
                return new neennen(obj, str2);
            case "MODULE_TYPE_AUTHENTICATION":
                return new yyyydyy(obj, str2);
            case "MODULE_TYPE_DEVICE_SECURITY":
                return new yyyddyd(obj, str2);
            default:
                return null;
        }
    }

    private neennen oo006F006F006Foo(String str) {
        if (this.ee00650065e0065e.containsKey(str) && o006F006Foo006Fo(str, this.ee00650065e0065e.get(str))) {
            return this.ee00650065e0065e.get(str);
        }
        return null;
    }

    private boolean oo006F006Fooo(String str) {
        str.hashCode();
        switch (str) {
            case "MODULE_TYPE_BIOMETRICS":
                return ydyddyy.ydydddy.c0063006300630063c0063() && ydyddyy.ydydddy.ccccc00630063();
            case "MODULE_TYPE_AUTHENTICATION":
            case "MODULE_TYPE_DEVICE_SECURITY":
                return true;
            default:
                return false;
        }
    }

    private static <T> ArrayList<T> ooo006Fo006Fo(final Class cls) {
        try {
            return (ArrayList) Executors.newSingleThreadExecutor().submit(new Callable<ArrayList<T>>() { // from class: com.threatmetrix.internal.rl.profiling.nnnenen.2
                @Override // java.util.concurrent.Callable
                public ArrayList<T> call() throws ClassNotFoundException {
                    try {
                        try {
                            ObservableArrayList observableArrayList = (ArrayList<T>) new ArrayList();
                            ClassLoader classLoader = cls.getClassLoader();
                            if (classLoader == null) {
                                throw new ClassNotFoundException("Failed to get " + cls.getSimpleName() + " class loader");
                            }
                            Iterator it = ServiceLoader.load(cls, new TMXModuleClassLoader(classLoader)).iterator();
                            while (it.hasNext()) {
                                try {
                                    Object next = it.next();
                                    if (next instanceof TMXModuleMetadataProviderInterface) {
                                        String moduleVersion = ((TMXModuleMetadataProviderInterface) next).getModuleVersion();
                                        if (nnnenen.oooo006F006Fo("6.3-82 : RL", moduleVersion)) {
                                            observableArrayList.add(next);
                                        } else {
                                            nnnnnen.y0079yy0079y0079(nnnenen.eee0065e0065e, "module {} version mismatch(expected {}, actual {})", cls.getSimpleName(), "6.3-82 : RL", moduleVersion);
                                        }
                                    }
                                } catch (SecurityException | ServiceConfigurationError e2) {
                                    nnnnnen.y0079y00790079y0079(nnnenen.eee0065e0065e, "Failed to load module ({}): {}", cls.getSimpleName(), e2.getMessage());
                                }
                            }
                            if (observableArrayList.isEmpty()) {
                                return null;
                            }
                            return observableArrayList;
                        } catch (SecurityException e3) {
                            e = e3;
                            nnnnnen.y0079yy0079y0079(nnnenen.eee0065e0065e, "Failed to configure service loader ({}): {}", cls.getSimpleName(), e.getMessage());
                            return null;
                        } catch (ServiceConfigurationError e4) {
                            e = e4;
                            nnnnnen.y0079yy0079y0079(nnnenen.eee0065e0065e, "Failed to configure service loader ({}): {}", cls.getSimpleName(), e.getMessage());
                            return null;
                        }
                    } catch (ClassNotFoundException e5) {
                        e = e5;
                        nnnnnen.y0079yy0079y0079(nnnenen.eee0065e0065e, "Failed to configure service loader ({}): {}", cls.getSimpleName(), e.getMessage());
                        return null;
                    }
                }
            }).get();
        } catch (InterruptedException | ExecutionException e2) {
            nnnnnen.y0079y00790079y0079(eee0065e0065e, "Failed to load module({}): {}", cls.getSimpleName(), e2.getMessage());
            return null;
        }
    }

    public static boolean oooo006F006Fo(String str, String str2) {
        int iIndexOf;
        if (nenenee.rr00720072r00720072(str) || nenenee.rr00720072r00720072(str2) || (iIndexOf = str.indexOf(45)) <= 0) {
            return false;
        }
        return str.regionMatches(0, str2, 0, iIndexOf);
    }

    public Long o006F006F006F006Foo(String str, int i2) {
        neennen neennenVarOo006F006F006Foo = oo006F006F006Foo(str);
        if (o006F006Foo006Fo(str, neennenVarOo006F006F006Foo)) {
            return neennenVarOo006F006F006Foo.y00790079y007900790079(i2);
        }
        return 0L;
    }

    @Nullable
    public Map<String, String> o006F006F006Fo006Fo(neneeee neneeeeVar, long j2, Map<String, Object> map) {
        neennen neennenVarOo006F006F006Foo = oo006F006F006Foo("MODULE_TYPE_BIOMETRICS");
        if (!o006F006Foo006Fo("MODULE_TYPE_BIOMETRICS", neennenVarOo006F006F006Foo)) {
            return null;
        }
        HashMap map2 = new HashMap(16);
        map2.put("options", Long.valueOf(j2));
        map2.put("uiDataDuration", Integer.valueOf(neneeeeVar.v0076007600760076vv));
        map2.put("uiDataInterval", Integer.valueOf(neneeeeVar.vvvvv0076v));
        map2.put("uiDataPrecisionCount", Integer.valueOf(neneeeeVar.v0076vvv0076v));
        map2.put("uiDataTransmissionLimit", Integer.valueOf(neneeeeVar.vv0076vv0076v));
        map2.put("sensorDuration", Integer.valueOf(neneeeeVar.v00760076vv0076v));
        map2.put("sensorInterval", Integer.valueOf(neneeeeVar.vvv0076v0076v));
        map2.put("sensorPrecisionCount", Integer.valueOf(neneeeeVar.v0076v0076v0076v));
        map2.put("sensorTransmissionSize", Integer.valueOf(neneeeeVar.vv00760076v0076v));
        map2.put("transmissionFrequency", Integer.valueOf(neneeeeVar.v007600760076v0076v));
        map2.put("bbShouldSendSensorRawData", Integer.valueOf(neneeeeVar.vvvv00760076v));
        map2.put("bbShouldSendSensorStatsData", Integer.valueOf(neneeeeVar.v0076vv00760076v));
        map2.put("bbShouldSendUIRawData", Integer.valueOf(neneeeeVar.vv0076v00760076v));
        map2.put("bbShouldSendUIStatsData", Integer.valueOf(neneeeeVar.v00760076v00760076v));
        map2.put("sensorIntervalThreshold", Integer.valueOf(neneeeeVar.vvv007600760076v));
        map2.putAll(map);
        return neennenVarOo006F006F006Foo.ooo006Fooo(map2);
    }

    public void o006F006F006Fooo() {
        Iterator<Map.Entry<String, neennen>> it = this.ee00650065e0065e.entrySet().iterator();
        while (it.hasNext()) {
            neennen value = it.next().getValue();
            if (value != null && value.yy00790079007900790079()) {
                value.y007900790079y00790079();
            }
        }
    }

    public long o006Fo006F006Foo() {
        return this.e006500650065e0065e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public List<String> o006Fooo006Fo(Context context) {
        neennen neennenVarO006Foo006Foo;
        ArrayList arrayListOoo006Fo006Fo = ooo006Fo006Fo(TMXModuleInitializerInterface.class);
        if (arrayListOoo006Fo006Fo == null) {
            nnnnnen.nennnen.yyyy00790079y(eee0065e0065e, "module list is null");
            return null;
        }
        Iterator it = arrayListOoo006Fo006Fo.iterator();
        while (it.hasNext()) {
            TMXModuleInitializerInterface tMXModuleInitializerInterface = (TMXModuleInitializerInterface) it.next();
            nnnnnen.nennnen.yyyy00790079y(eee0065e0065e, "init module");
            Pair<String, Object> pairInitialize = tMXModuleInitializerInterface.initialize();
            if (pairInitialize != null && oo006F006Fooo((String) pairInitialize.first) && (neennenVarO006Foo006Foo = o006Foo006Foo((String) pairInitialize.first, pairInitialize.second, tMXModuleInitializerInterface.getNativeLibName())) != null && neennenVarO006Foo006Foo.ttt00740074t0074() && !this.ee00650065e0065e.containsKey(pairInitialize.first)) {
                this.ee00650065e0065e.put(pairInitialize.first, neennenVarO006Foo006Foo);
            }
        }
        ArrayList arrayList = new ArrayList();
        this.e006500650065e0065e = 0L;
        for (Map.Entry<String, neennen> entry : this.ee00650065e0065e.entrySet()) {
            neennen value = entry.getValue();
            if (value != null) {
                if (value.yyyy007900790079(context, o006F006Fo006Foo(entry.getKey(), context))) {
                    arrayList.add(value.yyy0079007900790079());
                    Map<String, Long> map = e0065e0065e0065e;
                    if (map.containsKey(entry.getKey())) {
                        Long l2 = map.get(entry.getKey());
                        if (l2 != null) {
                            this.e006500650065e0065e |= l2.longValue();
                        }
                        entry.getValue().o006F006Foooo();
                    }
                } else {
                    nnnnnen.y0079yy0079y0079(eee0065e0065e, "Failed to configure module({})", value.yyy0079007900790079());
                }
            }
        }
        return arrayList;
    }

    public boolean oo006F006Fo006Fo(final ydydyyd ydydyydVar, final nnennne nnennneVar, @Nonnull final vvwvvwv.vwwvvvw vwwvvvwVar, final long j2, final int i2, @Nullable final TMXScanEndNotifier tMXScanEndNotifier) {
        String str;
        String str2;
        final neennen neennenVarOo006F006F006Foo = oo006F006F006Foo("MODULE_TYPE_DEVICE_SECURITY");
        if (neennenVarOo006F006F006Foo instanceof yyyddyd) {
            final boolean z = vwwvvvwVar == vvwvvwv.vwwvvvw.INIT || vwwvvvwVar == vvwvvwv.vwwvvvw.PROFILE;
            if (!z && (j2 & neeeeen.kkk006B006B006B006B) == 0) {
                str = eee0065e0065e;
                str2 = "Scan option is not enabled";
            } else {
                if (nnennneVar.j006Ajj006A006A006A(z)) {
                    new Thread(new Runnable() { // from class: com.threatmetrix.internal.rl.profiling.nnnenen.1
                        @Override // java.lang.Runnable
                        public void run() {
                            String str3;
                            StringBuilder sb;
                            try {
                                nnnnnen.y0079y00790079y0079(nnnenen.eee0065e0065e, "scanPackages({}): marking scan as started", vwwvvvwVar.toString());
                                ((yyyddyd) neennenVarOo006F006F006Foo).g00670067ggg0067(ydydyydVar.h0068h00680068h0068, z, j2, i2);
                                nnnnnen.nennnen.y0079007900790079yy(nnnenen.eee0065e0065e, "scanPackages(" + vwwvvvwVar + "): complete");
                                nnennneVar.jjj006A006Aj006A();
                                TMXScanEndNotifier tMXScanEndNotifier2 = tMXScanEndNotifier;
                                if (tMXScanEndNotifier2 != null) {
                                    try {
                                        tMXScanEndNotifier2.complete();
                                    } catch (Throwable th) {
                                        th = th;
                                        str3 = nnnenen.eee0065e0065e;
                                        sb = new StringBuilder("Unexpected exception occurred when calling EndNotifier ");
                                        sb.append(th.toString());
                                        nnnnnen.y007900790079yy0079(str3, sb.toString());
                                    }
                                }
                            } catch (Throwable th2) {
                                try {
                                    nnnnnen.nennnen.y00790079yy0079y(nnnenen.eee0065e0065e, "Exception is package scan" + th2.toString());
                                    nnnnnen.nennnen.y0079007900790079yy(nnnenen.eee0065e0065e, "scanPackages(" + vwwvvvwVar + "): complete");
                                    nnennneVar.jjj006A006Aj006A();
                                    TMXScanEndNotifier tMXScanEndNotifier3 = tMXScanEndNotifier;
                                    if (tMXScanEndNotifier3 != null) {
                                        try {
                                            tMXScanEndNotifier3.complete();
                                        } catch (Throwable th3) {
                                            th = th3;
                                            str3 = nnnenen.eee0065e0065e;
                                            sb = new StringBuilder("Unexpected exception occurred when calling EndNotifier ");
                                            sb.append(th.toString());
                                            nnnnnen.y007900790079yy0079(str3, sb.toString());
                                        }
                                    }
                                } catch (Throwable th4) {
                                    nnnnnen.nennnen.y0079007900790079yy(nnnenen.eee0065e0065e, "scanPackages(" + vwwvvvwVar + "): complete");
                                    nnennneVar.jjj006A006Aj006A();
                                    TMXScanEndNotifier tMXScanEndNotifier4 = tMXScanEndNotifier;
                                    if (tMXScanEndNotifier4 != null) {
                                        try {
                                            tMXScanEndNotifier4.complete();
                                        } catch (Throwable th5) {
                                            nnnnnen.y007900790079yy0079(nnnenen.eee0065e0065e, "Unexpected exception occurred when calling EndNotifier " + th5.toString());
                                        }
                                    }
                                    throw th4;
                                }
                            }
                        }
                    }).start();
                    return true;
                }
                str = eee0065e0065e;
                str2 = "Scan already in progress or cancel requested, aborting";
            }
        } else {
            str = eee0065e0065e;
            str2 = "Invalid module";
        }
        nnnnnen.nennnen.y0079007900790079yy(str, str2);
        return false;
    }

    public yyyydyy oo006Fo006Foo() {
        neennen neennenVarOo006F006F006Foo = oo006F006F006Foo("MODULE_TYPE_AUTHENTICATION");
        if (neennenVarOo006F006F006Foo == null || !neennenVarOo006F006F006Foo.yy00790079007900790079()) {
            return null;
        }
        return (yyyydyy) neennenVarOo006F006F006Foo;
    }

    public boolean oo006Foo006Fo() {
        Iterator<Map.Entry<String, neennen>> it = this.ee00650065e0065e.entrySet().iterator();
        while (it.hasNext()) {
            neennen value = it.next().getValue();
            if (value != null && value.oo006Foooo()) {
                return true;
            }
        }
        return false;
    }

    public Set<String> ooo006F006Foo() {
        HashSet hashSet = new HashSet();
        Iterator<Map.Entry<String, neennen>> it = this.ee00650065e0065e.entrySet().iterator();
        while (it.hasNext()) {
            neennen value = it.next().getValue();
            if (value != null && value.yy00790079007900790079()) {
                hashSet.addAll(value.y0079yy007900790079());
            }
        }
        return hashSet;
    }

    public Map<String, String> oooo006Foo(long j2) {
        neennen neennenVarOo006F006F006Foo = oo006F006F006Foo("MODULE_TYPE_DEVICE_SECURITY");
        if (!o006F006Foo006Fo("MODULE_TYPE_DEVICE_SECURITY", neennenVarOo006F006F006Foo)) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("options", Long.valueOf(j2));
        return neennenVarOo006F006F006Foo.ooo006Fooo(map);
    }

    public String ooooo006Fo(String str) {
        neennen neennenVarOo006F006F006Foo = oo006F006F006Foo(str);
        if (o006F006Foo006Fo(str, neennenVarOo006F006F006Foo)) {
            return neennenVarOo006F006F006Foo.yy0079y007900790079();
        }
        return null;
    }
}