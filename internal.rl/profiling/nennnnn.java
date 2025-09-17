package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.nnnnnen;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public class nennnnn {
    private static final String m006Dmm006D006D006D = nnnnnen.yy0079y0079y0079(nennnnn.class);
    private String a0061aaaaa;
    private final String m006D006Dm006D006D006D;
    private final String m006Dm006D006D006D006D;
    private final boolean mm006D006D006D006D006D;
    private final String mm006Dm006D006D006D;
    private final String mmm006D006D006D006D;

    public nennnnn(@Nonnull ydydyyd ydydyydVar, @Nonnull String str, @Nonnull String str2, @Nullable String str3, @Nullable String str4, boolean z) {
        this.m006D006Dm006D006D006D = str;
        this.mm006Dm006D006D006D = str2;
        str3 = nenenee.rr00720072r00720072(str3) ? str3 : nenenee.k006B006Bkkkkk(str3.getBytes());
        this.mmm006D006D006D006D = str3;
        this.m006Dm006D006D006D006D = nenenee.rr00720072r00720072(str4) ? str4 : nenenee.k006B006Bkkkkk(str4.getBytes());
        this.mm006D006D006D006D006D = z;
        String strKkkkkkk006B = vwvwvvv.kkkkkkk006B(ydydyydVar, str, str2);
        if (!nenenee.rr00720072r00720072(strKkkkkkk006B)) {
            this.a0061aaaaa = strKkkkkkk006B;
        } else if (nenenee.r0072r0072r00720072(str3)) {
            vwvwvvv.k006Bk006Bkkk006B(ydydyydVar, str, str2, str3);
            this.a0061aaaaa = str3;
        }
    }

    public boolean d0064dd0064dd(@Nonnull ydydyyd ydydyydVar) {
        if (nenenee.rr00720072r00720072(this.a0061aaaaa)) {
            this.a0061aaaaa = vwvwvvv.kkkkkkk006B(ydydyydVar, this.m006D006Dm006D006D006D, this.mm006Dm006D006D006D);
        }
        nnnnnen.nennnen.y0079007900790079yy(m006Dmm006D006D006D, "saved id for key " + this.mm006Dm006D006D006D + " is " + this.a0061aaaaa + " the value retrieved before is " + this.mmm006D006D006D006D);
        return nenenee.rr00720072r00720072(this.mmm006D006D006D006D) ? (nenenee.r0072r0072r00720072(this.m006Dm006D006D006D006D) && this.mm006D006D006D006D006D) || nenenee.r0072r0072r00720072(this.a0061aaaaa) : (!this.mmm006D006D006D006D.equalsIgnoreCase(this.m006Dm006D006D006D006D) && this.mm006D006D006D006D006D) || !this.mmm006D006D006D006D.equalsIgnoreCase(this.a0061aaaaa);
    }
}