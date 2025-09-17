package com.threatmetrix.internal.rl.tmxprofilingconnections;

import com.threatmetrix.TrustDefender.RL.TMXProfilingConnectionsInterface;
import com.threatmetrix.internal.rl.tmxprofilingconnections.pggpppp;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.security.cert.CRLException;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertStoreException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLPeerUnverifiedException;

/* loaded from: classes8.dex */
public class ppggppp {
    public static int j006A006A006Aj006Aj = 2;
    public static int j006Aj006Aj006Aj = 0;
    public static int jj006A006Aj006Aj = 1;
    public static int jjj006Aj006Aj = 59;
    private static final boolean s0073007300730073s0073;
    public static final int s0073s00730073s0073 = 64;
    private static final String ss007300730073s0073 = pggpppp.b0062b006200620062b(ppggppp.class);

    @Nullable
    private byte[][] s0073s0073s00730073;
    private final int s0073sss00730073;
    private final pgggppp ss0073ss00730073;

    @Nullable
    private byte[][] sss0073s00730073;

    @Nonnull
    private final Map<String, String> s00730073ss00730073 = new HashMap();
    private final TMXProfilingConnectionsInterface.TMXHttpResponseCode sssss00730073 = new TMXProfilingConnectionsInterface.TMXHttpResponseCode(-2);
    private URL ss00730073s00730073 = null;
    private HttpsURLConnection s007300730073s00730073 = null;

    static {
        int i2 = jjj006Aj006Aj;
        if (((jj006A006Aj006Aj + i2) * i2) % j006A006A006Aj006Aj != j006Aj006Aj006Aj) {
            jjj006Aj006Aj = jjjj006A006Aj();
            j006Aj006Aj006Aj = jjjj006A006Aj();
        }
        s0073007300730073s0073 = false;
    }

