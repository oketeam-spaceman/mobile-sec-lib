package com.threatmetrix.internal.rl.profiling;

import android.content.Context;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import javax.annotation.Nonnull;

/* loaded from: classes8.dex */
public class ydydyyd {

    @Nonnull
    public final Context h0068h00680068h0068;

    public ydydyyd(@Nonnull Context context) {
        this.h0068h00680068h0068 = context;
    }

    public FileOutputStream g00670067g00670067g(@Nonnull String str) throws FileNotFoundException {
        return this.h0068h00680068h0068.openFileOutput(str, 0);
    }

    public String gg0067g00670067g() {
        return this.h0068h00680068h0068.getPackageName();
    }
}