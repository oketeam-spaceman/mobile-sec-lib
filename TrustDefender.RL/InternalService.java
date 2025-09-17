package com.threatmetrix.TrustDefender.RL;

import android.app.Service;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.RemoteException;
import com.threatmetrix.TrustDefender.RL.IInternalService;
import com.threatmetrix.internal.rl.profiling.jhhjhjj;
import com.threatmetrix.internal.rl.profiling.jhjjhjj;
import com.threatmetrix.internal.rl.profiling.jjhjhjj;
import com.threatmetrix.internal.rl.profiling.jjjjhjj;
import com.threatmetrix.internal.rl.profiling.neeenen;
import com.threatmetrix.internal.rl.profiling.nnnennn;
import com.threatmetrix.internal.rl.profiling.nnnnnen;
import com.threatmetrix.internal.rl.profiling.vvwwwvw;
import com.threatmetrix.internal.rl.profiling.ydydyyd;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public class InternalService extends Service {
    private static final String MAGISK = vvwwwvw.qqqq0071qq0071(" NB!\u0003=", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266782)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396204));
    private static final String TAG = nnnnnen.yy0079y0079y0079(InternalService.class);
    public IInternalService.Stub binder = new IInternalService.Stub() { // from class: com.threatmetrix.TrustDefender.RL.InternalService.1
        /* JADX WARN: Code restructure failed: missing block: B:10:0x0056, code lost:
        
            r1.add(com.threatmetrix.internal.rl.profiling.vvwwwvw.qqqq0071qq0071("\u000b\u000eZ", (char) (com.threatmetrix.internal.rl.profiling.jhhjhjj.qq00710071q0071q0071() ^ 1602039566), (char) (com.threatmetrix.internal.rl.profiling.jhhjhjj.qq00710071q0071q0071() ^ 1602039557)) + r0.substring(0, r3 + com.threatmetrix.internal.rl.profiling.vvwwwvw.qqqq0071qq0071("#\u0016\u001b\u001c%\u001c", (char) (com.threatmetrix.internal.rl.profiling.jhjjhjj.qqqqq0071q0071() ^ 2089396143), (char) (com.threatmetrix.internal.rl.profiling.jjhjhjj.q00710071qq0071q0071() ^ (-1135124024))).length()));
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private List<String> y0079y00790079yy() throws IOException {
            File file = new File(vvwwwvw.qqqq0071qq0071("3sxtc.ufxq=zw|x}\b", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039803), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124026))));
            if (!file.exists()) {
                nnnnnen.nennnen.y00790079yy0079y(InternalService.TAG, vvwwwvw.qqqq0071qq0071(")HV\u0010^\u000bMPQTcd\u0012fYa\\&ehoipp\u001eeimg", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124053)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266926))));
                return null;
            }
            ArrayList arrayList = new ArrayList();
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        int iIndexOf = line.indexOf(vvwwwvw.qqqq0071qq0071("\r\u007f\u0005\u0006\u000f\u0006", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396108), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039555)));
                        if (iIndexOf > 0) {
                            break;
                        }
                    } finally {
                    }
                }
                bufferedReader.close();
            } catch (IOException unused) {
                nnnnnen.nennnen.y00790079yy0079y(InternalService.TAG, vvwwwvw.qq0071q0071qq0071("HB=S\u000f\u001aW6\u0019\u007f\u001dN.\u0013|#O/#wkHb\tyZA", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396072), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266697)), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266924))));
            }
            return arrayList;
        }

        @Override // com.threatmetrix.TrustDefender.RL.IInternalService
        public List<String> getResults(List<String> list) throws PackageManager.NameNotFoundException, IOException, RemoteException {
            if (list == null || list.isEmpty()) {
                return null;
            }
            ArrayList arrayList = new ArrayList(5);
            ydydyyd ydydyydVar = new ydydyyd(InternalService.this.getApplicationContext());
            try {
                nnnnnen.yyyyy00790079(true);
                boolean zO006Fo006F006Fo006F = neeenen.oo006Fooo006F().o006Fo006F006Fo006F(ydydyydVar, vvwwwvw.qq0071q0071qq0071("SKULmi_ac_c[ D=\u001d%\u001c \u0019#\u001c\u0016RUO", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124180)), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396080), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124021))), false, false);
                nnnnnen.nennnen.y0079007900790079yy(InternalService.TAG, vvwwwvw.qqqq0071qq0071("\u0015\b{\"\u001e\u0012lo\u0018T\u001a>YHA8krBdpNi\"]X6\u0001{R-\u000e_\u0001", (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039642), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039554)) + zO006Fo006F006Fo006F);
                List<String> listDd00640064d0064d = nnnennn.dd00640064d0064d(ydydyydVar, list);
                if (listDd00640064d0064d != null && !listDd00640064d0064d.isEmpty()) {
                    arrayList.addAll(listDd00640064d0064d);
                }
            } catch (InterruptedException e2) {
                nnnnnen.nennnen.y00790079yy0079y(InternalService.TAG, e2.toString());
            }
            List<String> listY0079y00790079yy = y0079y00790079yy();
            if (listY0079y00790079yy != null && !listY0079y00790079yy.isEmpty()) {
                arrayList.addAll(listY0079y00790079yy);
            }
            return arrayList;
        }
    };

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return this.binder;
    }
}