    public ppggppp(@Nullable byte[][] bArr, @Nullable byte[][] bArr2, int i2) {
        this.sss0073s00730073 = bArr;
        this.s0073s0073s00730073 = bArr2;
        this.s0073sss00730073 = i2;
        this.ss0073ss00730073 = s0073007300730073s0073 ? new pgggppp() : null;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0263 A[Catch: all -> 0x0337, TryCatch #9 {all -> 0x0337, blocks: (B:56:0x01fb, B:59:0x0208, B:80:0x023d, B:82:0x0263, B:84:0x02b2, B:83:0x0291, B:91:0x02c6, B:105:0x0310), top: B:137:0x01fb }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0291 A[Catch: all -> 0x0337, TryCatch #9 {all -> 0x0337, blocks: (B:56:0x01fb, B:59:0x0208, B:80:0x023d, B:82:0x0263, B:84:0x02b2, B:83:0x0291, B:91:0x02c6, B:105:0x0310), top: B:137:0x01fb }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private HttpsURLConnection b006200620062b00620062(String str, byte[] bArr, boolean z) throws Exception {
        String str2;
        List<Proxy> listSelect;
        Throwable th;
        HttpsURLConnection httpsURLConnection;
        IOException iOException;
        SSLPeerUnverifiedException sSLPeerUnverifiedException;
        SecurityException securityException;
        IllegalArgumentException illegalArgumentException;
        URLConnection uRLConnectionOpenConnection;
        try {
            try {
                if (pgpgppp.b00620062b0062b0062(str)) {
                    try {
                        str2 = str.startsWith(pppppgp.r0072r007200720072r("$]M,", (char) (pppggpp.r0072007200720072rr() ^ (-1750979910)), (char) (ppgpgpp.rrr00720072rr() ^ 1310322461))) ? str : pppppgp.r0072r007200720072r("\t\u0014\u0013\u000e\u0010UIH", (char) (pppggpp.r0072007200720072rr() ^ (-1750979897)), (char) (pggpgpp.rr007200720072rr() ^ (-658436427))) + str;
                    } catch (Exception e2) {
                        throw e2;
                    }
                }
                URL url = new URL(str2);
                ProxySelector proxySelector = ProxySelector.getDefault();
                boolean z2 = true;
                if (proxySelector == null) {
                    pggpppp.pppgppp.bbb0062bbb(ss007300730073s0073, pppppgp.r0072r007200720072r("u\u0016\u0016\u0010#\u0019 J\u001a\u001b\u0017\u001f\u001fD\r\u0016A\u000f\u0015\u000b\n", (char) (ppgpgpp.rrr00720072rr() ^ 1310322434), (char) (pppggpp.r0072007200720072rr() ^ (-1750979937))));
                    listSelect = new ArrayList<>(1);
                    listSelect.add(Proxy.NO_PROXY);
                } else {
                    listSelect = proxySelector.select(new URI(str2));
                }
                Exception exc = null;
                for (Proxy proxy : listSelect) {
                    try {
                        try {
                            uRLConnectionOpenConnection = url.openConnection(proxy);
                        } catch (SecurityException e3) {
                            securityException = e3;
                            httpsURLConnection = null;
                        } catch (SSLPeerUnverifiedException e4) {
                            sSLPeerUnverifiedException = e4;
                            httpsURLConnection = null;
                        } catch (IOException e5) {
                            iOException = e5;
                            httpsURLConnection = null;
                        } catch (Throwable th2) {
                            th = th2;
                            httpsURLConnection = null;
                            if (httpsURLConnection != null) {
                            }
                        }
                    } catch (IllegalArgumentException e6) {
                        e = e6;
                    }
                    if (uRLConnectionOpenConnection instanceof HttpsURLConnection) {
                        if (this.ss0073ss00730073 != null) {
                            int i2 = jjj006Aj006Aj;
                            if (((jj006A006Aj006Aj + i2) * i2) % j006A006A006Aj006Aj != j006Aj006Aj006Aj) {
                                jjj006Aj006Aj = jjjj006A006Aj();
                                j006Aj006Aj006Aj = 95;
                            }
                            ((HttpsURLConnection) uRLConnectionOpenConnection).setSSLSocketFactory(this.ss0073ss00730073);
                        }
                        httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
                        httpsURLConnection.setConnectTimeout(this.s0073sss00730073);
                        httpsURLConnection.setReadTimeout(this.s0073sss00730073);
                        httpsURLConnection.setInstanceFollowRedirects(z2);
                        httpsURLConnection.setUseCaches(false);
                        httpsURLConnection.setDoInput(z2);
                        for (Map.Entry<String, String> entry : this.s00730073ss00730073.entrySet()) {
                            httpsURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                        }
                        if (z) {
                            httpsURLConnection.setRequestMethod(pppppgp.r00720072007200720072r("u\u0016<^", (char) (pggpgpp.rr007200720072rr() ^ (-658436456)), (char) (ppgpgpp.rrr00720072rr() ^ 1310322680), (char) (pggpgpp.rr007200720072rr() ^ (-658436422))));
                            httpsURLConnection.setDoOutput(z2);
                            if (bArr != null) {
                                OutputStream outputStream = httpsURLConnection.getOutputStream();
                                outputStream.write(bArr);
                                outputStream.flush();
                                outputStream.close();
                            }
                        } else {
                            try {
                                httpsURLConnection.setRequestMethod(pppppgp.r00720072007200720072r("T}<", (char) (ppgpgpp.rrr00720072rr() ^ 1310322580), (char) (pggpgpp.rr007200720072rr() ^ (-658436599)), (char) (pppggpp.r0072007200720072rr() ^ (-1750979937))));
                                httpsURLConnection.setDoOutput(false);
                            } catch (IllegalArgumentException e7) {
                                e = e7;
                                illegalArgumentException = e;
                                httpsURLConnection = null;
                                String str3 = ss007300730073s0073;
                                StringBuilder sb = new StringBuilder();
                                sb.append(pppppgp.r0072r007200720072r("\u0019FFG?>PFMM\u007fGCLPZXL\"\t3YbNZXT\u0011becmo\u0017", (char) (pggpgpp.rr007200720072rr() ^ (-658436393)), (char) (ppgpgpp.rrr00720072rr() ^ 1310322456)));
                                if (proxy == null) {
                                }
                                sb.append(proxy == null ? pppppgp.r0072r007200720072r("u{si%", (char) (pgppgpp.rrrr0072rr() ^ 326610160), (char) (ppgpgpp.rrr00720072rr() ^ 1310322459)) + proxy.toString() : pppppgp.r00720072007200720072r("=@>HJq<GtDLDE\b", (char) (pgppgpp.rrrr0072rr() ^ 326609975), (char) (pgppgpp.rrrr0072rr() ^ 326610076), (char) (pgppgpp.rrrr0072rr() ^ 326610081)));
                                pggpppp.pppgppp.b0062b00620062bb(str3, sb.toString());
                                if (exc == null) {
                                }
                                if (httpsURLConnection != null) {
                                }
                                z2 = true;
                            }
                        }
                        httpsURLConnection.connect();
                        try {
                            try {
                                List<Certificate> listAsList = Arrays.asList(httpsURLConnection.getServerCertificates());
                                this.sssss00730073.setHttpResponseCode(bb0062bb00620062(listAsList != null, listAsList));
                            } catch (IOException e8) {
                                iOException = e8;
                                if (exc == null) {
                                    exc = iOException;
                                }
                                if (httpsURLConnection != null) {
                                    httpsURLConnection.disconnect();
                                }
                                z2 = true;
                            } catch (IllegalArgumentException e9) {
                                illegalArgumentException = e9;
                            } catch (SecurityException e10) {
                                securityException = e10;
                                pggpppp.pppgppp.b0062b00620062bb(ss007300730073s0073, pppppgp.r0072r007200720072r("})'&\u001c\u0019)\u001d\" P\u0016\u0010\u0017\u0019!\u001d\u000fbGj\u0015\u0013J\u0017A\t\u0001\u0015\u0003<\f\u007f\f\u0006\u0001\n\t}\u0003\u00011\u0005~.\u0003\u007fp*}ppy%tuqyy-", (char) (pggpgpp.rr007200720072rr() ^ (-658436385)), (char) (pgppgpp.rrrr0072rr() ^ 326610084)) + proxy.toString());
                                if (exc == null) {
                                    exc = securityException;
                                }
                                if (httpsURLConnection != null) {
                                    httpsURLConnection.disconnect();
                                }
                                z2 = true;
                            } catch (SSLPeerUnverifiedException e11) {
                                sSLPeerUnverifiedException = e11;
                                pggpppp.b00620062b00620062b(ss007300730073s0073, pppppgp.r0072r007200720072r("\u001e21=i>6=+7-)+&$", (char) (pgppgpp.rrrr0072rr() ^ 326610108), (char) (pppggpp.r0072007200720072rr() ^ (-1750979943))), sSLPeerUnverifiedException);
                                bb00620062006200620062(sSLPeerUnverifiedException);
                                if (httpsURLConnection == null) {
                                    return null;
                                }
                                httpsURLConnection.disconnect();
                                return null;
                            }
                            if (this.sssss00730073.getHttpResponseCode() == 200) {
                                return httpsURLConnection;
                            }
                            if (httpsURLConnection != null) {
                                httpsURLConnection.disconnect();
                            }
                            z2 = true;
                        } catch (Throwable th3) {
                            th = th3;
                            if (httpsURLConnection != null) {
                                throw th;
                            }
                            httpsURLConnection.disconnect();
                            throw th;
                        }
                    } else {
                        try {
                            String str4 = ss007300730073s0073;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(pppppgp.r00720072007200720072r("\f\td&\ra/B`D\u0017m@\u0015yF'}\u0002.\u000f\\%7", (char) (pgppgpp.rrrr0072rr() ^ 326610072), (char) (ppgpgpp.rrr00720072rr() ^ 1310322625), (char) (pppggpp.r0072007200720072rr() ^ (-1750979939))));
                            sb2.append(uRLConnectionOpenConnection.getClass().getName());
                            char cRrr00720072rr = (char) (ppgpgpp.rrr00720072rr() ^ 1310322523);
                            int iRrr00720072rr = ppgpgpp.rrr00720072rr() ^ 1310322457;
                            if (((jjj006Aj006Aj + j006A006Aj006A006Aj()) * jjj006Aj006Aj) % j006A006A006Aj006Aj != jj006A006A006A006Aj()) {
                                jjj006Aj006Aj = 71;
                                j006Aj006Aj006Aj = jjjj006A006Aj();
                            }
                            sb2.append(pppppgp.r0072r007200720072r("\u0019a^ddfX\u0012Zd\u001d", cRrr00720072rr, (char) iRrr00720072rr));
                            pggpppp.pppgppp.b0062b00620062bb(str4, sb2.toString());
                        } catch (IllegalArgumentException e12) {
                            illegalArgumentException = e12;
                            httpsURLConnection = null;
                        }
                    }
                    String str32 = ss007300730073s0073;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(pppppgp.r0072r007200720072r("\u0019FFG?>PFMM\u007fGCLPZXL\"\t3YbNZXT\u0011becmo\u0017", (char) (pggpgpp.rr007200720072rr() ^ (-658436393)), (char) (ppgpgpp.rrr00720072rr() ^ 1310322456)));
                    sb3.append(proxy == null ? pppppgp.r0072r007200720072r("u{si%", (char) (pgppgpp.rrrr0072rr() ^ 326610160), (char) (ppgpgpp.rrr00720072rr() ^ 1310322459)) + proxy.toString() : pppppgp.r00720072007200720072r("=@>HJq<GtDLDE\b", (char) (pgppgpp.rrrr0072rr() ^ 326609975), (char) (pgppgpp.rrrr0072rr() ^ 326610076), (char) (pgppgpp.rrrr0072rr() ^ 326610081)));
                    pggpppp.pppgppp.b0062b00620062bb(str32, sb3.toString());
                    if (exc == null) {
                        exc = illegalArgumentException;
                    }
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                    }
                    z2 = true;
                }
                if (exc == null) {
                    return null;
                }
                pggpppp.b00620062b00620062b(ss007300730073s0073, pppppgp.r00720072007200720072r("'DPOOS}@KIH>;KuICrD6=>B2k39<<f", (char) (pgppgpp.rrrr0072rr() ^ 326610139), (char) (pppggpp.r0072007200720072rr() ^ (-1750979846)), (char) (pgppgpp.rrrr0072rr() ^ 326610084)) + str, exc);
                bb00620062006200620062(exc);
                return null;
            } catch (SecurityException e13) {
                pggpppp.b00620062b00620062b(ss007300730073s0073, pppppgp.r00720072007200720072r("\\mj{wmw{!m`l^c`l\u0019\\\\d^YW\u0012RSRS`_", (char) (ppgpgpp.rrr00720072rr() ^ 1310322630), (char) (pggpgpp.rr007200720072rr() ^ (-658436438)), (char) (pgppgpp.rrrr0072rr() ^ 326610087)), e13);
                this.sssss00730073.setHttpResponseCode(-1);
                return null;
            } catch (MalformedURLException e14) {
                e = e14;
                pggpppp.b00620062b00620062b(ss007300730073s0073, pppppgp.r0072r007200720072r("\u001c@G1;71k \u001c\u0015", (char) (pggpgpp.rr007200720072rr() ^ (-658436591)), (char) (ppgpgpp.rrr00720072rr() ^ 1310322448)), e);
                this.sssss00730073.setHttpResponseCode(-1);
                return null;
            } catch (URISyntaxException e15) {
                e = e15;
                pggpppp.b00620062b00620062b(ss007300730073s0073, pppppgp.r0072r007200720072r("\u001c@G1;71k \u001c\u0015", (char) (pggpgpp.rr007200720072rr() ^ (-658436591)), (char) (ppgpgpp.rrr00720072rr() ^ 1310322448)), e);
                this.sssss00730073.setHttpResponseCode(-1);
                return null;
            }
        } catch (Exception e16) {
            throw e16;
        }
    }

