package com.threatmetrix.internal.rl.profiling;

import android.content.Context;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes8.dex */
public final class yyyddyd extends neennen {
    private Object h0068hh006800680068;

    public yyyddyd(Object obj, String str) {
        super(obj, str);
        if (obj instanceof Map) {
            this.h0068hh006800680068 = ((Map) obj).get("scanHandler");
        }
    }

    public boolean g00670067ggg0067(Context context, boolean z, long j2, int i2) {
        ArrayList arrayList = new ArrayList(1);
        y0079y0079007900790079((Method) this.h0068hh006800680068, context, Boolean.valueOf(z), Long.valueOf(j2), Integer.valueOf(i2), arrayList);
        return !arrayList.isEmpty() && ((String) arrayList.get(0)).equalsIgnoreCase("TRUE");
    }

    @Override // com.threatmetrix.internal.rl.profiling.neennen
    public boolean ttt00740074t0074() {
        return super.ttt00740074t0074() && o006Fooooo(this.h0068hh006800680068);
    }
}