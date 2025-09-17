package com.threatmetrix.internal.rl.profiling;

import javax.annotation.Nonnull;

/* loaded from: classes8.dex */
public class nneeeee {
    public static final String v007600760076vv0076 = "disableOptions";
    public static final String vv00760076vv0076 = "enableOptions";
    public static final String v0076vv0076v0076 = "sdkVersion";
    public static final String vvvv0076v0076 = "quietPeriod";
    private long vv0076v0076v0076 = 0;
    private long v00760076v0076v0076 = 0;
    private String vvv00760076v0076 = "";
    private int v0076v00760076v0076 = 0;

    public String k006B006B006Bkk006Bk() {
        return this.vvv00760076v0076;
    }

    public void k006B006Bk006Bk006Bk(String str) {
        this.vvv00760076v0076 = str;
    }

    public long k006Bk006Bkk006Bk() {
        return this.vv0076v0076v0076;
    }

    public void k006Bkk006Bk006Bk(long j2) {
        this.vv0076v0076v0076 = j2;
    }

    public int kk006B006Bkk006Bk() {
        return this.v0076v00760076v0076;
    }

    public void kk006Bk006Bk006Bk(int i2) {
        this.v0076v00760076v0076 = i2;
    }

    public boolean kkk006B006Bk006Bk(long j2, long j3, @Nonnull String str, int i2) {
        return (j2 == this.vv0076v0076v0076 && j3 == this.v00760076v0076v0076 && str.equals(this.vvv00760076v0076) && i2 == this.v0076v00760076v0076) ? false : true;
    }

    public long kkk006Bkk006Bk() {
        return this.v00760076v0076v0076;
    }

    public void kkkk006Bk006Bk(long j2) {
        this.v00760076v0076v0076 = j2;
    }
}