    private int b00620062bb00620062(@Nonnull Certificate certificate) {
        byte[] bArrB0062b00620062b0062 = pgpgppp.b0062b00620062b0062(certificate.getPublicKey().getEncoded());
        int i2 = jjj006Aj006Aj;
        if ((i2 * (jj006A006Aj006Aj + i2)) % j006A006A006A006A006Aj() != 0) {
            jjj006Aj006Aj = jjjj006A006Aj();
            j006Aj006Aj006Aj = 10;
        }
        if (bArrB0062b00620062b0062 != null && b0062b0062b00620062(this.s0073s0073s00730073, bArrB0062b00620062b0062)) {
            return 200;
        }
        String str = ss007300730073s0073;
        StringBuilder sb = new StringBuilder();
        sb.append(pppppgp.r0072r007200720072r("^\u0003\ns}ys.}\u0002mvrk'qj}#jbsg*\u001ddjmm\u0018`i\u0015if[_W\u000f", (char) (ppgpgpp.rrr00720072rr() ^ 1310322477), (char) (pggpgpp.rr007200720072rr() ^ (-658436420))));
        sb.append(bArrB0062b00620062b0062 == null ? pppppgp.r0072r007200720072r("u}uv", (char) (ppgpgpp.rrr00720072rr() ^ 1310322511), (char) (pggpgpp.rr007200720072rr() ^ (-658436418))) : pgpgppp.b0062bb0062b0062(bArrB0062b00620062b0062));
        pggpppp.bb0062b00620062b(str, sb.toString());
        return -6;
    }

