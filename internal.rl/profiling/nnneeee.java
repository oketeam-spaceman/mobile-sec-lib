package com.threatmetrix.internal.rl.profiling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.threatmetrix.TrustDefender.RL.TMXProfiling;
import javax.annotation.Nonnull;

/* loaded from: classes8.dex */
public class nnneeee extends BroadcastReceiver {
    private static final String ll006C006C006C006C006C = nnnnnen.yy0079y0079y0079(nnneeee.class);
    public TMXProfiling v0076vvvvv;

    private nnneeee(TMXProfiling tMXProfiling) {
        this.v0076vvvvv = tMXProfiling;
    }

    public static void k006B006B006Bk006Bkk(TMXProfiling tMXProfiling, ydydyyd ydydyydVar) {
        if (ydydyydVar == null || ydydyydVar.h0068h00680068h0068 == null) {
            nnnnnen.yyy0079y00790079(ll006C006C006C006C006C, "Null context");
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        ydydyydVar.h0068h00680068h0068.registerReceiver(new nnneeee(tMXProfiling), intentFilter);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, @Nonnull Intent intent) {
        if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
            this.v0076vvvvv.kk006Bk006Bk006B006B();
        } else if ("android.intent.action.SCREEN_ON".equals(intent.getAction())) {
            this.v0076vvvvv.k006B006Bk006Bk006B006B();
        }
    }
}