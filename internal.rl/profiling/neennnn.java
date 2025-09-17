package com.threatmetrix.internal.rl.profiling;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes8.dex */
public class neennnn {
    public String aaaa0061aa;
    private static final neennnn a0061a0061aaa = new neennnn();
    private static final Lock aa00610061aaa = new ReentrantLock();
    public static final List<ydyyyyd> a006100610061aaa = new ArrayList();

    private neennnn() {
    }

    private void d00640064d0064dd(ydyyyyd ydyyyydVar) {
        String strGg006700670067gg = ydyyyydVar.gg006700670067gg();
        if (nenenee.r0072r0072r00720072(strGg006700670067gg)) {
            this.aaaa0061aa += strGg006700670067gg;
        }
    }

    private void dd0064d0064dd(Map<String, String> map) {
        if (nenenee.r0072r0072r00720072(this.aaaa0061aa)) {
            map.put(nnnnnne.CRASH_LOG_STRING.j006A006A006Ajj006A(), nenenee.kk006B006Bkkkk(this.aaaa0061aa, 1024));
        }
    }

    public static neennnn ddd00640064dd() {
        return a0061a0061aaa;
    }

    public void d0064006400640064dd(long j2, yddyyyd yddyyydVar, boolean z, boolean z2) throws InterruptedException {
        try {
            aa00610061aaa.lock();
            this.aaaa0061aa = "";
            for (ydyyyyd ydyyyydVar : a006100610061aaa) {
                if (ydyyyydVar != null) {
                    ydyyyydVar.g0067g00670067gg(j2, yddyyydVar, z, z2);
                    d00640064d0064dd(ydyyyydVar);
                }
            }
        } finally {
            aa00610061aaa.unlock();
        }
    }

    public Map<String, String> d0064d00640064dd(long j2, boolean z) {
        try {
            aa00610061aaa.lock();
            HashMap map = new HashMap();
            for (ydyyyyd ydyyyydVar : a006100610061aaa) {
                if (ydyyyydVar != null) {
                    ydyyyydVar.g0067006700670067gg(j2, map, z);
                }
            }
            dd0064d0064dd(map);
            return map;
        } finally {
            aa00610061aaa.unlock();
        }
    }

    public void dd006400640064dd() {
        try {
            Lock lock = aa00610061aaa;
            lock.lock();
            List<ydyyyyd> list = a006100610061aaa;
            list.clear();
            list.add(new neneenn(0L));
            list.add(new vwwwwvv(8L));
            list.add(new yddydyd(0L));
            list.add(new yydddyd(16L));
            list.add(new yydydyd(0L));
            list.add(new neenene(2048L));
            list.add(new yddyydd(0L));
            list.add(new ydyddyd(0L));
            list.add(new nenneen(32768L));
            list.add(new nneneee(neeeeen.kkkk006B006B006B));
            list.add(new nnenene(262144L));
            list.add(new nennnee(neeeeen.kkkkkk006B, false, false));
            list.add(new yyydyyd(neeeeen.kk006B006Bkk006B));
            list.add(new ydydyyy(neeeeen.k006Bkk006Bk006B));
            list.add(new neeneee(1125899906842624L));
            list.add(new ydddyyd(0L));
            list.add(new yyydddd(0L));
            list.add(new yydydyy(neeeeen.k006B006Bk006B006B006B));
            list.add(new ydyydyd(0L, false, false));
            nnennen nnennenVar = new nnennen(neeeeen.k006B006Bkkk006B, false, false);
            nnennenVar.g00670067g0067gg(new yyydyyy(131072L));
            nnennenVar.g00670067g0067gg(new yyddyyd(0L));
            list.add(nnennenVar);
            list.add(new nennnne(neeeeen.kk006Bkkk006B, false, false));
            list.add(new vvvwwvv(0L, true, false));
            list.add(new yyyyydd(4194304L, true, false));
            list.add(new nneeenn(0L, true, false));
            list.add(new nneenne(16384L, true, false));
            nenneee nenneeeVar = new nenneee(neeeeen.kkk006Bkk006B, true, true);
            nenneeeVar.g00670067g0067gg(new nnnenne(0L, true, true));
            nenneeeVar.g00670067g0067gg(new ydyyydd(2097152L, true, true));
            list.add(nenneeeVar);
            lock.unlock();
        } catch (Throwable th) {
            aa00610061aaa.unlock();
            throw th;
        }
    }
}