    private static boolean b0062b0062b00620062(byte[][] bArr, byte[] bArr2) {
        if (bArr2 != null && bArr != null && bArr.length != 0) {
            int length = bArr.length;
            int i2 = 0;
            while (i2 < length) {
                if (Arrays.equals(bArr2, bArr[i2])) {
                    return true;
                }
                i2++;
                int i3 = jjj006Aj006Aj;
                if ((i3 * (jj006A006Aj006Aj + i3)) % j006A006A006Aj006Aj != 0) {
                    jjj006Aj006Aj = 57;
                    j006Aj006Aj006Aj = 96;
                }
            }
        }
        return false;
    }

    private int b0062bbb00620062(@Nonnull Certificate certificate) throws Exception {
        String strB0062bb0062b0062;
        try {
            byte[] bArrB0062b00620062b0062 = pgpgppp.b0062b00620062b0062(certificate.getEncoded());
            if (bArrB0062b00620062b0062 != null && b0062b0062b00620062(this.sss0073s00730073, bArrB0062b00620062b0062)) {
                return 200;
            }
            String str = ss007300730073s0073;
            StringBuilder sb = new StringBuilder();
            sb.append(pppppgp.r00720072007200720072r("\u001dCL8DB>z?BPSIGKFEYK\u0013\bQY^`\rWb\u0010fe\\b\\\u0016", (char) (pggpgpp.rr007200720072rr() ^ (-658436488)), (char) (ppgpgpp.rrr00720072rr() ^ 1310322580), (char) (pggpgpp.rr007200720072rr() ^ (-658436423))));
            if (bArrB0062b00620062b0062 == null) {
                char cRrr00720072rr = (char) (ppgpgpp.rrr00720072rr() ^ 1310322609);
                int i2 = jjj006Aj006Aj;
                if (((jj006A006Aj006Aj + i2) * i2) % j006A006A006Aj006Aj != j006Aj006Aj006Aj) {
                    jjj006Aj006Aj = jjjj006A006Aj();
                    j006Aj006Aj006Aj = 14;
                }
                strB0062bb0062b0062 = pppppgp.r00720072007200720072r("U]UV", cRrr00720072rr, (char) (ppgpgpp.rrr00720072rr() ^ 1310322468), (char) (pppggpp.r0072007200720072rr() ^ (-1750979940)));
            } else {
                strB0062bb0062b0062 = pgpgppp.b0062bb0062b0062(bArrB0062b00620062b0062);
            }
            sb.append(strB0062bb0062b0062);
            pggpppp.bb0062b00620062b(str, sb.toString());
            return -6;
        } catch (CertificateEncodingException e2) {
            pggpppp.bbb006200620062b(ss007300730073s0073, pppppgp.r00720072007200720072r("e<H{HnDnzlhv\u001c\u001a\u001b#$\u0014\u0010\u000eG@R>wN\u0011", (char) (pppggpp.r0072007200720072rr() ^ (-1750980039)), (char) (pgppgpp.rrrr0072rr() ^ 326610014), (char) (pgppgpp.rrrr0072rr() ^ 326610082)), e2.toString());
            return -8;
        } catch (Exception e3) {
            throw e3;
        }
    }

