package com.threatmetrix.TrustDefender.RL.TMXProfilingConnections;

import com.threatmetrix.TrustDefender.RL.TMXModuleMetadataProviderInterface;
import com.threatmetrix.TrustDefender.RL.TMXProfilingConnectionsInterface;
import com.threatmetrix.internal.rl.tmxprofilingconnections.pggpgpp;
import com.threatmetrix.internal.rl.tmxprofilingconnections.pggpppp;
import com.threatmetrix.internal.rl.tmxprofilingconnections.pgpgppp;
import com.threatmetrix.internal.rl.tmxprofilingconnections.pgppgpp;
import com.threatmetrix.internal.rl.tmxprofilingconnections.pgppppp;
import com.threatmetrix.internal.rl.tmxprofilingconnections.ppggppp;
import com.threatmetrix.internal.rl.tmxprofilingconnections.ppgpgpp;
import com.threatmetrix.internal.rl.tmxprofilingconnections.ppgpppp;
import com.threatmetrix.internal.rl.tmxprofilingconnections.pppggpp;
import com.threatmetrix.internal.rl.tmxprofilingconnections.pppppgp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public final class TMXProfilingConnections implements TMXProfilingConnectionsInterface, TMXModuleMetadataProviderInterface {
    public static int j006A006A006A006Aj006A = 2;
    public static int j006Aj006A006Aj006A = 73;
    public static int j006Ajjj006A006A = 0;
    public static int jj006A006A006Aj006A = 1;
    private static final String ss0073s007300730073;

    @Nullable
    private byte[][] c0063ccccc;

    @Nullable
    private byte[][] ss00730073007300730073;

    @Nonnull
    private final List<ppppgpp> s00730073s007300730073 = new ArrayList(2);
    private ExecutorService cc0063cccc = Executors.newCachedThreadPool();
    private volatile int sss0073007300730073 = 10000;
    private volatile int s0073s0073007300730073 = 0;

    public class ppppgpp extends FutureTask<Void> {
        public ppppgpp(Runnable runnable, Void r3) {
            super(runnable, r3);
        }

        @Override // java.util.concurrent.FutureTask, java.util.concurrent.RunnableFuture, java.lang.Runnable
        public void run() {
            super.run();
            synchronized (TMXProfilingConnections.rr0072rrrr(TMXProfilingConnections.this)) {
                TMXProfilingConnections.rr0072rrrr(TMXProfilingConnections.this).remove(this);
            }
        }
    }

    static {
        int i2 = j006Aj006A006Aj006A;
        if (((jj006A006A006Aj006A + i2) * i2) % j006A006A006A006Aj006A != j006Ajjj006A006A) {
            j006Aj006A006Aj006A = jjjjj006A006A();
            j006Ajjj006A006A = 0;
        }
        ss0073s007300730073 = pggpppp.b0062b006200620062b(TMXProfilingConnections.class);
    }

    public static int jj006Ajj006A006A() {
        return 1;
    }

    public static int jjjjj006A006A() {
        return 76;
    }

    private static void r0072r0072rrr(@Nullable List<String> list) throws IllegalArgumentException {
        if (list != null) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                String str = list.get(i2);
                if (str == null || !pgpgppp.b0062006200620062b0062(str) || 64 != str.length()) {
                    String str2 = ss0073s007300730073;
                    char cRr007200720072rr = (char) (pggpgpp.rr007200720072rr() ^ (-658436382));
                    char cRr007200720072rr2 = (char) (pggpgpp.rr007200720072rr() ^ (-658436369));
                    char cRrrr0072rr = (char) (pgppgpp.rrrr0072rr() ^ 326610082);
                    int i3 = j006Aj006A006Aj006A;
                    if ((i3 * (jj006Ajj006A006A() + i3)) % j006A006A006A006Aj006A != 0) {
                        j006Aj006A006Aj006A = 76;
                        j006Ajjj006A006A = jjjjj006A006A();
                    }
                    pggpppp.bbb006200620062b(str2, pppppgp.r00720072007200720072r("){s\f\u00062\u001b\u00068(dUwd\u0015}k,\f\u0005\u0014hD{hQfp2G=.\"J6r_\u000fu(\u001d8A2\u0004Ao\\W-OqZxj\u001br#cD.^\u000e}n'\u001b9'", cRr007200720072rr, cRr007200720072rr2, cRrrr0072rr), str);
                    throw new IllegalArgumentException(pppppgp.r0072r007200720072r("z\u0017 $\u001e\u001eZ0,](.*6|c\u000e4=)53/k03AD:8<76J<\u0007IO=HFA*EZ\u00026,&\u0018\u001c\u001e\tRL_U\u001c", (char) (ppgpgpp.rrr00720072rr() ^ 1310322434), (char) (pppggpp.r0072007200720072rr() ^ (-1750979944))));
                }
            }
        }
    }

    public static /* synthetic */ List rr0072rrrr(TMXProfilingConnections tMXProfilingConnections) {
        List<ppppgpp> list = tMXProfilingConnections.s00730073s007300730073;
        int i2 = j006Aj006A006Aj006A;
        if ((i2 * (jj006A006A006Aj006A + i2)) % j006A006A006A006Aj006A != 0) {
            j006Aj006A006Aj006A = jjjjj006A006A();
            j006Ajjj006A006A = jjjjj006A006A();
        }
        return list;
    }

    @Override // com.threatmetrix.TrustDefender.RL.TMXProfilingConnectionsInterface
    public void cancelProfiling() {
        synchronized (this.s00730073s007300730073) {
            Iterator<ppppgpp> it = this.s00730073s007300730073.iterator();
            while (it.hasNext()) {
                it.next().cancel(true);
            }
            this.s00730073s007300730073.clear();
        }
    }

    @Nonnull
    public TMXProfilingConnections disableNonfatalLogs() {
        pggpppp.b00620062bbb0062(true);
        int i2 = j006Aj006A006Aj006A;
        if (((jj006A006A006Aj006A + i2) * i2) % j006A006A006A006Aj006A != j006Ajjj006A006A) {
            j006Aj006A006Aj006A = jjjjj006A006A();
            j006Ajjj006A006A = 8;
        }
        return this;
    }

    @Override // com.threatmetrix.TrustDefender.RL.TMXModuleMetadataProviderInterface
    public String getModuleVersion() {
        int iRrrr0072rr = pgppgpp.rrrr0072rr();
        int i2 = j006Aj006A006Aj006A;
        if (((jj006A006A006Aj006A + i2) * i2) % j006A006A006A006Aj006A != j006Ajjj006A006A) {
            j006Aj006A006Aj006A = jjjjj006A006A();
            j006Ajjj006A006A = 31;
        }
        return pppppgp.r00720072007200720072r("F\u0007TvJ-c&TO2", (char) (iRrrr0072rr ^ 326610101), (char) (pppggpp.r0072007200720072rr() ^ (-1750980001)), (char) (pppggpp.r0072007200720072rr() ^ (-1750979937)));
    }

    @Override // com.threatmetrix.TrustDefender.RL.TMXProfilingConnectionsInterface
    public void httpRequest(@Nonnull TMXProfilingConnectionsInterface.HttpMethod httpMethod, @Nonnull String str, Map<String, String> map, byte[] bArr, TMXProfilingConnectionsInterface.TMXCallback tMXCallback) {
        r00720072rrrr(new ppgpppp(new ppggppp(this.ss00730073007300730073, this.c0063ccccc, this.sss0073007300730073), httpMethod, str, map, bArr, this.s0073s0073007300730073, tMXCallback));
        int i2 = j006Aj006A006Aj006A;
        if (((jj006A006A006Aj006A + i2) * i2) % j006A006A006A006Aj006A != j006Ajjj006A006A) {
            j006Aj006A006Aj006A = jjjjj006A006A();
            j006Ajjj006A006A = jjjjj006A006A();
        }
    }

    public void r00720072rrrr(Runnable runnable) {
        ppppgpp ppppgppVar = new ppppgpp(runnable, null);
        synchronized (this.s00730073s007300730073) {
            this.s00730073s007300730073.add(ppppgppVar);
        }
        this.cc0063cccc.execute(ppppgppVar);
    }

    @Override // com.threatmetrix.TrustDefender.RL.TMXProfilingConnectionsInterface
    public void resolveHostByName(String str) {
        r00720072rrrr(new pgppppp(str));
        int i2 = j006Aj006A006Aj006A;
        if (((jj006A006A006Aj006A + i2) * i2) % j006A006A006A006Aj006A != j006Ajjj006A006A) {
            j006Aj006A006Aj006A = jjjjj006A006A();
            j006Ajjj006A006A = jjjjj006A006A();
        }
    }

    public List<ppppgpp> rrr0072rrr() {
        List<ppppgpp> list = this.s00730073s007300730073;
        int i2 = j006Aj006A006Aj006A;
        if ((i2 * (jj006A006A006Aj006A + i2)) % j006A006A006A006Aj006A != 0) {
            j006Aj006A006Aj006A = 71;
            jj006A006A006Aj006A = jjjjj006A006A();
        }
        return list;
    }

    @Nonnull
    public TMXProfilingConnections setCertificateHashes(String str) throws IllegalArgumentException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        r0072r0072rrr(arrayList);
        while (true) {
            try {
                int[] iArr = new int[-1];
            } catch (Exception unused) {
                j006Aj006A006Aj006A = jjjjj006A006A();
                this.ss00730073007300730073 = pgpgppp.bb006200620062b0062(arrayList);
                return this;
            }
        }
    }

    @Nonnull
    public TMXProfilingConnections setCertificateHashes(@Nullable List<String> list) throws IllegalArgumentException {
        r0072r0072rrr(list);
        String str = ss0073s007300730073;
        StringBuilder sb = new StringBuilder();
        int i2 = j006Aj006A006Aj006A;
        if (((jj006A006A006Aj006A + i2) * i2) % j006A006A006A006Aj006A != j006Ajjj006A006A) {
            j006Aj006A006Aj006A = 57;
            j006Ajjj006A006A = 8;
        }
        sb.append(pppppgp.r00720072007200720072r("\t\u001d=Z\bhS4-a\u000fm'c-;1\u001f1@<eT\u0010D~8\u0017", (char) (pgppgpp.rrrr0072rr() ^ 326609921), (char) (ppgpgpp.rrr00720072rr() ^ 1310322520), (char) (pppggpp.r0072007200720072rr() ^ (-1750979944))));
        sb.append(list);
        pggpppp.pppgppp.bbb0062bbb(str, sb.toString());
        this.ss00730073007300730073 = pgpgppp.bb006200620062b0062(list);
        return this;
    }

    public TMXProfilingConnections setConnectionTimeout(int i2, TimeUnit timeUnit) {
        if (((j006Aj006A006Aj006A + jj006Ajj006A006A()) * j006Aj006A006Aj006A) % j006A006A006A006Aj006A != j006Ajjj006A006A) {
            j006Aj006A006Aj006A = 27;
            j006Ajjj006A006A = 40;
        }
        this.sss0073007300730073 = (int) timeUnit.toMillis(i2);
        if (this.sss0073007300730073 < 1) {
            this.sss0073007300730073 = 1;
        }
        return this;
    }

    public TMXProfilingConnections setRetryTimes(int i2) {
        int i3 = j006Aj006A006Aj006A;
        if (((jj006A006A006Aj006A + i3) * i3) % j006A006A006A006Aj006A != j006Ajjj006A006A) {
            j006Aj006A006Aj006A = 32;
            j006Ajjj006A006A = jjjjj006A006A();
        }
        if (i2 <= 0) {
            i2 = 0;
        }
        this.s0073s0073007300730073 = i2;
        return this;
    }

    @Nonnull
    public TMXProfilingConnections setSubjectPublicKeyInfoHashes(String str) throws IllegalArgumentException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        r0072r0072rrr(arrayList);
        this.c0063ccccc = pgpgppp.bb006200620062b0062(arrayList);
        return this;
    }

    public TMXProfilingConnections setSubjectPublicKeyInfoHashes(List<String> list) throws IllegalArgumentException {
        r0072r0072rrr(list);
        pggpppp.pppgppp.bbb0062bbb(ss0073s007300730073, pppppgp.r0072r007200720072r(")/\u001d(&!^+&;b,&9/-<i?;l>8>p\u000fr", (char) (pgppgpp.rrrr0072rr() ^ 326610077), (char) (ppgpgpp.rrr00720072rr() ^ 1310322458)) + list);
        this.c0063ccccc = pgpgppp.bb006200620062b0062(list);
        return this;
    }

    @Override // com.threatmetrix.TrustDefender.RL.TMXProfilingConnectionsInterface
    @Deprecated
    public void socketRequest(String str, int i2, String str2) {
    }
}