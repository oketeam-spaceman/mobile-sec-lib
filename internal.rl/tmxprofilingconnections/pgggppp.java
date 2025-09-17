package com.threatmetrix.internal.rl.tmxprofilingconnections;

import com.threatmetrix.internal.rl.tmxprofilingconnections.pggpppp;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import javax.annotation.Nullable;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes8.dex */
public class pgggppp extends SSLSocketFactory {
    public static int j006A006Ajjj006A = 2;
    public static int j006Ajjjj006A = 0;
    public static int jjj006A006Aj006A = 1;
    public static int jjjjjj006A = 72;
    private static final String ssss007300730073;
    private SSLSocketFactory s0073ss007300730073;

    static {
        int i2 = jjjjjj006A;
        if ((i2 * (jjj006A006Aj006A + i2)) % j006A006Ajjj006A != 0) {
            jjjjjj006A = jj006Aj006Aj006A();
            j006Ajjjj006A = 80;
        }
        ssss007300730073 = pggpppp.b0062b006200620062b(pgggppp.class);
    }

    public pgggppp() throws NoSuchAlgorithmException, KeyManagementException {
        try {
            SSLContext sSLContext = SSLContext.getInstance(pppppgp.r00720072007200720072r("bY_", (char) (ppgpgpp.rrr00720072rr() ^ 1310322663), (char) (pgppgpp.rrrr0072rr() ^ 326609963), (char) (pggpgpp.rr007200720072rr() ^ (-658436420))));
            sSLContext.init(null, null, null);
            this.s0073ss007300730073 = sSLContext.getSocketFactory();
        } catch (GeneralSecurityException unused) {
            pggpppp.pppgppp.bbbb0062bb(ssss007300730073, pppppgp.r00720072007200720072r("x \u001b\u001d\u000f\u0018K\u0015\u000f\"O\u001f!R\b\u0001\t", (char) (pggpgpp.rr007200720072rr() ^ (-658436408)), (char) (pppggpp.r0072007200720072rr() ^ (-1750979913)), (char) (ppgpgpp.rrr00720072rr() ^ 1310322460)));
        }
    }

    public static int j006A006Aj006Aj006A() {
        return 2;
    }

    public static int jj006Aj006Aj006A() {
        return 46;
    }

    public static int jj006Ajjj006A() {
        return 1;
    }

    @Nullable
    private Socket r0072rrrrr(@Nullable Socket socket) {
        if (socket instanceof SSLSocket) {
            try {
                ((SSLSocket) socket).setEnabledProtocols(new String[]{pppppgp.r00720072007200720072r("_X`\u0005@>C", (char) (pgppgpp.rrrr0072rr() ^ 326610036), (char) (pgppgpp.rrrr0072rr() ^ 326610146), (char) (ppgpgpp.rrr00720072rr() ^ 1310322459))});
            } catch (IllegalArgumentException unused) {
                String str = ssss007300730073;
                char cRrrr0072rr = (char) (pgppgpp.rrrr0072rr() ^ 326610116);
                char cRrr00720072rr = (char) (ppgpgpp.rrr00720072rr() ^ 1310322456);
                if (((jj006Aj006Aj006A() + jjj006A006Aj006A) * jj006Aj006Aj006A()) % j006A006Ajjj006A != j006Ajjjj006A) {
                    jjjjjj006A = jj006Aj006Aj006A();
                    j006Ajjjj006A = jj006Aj006Aj006A();
                }
                pggpppp.pppgppp.b0062b0062b0062b(str, pppppgp.r0072r007200720072r("\u0018\u0011\u0019=xvzvk!\u001a\"F\u0002\u007f\u0005s6H<wGIO{PSOPPTWII", cRrrr0072rr, cRrr00720072rr));
            }
        }
        return socket;
    }

    @Override // javax.net.SocketFactory
    @Nullable
    public Socket createSocket(String str, int i2) throws IOException {
        return r0072rrrrr(this.s0073ss007300730073.createSocket(str, i2));
    }

    @Override // javax.net.SocketFactory
    @Nullable
    public Socket createSocket(String str, int i2, InetAddress inetAddress, int i3) throws IOException {
        SSLSocketFactory sSLSocketFactory = this.s0073ss007300730073;
        int i4 = jjjjjj006A;
        if ((i4 * (jjj006A006Aj006A + i4)) % j006A006Ajjj006A != 0) {
            jjjjjj006A = 61;
            j006Ajjjj006A = 27;
        }
        return r0072rrrrr(sSLSocketFactory.createSocket(str, i2, inetAddress, i3));
    }

    @Override // javax.net.SocketFactory
    @Nullable
    public Socket createSocket(InetAddress inetAddress, int i2) throws IOException {
        SSLSocketFactory sSLSocketFactory = this.s0073ss007300730073;
        int i3 = jjjjjj006A;
        if ((i3 * (jjj006A006Aj006A + i3)) % j006A006Ajjj006A != 0) {
            jjjjjj006A = jj006Aj006Aj006A();
            j006Ajjjj006A = jj006Aj006Aj006A();
        }
        return r0072rrrrr(sSLSocketFactory.createSocket(inetAddress, i2));
    }

    @Override // javax.net.SocketFactory
    @Nullable
    public Socket createSocket(InetAddress inetAddress, int i2, InetAddress inetAddress2, int i3) throws IOException {
        SSLSocketFactory sSLSocketFactory = this.s0073ss007300730073;
        int i4 = jjjjjj006A;
        if ((i4 * (jjj006A006Aj006A + i4)) % j006A006Ajjj006A != 0) {
            jjjjjj006A = 93;
            j006Ajjjj006A = 36;
        }
        return r0072rrrrr(sSLSocketFactory.createSocket(inetAddress, i2, inetAddress2, i3));
    }

    @Override // javax.net.ssl.SSLSocketFactory
    @Nullable
    public Socket createSocket(Socket socket, String str, int i2, boolean z) throws IOException {
        return r0072rrrrr(this.s0073ss007300730073.createSocket(socket, str, i2, z));
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        String[] defaultCipherSuites = this.s0073ss007300730073.getDefaultCipherSuites();
        if (((jjjjjj006A + jj006Ajjj006A()) * jjjjjj006A) % j006A006Ajjj006A != j006Ajjjj006A) {
            jjjjjj006A = 28;
            j006Ajjjj006A = 37;
        }
        return defaultCipherSuites;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        return this.s0073ss007300730073.getSupportedCipherSuites();
    }
}