    private void bb00620062006200620062(Exception exc) {
        TMXProfilingConnectionsInterface.TMXHttpResponseCode tMXHttpResponseCode;
        int i2;
        if (exc.getCause() instanceof CertificateException) {
            if (bbb0062006200620062(exc.getCause(), CertificateNotYetValidException.class)) {
                tMXHttpResponseCode = this.sssss00730073;
                i2 = -10;
            } else if (bbb0062006200620062(exc.getCause(), CertificateExpiredException.class)) {
                tMXHttpResponseCode = this.sssss00730073;
                i2 = -9;
            } else if (bbb0062006200620062(exc.getCause(), CertificateEncodingException.class)) {
                tMXHttpResponseCode = this.sssss00730073;
                i2 = -8;
            } else {
                tMXHttpResponseCode = this.sssss00730073;
                i2 = -7;
            }
        } else if (exc.getCause() instanceof CertPathBuilderException) {
            tMXHttpResponseCode = this.sssss00730073;
            i2 = -12;
        } else if (exc.getCause() instanceof CertPathValidatorException) {
            tMXHttpResponseCode = this.sssss00730073;
            i2 = -13;
        } else if (exc.getCause() instanceof CertStoreException) {
            tMXHttpResponseCode = this.sssss00730073;
            i2 = -14;
        } else if (exc.getCause() instanceof CRLException) {
            tMXHttpResponseCode = this.sssss00730073;
            i2 = -15;
        } else if (exc instanceof SSLPeerUnverifiedException) {
            tMXHttpResponseCode = this.sssss00730073;
            i2 = -5;
        } else {
            if (exc instanceof UnknownHostException) {
                this.sssss00730073.setHttpResponseCode(-3);
                int i3 = jjj006Aj006Aj;
                if ((i3 * (jj006A006Aj006Aj + i3)) % j006A006A006Aj006Aj != 0) {
                    jjj006Aj006Aj = 54;
                    j006Aj006Aj006Aj = jjjj006A006Aj();
                    return;
                }
                return;
            }
            if (exc instanceof SocketTimeoutException) {
                tMXHttpResponseCode = this.sssss00730073;
                i2 = -4;
            } else {
                if (this.sssss00730073.getHttpResponseCode() != -2) {
                    return;
                }
                tMXHttpResponseCode = this.sssss00730073;
                i2 = -1;
            }
        }
        tMXHttpResponseCode.setHttpResponseCode(i2);
    }

