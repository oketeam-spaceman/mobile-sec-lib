package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.nnnnnen;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.annotation.Nonnull;

/* loaded from: classes8.dex */
public class yyddyyy {
    private static final String p0070007000700070p0070 = nnnnnen.yy0079y0079y0079(yyddyyy.class);

    /* renamed from: com.threatmetrix.internal.rl.profiling.yyddyyy$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] ppppp00700070;

        static {
            int[] iArr = new int[ydydddd.values().length];
            ppppp00700070 = iArr;
            try {
                iArr[ydydddd.MD5.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ppppp00700070[ydydddd.SHA256.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private static MessageDigest t007400740074tt0074(String str) {
        if (neeenen.oo006Fooo006F().o006F006F006F006Fo006F()) {
            return null;
        }
        try {
            return MessageDigest.getInstance(str);
        } catch (NoSuchAlgorithmException e2) {
            nnnnnen.nennnen.yy00790079y0079y(p0070007000700070p0070, str + " digest failed", e2);
            return null;
        }
    }

    public static String tt00740074tt0074(@Nonnull ydydyyd ydydyydVar, ydydddd ydyddddVar) throws InterruptedException {
        String strDd0064d006400640064 = nnnennn.dd0064d006400640064(ydydyydVar);
        nnnnnen.nennnen.yyyy00790079y(p0070007000700070p0070, "sourceDir: " + strDd0064d006400640064);
        if (nenenee.r0072r0072r00720072(strDd0064d006400640064)) {
            return tttt0074t0074(strDd0064d006400640064, ydyddddVar);
        }
        return null;
    }

    private static String tttt0074t0074(@Nonnull String str, ydydddd ydyddddVar) throws InterruptedException, IOException {
        String str2;
        String str3;
        if (neeenen.oo006Fooo006F().o006F006F006F006Fo006F()) {
            return neeenen.oo006Fooo006F().ooo006F006Fo006F(str, ydyddddVar);
        }
        nnnnnen.nennnen.y0079007900790079yy(p0070007000700070p0070, "Falling back to managed code for hashing");
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            try {
                MessageDigest messageDigestT007400740074tt0074 = t007400740074tt0074(ydyddddVar.mmm006Dm006D006D);
                String str4 = AnonymousClass1.ppppp00700070[ydyddddVar.ordinal()] != 1 ? "%64s" : "%32s";
                if (messageDigestT007400740074tt0074 == null) {
                    fileInputStream.close();
                    return null;
                }
                byte[] bArr = new byte[8192];
                while (true) {
                    int i2 = fileInputStream.read(bArr);
                    if (i2 <= 0) {
                        String strReplace = String.format(str4, new BigInteger(1, messageDigestT007400740074tt0074.digest()).toString(16)).replace(' ', '0');
                        nnnnnen.nennnen.y0079007900790079yy(p0070007000700070p0070, "Got : " + strReplace);
                        fileInputStream.close();
                        return strReplace;
                    }
                    messageDigestT007400740074tt0074.update(bArr, 0, i2);
                }
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (FileNotFoundException e2) {
            e = e2;
            str2 = p0070007000700070p0070;
            str3 = "Exception while getting FileInputStream";
            nnnnnen.nennnen.yy00790079y0079y(str2, str3, e);
            return null;
        } catch (IOException e3) {
            e = e3;
            str2 = p0070007000700070p0070;
            str3 = "Unable to process file for hashing";
            nnnnnen.nennnen.yy00790079y0079y(str2, str3, e);
            return null;
        }
    }
}