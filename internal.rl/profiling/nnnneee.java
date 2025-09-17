package com.threatmetrix.internal.rl.profiling;

import android.security.KeyChain;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyInfo;
import androidx.tracing.Trace$$ExternalSyntheticApiModelOutline0;
import com.threatmetrix.internal.rl.profiling.nnnnnen;
import com.threatmetrix.internal.rl.profiling.ydyddyy;
import com.vnpay.sec.APKKiller$;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.spec.InvalidKeySpecException;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public class nnnneee {
    private static final String llll006C006C006C;
    public static int q007100710071q007100710071 = 2;
    public static int q0071q0071q007100710071 = 62;
    public static int qq007100710071007100710071 = 0;
    public static int qq00710071q007100710071 = 1;

    static {
        int i2 = q0071q0071q007100710071;
        if (((qq00710071q007100710071 + i2) * i2) % q007100710071q007100710071 != q0071qq0071007100710071()) {
            int iQqqq0071007100710071 = qqqq0071007100710071();
            q0071q0071q007100710071 = iQqqq0071007100710071;
            qq007100710071007100710071 = 11;
            if ((iQqqq0071007100710071 * (qq00710071q007100710071 + iQqqq0071007100710071)) % q007100710071q007100710071 != 0) {
                q0071q0071q007100710071 = qqqq0071007100710071();
                qq007100710071007100710071 = 86;
            }
        }
        llll006C006C006C = nnnnnen.yy0079y0079y0079(nnnneee.class);
    }

    private nnnneee() {
    }

    public static KeyPair k006B006Bkk006Bkk(@Nonnull String str, String str2, @Nonnull String str3) {
        if (!ydyddyy.yyydydy.c0063c0063ccc()) {
            nnnnnen.nennnen.y0079007900790079yy(llll006C006C006C, vvwwwvw.qq0071q0071qq0071("~vVWv|\u0019a<\fk$\fWbwD5\u0001\u0004Hu:\u0013i7\u0011N\"7M\u001ffR'cCH\\:~\u00143}U]qP\fnC\u0005X;\u0006\u0019", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124108)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124000)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396203)));
            return null;
        }
        if (!KeyChain.isKeyAlgorithmSupported(str)) {
            return null;
        }
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(str, str2);
            APKKiller$.ExternalSyntheticApiModelOutline0.m();
            KeyGenParameterSpec.Builder builderM = APKKiller$.ExternalSyntheticApiModelOutline0.m(Trace$$ExternalSyntheticApiModelOutline0.m(str3, 5), new String[]{vvwwwvw.qqqq0071qq0071("\u0010\u0006\u007flrvx", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266897)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396205))});
            if (vvwwwvw.qqqq0071qq0071(" \"\u0011", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396106), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396200)).equals(str)) {
                String[] strArr = new String[1];
                String strQq0071q0071qq0071 = vvwwwvw.qq0071q0071qq0071("-\u0011he[", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124203)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396195), (char) (2089396200 ^ jhjjhjj.qqqqq0071q0071()));
                int i2 = q0071q0071q007100710071;
                if ((i2 * (qq00710071q007100710071 + i2)) % q007100710071q007100710071 != 0) {
                    q0071q0071q007100710071 = 22;
                    qq00710071q007100710071 = qqqq0071007100710071();
                }
                strArr[0] = strQq0071q0071qq0071;
                builderM = APKKiller$.ExternalSyntheticApiModelOutline0.m$1(builderM, strArr);
            }
            keyPairGenerator.initialize(builderM.build());
            return keyPairGenerator.generateKeyPair();
        } catch (InvalidAlgorithmParameterException e2) {
            e = e2;
            nnnnnen.y0079y00790079y0079(llll006C006C006C, vvwwwvw.qqqq0071qq0071("Hgu/}*n~ro\u0004u1]x\u000eew\u0001\u000b9\u0016\u0019", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124021)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039552)), e.toString());
            return null;
        } catch (NoSuchAlgorithmException e3) {
            nnnnnen.nennnen.y0079yy00790079y(llll006C006C006C, vvwwwvw.qqqq0071qq0071("]|\u000bD\u0013?\u0004\u0014\b\u0005\u0019\u000bFr\u000e#z\r\u0016 N+.", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039693), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266921))), e3.toString());
            return null;
        } catch (NoSuchProviderException e4) {
            e = e4;
            nnnnnen.y0079y00790079y0079(llll006C006C006C, vvwwwvw.qqqq0071qq0071("Hgu/}*n~ro\u0004u1]x\u000eew\u0001\u000b9\u0016\u0019", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124021)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039552)), e.toString());
            return null;
        } catch (Throwable th) {
            String str4 = llll006C006C006C;
            String strQqqq0071qq0071 = vvwwwvw.qqqq0071qq0071("P4U0(\u00101+X\u0003\u0016'\u0010G\tz\u0017\u001e}\u0003kKw~C1\b]+Wl_\"\nF\u0018`NN\u0013\u0012Ev", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396181), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039554));
            String[] strArr2 = new String[1];
            int i3 = q0071q0071q007100710071;
            if (((qq00710071q007100710071 + i3) * i3) % q007100710071q007100710071 != q0071qq0071007100710071()) {
                q0071q0071q007100710071 = 2;
                qq00710071q007100710071 = qqqq0071007100710071();
            }
            strArr2[0] = th.toString();
            nnnnnen.y0079yy0079y0079(str4, strQqqq0071qq0071, strArr2);
            return null;
        }
    }

    public static boolean k006Bk006Bk006Bkk(@Nullable PrivateKey privateKey, String str) {
        int i2 = q0071q0071q007100710071;
        int i3 = qq00710071q007100710071;
        int i4 = q007100710071q007100710071;
        if (((i2 + i3) * i2) % i4 != qq007100710071007100710071) {
            if ((i2 * (i3 + i2)) % i4 != 0) {
                q0071q0071q007100710071 = qqqq0071007100710071();
                qq007100710071007100710071 = 70;
            }
            q0071q0071q007100710071 = qqqq0071007100710071();
            qq007100710071007100710071 = 96;
        }
        KeyInfo keyInfoKkk006Bk006Bkk = kkk006Bk006Bkk(privateKey, str);
        if (keyInfoKkk006Bk006Bkk != null) {
            return APKKiller$.ExternalSyntheticApiModelOutline0.m(keyInfoKkk006Bk006Bkk) == 1;
        }
        nnnnnen.nennnen.y0079007900790079yy(llll006C006C006C, vvwwwvw.qq0071q0071qq0071("e\u0005\u0013L\u001bG\f\u0012\u0010\u000f\u0018M\u001a\u0015*Q\"&\u001e\u001d &dY-!.3(2&&b'1':;.=j-?3n>@Fr5K7@D:<GA\u000b", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124181)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135123979)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396205)));
        return true;
    }

    public static boolean kk006B006Bk006Bkk(@Nullable PrivateKey privateKey, String str) {
        while (true) {
            try {
                int[] iArr = new int[-1];
            } catch (Exception unused) {
                q0071q0071q007100710071 = qqqq0071007100710071();
                while (true) {
                    try {
                        int[] iArr2 = new int[-1];
                    } catch (Exception unused2) {
                        q0071q0071q007100710071 = qqqq0071007100710071();
                        if (((qqqq0071007100710071() + qq00710071q007100710071) * qqqq0071007100710071()) % q007100710071q007100710071 != qq007100710071007100710071) {
                            q0071q0071q007100710071 = 55;
                            qq007100710071007100710071 = qqqq0071007100710071();
                        }
                        try {
                            throw null;
                        } catch (Exception unused3) {
                            q0071q0071q007100710071 = 21;
                            KeyInfo keyInfoKkk006Bk006Bkk = kkk006Bk006Bkk(privateKey, str);
                            if (keyInfoKkk006Bk006Bkk == null) {
                                nnnnnen.nennnen.y0079007900790079yy(llll006C006C006C, vvwwwvw.qq0071q0071qq0071(">\u001f5\\e?8\u0003OF}l\u007fRB\u0019\\|U>=\u0016\u0013p` \\DR-\u0011\u0005\u0007\u0002Nkm~\u001cTRJeQ0{\u001742\u001b[lZ\b3\u0004=", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124209)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124186)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266928))));
                                return false;
                            }
                            boolean zM = APKKiller$.ExternalSyntheticApiModelOutline0.m(keyInfoKkk006Bk006Bkk);
                            nnnnnen.nennnen.y0079007900790079yy(llll006C006C006C, vvwwwvw.qqqq0071qq0071("\u00193E8L7I=x<<?HCC\u007f", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124066)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396203)) + zM);
                            return zM;
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static KeyInfo kkk006Bk006Bkk(@Nullable PrivateKey privateKey, String str) {
        int i2;
        if (ydyddyy.yyydydy.c0063c0063ccc() && ydyddyy.yddddyy.yyyyydy.uuu007500750075u >= 23 && privateKey != null) {
            try {
                return APKKiller$.ExternalSyntheticApiModelOutline0.m(KeyFactory.getInstance(privateKey.getAlgorithm(), str).getKeySpec(privateKey, APKKiller$.ExternalSyntheticApiModelOutline0.m()));
            } catch (NoSuchAlgorithmException e2) {
                nnnnnen.nennnen.y0079yy00790079y(llll006C006C006C, vvwwwvw.qq0071q0071qq0071("=\\j$r\u001flpcg$ynl(To\u0005_\u0002}\u0002u1\u000e\u0011", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396157), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124071)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266923))), e2.toString());
            } catch (NoSuchProviderException e3) {
                e = e3;
                nnnnnen.y0079y00790079y0079(llll006C006C006C, vvwwwvw.qqqq0071qq0071("n\f\u0018O\u001cF\t\u0017\t\u0004\u0016\u0006?i\u0003\u0016k{\u0003\u000b7\u0012\u0013", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266752)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124020))), e.toString());
                i2 = q0071q0071q007100710071;
                if (((qq00710071q007100710071 + i2) * i2) % q007100710071q007100710071 != qq007100710071007100710071) {
                    q0071q0071q007100710071 = 66;
                    qq007100710071007100710071 = qqqq0071007100710071();
                }
                return null;
            } catch (InvalidKeySpecException e4) {
                e = e4;
                nnnnnen.y0079y00790079y0079(llll006C006C006C, vvwwwvw.qqqq0071qq0071("n\f\u0018O\u001cF\t\u0017\t\u0004\u0016\u0006?i\u0003\u0016k{\u0003\u000b7\u0012\u0013", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266752)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124020))), e.toString());
                i2 = q0071q0071q007100710071;
                if (((qq00710071q007100710071 + i2) * i2) % q007100710071q007100710071 != qq007100710071007100710071) {
                }
                return null;
            } catch (Throwable th) {
                nnnnnen.y0079yy0079y0079(llll006C006C006C, vvwwwvw.qq0071q0071qq0071("h&U+\u0013]Co\r(]k@\u000bGxy*TzBiVv\u001a?Vw\ncK{Pp\u001fAOs\u0016n\u000f\t.", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039643), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039648), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266925))), th.toString());
            }
        }
        return null;
    }

    public static int q0071qq0071007100710071() {
        return 0;
    }

    public static int qqqq0071007100710071() {
        return 15;
    }
}