    private int bb0062bb00620062(boolean z, @Nullable List<Certificate> list) {
        String str;
        char cR0072007200720072rr;
        char cRr007200720072rr;
        String str2;
        if (this.sss0073s00730073 == null && this.s0073s0073s00730073 == null) {
            return 200;
        }
        if (!z) {
            str = ss007300730073s0073;
            cR0072007200720072rr = (char) (pggpgpp.rr007200720072rr() ^ (-658436460));
            cRr007200720072rr = (char) (pgppgpp.rrrr0072rr() ^ 326610093);
            str2 = "\u001f7C8F:2;4m3-46.,";
        } else {
            if (list != null && !list.isEmpty()) {
                Certificate certificate = list.get(0);
                if (((jjjj006A006Aj() + jj006A006Aj006Aj) * jjjj006A006Aj()) % j006A006A006Aj006Aj != jj006A006A006A006Aj()) {
                    jjj006Aj006Aj = 34;
                    j006Aj006Aj006Aj = 62;
                }
                int iB00620062bb00620062 = this.s0073s0073s00730073 != null ? b00620062bb00620062(certificate) : -6;
                return (iB00620062bb00620062 == 200 || this.sss0073s00730073 == null) ? iB00620062bb00620062 : b0062bbb00620062(certificate);
            }
            str = ss007300730073s0073;
            cR0072007200720072rr = (char) (pppggpp.r0072007200720072rr() ^ (-1750979935));
            cRr007200720072rr = (char) (pggpgpp.rr007200720072rr() ^ (-658436422));
            str2 = "\u00174@wDn@2@=3.>,e()56*&(!\u001e0 ";
        }
        pggpppp.bb0062b00620062b(str, pppppgp.r0072r007200720072r(str2, cR0072007200720072rr, cRr007200720072rr));
        return -6;
    }

