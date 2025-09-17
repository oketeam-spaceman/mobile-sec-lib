package com.threatmetrix.internal.rl.profiling;

import com.threatmetrix.internal.rl.profiling.nnnnnen;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import javax.annotation.Nullable;

/* loaded from: classes8.dex */
public class nnneene {
    private static final String i00690069i0069i0069 = "selinuxfs";
    private static final String ii0069i0069i0069 = nnnnnen.yy0079y0079y0079(nnneene.class);
    private static final int iii00690069i0069 = 10;

    private nnneene() {
    }

    @Nullable
    public static neneene r00720072rr0072r() {
        try {
            String strRr0072rr0072r = rr0072rr0072r();
            if (strRr0072rr0072r == null) {
                return rrr0072r0072r() ? neneene.UNKNOWN : neneene.NONE;
            }
            File file = new File(strRr0072rr0072r + "/enforce");
            if (r0072r0072r0072r(file) == neneene.UNKNOWN) {
                nnnnnen.nennnen.y00790079yy0079y(ii0069i0069i0069, "Can't read enforce file {}");
                if (file.exists()) {
                    return neneene.ENFORCING;
                }
            }
            return neneene.UNKNOWN;
        } catch (IOException unused) {
            return neneene.UNKNOWN;
        }
    }

    private static neneene r0072r0072r0072r(File file) throws IOException {
        byte[] bArr = new byte[10];
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                int i2 = fileInputStream.read(bArr);
                if (i2 >= 10) {
                    neneene neneeneVar = neneene.UNKNOWN;
                    fileInputStream.close();
                    return neneeneVar;
                }
                if ("1".equalsIgnoreCase(new String(Arrays.copyOf(bArr, i2)))) {
                    neneene neneeneVar2 = neneene.ENFORCING;
                    fileInputStream.close();
                    return neneeneVar2;
                }
                neneene neneeneVar3 = neneene.PERMISSIVE;
                fileInputStream.close();
                return neneeneVar3;
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e2) {
            nnnnnen.nennnen.yyy0079y0079y(ii0069i0069i0069, "Fail to open file {}", e2.toString());
            return neneene.UNKNOWN;
        } catch (SecurityException e3) {
            nnnnnen.nennnen.y00790079yy0079y(ii0069i0069i0069, e3.toString());
            return neneene.UNKNOWN;
        }
    }

    private static String rr0072rr0072r() throws IOException {
        try {
            FileInputStream fileInputStream = new FileInputStream("/proc/mounts");
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        fileInputStream.close();
                        return null;
                    }
                    String[] strArrSplit = line.split(" ");
                    if (strArrSplit.length >= 3 && "selinuxfs".equals(strArrSplit[2])) {
                        String str = strArrSplit[1];
                        fileInputStream.close();
                        return str;
                    }
                }
            } finally {
            }
        } catch (SecurityException e2) {
            nnnnnen.nennnen.y00790079yy0079y(ii0069i0069i0069, e2.toString());
            return null;
        }
    }

    private static boolean rrr0072r0072r() throws IOException {
        String line;
        try {
            FileInputStream fileInputStream = new FileInputStream("/proc/filesystems");
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
                do {
                    line = bufferedReader.readLine();
                    if (line == null) {
                        fileInputStream.close();
                        return false;
                    }
                } while (!line.contains("selinuxfs"));
                fileInputStream.close();
                return true;
            } finally {
            }
        } catch (SecurityException e2) {
            nnnnnen.nennnen.y00790079yy0079y(ii0069i0069i0069, e2.toString());
            return false;
        }
    }
}