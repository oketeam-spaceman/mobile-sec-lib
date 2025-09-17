package com.threatmetrix.internal.rl.profiling;

import android.os.Process;
import com.threatmetrix.internal.rl.profiling.vvvvvwv;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import javax.annotation.Nonnull;

/* loaded from: classes8.dex */
public class nnennee {
    private static final int l006C006C006Clll = 120;
    private static final int l006Cl006Clll = 32;
    private static final int l006Cll006Cll = 8192;
    private static final int ll006C006Clll = 48;
    private static final int ll006Cl006Cll = 1024;
    private static final int llll006Cll = 10;

    private nnennee() {
    }

    public static vvvvvwv.vwvvvwv r00720072007200720072r() {
        char c2;
        String strConcat = "lib".concat("TMXProfiling-RL-6.3-82-jni").concat(".so");
        char[] cArr = new char[8192];
        try {
            int i2 = -1;
            FileReader fileReader = new FileReader("/proc/" + Process.myPid() + "/maps");
            int i3 = -1;
            int i4 = 0;
            int length = -1;
            boolean z = false;
            int length2 = -1;
            boolean z2 = false;
            int iRr0072007200720072r = 0;
            int i5 = 0;
            while (true) {
                if (fileReader == null && i4 < 0) {
                    break;
                }
                if (z) {
                    do {
                        try {
                            c2 = cArr[iRr0072007200720072r];
                            iRr0072007200720072r++;
                        } catch (ArrayIndexOutOfBoundsException | SecurityException unused) {
                        }
                    } while (c2 != '\n');
                }
                i4 -= iRr0072007200720072r - i5;
                i5 = iRr0072007200720072r;
                while (fileReader != null && i4 < 1024) {
                    int iRrrrrr0072 = rrrrrr0072(cArr, i5, i4, fileReader);
                    if (iRrrrrr0072 < 0) {
                        fileReader = null;
                    } else {
                        i4 += iRrrrrr0072;
                    }
                    i5 = 0;
                }
                int iRr0072007200720072r2 = rr0072007200720072r(cArr, i5);
                boolean z3 = false;
                while (true) {
                    char c3 = cArr[iRr0072007200720072r2];
                    if (c3 == ' ') {
                        break;
                    }
                    if (c3 == 'x') {
                        z3 = true;
                    }
                    iRr0072007200720072r2++;
                }
                int i6 = iRr0072007200720072r2 + 1;
                if (z3) {
                    iRr0072007200720072r = rr0072007200720072r(cArr, rr0072007200720072r(cArr, i6));
                    if (cArr[iRr0072007200720072r] != '0' || cArr[iRr0072007200720072r + 1] != ' ') {
                        int iRr0072007200720072r3 = rr0072007200720072r(cArr, iRr0072007200720072r);
                        while (cArr[iRr0072007200720072r3] == ' ') {
                            iRr0072007200720072r3++;
                        }
                        int i7 = iRr0072007200720072r3;
                        while (cArr[i7] != '\n') {
                            i7++;
                        }
                        int i8 = i7 + 1;
                        String str = new String(cArr, iRr0072007200720072r3, i7 - iRr0072007200720072r3);
                        if (str.startsWith("/system")) {
                            i2++;
                            length = (int) (length + new File(str).length());
                        } else if (str.startsWith("/dev")) {
                            i3++;
                        } else if (str.endsWith(strConcat)) {
                            z2 = true;
                        } else {
                            i3++;
                            length2 = (int) (length2 + new File(str).length());
                        }
                        iRr0072007200720072r = i8;
                        z = false;
                    }
                } else {
                    iRr0072007200720072r = i6;
                }
                z = true;
            }
            return new vvvvvwv.vwvvvwv(i2, length, i3, length2, z2);
        } catch (FileNotFoundException unused2) {
            return new vvvvvwv.vwvvvwv(-1, -1, -1, -1, false);
        }
    }

    private static int rr0072007200720072r(char[] cArr, int i2) {
        char c2;
        do {
            c2 = cArr[i2];
            i2++;
        } while (c2 != ' ');
        return i2;
    }

    private static int rrrrrr0072(@Nonnull char[] cArr, int i2, int i3, @Nonnull FileReader fileReader) {
        if (i2 > 0) {
            System.arraycopy(cArr, i2, cArr, 0, i3);
        }
        try {
            int i4 = fileReader.read(cArr, i3, 8192 - i3);
            if (i4 > 0) {
                return i4;
            }
            fileReader.close();
            return -1;
        } catch (IOException unused) {
            return -1;
        }
    }
}