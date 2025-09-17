package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.nnnnnen;
import com.threatmetrix.internal.rl.profiling.vvwvvwv;
import com.threatmetrix.internal.rl.profiling.yyddydd;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public class neeenne implements vvwvvwv.vvwwvvw {
    private static final String i00690069006900690069i = nnnnnen.yy0079y0079y0079(neeenne.class);

    @Nullable
    private volatile String iiiiii0069 = null;
    private volatile boolean i0069iiii0069 = false;

    @Nullable
    private volatile String ii0069iii0069 = null;

    public private class nennene implements InvocationHandler {
        private nennene() {
        }

        @Override // java.lang.reflect.InvocationHandler
        @Nullable
        public Object invoke(Object obj, @Nonnull Method method, @Nullable Object[] objArr) throws Throwable {
            yyddydd.yydyddd yydydddVar;
            if (!"onResult".equals(method.getName()) || (yydydddVar = yyddydd.qqqq007100710071) == null || objArr == null || objArr.length <= 0) {
                return null;
            }
            if (!yyddydd.g00670067g006700670067(objArr[0])) {
                nnnnnen.nennnen.y0079007900790079yy(neeenne.i00690069006900690069i, "Couldn't get SafetyNet result, should try next time");
                neeenne.this.i0069iiii0069 = false;
                return null;
            }
            Object objQ00710071q007100710071q = vwvvwvw.q00710071q007100710071q(objArr[0], yydydddVar.mmm006D006Dm006D, new Object[0]);
            if (!(objQ00710071q007100710071q instanceof String)) {
                return null;
            }
            neeenne.this.iiiiii0069 = (String) objQ00710071q007100710071q;
            return null;
        }
    }

    @Override // com.threatmetrix.internal.rl.profiling.vvwvvwv.vvwwvvw
    public void attest(ydydyyd ydydyydVar, String str) {
        if (ydydyydVar == null) {
            nnnnnen.yyy0079y00790079(i00690069006900690069i, "Null context");
            return;
        }
        if (this.i0069iiii0069) {
            return;
        }
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        if (bytes.length < 16) {
            nnnnnen.y00790079y0079y0079(i00690069006900690069i, "SafetyNet failure: Invalid nonce format");
            return;
        }
        yyddydd.ggg0067006700670067(ydydyydVar.h0068h00680068h0068, bytes, new nennene());
        this.i0069iiii0069 = true;
        this.ii0069iii0069 = str;
        nnnnnen.nennnen.y0079007900790079yy(i00690069006900690069i, "Called SafetyNet API");
    }

    @Override // com.threatmetrix.internal.rl.profiling.vvwvvwv.vvwwvvw
    public String getNonce() {
        return this.ii0069iii0069;
    }

    @Override // com.threatmetrix.internal.rl.profiling.vvwvvwv.vvwwvvw
    public String getResult() {
        return this.iiiiii0069;
    }
}