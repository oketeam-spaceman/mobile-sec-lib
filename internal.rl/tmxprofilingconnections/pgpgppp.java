package com.threatmetrix.internal.rl.tmxprofilingconnections;

import com.threatmetrix.internal.rl.tmxprofilingconnections.pggpppp;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.regex.Pattern;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public class pgpgppp {
    public static int j006A006A006A006Ajj = 1;
    public static int j006Aj006A006Ajj = 58;
    public static int jj006A006A006Ajj = 0;
    public static int jjjjj006Aj = 2;

    @Nullable
    private static final MessageDigest s00730073s0073s0073;
    private static final String s0073ss0073s0073 = pggpppp.b0062b006200620062b(pgpgppp.class);
    private static final char[] ss0073s0073s0073 = pppppgp.r0072r007200720072r("..........UUUUUU", (char) (pgppgpp.rrrr0072rr() ^ 326610062), (char) (pppggpp.r0072007200720072rr() ^ (-1750979937))).toCharArray();
    private static final Pattern sss00730073s0073 = Pattern.compile(pppppgp.r00720072007200720072r("6<B\u0011f\fk@\u001b61W@Cd0\u0001", (char) (ppgpgpp.rrr00720072rr() ^ 1310322444), (char) (pppggpp.r0072007200720072rr() ^ (-1750980036)), (char) (pggpgpp.rr007200720072rr() ^ (-658436421))));

    static {
        MessageDigest messageDigest;
        try {
            int iRr007200720072rr = pggpgpp.rr007200720072rr();
            if (((j006Ajjj006Aj() + j006A006A006A006Ajj) * j006Ajjj006Aj()) % jjjjj006Aj != jj006A006A006Ajj) {
                j006Aj006A006Ajj = j006Ajjj006Aj();
                jj006A006A006Ajj = 97;
            }
            messageDigest = MessageDigest.getInstance(pppppgp.r0072r007200720072r("$\u0018\u0014~\u0007\t\r", (char) (iRr007200720072rr ^ (-658436589)), (char) (pppggpp.r0072007200720072rr() ^ (-1750979940))));
        } catch (NoSuchAlgorithmException e2) {
            pggpppp.pppgppp.b00620062b0062bb(s0073ss0073s0073, pppppgp.r0072r007200720072r("sC\u000e[Ny\fp2\u0015\u0019\u0001.S.\b6C\u0005g", (char) (pppggpp.r0072007200720072rr() ^ (-1750980089)), (char) (pppggpp.r0072007200720072rr() ^ (-1750979938))), e2);
            messageDigest = null;
        }
        s00730073s0073s0073 = messageDigest;
    }

    private pgpgppp() {
    }

    public static boolean b0062006200620062b0062(@Nullable String str) {
        if (!b00620062b0062b0062(str) || !sss00730073s0073.matcher(str).find()) {
            return false;
        }
        int i2 = j006Aj006A006Ajj;
        if ((i2 * (j006A006A006A006Ajj + i2)) % jjjjj006Aj != 0) {
            j006Aj006A006Ajj = j006Ajjj006Aj();
            jj006A006A006Ajj = 83;
        }
        return true;
    }

    public static boolean b00620062b0062b0062(@Nullable String str) {
        if (str != null && !str.isEmpty()) {
            return true;
        }
        int i2 = j006Aj006A006Ajj;
        if ((i2 * (j006A006A006A006Ajj + i2)) % jjjjj006Aj != 0) {
            j006Aj006A006Ajj = 12;
            jj006A006A006Ajj = 19;
        }
        return false;
    }

    @Nullable
    public static byte[] b0062b00620062b0062(@Nullable byte[] bArr) {
        MessageDigest messageDigest;
        byte[] bArrDigest;
        if (bArr == null || bArr.length == 0 || (messageDigest = s00730073s0073s0073) == null) {
            return null;
        }
        synchronized (messageDigest) {
            messageDigest.update(bArr);
            bArrDigest = messageDigest.digest();
            messageDigest.reset();
        }
        return bArrDigest;
    }

    @Nonnull
    public static String b0062bb0062b0062(@Nonnull byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        int i2 = 0;
        while (true) {
            int i3 = j006Aj006A006Ajj;
            if (((j006A006A006A006Ajj + i3) * i3) % jjjjj006Aj != jj006A006A006Ajj) {
                j006Aj006A006Ajj = j006Ajjj006Aj();
                jj006A006A006Ajj = j006Ajjj006Aj();
            }
            if (i2 >= bArr.length) {
                return new String(cArr);
            }
            int i4 = bArr[i2] & 255;
            int i5 = i2 * 2;
            char[] cArr2 = ss0073s0073s0073;
            cArr[i5] = cArr2[i4 >>> 4];
            cArr[i5 + 1] = cArr2[i4 & 15];
            i2++;
        }
    }

    @Nullable
    public static byte[][] bb006200620062b0062(@Nullable List<String> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        byte[][] bArr = new byte[list.size()][];
        for (int i2 = 0; i2 < list.size(); i2++) {
            String str = list.get(i2);
            if (((j006Aj006A006Ajj + j006A006Ajj006Aj()) * j006Aj006A006Ajj) % jjjjj006Aj != jj006A006A006Ajj) {
                j006Aj006A006Ajj = j006Ajjj006Aj();
                jj006A006A006Ajj = 99;
            }
            bArr[i2] = bb0062b0062b0062(str);
        }
        return bArr;
    }

    @Nullable
    public static byte[] bb0062b0062b0062(@Nullable String str) throws Exception {
        if (bbb00620062b0062(str)) {
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2 * 2;
            try {
                try {
                    try {
                        bArr[i2] = (byte) Integer.parseInt(str.substring(i3, i3 + 2), 16);
                        if (((j006Ajjj006Aj() + j006A006A006A006Ajj) * j006Ajjj006Aj()) % jjjjj006Aj != jj006A006A006Ajj) {
                            j006Aj006A006Ajj = 43;
                            jj006A006A006Ajj = 40;
                        }
                    } catch (Exception e2) {
                        throw e2;
                    }
                } catch (Exception e3) {
                    throw e3;
                }
            } catch (NumberFormatException unused) {
                pggpppp.pppgppp.bbbb0062bb(pppppgp.r0072r007200720072r("\u000ec5\u000b\u00051L8%\u0017(11D\u001e{W:U\u001f?\u0012", (char) (pgppgpp.rrrr0072rr() ^ 326609926), (char) (pggpgpp.rr007200720072rr() ^ (-658436421))), str);
                return null;
            }
        }
        return bArr;
    }

    public static boolean bbb00620062b0062(@Nullable String str) {
        if (str != null) {
            int i2 = j006Aj006A006Ajj;
            if (((j006A006A006A006Ajj + i2) * i2) % jj006Ajj006Aj() != jj006A006A006Ajj) {
                j006Aj006A006Ajj = 54;
                jj006A006A006Ajj = j006Ajjj006Aj();
            }
            if (!str.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public static int j006A006Ajj006Aj() {
        return 1;
    }

    public static int j006Ajjj006Aj() {
        return 22;
    }

    public static int jj006Ajj006Aj() {
        return 2;
    }
}