package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.TrustDefender.RL.NativeGathererHelper;
import com.threatmetrix.internal.rl.profiling.nneneen;
import com.threatmetrix.internal.rl.profiling.nnnnnen;
import com.threatmetrix.internal.rl.profiling.ydyddyy;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public class neeenen {
    private static volatile neeenen ee0065eee0065;
    private static final String e0065e0065ee0065 = "Thread interrupt detected, throwing";
    private static final String eee0065ee0065 = "Native code:";
    private static final String e00650065eee0065 = nnnnnen.yy0079y0079y0079(neeenen.class);
    private static final Lock ee00650065ee0065 = new ReentrantLock();
    public boolean eeee0065e0065 = false;
    private final Lock e0065ee0065e0065 = new ReentrantLock();
    private boolean ee0065e0065e0065 = false;
    private final NativeGathererHelper e006500650065ee0065 = new NativeGathererHelper();

    private neeenen() {
    }

    public static neeenen oo006Fooo006F() {
        if (ee0065eee0065 == null) {
            try {
                Lock lock = ee00650065ee0065;
                lock.lock();
                if (ee0065eee0065 == null) {
                    ee0065eee0065 = new neeenen();
                }
                lock.unlock();
            } catch (Throwable th) {
                ee00650065ee0065.unlock();
                throw th;
            }
        }
        return ee0065eee0065;
    }

    @Nullable
    public static nneneen.neeneen[] ooo006F006F006Fo() {
        try {
            if (oo006Fooo006F().o006F006F006F006Fo006F()) {
                return (nneneen.neeneen[]) oo006Fooo006F().o006Fo006Foo006F().getAddresses(nneneen.neeneen.class);
            }
            return null;
        } catch (Throwable th) {
            nnnnnen.yyyy0079y0079(e00650065eee0065, "Native code:", th);
            return null;
        }
    }

    @Nullable
    public String o006F006F006F006F006Fo(@Nonnull ydydyyd ydydyydVar) {
        try {
            if (!this.eeee0065e0065 || ydyddyy.yddddyy.yyyyydy.uuu007500750075u >= ydyddyy.yddddyy.ydyyydy.u00750075uu00750075) {
                return null;
            }
            return this.e006500650065ee0065.getConnections(ydydyydVar.h0068h00680068h0068);
        } catch (Throwable th) {
            nnnnnen.yyyy0079y0079(e00650065eee0065, "Native code:", th);
            return null;
        }
    }

    public boolean o006F006F006F006Fo006F() {
        return this.eeee0065e0065;
    }

    @Nullable
    public String o006F006F006Fo006F006F(@Nonnull byte[] bArr) {
        try {
            if (!this.eeee0065e0065 || bArr == null || bArr.length <= 0) {
                return null;
            }
            return this.e006500650065ee0065.sha1Base32Encode(bArr);
        } catch (Throwable th) {
            nnnnnen.yyyy0079y0079(e00650065eee0065, "Native code:", th);
            return null;
        }
    }

    @Nullable
    public String o006F006F006Foo006F(int i2) {
        try {
            if (!this.eeee0065e0065 || i2 <= 0) {
                return null;
            }
            return this.e006500650065ee0065.getRandomString(i2);
        } catch (Throwable th) {
            nnnnnen.yyyy0079y0079(e00650065eee0065, "Native code:", th);
            return null;
        }
    }

    public String o006F006Fo006F006F006F(String str) {
        try {
            if (this.eeee0065e0065) {
                return this.e006500650065ee0065.validatePackage(str);
            }
            return null;
        } catch (Throwable th) {
            nnnnnen.yyyy0079y0079(e00650065eee0065, "Native code:", th);
            return null;
        }
    }

    public void o006F006Fo006F006Fo() {
        if (this.eeee0065e0065) {
            this.e006500650065ee0065.finit();
        }
        this.eeee0065e0065 = false;
    }

    public String o006F006Fo006Fo006F(String str) {
        try {
            return this.eeee0065e0065 ? this.e006500650065ee0065.getTextSectionHash(str) : "";
        } catch (Throwable th) {
            nnnnnen.yyyy0079y0079(e00650065eee0065, "Native code:", th);
            return "";
        }
    }

    public void o006F006Foo006F006F(int i2) {
        try {
            if (this.eeee0065e0065) {
                this.e006500650065ee0065.setInfoLogging(i2);
            }
        } catch (Throwable th) {
            nnnnnen.yyyy0079y0079(e00650065eee0065, "Native code:", th);
        }
    }

    public int o006F006Fooo006F(ydydyyd ydydyydVar, @Nonnull String str, @Nullable String str2) {
        try {
            if (!this.eeee0065e0065 || str2 == null) {
                return -1;
            }
            return this.e006500650065ee0065.getIntConfig(ydydyydVar.h0068h00680068h0068, str, str2);
        } catch (Throwable th) {
            nnnnnen.yyyy0079y0079(e00650065eee0065, "Native code:", th);
            return -1;
        }
    }

    @Nullable
    public String o006Fo006F006F006F006F(@Nullable String str, @Nullable String str2) {
        try {
            if (this.eeee0065e0065 && nenenee.r0072r0072r00720072(str2) && nenenee.r0072r0072r00720072(str)) {
                return this.e006500650065ee0065.xor(str, str2);
            }
            return null;
        } catch (Throwable th) {
            nnnnnen.yyyy0079y0079(e00650065eee0065, "Native code:", th);
            return null;
        }
    }

    public long o006Fo006F006F006Fo(String str) {
        try {
            if (this.eeee0065e0065) {
                return this.e006500650065ee0065.getAppTime(str);
            }
            return 0L;
        } catch (Throwable th) {
            nnnnnen.yyyy0079y0079(e00650065eee0065, "Native code:", th);
            return 0L;
        }
    }

    public boolean o006Fo006F006Fo006F(@Nonnull ydydyyd ydydyydVar, @Nonnull final String str, boolean z, boolean z2) {
        String absolutePath = ydydyydVar.h0068h00680068h0068.getFilesDir().getAbsolutePath();
        String strT00740074t007400740074 = new ydyddyy.yydddyy(ydydyydVar).t00740074t007400740074();
        if (!oo006F006F006Fo006F(absolutePath, str, z, z2)) {
            String[] list = new File(strT00740074t007400740074).list(new FilenameFilter() { // from class: com.threatmetrix.internal.rl.profiling.neeenen.1
                @Override // java.io.FilenameFilter
                public boolean accept(File file, @Nonnull String str2) {
                    return str2.contains(str);
                }
            });
            if (list != null && list.length != 0) {
                this.ee0065e0065e0065 = true;
            }
        }
        return this.eeee0065e0065;
    }

    public int o006Fo006Fo006F006F(ydydyyd ydydyydVar, @Nonnull String str, @Nullable String str2, long j2) throws InterruptedException {
        int longConfig = -1;
        try {
            if (this.eeee0065e0065 && str2 != null) {
                longConfig = this.e006500650065ee0065.setLongConfig(ydydyydVar.h0068h00680068h0068, str, str2, j2);
            }
        } catch (Throwable th) {
            nnnnnen.yyyy0079y0079(e00650065eee0065, "Native code:", th);
        }
        if (!Thread.interrupted()) {
            return longConfig;
        }
        nnnnnen.y00790079y0079y0079(e00650065eee0065, "Thread interrupt detected, throwing");
        throw new InterruptedException();
    }

    @Nonnull
    public NativeGathererHelper o006Fo006Foo006F() {
        return this.e006500650065ee0065;
    }

    @Nullable
    public String o006Foo006F006F006F(@Nullable byte[] bArr) {
        try {
            if (!this.eeee0065e0065 || bArr == null) {
                return null;
            }
            return this.e006500650065ee0065.sha256HexEncode(bArr);
        } catch (Throwable th) {
            nnnnnen.yyyy0079y0079(e00650065eee0065, "Native code:", th);
            return null;
        }
    }

    public int o006Foo006F006Fo() {
        try {
            if (this.eeee0065e0065) {
                return this.e006500650065ee0065.cancel();
            }
            return -1;
        } catch (Throwable th) {
            nnnnnen.yyyy0079y0079(e00650065eee0065, "Native code:", th);
            return -1;
        }
    }

    @Nullable
    public String o006Foo006Fo006F(ydydyyd ydydyydVar, @Nonnull String str, @Nullable String str2) {
        try {
            if (!this.eeee0065e0065 || str2 == null) {
                return null;
            }
            return this.e006500650065ee0065.getStringConfig(ydydyydVar.h0068h00680068h0068, str, str2);
        } catch (Throwable th) {
            nnnnnen.yyyy0079y0079(e00650065eee0065, "Native code:", th);
            return null;
        }
    }

    @Nonnull
    public String o006Fooo006F006F(String str) {
        try {
        } catch (Throwable th) {
            nnnnnen.yyyy0079y0079(e00650065eee0065, "Native code:", th);
        }
        int iJniDetectedDebugStatus = this.eeee0065e0065 ? this.e006500650065ee0065.jniDetectedDebugStatus(str) : -1;
        if (-1 == iJniDetectedDebugStatus) {
            return "";
        }
        return String.valueOf(iJniDetectedDebugStatus > 0);
    }

    @Nullable
    public List<String> o006Foooo006F(@Nullable String str) throws InterruptedException {
        String[] fontList;
        List<String> listAsList = null;
        try {
            if (this.eeee0065e0065 && str != null && (fontList = this.e006500650065ee0065.getFontList(str)) != null) {
                listAsList = Arrays.asList(fontList);
            }
        } catch (Throwable th) {
            nnnnnen.yyyy0079y0079(e00650065eee0065, "Native code:", th);
        }
        if (!Thread.interrupted()) {
            return listAsList;
        }
        nnnnnen.y00790079y0079y0079(e00650065eee0065, "Thread interrupt detected, throwing");
        throw new InterruptedException();
    }

    @Nullable
    public String oo006F006F006F006Fo() {
        try {
            if (this.eeee0065e0065) {
                return this.e006500650065ee0065.getBinaryArch();
            }
            return null;
        } catch (Throwable th) {
            nnnnnen.yyyy0079y0079(e00650065eee0065, "Native code:", th);
            return null;
        }
    }

    public boolean oo006F006F006Fo006F(String str, String str2, boolean z, boolean z2) {
        if (this.eeee0065e0065) {
            return true;
        }
        try {
            this.e0065ee0065e0065.lock();
            boolean z3 = this.eeee0065e0065;
            if (z3) {
                return z3;
            }
            try {
                this.eeee0065e0065 = this.e006500650065ee0065.oo006F006F006F006F006F(str, str2, z, z2);
            } catch (UnsatisfiedLinkError e2) {
                nnnnnen.nennnen.yy00790079y0079y(e00650065eee0065, "Native code:", e2);
                this.eeee0065e0065 = false;
                this.e0065ee0065e0065.unlock();
                return this.eeee0065e0065;
            } catch (Throwable unused) {
                this.eeee0065e0065 = false;
                this.e0065ee0065e0065.unlock();
                return this.eeee0065e0065;
            }
            this.e0065ee0065e0065.unlock();
            return this.eeee0065e0065;
        } finally {
            this.e0065ee0065e0065.unlock();
        }
    }

    public int oo006F006Fo006F006F(ydydyyd ydydyydVar, @Nonnull String str, @Nullable String str2, @Nullable String str3) throws InterruptedException {
        int stringConfig = -1;
        try {
            if (this.eeee0065e0065 && str2 != null && str3 != null) {
                stringConfig = this.e006500650065ee0065.setStringConfig(ydydyydVar.h0068h00680068h0068, str, str2, str3);
            }
        } catch (Throwable th) {
            nnnnnen.yyyy0079y0079(e00650065eee0065, "Native code:", th);
        }
        if (!Thread.interrupted()) {
            return stringConfig;
        }
        nnnnnen.y00790079y0079y0079(e00650065eee0065, "Thread interrupt detected, throwing");
        throw new InterruptedException();
    }

    @Nullable
    public String[] oo006F006Foo006F() throws InterruptedException {
        String[] networkInfo = null;
        try {
            if (this.eeee0065e0065 && ydyddyy.yddddyy.yyyyydy.uuu007500750075u < ydyddyy.yddddyy.ydyyydy.u00750075uu00750075) {
                networkInfo = this.e006500650065ee0065.getNetworkInfo();
            }
        } catch (Throwable th) {
            nnnnnen.yyyy0079y0079(e00650065eee0065, "Native code:", th);
        }
        if (!Thread.interrupted()) {
            return networkInfo;
        }
        nnnnnen.y00790079y0079y0079(e00650065eee0065, "Thread interrupt detected, throwing");
        throw new InterruptedException();
    }

    @Nullable
    public String oo006Fo006F006F006F(@Nullable String str) {
        try {
            if (!this.eeee0065e0065 || str == null) {
                return null;
            }
            return this.e006500650065ee0065.urlEncode(str);
        } catch (Throwable th) {
            nnnnnen.yyyy0079y0079(e00650065eee0065, "Native code:", th);
            return null;
        }
    }

    @Nullable
    public String[] oo006Fo006F006Fo(@Nullable String[] strArr) throws InterruptedException {
        String[] strArrCheckURLs = null;
        try {
            nnnnnen.y00790079y0079y0079(e00650065eee0065, this.eeee0065e0065 ? " available " : "not available ");
            if (this.eeee0065e0065 && strArr != null) {
                strArrCheckURLs = this.e006500650065ee0065.checkURLs(strArr);
            }
        } catch (Throwable th) {
            nnnnnen.yyyy0079y0079(e00650065eee0065, "Native code:", th);
        }
        if (!Thread.interrupted()) {
            return strArrCheckURLs;
        }
        nnnnnen.y00790079y0079y0079(e00650065eee0065, "Thread interrupt detected, throwing");
        throw new InterruptedException();
    }

    public long oo006Fo006Fo006F(int i2) {
        try {
            if (this.eeee0065e0065) {
                return this.e006500650065ee0065.getTamperCode(i2);
            }
            return 0L;
        } catch (Throwable th) {
            nnnnnen.yyyy0079y0079(e00650065eee0065, "Native code:", th);
            return 0L;
        }
    }

    @Nullable
    public String oo006Foo006F006F(@Nullable String str) {
        try {
            if (!this.eeee0065e0065 || str == null) {
                return null;
            }
            return this.e006500650065ee0065.md5(str);
        } catch (Throwable th) {
            nnnnnen.yyyy0079y0079(e00650065eee0065, "Native code:", th);
            return null;
        }
    }

    public int ooo006F006F006F006F() {
        try {
            if (this.eeee0065e0065) {
                return this.e006500650065ee0065.waitUntilCancelled();
            }
            return -1;
        } catch (Throwable th) {
            nnnnnen.yyyy0079y0079(e00650065eee0065, "Native code:", th);
            return -1;
        }
    }

    @Nullable
    public String ooo006F006Fo006F(@Nullable String str, ydydddd ydyddddVar) throws InterruptedException {
        String strHashFile = null;
        try {
            if (this.eeee0065e0065 && nenenee.r0072r0072r00720072(str)) {
                strHashFile = this.e006500650065ee0065.hashFile(str, ydyddddVar.m006D006Dmm006D006D);
            }
        } catch (Throwable th) {
            nnnnnen.yyyy0079y0079(e00650065eee0065, "Native code:", th);
        }
        if (!Thread.interrupted()) {
            return strHashFile;
        }
        nnnnnen.y00790079y0079y0079(e00650065eee0065, "Thread interrupt detected, throwing");
        throw new InterruptedException();
    }

    public int ooo006Fo006F006F(ydydyyd ydydyydVar, @Nonnull String str, @Nullable String str2, int i2) throws InterruptedException {
        int intConfig = -1;
        try {
            if (this.eeee0065e0065 && str2 != null) {
                intConfig = this.e006500650065ee0065.setIntConfig(ydydyydVar.h0068h00680068h0068, str, str2, i2);
            }
        } catch (Throwable th) {
            nnnnnen.yyyy0079y0079(e00650065eee0065, "Native code:", th);
        }
        if (!Thread.interrupted()) {
            return intConfig;
        }
        nnnnnen.y00790079y0079y0079(e00650065eee0065, "Thread interrupt detected, throwing");
        throw new InterruptedException();
    }

    public long ooo006Foo006F(ydydyyd ydydyydVar, @Nonnull String str, @Nullable String str2) {
        try {
            if (!this.eeee0065e0065 || str2 == null) {
                return -1L;
            }
            return this.e006500650065ee0065.getLongConfig(ydydyydVar.h0068h00680068h0068, str, str2);
        } catch (Throwable th) {
            nnnnnen.yyyy0079y0079(e00650065eee0065, "Native code:", th);
            return -1L;
        }
    }

    @Nullable
    public String oooo006F006F006F(@Nullable byte[] bArr) {
        try {
            if (!this.eeee0065e0065 || bArr == null) {
                return null;
            }
            return this.e006500650065ee0065.sha1HexEncode(bArr);
        } catch (Throwable th) {
            nnnnnen.yyyy0079y0079(e00650065eee0065, "Native code:", th);
            return null;
        }
    }

    @Nullable
    public neneene oooo006Fo006F() throws InterruptedException {
        int selinuxMode;
        neneene neneeneVar = null;
        try {
            if (this.eeee0065e0065 && ((selinuxMode = this.e006500650065ee0065.getSelinuxMode()) >= 0 || selinuxMode <= 4)) {
                neneeneVar = neneene.values()[selinuxMode];
            }
        } catch (Throwable th) {
            nnnnnen.yyyy0079y0079(e00650065eee0065, "Native code:", th);
        }
        if (!Thread.interrupted()) {
            return neneeneVar;
        }
        nnnnnen.y00790079y0079y0079(e00650065eee0065, "Thread interrupt detected, throwing");
        throw new InterruptedException();
    }

    public boolean ooooo006F006F() {
        return this.ee0065e0065e0065;
    }

    public int oooooo006F() {
        try {
            if (this.eeee0065e0065) {
                return this.e006500650065ee0065.getCpuCores();
            }
            return 0;
        } catch (Throwable th) {
            nnnnnen.yyyy0079y0079(e00650065eee0065, "Native code:", th);
            return 0;
        }
    }
}