    private static boolean bbb0062006200620062(Throwable th, Class<?> cls) {
        do {
            th = th.getCause();
            if (th == null) {
                int i2 = jjj006Aj006Aj;
                if (((jj006A006Aj006Aj + i2) * i2) % j006A006A006Aj006Aj == j006Aj006Aj006Aj) {
                    return false;
                }
                jjj006Aj006Aj = jjjj006A006Aj();
                j006Aj006Aj006Aj = jjjj006A006Aj();
                return false;
            }
        } while (!cls.isInstance(th));
        return true;
    }

    public static int j006A006A006A006A006Aj() {
        return 2;
    }

    public static int j006A006Aj006A006Aj() {
        return 1;
    }

    public static int jj006A006A006A006Aj() {
        return 0;
    }

    public static int jjjj006A006Aj() {
        return 57;
    }

    @Nullable
    public String b00620062b006200620062() {
        URL url = this.ss00730073s00730073;
        if (url != null) {
            return url.toString();
        }
        int i2 = jjj006Aj006Aj;
        if (((jj006A006Aj006Aj + i2) * i2) % j006A006A006Aj006Aj == j006Aj006Aj006Aj) {
            return null;
        }
        jjj006Aj006Aj = 24;
        j006Aj006Aj006Aj = jjjj006A006Aj();
        return null;
    }

    public int b0062b0062006200620062(String str, byte[] bArr) throws Exception {
        int i2 = jjj006Aj006Aj;
        if ((i2 * (jj006A006Aj006Aj + i2)) % j006A006A006Aj006Aj != 0) {
            jjj006Aj006Aj = jjjj006A006Aj();
            j006Aj006Aj006Aj = 54;
        }
        HttpsURLConnection httpsURLConnectionB006200620062b00620062 = b006200620062b00620062(str, bArr, true);
        if (httpsURLConnectionB006200620062b00620062 == null) {
            return this.sssss00730073.getHttpResponseCode();
        }
        this.ss00730073s00730073 = httpsURLConnectionB006200620062b00620062.getURL();
        this.s007300730073s00730073 = httpsURLConnectionB006200620062b00620062;
        try {
            int responseCode = httpsURLConnectionB006200620062b00620062.getResponseCode();
            this.sssss00730073.setHttpResponseCode(responseCode);
            return responseCode;
        } catch (IOException e2) {
            pggpppp.b00620062b00620062b(ss007300730073s0073, pppppgp.r00720072007200720072r("(GUVX^\u000b\\\\ac\u0011", (char) (pgppgpp.rrrr0072rr() ^ 326610125), (char) (pggpgpp.rr007200720072rr() ^ (-658436423)), (char) (ppgpgpp.rrr00720072rr() ^ 1310322459)), e2);
            bb00620062006200620062(e2);
            return this.sssss00730073.getHttpResponseCode();
        } catch (Exception e3) {
            throw e3;
        }
    }

