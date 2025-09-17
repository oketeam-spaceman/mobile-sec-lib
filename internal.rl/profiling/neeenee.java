package com.threatmetrix.internal.rl.profiling;

import android.content.Context;
import android.security.KeyChain;
import android.security.KeyPairGeneratorSpec;
import com.threatmetrix.internal.rl.profiling.nnnnnen;
import com.threatmetrix.internal.rl.profiling.ydyddyy;
import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import javax.security.auth.x500.X500Principal;

/* loaded from: classes8.dex */
public class neeenee {
    private static boolean l006C006C006Cl006C006C = false;

    @Nullable
    private static String l006C006Cll006C006C = null;
    private static final String l006Cl006C006Cl006C;

    @Nullable
    public static PrivateKey l006Cl006Cl006C006C = null;
    private static final long l006Clll006C006C = 1656633600000L;
    private static boolean ll006C006Cl006C006C = false;
    public static long ll006Cll006C006C = 0;

    @Nullable
    private static PublicKey lll006Cl006C006C = null;
    private static final String lllll006C006C;
    public static int q0071007100710071q00710071 = 0;
    public static int q0071qqq007100710071 = 2;
    public static int qq007100710071q00710071 = 52;
    public static int qqqqq007100710071 = 1;
    private static final String ll006C006C006Cl006C = vvwwwvw.qqqq0071qq0071("}*\u001f,(!\u001b\u0001\u001a-\u0006& \"\u0014", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124049)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039556));
    private static final String l006C006C006C006Cl006C = vvwwwvw.qq0071q0071qq0071("Edhgi:\\^^h_aoQCK", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124165)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039801), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124017)));

    static {
        String strQqqq0071qq0071 = vvwwwvw.qqqq0071qq0071("|\u001d`v\"X9%I\u001e\u0012/X", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124037)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039554));
        int i2 = qq007100710071q00710071;
        int i3 = qqqqq007100710071;
        int i4 = (i2 + i3) * i2;
        int i5 = q0071qqq007100710071;
        if (i4 % i5 != q0071007100710071q00710071) {
            qq007100710071q00710071 = 18;
            q0071007100710071q00710071 = 46;
            if (((i3 + 18) * 18) % i5 != 46) {
                qq007100710071q00710071 = 85;
                q0071007100710071q00710071 = qq0071qq007100710071();
            }
        }
        lllll006C006C = strQqqq0071qq0071;
        l006Cl006C006Cl006C = nnnnnen.yy0079y0079y0079(neeenee.class);
        ll006Cll006C006C = 0L;
        l006C006Cll006C006C = null;
        lll006Cl006C006C = null;
        l006Cl006Cl006C006C = null;
        ll006C006Cl006C006C = false;
        l006C006C006Cl006C006C = false;
    }

    private neeenee() {
    }

    public static boolean isAvailable(@Nonnull Context context) {
        int i2 = qq007100710071q00710071;
        int iQ00710071qq007100710071 = i2 * (q00710071qq007100710071() + i2);
        int i3 = qq007100710071q00710071;
        int i4 = i3 * (qqqqq007100710071 + i3);
        int i5 = q0071qqq007100710071;
        if (i4 % i5 != 0) {
            qq007100710071q00710071 = 7;
            q0071007100710071q00710071 = 27;
        }
        if (iQ00710071qq007100710071 % i5 != 0) {
            qq007100710071q00710071 = 3;
            q0071007100710071q00710071 = 16;
        }
        if (ll006C006Cl006C006C) {
            return false;
        }
        return k006Bkkk006Bkk(context);
    }

    public static boolean k006B006B006B006Bkkk(@Nullable PrivateKey privateKey, String str) {
        if (ydyddyy.yyydydy.c0063c0063ccc()) {
            return nnnneee.k006Bk006Bk006Bkk(privateKey, str);
        }
        if (((qq007100710071q00710071 + q00710071qq007100710071()) * qq007100710071q00710071) % q0071qqq007100710071 == q0071007100710071q00710071) {
            return true;
        }
        qq007100710071q00710071 = qq0071qq007100710071();
        q0071007100710071q00710071 = 83;
        return true;
    }

    private static void k006Bk006B006Bkkk(KeyStore keyStore) throws KeyStoreException {
        if (keyStore == null) {
            return;
        }
        try {
            keyStore.deleteEntry(vvwwwvw.qqqq0071qq0071("g\u0005\u0007\u0004\u0004RrrpxmmyYIO", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135123990)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266923))));
        } catch (KeyStoreException e2) {
            String str = l006Cl006C006Cl006C;
            char cQqqqq0071q0071 = (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396176);
            int iQ00710071qq0071q0071 = jjhjhjj.q00710071qq0071q0071() ^ (-1135123992);
            int i2 = qq007100710071q00710071;
            if (((qqqqq007100710071 + i2) * i2) % q0071qqq007100710071 != q0071007100710071q00710071) {
                qq007100710071q00710071 = 28;
                q0071007100710071q00710071 = 76;
            }
            nnnnnen.nennnen.yyy0079y0079y(str, vvwwwvw.qq0071q0071qq0071("`}\nA\u000e8{{\u0002y\bwu0\u0004vr,zvm(rk~$itpm\u001fIbuNnhj\\\u0016pq", cQqqqq0071q0071, (char) iQ00710071qq0071q0071, (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039556)), e2.toString());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x016a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean k006Bkkk006Bkk(@Nonnull Context context) {
        if (!ydyddyy.yyydydy.cc00630063ccc()) {
            String str = l006Cl006C006Cl006C;
            int i2 = qq007100710071q00710071;
            if ((i2 * (qqqqq007100710071 + i2)) % q0071qqq007100710071 != 0) {
                qq007100710071q00710071 = qq0071qq007100710071();
                q0071007100710071q00710071 = 89;
            }
            char cQ00710071qq0071q0071 = (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124010));
            int i3 = qq007100710071q00710071;
            if (((qqqqq007100710071 + i3) * i3) % q0071qqq007100710071 != q0071007100710071q00710071) {
                qq007100710071q00710071 = qq0071qq007100710071();
                q0071007100710071q00710071 = qq0071qq007100710071();
            }
            nnnnnen.nennnen.y0079007900790079yy(str, vvwwwvw.qqqq0071qq0071("\u0011+=0D/A5p%GFDD>w\"\u001ezEP}MOU\u0002DZFOSIKVP", cQ00710071qq0071q0071, (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039560)));
            return false;
        }
        if (ll006C006Cl006C006C) {
            nnnnnen.nennnen.y0079007900790079yy(l006Cl006C006Cl006C, vvwwwvw.qq0071q0071qq0071("8dk_\\`v\u001esrjgg$yu'on~+tn\u0001s\br\u0005x4wwz\u0004~~;g\u0003\u0018o\u0002\u000b\u0015C\u0006\u0014\u000bG\u000f\u000b\u0014\u0018\u0012\u0012", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124195)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039773), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266923))));
            return false;
        }
        if (l006Cl006Cl006C006C != null && lll006Cl006C006C != null) {
            nnnnnen.nennnen.y0079007900790079yy(l006Cl006C006Cl006C, vvwwwvw.qq0071q0071qq0071("\u001aB5eN}\u0010#\u0018\u001dPx6eY\u0013jz\u0019P@:-\u0016S\u0015nu \u0007\u0002:ar", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266869)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124029)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266924))));
            return true;
        }
        try {
            KeyStore keyStore = KeyStore.getInstance(vvwwwvw.qq0071q0071qq0071("-YN[WPJ0I\\5UOQC", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266943)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124020)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266922))));
            Key key = null;
            keyStore.load(null);
            Key key2 = keyStore.getKey(vvwwwvw.qq0071q0071qq0071("#U\b7lk\u001eS\u0002<ev5Ij#", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039729), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124125)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039553)), null);
            if (key2 instanceof PrivateKey) {
                int i4 = qq007100710071q00710071;
                if (((qqqqq007100710071 + i4) * i4) % q0071qqq007100710071 != q0071007100710071q00710071) {
                    qq007100710071q00710071 = 46;
                    q0071007100710071q00710071 = qq0071qq007100710071();
                }
                if (k006B006B006B006Bkkk((PrivateKey) key2, vvwwwvw.qqqq0071qq0071("\u001eLCRPKG/J_:\\X\\P", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396004), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124025))))) {
                    key = key2;
                } else {
                    nnnnnen.nennnen.y00790079yy0079y(l006Cl006C006Cl006C, vvwwwvw.qq0071q0071qq0071("s\r E\u000e\u0017B\u0010\u0010\u0014>\u0005\u0002\n\u007f\fy\f{y@3vv|t\u0003r,t~)iuj%khpfr`rb`\u001b[\u0019f\\m\u0015caW", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266726)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124036)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124020))));
                    l006C006C006Cl006C006C = true;
                    k006Bk006B006Bkkk(keyStore);
                }
            }
            if (key instanceof PrivateKey) {
                String str2 = l006Cl006C006Cl006C;
                nnnnnen.nennnen.y0079007900790079yy(str2, vvwwwvw.qq0071q0071qq0071("r\u001f&\u001a\u0017\u001b1X\"\u001c2\"] _\f'<\u0014&/9g>=4:4mC82F", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089395971), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124112)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039559)));
                PrivateKey privateKey = (PrivateKey) key;
                if (!kkkkk006Bkk(privateKey, vvwwwvw.qqqq0071qq0071("\u0015A6C?82\u00181D\u001d=79+", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124008)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396201)))) {
                    nnnnnen.nennnen.y0079007900790079yy(str2, vvwwwvw.qq0071q0071qq0071("<QO\u000bWRg\u000fY_\u0012g\\Z\u0016B]rMokoc\u001fit\"qsy&oi{n\u0003m\u007fs/rru~yy", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039558), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396019), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396205)));
                    ll006C006Cl006C006C = true;
                    return false;
                }
                lll006Cl006C006C = keyStore.getCertificate(vvwwwvw.qq0071q0071qq0071("\u000b\t\u001b\u0015hB'w~Pfl\u0010G, ", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039732), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266768)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396200))).getPublicKey();
                l006Cl006Cl006C006C = privateKey;
            } else {
                String str3 = l006Cl006C006Cl006C;
                nnnnnen.nennnen.y0079007900790079yy(str3, vvwwwvw.qqqq0071qq0071("!OA<NBF>u6sA7Ho\u001a3F\u001c,3;", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396045), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124020))));
                KeyPair keyPairKk006B006B006Bkkk = kk006B006B006Bkkk(vvwwwvw.qq0071q0071qq0071("\u0010]", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124201)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396072), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124019))), context, vvwwwvw.qqqq0071qq0071("\u0013A8GE@<$?T/QMQE", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266749)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039558)), vvwwwvw.qqqq0071qq0071("\u001d:<99\b((&.##/\u000f~\u0005", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396187), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039555)));
                if (keyPairKk006B006B006Bkkk == null || !kkkkk006Bkk(keyPairKk006B006B006Bkkk.getPrivate(), vvwwwvw.qqqq0071qq0071("\u001aF;HD=7\u001d6I\"B<>0", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266880)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396201)))) {
                    nnnnnen.nennnen.y0079007900790079yy(str3, vvwwwvw.qqqq0071qq0071("\u001e=K\u0005S\u007fDTHEYK\u0007I\t5Pe=OXb\u0011i\\h]\u0016<deckpfa\u001fCvtyi%gsox|t\u0001u{/\u007f\u00042|\t5\u007f\u000b8\b\n\u0010<\u0006\u007f\u0012\u0005\u0019\u0004\u0016\nE\t\t\f\u0015\u0010\u0010XM#\"*\u001b!\u001bT\b\nx", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124016)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396197)));
                    keyPairKk006B006B006Bkkk = kk006B006B006Bkkk(vvwwwvw.qq0071q0071qq0071("o8&", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039580), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039807), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039558)), context, vvwwwvw.qqqq0071qq0071("\u0007\u0005\r6c\u0019cB\u0006I!d\u0015\"p", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124214)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266925))), vvwwwvw.qqqq0071qq0071("c\u0001\u0003\u007f\u007fNnnltiiuUEK", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396124), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396206)));
                    if (keyPairKk006B006B006Bkkk != null) {
                        if (!kkkkk006Bkk(keyPairKk006B006B006Bkkk.getPrivate(), vvwwwvw.qq0071q0071qq0071("8yNN~T\nov*p\u007fV&\"", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039621), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266782)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124019))))) {
                        }
                    }
                    nnnnnen.nennnen.y0079007900790079yy(str3, vvwwwvw.qq0071q0071qq0071("rz3$ `M]hGx\u0001Aab\t!?&2\u0012W>T<\u0005[\u000evL\u0007\u00013\u000bL`8{`qP[@\u001cG\u0018z\u0012BAzRI.\u000b1IS&0vD)\u0018\b\r\u0001\u001bN3\u001cq:", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039727), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039702), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396200)));
                    ll006C006Cl006C006C = true;
                    return false;
                }
                l006Cl006Cl006C006C = keyPairKk006B006B006Bkkk.getPrivate();
                int i5 = qq007100710071q00710071;
                if ((i5 * (qqqqq007100710071 + i5)) % q0071qqq007100710071 != 0) {
                    qq007100710071q00710071 = 96;
                    q0071007100710071q00710071 = qq0071qq007100710071();
                }
                lll006Cl006C006C = keyPairKk006B006B006Bkkk.getPublic();
            }
            if (l006Cl006Cl006C006C == null) {
                return false;
            }
            ll006Cll006C006C = Math.min(keyStore.getCreationDate(vvwwwvw.qqqq0071qq0071("\u0011.0--{\u001c\u001c\u001a\"\u0017\u0017#\u0003rx", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124212)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124020)))).getTime(), l006Clll006C006C);
            l006C006Cll006C006C = vvwwwvw.qqqq0071qq0071("68755/\u0003", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039700), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396197)).concat(vvwwwvw.qqqq0071qq0071("]Z", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124135)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124023))).equalsIgnoreCase(l006Cl006Cl006C006C.getAlgorithm()) ? vvwwwvw.qq0071q0071qq0071("x\u0012mQ\\", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124003)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089395974), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039557)) : l006Cl006Cl006C006C.getAlgorithm()).toLowerCase(Locale.US);
            return true;
        } catch (IOException e2) {
            e = e2;
            nnnnnen.y0079y00790079y0079(l006Cl006C006Cl006C, vvwwwvw.qq0071q0071qq0071("t\"C\u0010q(h\u007f\u0006\u0015c04A\fNX|f .=$rbo", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266722)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039666), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039553)), e.toString());
            return false;
        } catch (KeyStoreException e3) {
            e = e3;
            nnnnnen.y0079y00790079y0079(l006Cl006C006Cl006C, vvwwwvw.qq0071q0071qq0071("\u001c\tlSb-@wG1J\u0004=\u0019-y>xj)\u0019|:V\u007f\u0002\u0018QCn_S\ffz", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124199)), (char) (1602039580 ^ jhhjhjj.qq00710071q0071q0071()), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039557)), e.toString());
            return false;
        } catch (NoSuchAlgorithmException e4) {
            e = e4;
            nnnnnen.y0079y00790079y0079(l006Cl006C006Cl006C, vvwwwvw.qq0071q0071qq0071("\u001c\tlSb-@wG1J\u0004=\u0019-y>xj)\u0019|:V\u007f\u0002\u0018QCn_S\ffz", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124199)), (char) (1602039580 ^ jhhjhjj.qq00710071q0071q0071()), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039557)), e.toString());
            return false;
        } catch (UnrecoverableEntryException e5) {
            nnnnnen.y0079y00790079y0079(l006Cl006C006Cl006C, vvwwwvw.qq0071q0071qq0071("hHg9=.tpn\u001czXP\foS\\>\u0012r\u000f1\b\u0004an\u0014h'\t", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039709), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396127), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266921))), e5.toString());
            return false;
        } catch (CertificateException e6) {
            e = e6;
            nnnnnen.y0079y00790079y0079(l006Cl006C006Cl006C, vvwwwvw.qq0071q0071qq0071("t\"C\u0010q(h\u007f\u0006\u0015c04A\fNX|f .=$rbo", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266722)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039666), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039553)), e.toString());
            return false;
        } catch (Throwable th) {
            nnnnnen.y0079yy0079y0079(l006Cl006C006Cl006C, vvwwwvw.qq0071q0071qq0071("~h~9\fx\u000b2A\f<Qm<c\u000ej\nA\u000e\\&\u00125xx\u0002q%O\u0016NwQ\u0002\u0014R&\u001b`F\f\u000b\u00054\u001f", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039739), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039579), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266921))), th.toString());
            return false;
        }
    }

    public static KeyPair kk006B006B006Bkkk(@Nonnull String str, @Nonnull Context context, String str2, String str3) {
        if (!KeyChain.isKeyAlgorithmSupported(str)) {
            return null;
        }
        try {
        } catch (InvalidAlgorithmParameterException e2) {
            e = e2;
            nnnnnen.y0079y00790079y0079(l006Cl006C006Cl006C, vvwwwvw.qqqq0071qq0071("#\u000f }]^sd\u001b8CXb\u0012\u001aU\u0002\u000bLk\\u\f", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396067), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396207)), e.toString());
        } catch (NoSuchAlgorithmException e3) {
            String str4 = l006Cl006C006Cl006C;
            String strQqqq0071qq0071 = vvwwwvw.qqqq0071qq0071("T ]<,\f)3L\u000b\"+\u0010Co 3X\u000b*o#v", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039735), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266928)));
            String string = e3.toString();
            int i2 = qq007100710071q00710071;
            if ((i2 * (q00710071qq007100710071() + i2)) % q0071qqq007100710071 != 0) {
                qq007100710071q00710071 = qq0071qq007100710071();
                q0071007100710071q00710071 = qq0071qq007100710071();
            }
            nnnnnen.nennnen.y0079yy00790079y(str4, strQqqq0071qq0071, string);
        } catch (NoSuchProviderException e4) {
            e = e4;
            nnnnnen.y0079y00790079y0079(l006Cl006C006Cl006C, vvwwwvw.qqqq0071qq0071("#\u000f }]^sd\u001b8CXb\u0012\u001aU\u0002\u000bLk\\u\f", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396067), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396207)), e.toString());
        } catch (Throwable th) {
            nnnnnen.y0079yy0079y0079(l006Cl006C006Cl006C, vvwwwvw.qq0071q0071qq0071("\u0005\".e2\\\u001f-\u001f\u001a,\u001cU\u007f\u0019,\u0002\u0012\u0019!MLS\u001d\u001f\u0017\u001c\u0010\u0013\nC\b\u001a\u0004\u0005\u000f\u0012\u0006\u000b\tB8\u0013\u0014", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135123984)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124146)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396204)), th.toString());
        }
        if (ydyddyy.yyydydy.c0063c0063ccc()) {
            return nnnneee.k006B006Bkk006Bkk(str, str2, str3);
        }
        if (ydyddyy.yddddyy.yyyyydy.uuu007500750075u < ydyddyy.yddddyy.ydyyydy.u0075u00750075u0075 && ydyddyy.yyydydy.ccc0063ccc()) {
            Calendar calendar = Calendar.getInstance();
            Calendar calendar2 = Calendar.getInstance();
            calendar2.add(1, 99);
            KeyPairGeneratorSpec.Builder serialNumber = new KeyPairGeneratorSpec.Builder(context).setAlias(str3).setSubject(new X500Principal(vvwwwvw.qqqq0071qq0071("\t\u0013\u0001\u00174633\u0002\"\" (\u001d\u001d)\tx~R\u0001m\u0004\u0017 \u0012\r\u001fv\u000e\u001c\u0019\u000f\u001d", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039657), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396202)))).setSerialNumber(BigInteger.TEN);
            Date time = calendar.getTime();
            if (((qq0071qq007100710071() + qqqqq007100710071) * qq0071qq007100710071()) % q0071qqq007100710071 != q0071007100710071q00710071) {
                qq007100710071q00710071 = qq0071qq007100710071();
                q0071007100710071q00710071 = 91;
            }
            KeyPairGeneratorSpec.Builder keyType = serialNumber.setStartDate(time).setEndDate(calendar2.getTime()).setKeyType(str);
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(str, str2);
            keyPairGenerator.initialize(keyType.build());
            return keyPairGenerator.generateKeyPair();
        }
        return null;
    }

    @Nullable
    private static byte[] kk006Bkk006Bkk(@Nonnull String str) {
        String strQqqq0071qq0071;
        try {
            if (!ydyddyy.yyydydy.c00630063cccc()) {
                nnnnnen.nennnen.y0079007900790079yy(l006Cl006C006Cl006C, vvwwwvw.qq0071q0071qq0071("@fw,}5\r~\u0001\u0014UE\u001c\u001b++#8/*i9F7MYOY\nWl[\u001atyz*w\u0011w\u0004\u0013\f\t\u0017\u001ch", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089395991), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266707)), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124023))));
                return null;
            }
            if (l006Cl006Cl006C006C == null) {
                KeyStore keyStore = KeyStore.getInstance(vvwwwvw.qqqq0071qq0071("(TIVRKE+DW0PJL>", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039773), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124024))));
                keyStore.load(null);
                KeyStore.Entry entry = keyStore.getEntry(vvwwwvw.qq0071q0071qq0071("5RTQQ @@>F;;G'\u0017\u001d", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396160), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266847)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266922))), null);
                int iQq0071qq007100710071 = qq0071qq007100710071();
                if ((iQq0071qq007100710071 * (qqqqq007100710071 + iQq0071qq007100710071)) % q0071qqq007100710071 != 0) {
                    qq007100710071q00710071 = 70;
                    q0071007100710071q00710071 = 9;
                }
                if (!(entry instanceof KeyStore.PrivateKeyEntry)) {
                    return null;
                }
                l006Cl006Cl006C006C = ((KeyStore.PrivateKeyEntry) entry).getPrivateKey();
            }
            if (vvwwwvw.qqqq0071qq0071("'$", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396210), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124026))).equalsIgnoreCase(l006Cl006Cl006C006C.getAlgorithm())) {
                int iQ00710071qq0071q0071 = jjhjhjj.q00710071qq0071q0071() ^ (-1135124037);
                int i2 = qq007100710071q00710071;
                if (((qqqqq007100710071 + i2) * i2) % q0071qqq007100710071 != q0071007100710071q00710071) {
                    qq007100710071q00710071 = qq0071qq007100710071();
                    q0071007100710071q00710071 = 29;
                }
                strQqqq0071qq0071 = vvwwwvw.qq0071q0071qq0071("It\n3H\u0002_\b7CZp&Mu", (char) iQ00710071qq0071q0071, (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124073)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266924)));
            } else {
                strQqqq0071qq0071 = vvwwwvw.qqqq0071qq0071("oe_QUW\u001a\r\u0019\u000exzi", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039772), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266918)));
            }
            Signature signature = Signature.getInstance(strQqqq0071qq0071);
            signature.initSign(l006Cl006Cl006C006C);
            signature.update(str.getBytes());
            return signature.sign();
        } catch (IOException e2) {
            e = e2;
            nnnnnen.y0079y00790079y0079(l006Cl006C006Cl006C, vvwwwvw.qq0071q0071qq0071("\tN\npmOUy'T4;^\u0012zr'S\u00075\u000f!U", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124214)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396163), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396203)), e.toString());
            return null;
        } catch (InvalidKeyException e3) {
            e = e3;
            nnnnnen.y0079y00790079y0079(l006Cl006C006Cl006C, vvwwwvw.qq0071q0071qq0071("\tN\npmOUy'T4;^\u0012zr'S\u00075\u000f!U", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124214)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396163), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396203)), e.toString());
            return null;
        } catch (KeyStoreException e4) {
            e = e4;
            nnnnnen.y0079y00790079y0079(l006Cl006C006Cl006C, vvwwwvw.qq0071q0071qq0071("\tN\npmOUy'T4;^\u0012zr'S\u00075\u000f!U", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124214)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396163), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396203)), e.toString());
            return null;
        } catch (NoSuchAlgorithmException e5) {
            e = e5;
            nnnnnen.y0079y00790079y0079(l006Cl006C006Cl006C, vvwwwvw.qq0071q0071qq0071("\tN\npmOUy'T4;^\u0012zr'S\u00075\u000f!U", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124214)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396163), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396203)), e.toString());
            return null;
        } catch (SignatureException e6) {
            e = e6;
            nnnnnen.y0079y00790079y0079(l006Cl006C006Cl006C, vvwwwvw.qq0071q0071qq0071("\tN\npmOUy'T4;^\u0012zr'S\u00075\u000f!U", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124214)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396163), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396203)), e.toString());
            return null;
        } catch (UnrecoverableEntryException e7) {
            e = e7;
            nnnnnen.y0079y00790079y0079(l006Cl006C006Cl006C, vvwwwvw.qq0071q0071qq0071("\tN\npmOUy'T4;^\u0012zr'S\u00075\u000f!U", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124214)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396163), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396203)), e.toString());
            return null;
        } catch (CertificateException e8) {
            e = e8;
            nnnnnen.y0079y00790079y0079(l006Cl006C006Cl006C, vvwwwvw.qq0071q0071qq0071("\tN\npmOUy'T4;^\u0012zr'S\u00075\u000f!U", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124214)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396163), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396203)), e.toString());
            return null;
        } catch (Throwable th) {
            nnnnnen.y0079yy0079y0079(l006Cl006C006Cl006C, vvwwwvw.qqqq0071qq0071(",KY\u0013a\u000ebYX`\u0013h][\u0017agjpp\u001d&quovlqj&l\u0001lo{\u0001v}}91\u000e\u0011", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124093)), (char) ((-989266918) ^ jjjjhjj.q0071q00710071qq0071())), th.toString());
            return null;
        }
    }

    public static nneenee kkk006B006Bkkk(@Nonnull String str, @Nullable ydydyyd ydydyydVar, @Nonnull String str2) {
        String strQq0071q0071qq0071;
        String strQq0071q0071qq00712;
        nneenee nneeneeVar = new nneenee();
        if (ydydyydVar == null || nenenee.rr00720072r00720072(str)) {
            nneeneeVar.llll006Cl006C = vvwwwvw.qq0071q0071qq0071("\u000f\u00129\u001b*]v\u0012{G$\u0011\u0018?4YO\u0018T|/<sKj\\", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124117)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266871)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266921)));
            return nneeneeVar;
        }
        if (ll006C006Cl006C006C || !k006Bkkk006Bkk(ydydyydVar.h0068h00680068h0068)) {
            nnnnnen.nennnen.y0079007900790079yy(l006Cl006C006Cl006C, vvwwwvw.qqqq0071qq0071("]z\u0007>\u000b5w\u0006wr\u0005t.<,}o}zpk{i#MfyO_fn\u001b`kgd\u0016@YlEe_aS", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396007), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039559)));
            nneeneeVar.llll006Cl006C = vvwwwvw.qqqq0071qq0071("6.B3A*>0%81+!'%,JBD>NH;B;C=I3E92YRi_KR^", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396190), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124026)));
            return nneeneeVar;
        }
        if (l006Cl006Cl006C006C == null || lll006Cl006C006C == null || l006C006Cll006C006C == null) {
            nnnnnen.nennnen.y0079007900790079yy(l006Cl006C006Cl006C, vvwwwvw.qqqq0071qq0071("<`LUQJ\u0006\u0014\u00043TJV@RB{&?Rw@ItBH>=}", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396069), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124021))));
            nneeneeVar.llll006Cl006C = vvwwwvw.qqqq0071qq0071("\u000bK.\t\u0014*G\u0013W\u0010\u0004\u001dfjg\u000eMR\u0018\u000b@)1I", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124189)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396207));
            return nneeneeVar;
        }
        String strR0072r00720072r0072 = nenenee.r0072r00720072r0072(10);
        String strConcat = strR0072r00720072r0072.concat(str).concat(String.valueOf(ll006Cll006C006C)).concat(l006C006Cll006C006C).concat(str2);
        byte[] bArrKk006Bkk006Bkk = kk006Bkk006Bkk(strConcat);
        if (bArrKk006Bkk006Bkk != null) {
            String strR007200720072rr0072 = nenenee.r007200720072rr0072(bArrKk006Bkk006Bkk);
            nnnnnen.nennnen.y0079007900790079yy(l006Cl006C006Cl006C, vvwwwvw.qqqq0071qq0071("Ypowoo,", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039555), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396197)) + strConcat + vvwwwvw.qqqq0071qq0071("y-APSKT\u0001KV\u0004", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396020), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266926))) + strR007200720072rr0072);
            nneeneeVar.ll006C006Cll006C = strR007200720072rr0072;
            nneeneeVar.l006C006C006Cll006C = nenenee.k006B006B006Bkkkk(strR0072r00720072r0072);
            nneeneeVar.ll006Cl006Cl006C = nenenee.k006B006B006Bkkkk(String.valueOf(ll006Cll006C006C));
            nneeneeVar.l006Cll006Cl006C = nenenee.k006B006B006Bkkkk(l006C006Cll006C006C);
            byte[] encoded = lll006Cl006C006C.getEncoded();
            int i2 = qq007100710071q00710071;
            if (((qqqqq007100710071 + i2) * i2) % q0071qqq007100710071 != q0071007100710071q00710071) {
                qq007100710071q00710071 = qq0071qq007100710071();
                q0071007100710071q00710071 = qq0071qq007100710071();
            }
            nneeneeVar.l006C006Cl006Cl006C = nenenee.r007200720072rr0072(encoded);
            if (l006C006C006Cl006C006C) {
                strQq0071q0071qq00712 = vvwwwvw.qq0071q0071qq0071("GFJ;", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266863)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266941)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396205));
                int i3 = qq007100710071q00710071;
                if (((qqqqq007100710071 + i3) * i3) % q0071qqq007100710071 != q0071007100710071q00710071) {
                    qq007100710071q00710071 = qq0071qq007100710071();
                    q0071007100710071q00710071 = 98;
                }
            } else {
                strQq0071q0071qq00712 = "";
            }
            nneeneeVar.lll006C006Cl006C = strQq0071q0071qq00712;
            strQq0071q0071qq0071 = null;
        } else {
            strQq0071q0071qq0071 = vvwwwvw.qq0071q0071qq0071("0(8);$4&\u001f2'!\u001b)/%$\u0016)\u001e\u001b!\u0013%%!\u0013", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039804), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396181), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396201));
        }
        nneeneeVar.llll006Cl006C = strQq0071q0071qq0071;
        return nneeneeVar;
    }

    public static boolean kkkkk006Bkk(@Nullable PrivateKey privateKey, String str) {
        if (privateKey == null) {
            int i2 = qq007100710071q00710071;
            if ((i2 * (qqqqq007100710071 + i2)) % qqq0071q007100710071() != 0) {
                qq007100710071q00710071 = 76;
                q0071007100710071q00710071 = 75;
            }
            return false;
        }
        try {
        } catch (Throwable th) {
            nnnnnen.y0079yy0079y0079(l006Cl006C006Cl006C, vvwwwvw.qq0071q0071qq0071("&ES\r[\bLRPOX\u000eZUj\u0012cfdf\\jmc`o\u001d&quovlqj&l\u0001lo{\u0001v}}91\u000e\u0011", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266735)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396082), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124017))), th.toString());
        }
        if (ydyddyy.yyydydy.c0063c0063ccc()) {
            return nnnneee.kk006B006Bk006Bkk(privateKey, str);
        }
        if (ydyddyy.yddddyy.yyyyydy.uuu007500750075u < ydyddyy.yddddyy.ydyyydy.u0075u00750075u0075 && ydyddyy.yyydydy.ccc0063ccc()) {
            return KeyChain.isBoundKeyAlgorithm(privateKey.getAlgorithm());
        }
        return false;
    }

    public static int q00710071qq007100710071() {
        return 1;
    }

    public static int qq0071qq007100710071() {
        return 33;
    }

    public static int qqq0071q007100710071() {
        return 2;
    }
}