    @Nullable
    public InputStream b0062bb006200620062() throws IOException {
        int i2 = jjj006Aj006Aj;
        if ((i2 * (j006A006Aj006A006Aj() + i2)) % j006A006A006Aj006Aj != 0) {
            jjj006Aj006Aj = 88;
            j006Aj006Aj006Aj = jjjj006A006Aj();
        }
        HttpsURLConnection httpsURLConnection = this.s007300730073s00730073;
        if (httpsURLConnection == null) {
            return null;
        }
        return httpsURLConnection.getInputStream();
    }

    public int bb00620062b00620062(String str) throws Exception {
        HttpsURLConnection httpsURLConnectionB006200620062b00620062 = b006200620062b00620062(str, null, false);
        if (httpsURLConnectionB006200620062b00620062 == null) {
            pggpppp.bb0062b00620062b(ss007300730073s0073, pppppgp.r0072r007200720072r("-XVUKHXLQO\u007fE?FHPL>\u0012v96Br@@Dn1?1,>.g*532(%5).,\\0*Y", (char) (ppgpgpp.rrr00720072rr() ^ 1310322451), (char) (pppggpp.r0072007200720072rr() ^ (-1750979943))) + str);
            return this.sssss00730073.getHttpResponseCode();
        }
        this.ss00730073s00730073 = httpsURLConnectionB006200620062b00620062.getURL();
        this.s007300730073s00730073 = httpsURLConnectionB006200620062b00620062;
        try {
            int responseCode = httpsURLConnectionB006200620062b00620062.getResponseCode();
            this.sssss00730073.setHttpResponseCode(responseCode);
            return responseCode;
        } catch (IOException e2) {
            String str2 = ss007300730073s0073;
            StringBuilder sb = new StringBuilder();
            sb.append(pppppgp.r00720072007200720072r("7\u0016Js\u0014ge\u0010Q6\u0012{+6\n}9C_J", (char) (pppggpp.r0072007200720072rr() ^ (-1750979938)), (char) (pgppgpp.rrrr0072rr() ^ 326610013), (char) (pgppgpp.rrrr0072rr() ^ 326610083)));
            sb.append(str);
            char cRrr00720072rr = (char) (ppgpgpp.rrr00720072rr() ^ 1310322661);
            int i2 = jjj006Aj006Aj;
            if (((jj006A006Aj006Aj + i2) * i2) % j006A006A006Aj006Aj != j006Aj006Aj006Aj) {
                jjj006Aj006Aj = 9;
                j006Aj006Aj006Aj = 2;
            }
            sb.append(pppppgp.r0072r007200720072r("*<\u001f", cRrr00720072rr, (char) (ppgpgpp.rrr00720072rr() ^ 1310322460)));
            pggpppp.b00620062b00620062b(str2, sb.toString(), e2);
            bb00620062006200620062(e2);
            return this.sssss00730073.getHttpResponseCode();
        } catch (Exception e3) {
            throw e3;
        }
    }

    public TMXProfilingConnectionsInterface.TMXHttpResponseCode bb0062b006200620062() {
        return this.sssss00730073;
    }

    public void bbb0062b00620062() {
        if (this.s007300730073s00730073 == null) {
            return;
        }
        try {
            throw null;
        } catch (Exception unused) {
            jjj006Aj006Aj = 2;
            try {
                throw null;
            } catch (Exception unused2) {
                jjj006Aj006Aj = jjjj006A006Aj();
                this.s007300730073s00730073.disconnect();
                this.s007300730073s00730073 = null;
            }
        }
    }

    @Nullable
    public String bbbb006200620062() {
        URL url = this.ss00730073s00730073;
        if (url != null) {
            return url.getHost();
        }
        try {
            throw null;
        } catch (Exception unused) {
            jjj006Aj006Aj = 19;
            return null;
        }
    }

    public void bbbbb00620062(@Nonnull Map<String, String> map) {
        int i2 = jjj006Aj006Aj;
        if ((i2 * (jj006A006Aj006Aj + i2)) % j006A006A006Aj006Aj != 0) {
            jjj006Aj006Aj = jjjj006A006Aj();
            j006Aj006Aj006Aj = 32;
        }
        this.s00730073ss00730073.putAll(map);
    }
}