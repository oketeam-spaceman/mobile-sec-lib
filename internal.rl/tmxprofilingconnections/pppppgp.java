package com.threatmetrix.internal.rl.tmxprofilingconnections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/* loaded from: classes8.dex */
public class pppppgp {
    private static char[] c006300630063c00630063 = null;
    public static boolean c00630063cc00630063 = false;
    private static List<ppppppg> c0063c0063c00630063 = null;
    private static int cc00630063c00630063 = 0;
    private static List<ppggpgp> ccc0063c00630063 = null;
    public static int g00670067ggg0067 = 2;
    public static int g0067gggg0067 = 0;
    public static int gg0067ggg0067 = 1;
    public static int gggggg0067 = 17;

    public static class pgggggp extends ppppppg {
        public static int e0065ee006500650065 = 1;
        public static int ee00650065e00650065 = 2;
        public static int eee0065e00650065 = 22;
        public static int eeee006500650065;

        public static int e006500650065e00650065() {
            return 78;
        }

        public static int e0065e0065e00650065() {
            return 1;
        }

        @Override // com.threatmetrix.internal.rl.tmxprofilingconnections.pppppgp.ppppppg
        public String rrrr00720072r(String str, char c2, char c3) {
            int[] iArr = new int[str.length()];
            pggggpp pggggppVar = new pggggpp(str);
            int i2 = 0;
            while (pggggppVar.rr00720072r0072r()) {
                int iR0072r0072r0072r = pggggppVar.r0072r0072r0072r();
                pgggppg pgggppgVarR0072rrrr0072 = pgggppg.r0072rrrr0072(iR0072r0072r0072r);
                iArr[i2] = pgggppgVarR0072rrrr0072.r0072rrr0072r(pgggppgVarR0072rrrr0072.r00720072rr0072r(iR0072r0072r0072r) + c2 + i2 + c3);
                i2++;
            }
            String str2 = new String(iArr, 0, i2);
            int i3 = eee0065e00650065;
            if ((i3 * (e0065e0065e00650065() + i3)) % ee00650065e00650065 != 0) {
                int iE006500650065e00650065 = e006500650065e00650065();
                eee0065e00650065 = iE006500650065e00650065;
                if (((e0065ee006500650065 + iE006500650065e00650065) * iE006500650065e00650065) % ee00650065e00650065 != eeee006500650065) {
                    eee0065e00650065 = 96;
                    eeee006500650065 = 12;
                }
                ee00650065e00650065 = 9;
            }
            return str2;
        }
    }

    public static class pgggpgp extends ppppppg {
        public static int e0065e0065eee = 66;
        public static int ee00650065eee = 0;
        public static int ee0065e0065ee = 1;
        public static int eeee0065ee = 2;

        public static int e006500650065eee() {
            return 1;
        }

        public static int e0065ee0065ee() {
            return 64;
        }

        @Override // com.threatmetrix.internal.rl.tmxprofilingconnections.pppppgp.ppppppg
        public String rrrr00720072r(String str, char c2, char c3) {
            int[] iArr = new int[str.length()];
            pggggpp pggggppVar = new pggggpp(str);
            int i2 = 0;
            while (pggggppVar.rr00720072r0072r()) {
                int iR0072r0072r0072r = pggggppVar.r0072r0072r0072r();
                pgggppg pgggppgVarR0072rrrr0072 = pgggppg.r0072rrrr0072(iR0072r0072r0072r);
                int iR00720072rr0072r = pgggppgVarR0072rrrr0072.r00720072rr0072r(iR0072r0072r0072r);
                if (((e0065e0065eee + e006500650065eee()) * e0065e0065eee) % eeee0065ee != ee00650065eee) {
                    e0065e0065eee = e0065ee0065ee();
                    ee00650065eee = 27;
                }
                int iR0072rrr0072r = pgggppgVarR0072rrrr0072.r0072rrr0072r(iR00720072rr0072r + ((i2 * c3) ^ c2));
                int i3 = e0065e0065eee;
                if ((i3 * (ee0065e0065ee + i3)) % eeee0065ee != 0) {
                    e0065e0065eee = 29;
                    ee00650065eee = 30;
                }
                iArr[i2] = iR0072rrr0072r;
                i2++;
            }
            return new String(iArr, 0, i2);
        }
    }

    public static class pggpggp extends ppggpgp {
        public static int e00650065006500650065e = 2;
        public static int e0065e006500650065e = 0;
        public static int ee0065006500650065e = 1;
        public static int eee006500650065e = 57;

        public static int e0065eeee0065() {
            return 2;
        }

        public static int eeeeee0065() {
            return 4;
        }

        @Override // com.threatmetrix.internal.rl.tmxprofilingconnections.pppppgp.ppggpgp
        public String r007200720072r0072r(String str, char c2) {
            int length = str.length();
            int i2 = eee006500650065e;
            if (((ee0065006500650065e + i2) * i2) % e00650065006500650065e != e0065e006500650065e) {
                eee006500650065e = eeeeee0065();
                e0065e006500650065e = eeeeee0065();
            }
            int[] iArr = new int[length];
            pggggpp pggggppVar = new pggggpp(str);
            int i3 = 0;
            while (pggggppVar.rr00720072r0072r()) {
                int iR0072r0072r0072r = pggggppVar.r0072r0072r0072r();
                pgggppg pgggppgVarR0072rrrr0072 = pgggppg.r0072rrrr0072(iR0072r0072r0072r);
                int iR00720072rr0072r = pgggppgVarR0072rrrr0072.r00720072rr0072r(iR0072r0072r0072r);
                char[] cArr = pppppgp.c006300630063c00630063;
                int i4 = eee006500650065e;
                if ((i4 * (ee0065006500650065e + i4)) % e0065eeee0065() != 0) {
                    eee006500650065e = 23;
                    e0065e006500650065e = 3;
                }
                iArr[i3] = pgggppgVarR0072rrrr0072.r0072rrr0072r(iR00720072rr0072r + (cArr[i3 % pppppgp.c006300630063c00630063.length] ^ ((c2 + c2) + i3)));
                i3++;
            }
            return new String(iArr, 0, i3);
        }
    }

    public static class pggppgp extends ppggpgp {
        public static int g00670067gg00670067 = 1;
        public static int g0067ggg00670067 = 25;
        public static int gg0067gg00670067 = 0;
        public static int ggg0067g00670067 = 2;

        public static int g0067g0067g00670067() {
            return 1;
        }

        public static int gg00670067g00670067() {
            return 28;
        }

        @Override // com.threatmetrix.internal.rl.tmxprofilingconnections.pppppgp.ppggpgp
        public String r007200720072r0072r(String str, char c2) {
            int[] iArr = new int[str.length()];
            pggggpp pggggppVar = new pggggpp(str);
            int i2 = 0;
            while (pggggppVar.rr00720072r0072r()) {
                int iR0072r0072r0072r = pggggppVar.r0072r0072r0072r();
                pgggppg pgggppgVarR0072rrrr0072 = pgggppg.r0072rrrr0072(iR0072r0072r0072r);
                int iR00720072rr0072r = pgggppgVarR0072rrrr0072.r00720072rr0072r(iR0072r0072r0072r);
                int i3 = g0067ggg00670067;
                if ((i3 * (g0067g0067g00670067() + i3)) % ggg0067g00670067 != 0) {
                    g0067ggg00670067 = 70;
                    gg0067gg00670067 = gg00670067g00670067();
                }
                iArr[i2] = pgggppgVarR0072rrrr0072.r0072rrr0072r(iR00720072rr0072r - (c2 + i2));
                i2++;
                int i4 = g0067ggg00670067;
                if (((g00670067gg00670067 + i4) * i4) % ggg0067g00670067 != gg0067gg00670067) {
                    g0067ggg00670067 = 73;
                    gg0067gg00670067 = 4;
                }
            }
            return new String(iArr, 0, i2);
        }
    }

    public static class pggpppg extends ppggpgp {
        public static int i006900690069iii = 16;
        public static int i00690069i0069ii = 0;
        public static int iii00690069ii = 2;
        public static int iiii0069ii = 1;

        public static int i0069ii0069ii() {
            return 2;
        }

        public static int ii0069i0069ii() {
            return 65;
        }

        @Override // com.threatmetrix.internal.rl.tmxprofilingconnections.pppppgp.ppggpgp
        public String r007200720072r0072r(String str, char c2) {
            int[] iArr = new int[str.length()];
            pggggpp pggggppVar = new pggggpp(str);
            int i2 = 0;
            while (pggggppVar.rr00720072r0072r()) {
                int iR0072r0072r0072r = pggggppVar.r0072r0072r0072r();
                pgggppg pgggppgVarR0072rrrr0072 = pgggppg.r0072rrrr0072(iR0072r0072r0072r);
                int iR0072rrr0072r = pgggppgVarR0072rrrr0072.r0072rrr0072r(pgggppgVarR0072rrrr0072.r00720072rr0072r(iR0072r0072r0072r) + c2 + i2);
                int i3 = i006900690069iii;
                if ((i3 * (iiii0069ii + i3)) % i0069ii0069ii() != 0) {
                    i006900690069iii = 31;
                    iiii0069ii = ii0069i0069ii();
                }
                iArr[i2] = iR0072rrr0072r;
                i2++;
            }
            return new String(iArr, 0, i2);
        }
    }

    public static class pgpgggp extends ppggpgp {
        public static int e006500650065ee0065 = 49;
        public static int ee0065e0065e0065 = 2;
        public static int eee00650065e0065 = 1;
        public static int eeee0065e0065;

        public static int e00650065e0065e0065() {
            return 37;
        }

        public static int e0065e00650065e0065() {
            return 2;
        }

        public static int e0065ee0065e0065() {
            return 1;
        }

        @Override // com.threatmetrix.internal.rl.tmxprofilingconnections.pppppgp.ppggpgp
        public String r007200720072r0072r(String str, char c2) {
            int[] iArr = new int[str.length()];
            pggggpp pggggppVar = new pggggpp(str);
            int i2 = 0;
            while (pggggppVar.rr00720072r0072r()) {
                int iR0072r0072r0072r = pggggppVar.r0072r0072r0072r();
                pgggppg pgggppgVarR0072rrrr0072 = pgggppg.r0072rrrr0072(iR0072r0072r0072r);
                iArr[i2] = pgggppgVarR0072rrrr0072.r0072rrr0072r(pgggppgVarR0072rrrr0072.r00720072rr0072r(iR0072r0072r0072r) - ((c2 + c2) + i2));
                i2++;
                if (((e006500650065ee0065 + e0065ee0065e0065()) * e006500650065ee0065) % ee0065e0065e0065 != eeee0065e0065) {
                    e006500650065ee0065 = e00650065e0065e0065();
                    eeee0065e0065 = e00650065e0065e0065();
                }
            }
            return new String(iArr, 0, i2);
        }
    }

    public static class pgpgpgp extends ppppppg {
        public static int e0065eeeee = 1;
        public static int eee0065eee = 2;
        public static int g0067g0067006700670067 = 2;
        public static int gg00670067006700670067;

        public static int e00650065eeee() {
            return 17;
        }

        public static int ee0065eeee() {
            return 2;
        }

        @Override // com.threatmetrix.internal.rl.tmxprofilingconnections.pppppgp.ppppppg
        public String rrrr00720072r(String str, char c2, char c3) {
            int[] iArr = new int[str.length()];
            pggggpp pggggppVar = new pggggpp(str);
            int i2 = 0;
            while (pggggppVar.rr00720072r0072r()) {
                int iR0072r0072r0072r = pggggppVar.r0072r0072r0072r();
                pgggppg pgggppgVarR0072rrrr0072 = pgggppg.r0072rrrr0072(iR0072r0072r0072r);
                iArr[i2] = pgggppgVarR0072rrrr0072.r0072rrr0072r((pgggppgVarR0072rrrr0072.r00720072rr0072r(iR0072r0072r0072r) - (c2 + i2)) - c3);
                i2++;
                int i3 = g0067g0067006700670067;
                if (((e0065eeeee + i3) * i3) % ee0065eeee() != gg00670067006700670067) {
                    g0067g0067006700670067 = e00650065eeee();
                    gg00670067006700670067 = e00650065eeee();
                }
            }
            return new String(iArr, 0, i2);
        }
    }

    public static class pgppggp extends ppggpgp {
        public static int e00650065ee0065e = 1;
        public static int e0065eee0065e = 58;
        public static int ee0065ee0065e = 0;
        public static int eee0065e0065e = 2;

        public static int e0065e0065e0065e() {
            return 87;
        }

        @Override // com.threatmetrix.internal.rl.tmxprofilingconnections.pppppgp.ppggpgp
        public String r007200720072r0072r(String str, char c2) {
            int[] iArr = new int[str.length()];
            pggggpp pggggppVar = new pggggpp(str);
            int i2 = 0;
            while (pggggppVar.rr00720072r0072r()) {
                int iR0072r0072r0072r = pggggppVar.r0072r0072r0072r();
                int i3 = e0065eee0065e;
                if (((e00650065ee0065e + i3) * i3) % eee0065e0065e != 0) {
                    e0065eee0065e = 80;
                    ee0065ee0065e = e0065e0065e0065e();
                }
                if (((i3 + e00650065ee0065e) * e0065eee0065e) % eee0065e0065e != ee0065ee0065e) {
                    e0065eee0065e = 76;
                    ee0065ee0065e = e0065e0065e0065e();
                }
                pgggppg pgggppgVarR0072rrrr0072 = pgggppg.r0072rrrr0072(iR0072r0072r0072r);
                iArr[i2] = pgggppgVarR0072rrrr0072.r0072rrr0072r(pgggppgVarR0072rrrr0072.r00720072rr0072r(iR0072r0072r0072r) - (((c2 + c2) + c2) + i2));
                i2++;
            }
            return new String(iArr, 0, i2);
        }
    }

    public static class pgpppgp extends ppggpgp {
        public static int g0067gg0067g0067 = 1;
        public static int gg0067g0067g0067 = 2;
        public static int gggg0067g0067 = 99;

        public static int g00670067g0067g0067() {
            return 36;
        }

        @Override // com.threatmetrix.internal.rl.tmxprofilingconnections.pppppgp.ppggpgp
        public String r007200720072r0072r(String str, char c2) {
            int[] iArr = new int[str.length()];
            pggggpp pggggppVar = new pggggpp(str);
            int i2 = 0;
            while (pggggppVar.rr00720072r0072r()) {
                int iR0072r0072r0072r = pggggppVar.r0072r0072r0072r();
                pgggppg pgggppgVarR0072rrrr0072 = pgggppg.r0072rrrr0072(iR0072r0072r0072r);
                iArr[i2] = pgggppgVarR0072rrrr0072.r0072rrr0072r(pgggppgVarR0072rrrr0072.r00720072rr0072r(iR0072r0072r0072r) - (pppppgp.c006300630063c00630063[i2 % pppppgp.c006300630063c00630063.length] ^ (c2 + i2)));
                int i3 = gggg0067g0067;
                int i4 = g0067gg0067g0067;
                int i5 = gg0067g0067g0067;
                int i6 = ((i3 + i4) * i3) % i5;
                if ((i3 * (i4 + i3)) % i5 != 0) {
                    gggg0067g0067 = 68;
                    g0067gg0067g0067 = g00670067g0067g0067();
                }
                if (i6 != 0) {
                    gggg0067g0067 = g00670067g0067g0067();
                    g0067gg0067g0067 = g00670067g0067g0067();
                }
                i2++;
            }
            return new String(iArr, 0, i2);
        }
    }

    public static class pgppppg extends ppppppg {
        public static int e00650065e006500650065 = 0;
        public static int e0065e0065006500650065 = 2;
        public static int ee0065e006500650065 = 20;
        public static int i0069iiiii = 1;

        public static int ee00650065006500650065() {
            return 70;
        }

        public static int eee0065006500650065() {
            return 1;
        }

        @Override // com.threatmetrix.internal.rl.tmxprofilingconnections.pppppgp.ppppppg
        public String rrrr00720072r(String str, char c2, char c3) {
            int[] iArr = new int[str.length()];
            pggggpp pggggppVar = new pggggpp(str);
            int i2 = ee0065e006500650065;
            if (((i0069iiiii + i2) * i2) % e0065e0065006500650065 != e00650065e006500650065) {
                ee0065e006500650065 = 83;
                e00650065e006500650065 = 30;
            }
            int i3 = 0;
            while (pggggppVar.rr00720072r0072r()) {
                int iR0072r0072r0072r = pggggppVar.r0072r0072r0072r();
                pgggppg pgggppgVarR0072rrrr0072 = pgggppg.r0072rrrr0072(iR0072r0072r0072r);
                iArr[i3] = pgggppgVarR0072rrrr0072.r0072rrr0072r(pgggppgVarR0072rrrr0072.r00720072rr0072r(iR0072r0072r0072r) - ((i3 * c3) ^ c2));
                i3++;
                if (((ee0065e006500650065 + eee0065006500650065()) * ee0065e006500650065) % e0065e0065006500650065 != e00650065e006500650065) {
                    ee0065e006500650065 = ee00650065006500650065();
                    e00650065e006500650065 = 28;
                }
            }
            return new String(iArr, 0, i3);
        }
    }

    public static class ppggggp extends ppppppg {
        public static int e0065006500650065e0065 = 0;
        public static int e0065eee00650065 = 2;
        public static int ee006500650065e0065 = 34;
        public static int eeeee00650065 = 1;

        public static int e00650065ee00650065() {
            return 2;
        }

        public static int ee0065ee00650065() {
            return 27;
        }

        @Override // com.threatmetrix.internal.rl.tmxprofilingconnections.pppppgp.ppppppg
        public String rrrr00720072r(String str, char c2, char c3) {
            int[] iArr = new int[str.length()];
            pggggpp pggggppVar = new pggggpp(str);
            int i2 = 0;
            while (pggggppVar.rr00720072r0072r()) {
                int iR0072r0072r0072r = pggggppVar.r0072r0072r0072r();
                pgggppg pgggppgVarR0072rrrr0072 = pgggppg.r0072rrrr0072(iR0072r0072r0072r);
                int iR00720072rr0072r = pgggppgVarR0072rrrr0072.r00720072rr0072r(iR0072r0072r0072r);
                int i3 = ee006500650065e0065;
                if (((eeeee00650065 + i3) * i3) % e00650065ee00650065() != e0065006500650065e0065) {
                    ee006500650065e0065 = ee0065ee00650065();
                    e0065006500650065e0065 = ee0065ee00650065();
                }
                iArr[i2] = pgggppgVarR0072rrrr0072.r0072rrr0072r(iR00720072rr0072r + (pppppgp.c006300630063c00630063[i2 % pppppgp.c006300630063c00630063.length] ^ ((c2 + c2) + (i2 * c3))));
                i2++;
                int i4 = ee006500650065e0065;
                if (((eeeee00650065 + i4) * i4) % e0065eee00650065 != e0065006500650065e0065) {
                    ee006500650065e0065 = 84;
                    e0065006500650065e0065 = ee0065ee00650065();
                }
            }
            return new String(iArr, 0, i2);
        }
    }

    public static abstract class ppggpgp {
        public abstract String r007200720072r0072r(String str, char c2);
    }

    public static class ppgpggp extends ppggpgp {
        public static int e006500650065e0065e = 0;
        public static int e0065ee00650065e = 2;
        public static int ee00650065e0065e = 5;
        public static int eeee00650065e = 1;

        public static int e00650065e00650065e() {
            return 1;
        }

        public static int ee0065e00650065e() {
            return 52;
        }

        @Override // com.threatmetrix.internal.rl.tmxprofilingconnections.pppppgp.ppggpgp
        public String r007200720072r0072r(String str, char c2) {
            int[] iArr = new int[str.length()];
            pggggpp pggggppVar = new pggggpp(str);
            int i2 = 0;
            while (pggggppVar.rr00720072r0072r()) {
                int iR0072r0072r0072r = pggggppVar.r0072r0072r0072r();
                pgggppg pgggppgVarR0072rrrr0072 = pgggppg.r0072rrrr0072(iR0072r0072r0072r);
                if (((ee00650065e0065e + e00650065e00650065e()) * ee00650065e0065e) % e0065ee00650065e != e006500650065e0065e) {
                    ee00650065e0065e = ee0065e00650065e();
                    e006500650065e0065e = ee0065e00650065e();
                }
                iArr[i2] = pgggppgVarR0072rrrr0072.r0072rrr0072r(pgggppgVarR0072rrrr0072.r00720072rr0072r(iR0072r0072r0072r) + (c2 ^ i2));
                i2++;
                int i3 = ee00650065e0065e;
                if (((eeee00650065e + i3) * i3) % e0065ee00650065e != e006500650065e0065e) {
                    ee00650065e0065e = 75;
                    e006500650065e0065e = ee0065e00650065e();
                }
            }
            return new String(iArr, 0, i2);
        }
    }

    public static class ppgppgp extends ppggpgp {
        public static int g0067006700670067g0067 = 2;
        public static int g0067g00670067g0067 = 0;
        public static int gg006700670067g0067 = 1;
        public static int ggg00670067g0067 = 48;

        public static int ggggg00670067() {
            return 98;
        }

        @Override // com.threatmetrix.internal.rl.tmxprofilingconnections.pppppgp.ppggpgp
        public String r007200720072r0072r(String str, char c2) {
            int[] iArr = new int[str.length()];
            pggggpp pggggppVar = new pggggpp(str);
            int i2 = 0;
            while (pggggppVar.rr00720072r0072r()) {
                int iR0072r0072r0072r = pggggppVar.r0072r0072r0072r();
                pgggppg pgggppgVarR0072rrrr0072 = pgggppg.r0072rrrr0072(iR0072r0072r0072r);
                int iR00720072rr0072r = pgggppgVarR0072rrrr0072.r00720072rr0072r(iR0072r0072r0072r);
                int i3 = c2 + c2;
                int i4 = ggg00670067g0067;
                if (((gg006700670067g0067 + i4) * i4) % g0067006700670067g0067 != g0067g00670067g0067) {
                    ggg00670067g0067 = ggggg00670067();
                    g0067g00670067g0067 = ggggg00670067();
                }
                iArr[i2] = pgggppgVarR0072rrrr0072.r0072rrr0072r(iR00720072rr0072r + i3 + i2);
                i2++;
                int i5 = ggg00670067g0067;
                if (((gg006700670067g0067 + i5) * i5) % g0067006700670067g0067 != g0067g00670067g0067) {
                    ggg00670067g0067 = ggggg00670067();
                    g0067g00670067g0067 = 85;
                }
            }
            return new String(iArr, 0, i2);
        }
    }

    public static class ppgpppg extends ppppppg {
        public static int i00690069iiii = 0;
        public static int i0069i0069iii = 2;
        public static int ii0069iiii = 75;
        public static int iii0069iii = 1;

        public static int ii00690069iii() {
            return 44;
        }

        @Override // com.threatmetrix.internal.rl.tmxprofilingconnections.pppppgp.ppppppg
        public String rrrr00720072r(String str, char c2, char c3) {
            int i2 = ii0069iiii;
            if (((iii0069iii + i2) * i2) % i0069i0069iii != i00690069iiii) {
                ii0069iiii = ii00690069iii();
                i00690069iiii = 59;
            }
            int[] iArr = new int[str.length()];
            pggggpp pggggppVar = new pggggpp(str);
            int i3 = 0;
            while (pggggppVar.rr00720072r0072r()) {
                int iR0072r0072r0072r = pggggppVar.r0072r0072r0072r();
                pgggppg pgggppgVarR0072rrrr0072 = pgggppg.r0072rrrr0072(iR0072r0072r0072r);
                iArr[i3] = pgggppgVarR0072rrrr0072.r0072rrr0072r((pgggppgVarR0072rrrr0072.r00720072rr0072r(iR0072r0072r0072r) + (c2 + i3)) - c3);
                i3++;
                if (((ii00690069iii() + iii0069iii) * ii00690069iii()) % i0069i0069iii != i00690069iiii) {
                    ii0069iiii = 83;
                    i00690069iiii = ii00690069iii();
                }
            }
            return new String(iArr, 0, i3);
        }
    }

    public static class pppgggp extends ppggpgp {
        public static int e00650065eee0065 = 0;
        public static int e0065e0065ee0065 = 2;
        public static int ee0065eee0065 = 56;
        public static int eee0065ee0065 = 1;

        public static int ee00650065ee0065() {
            return 35;
        }

        @Override // com.threatmetrix.internal.rl.tmxprofilingconnections.pppppgp.ppggpgp
        public String r007200720072r0072r(String str, char c2) {
            int[] iArr = new int[str.length()];
            pggggpp pggggppVar = new pggggpp(str);
            int i2 = ee0065eee0065;
            if (((eee0065ee0065 + i2) * i2) % e0065e0065ee0065 != e00650065eee0065) {
                ee0065eee0065 = ee00650065ee0065();
                e00650065eee0065 = ee00650065ee0065();
            }
            int i3 = 0;
            while (pggggppVar.rr00720072r0072r()) {
                int iR0072r0072r0072r = pggggppVar.r0072r0072r0072r();
                pgggppg pgggppgVarR0072rrrr0072 = pgggppg.r0072rrrr0072(iR0072r0072r0072r);
                int iR00720072rr0072r = pgggppgVarR0072rrrr0072.r00720072rr0072r(iR0072r0072r0072r);
                int i4 = c2 + c2;
                int i5 = ee0065eee0065;
                if ((i5 * (eee0065ee0065 + i5)) % e0065e0065ee0065 != 0) {
                    ee0065eee0065 = ee00650065ee0065();
                    e00650065eee0065 = ee00650065ee0065();
                }
                iArr[i3] = pgggppgVarR0072rrrr0072.r0072rrr0072r(iR00720072rr0072r + i4 + c2 + i3);
                i3++;
            }
            return new String(iArr, 0, i3);
        }
    }

    public static class pppgpgp extends ppppppg {
        public static int g006700670067g00670067 = 33;
        public static int gg0067g006700670067 = 2;
        public static int ggg0067006700670067 = 1;
        public static int gggg006700670067;

        public static int g00670067g006700670067() {
            return 98;
        }

        public static int g0067gg006700670067() {
            return 1;
        }

        @Override // com.threatmetrix.internal.rl.tmxprofilingconnections.pppppgp.ppppppg
        public String rrrr00720072r(String str, char c2, char c3) {
            int[] iArr = new int[str.length()];
            pggggpp pggggppVar = new pggggpp(str);
            int i2 = 0;
            while (pggggppVar.rr00720072r0072r()) {
                int iR0072r0072r0072r = pggggppVar.r0072r0072r0072r();
                pgggppg pgggppgVarR0072rrrr0072 = pgggppg.r0072rrrr0072(iR0072r0072r0072r);
                int iR00720072rr0072r = pgggppgVarR0072rrrr0072.r00720072rr0072r(iR0072r0072r0072r);
                int i3 = g006700670067g00670067;
                if ((i3 * (ggg0067006700670067 + i3)) % gg0067g006700670067 != 0) {
                    g006700670067g00670067 = g00670067g006700670067();
                    gggg006700670067 = 15;
                }
                char c4 = pppppgp.c006300630063c00630063[i2 % pppppgp.c006300630063c00630063.length];
                int i4 = (i2 * c3) + c2;
                if (((g006700670067g00670067 + g0067gg006700670067()) * g006700670067g00670067) % gg0067g006700670067 != gggg006700670067) {
                    g006700670067g00670067 = 19;
                    gggg006700670067 = g00670067g006700670067();
                }
                iArr[i2] = pgggppgVarR0072rrrr0072.r0072rrr0072r(iR00720072rr0072r - (c4 ^ i4));
                i2++;
            }
            return new String(iArr, 0, i2);
        }
    }

    public static class pppgppg extends ppggpgp {
        public static int i0069006900690069ii = 1;
        public static int i0069i00690069ii = 63;
        public static int ii006900690069ii = 0;
        public static int iiiii0069i = 2;

        public static int i0069iii0069i() {
            return 24;
        }

        public static int ii0069ii0069i() {
            return 0;
        }

        @Override // com.threatmetrix.internal.rl.tmxprofilingconnections.pppppgp.ppggpgp
        public String r007200720072r0072r(String str, char c2) {
            int[] iArr = new int[str.length()];
            pggggpp pggggppVar = new pggggpp(str);
            int i2 = i0069i00690069ii;
            if (((i0069006900690069ii + i2) * i2) % iiiii0069i != ii006900690069ii) {
                i0069i00690069ii = 28;
                ii006900690069ii = i0069iii0069i();
            }
            int i3 = 0;
            while (pggggppVar.rr00720072r0072r()) {
                int iR0072r0072r0072r = pggggppVar.r0072r0072r0072r();
                pgggppg pgggppgVarR0072rrrr0072 = pgggppg.r0072rrrr0072(iR0072r0072r0072r);
                int iR00720072rr0072r = pgggppgVarR0072rrrr0072.r00720072rr0072r(iR0072r0072r0072r);
                int i4 = c2 ^ i3;
                int i5 = i0069i00690069ii;
                if (((i0069006900690069ii + i5) * i5) % iiiii0069i != ii0069ii0069i()) {
                    i0069i00690069ii = i0069iii0069i();
                    ii006900690069ii = 25;
                }
                iArr[i3] = pgggppgVarR0072rrrr0072.r0072rrr0072r(iR00720072rr0072r - i4);
                i3++;
            }
            return new String(iArr, 0, i3);
        }
    }

    public static class ppppggp extends ppppppg {
        public static int e0065006500650065ee = 1;
        public static int e00650065e0065ee = 30;
        public static int ee006500650065ee = 2;
        public static int eee00650065ee;

        public static int e0065e00650065ee() {
            return 1;
        }

        public static int eeeee0065e() {
            return 97;
        }

        @Override // com.threatmetrix.internal.rl.tmxprofilingconnections.pppppgp.ppppppg
        public String rrrr00720072r(String str, char c2, char c3) {
            int[] iArr = new int[str.length()];
            pggggpp pggggppVar = new pggggpp(str);
            int i2 = 0;
            while (pggggppVar.rr00720072r0072r()) {
                int iR0072r0072r0072r = pggggppVar.r0072r0072r0072r();
                pgggppg pgggppgVarR0072rrrr0072 = pgggppg.r0072rrrr0072(iR0072r0072r0072r);
                int iR00720072rr0072r = pgggppgVarR0072rrrr0072.r00720072rr0072r(iR0072r0072r0072r);
                int i3 = e00650065e0065ee;
                if ((i3 * (e0065006500650065ee + i3)) % ee006500650065ee != 0) {
                    e00650065e0065ee = 46;
                    eee00650065ee = eeeee0065e();
                }
                iArr[i2] = pgggppgVarR0072rrrr0072.r0072rrr0072r((iR00720072rr0072r - (c2 + i2)) + c3);
                i2++;
                if (((e00650065e0065ee + e0065e00650065ee()) * e00650065e0065ee) % ee006500650065ee != eee00650065ee) {
                    e00650065e0065ee = 51;
                    eee00650065ee = 97;
                }
            }
            return new String(iArr, 0, i2);
        }
    }

    public static abstract class ppppppg {
        public abstract String rrrr00720072r(String str, char c2, char c3);
    }

    static {
        int i2 = gggggg0067;
        if ((i2 * (gg0067ggg0067 + i2)) % g00670067ggg0067 != 0) {
            int iGgg0067gg0067 = ggg0067gg0067();
            gggggg0067 = iGgg0067gg0067;
            if ((iGgg0067gg0067 * (gg0067ggg0067 + iGgg0067gg0067)) % g00670067ggg0067 != 0) {
                gggggg0067 = ggg0067gg0067();
                g0067gggg0067 = 98;
            }
            g0067gggg0067 = 19;
        }
        c00630063cc00630063 = true;
        cc00630063c00630063 = 86;
    }

    public static int g006700670067gg0067() {
        return 2;
    }

    public static int g0067g0067gg0067() {
        return 1;
    }

    public static int gg00670067gg0067() {
        return 0;
    }

    public static int ggg0067gg0067() {
        return 56;
    }

    public static String r00720072007200720072r(String str, char c2, char c3, char c4) {
        int i2 = gggggg0067;
        if (((gg0067ggg0067 + i2) * i2) % g00670067ggg0067 != g0067gggg0067) {
            gggggg0067 = ggg0067gg0067();
            g0067gggg0067 = 9;
        }
        int i3 = gggggg0067;
        if ((i3 * (gg0067ggg0067 + i3)) % g00670067ggg0067 != 0) {
            gggggg0067 = 49;
            g0067gggg0067 = 70;
        }
        return rrr007200720072r(str, c2, c3, c4).intern();
    }

    public static String r0072r007200720072r(String str, char c2, char c3) {
        return r0072rr00720072r(str, c2, c3).intern();
    }

    private static String r0072rr00720072r(String str, char c2, char c3) {
        rr0072007200720072r();
        try {
            ppggpgp ppggpgpVar = ccc0063c00630063.get(c3);
            int i2 = gggggg0067;
            int i3 = gg0067ggg0067;
            int i4 = g00670067ggg0067;
            int i5 = ((i2 + i3) * i2) % i4;
            int i6 = g0067gggg0067;
            if (i5 != i6) {
                if (((i3 + i2) * i2) % i4 != i6) {
                    gggggg0067 = ggg0067gg0067();
                    g0067gggg0067 = ggg0067gg0067();
                }
                gggggg0067 = ggg0067gg0067();
                g0067gggg0067 = 19;
            }
            return ppggpgpVar.r007200720072r0072r(str, c2);
        } catch (Exception unused) {
            return "";
        }
    }

    private static synchronized void rr0072007200720072r() {
        try {
            try {
                if (c00630063cc00630063) {
                    c00630063cc00630063 = false;
                    try {
                        char[] cArr = new char[46];
                        cArr[0] = 0;
                        cArr[1] = 25237;
                        cArr[2] = 25127;
                        cArr[3] = 25031;
                        cArr[4] = 24443;
                        cArr[5] = 24359;
                        cArr[6] = 24203;
                        int i2 = gggggg0067;
                        if (((gg0067ggg0067 + i2) * i2) % g00670067ggg0067 != g0067gggg0067) {
                            gggggg0067 = ggg0067gg0067();
                            g0067gggg0067 = ggg0067gg0067();
                        }
                        cArr[7] = 23671;
                        cArr[8] = 23593;
                        cArr[9] = 22993;
                        cArr[10] = 22871;
                        cArr[11] = 22769;
                        cArr[12] = 22691;
                        cArr[13] = 22573;
                        cArr[14] = 21683;
                        cArr[15] = 21589;
                        cArr[16] = 21517;
                        cArr[17] = 21407;
                        cArr[18] = 21319;
                        cArr[19] = 20183;
                        cArr[20] = 20113;
                        cArr[21] = 19267;
                        cArr[22] = 19181;
                        cArr[23] = 18541;
                        cArr[24] = 18451;
                        cArr[25] = 18367;
                        cArr[26] = 18269;
                        cArr[27] = 17419;
                        cArr[28] = 17341;
                        cArr[29] = 17231;
                        cArr[30] = 17123;
                        cArr[31] = 17029;
                        cArr[32] = 16937;
                        cArr[33] = 16843;
                        cArr[34] = 15803;
                        cArr[35] = 15733;
                        cArr[36] = 15643;
                        cArr[37] = 15551;
                        cArr[38] = 14249;
                        cArr[39] = 14143;
                        cArr[40] = 14011;
                        cArr[41] = 13907;
                        cArr[42] = 13829;
                        cArr[43] = 13723;
                        cArr[44] = 13669;
                        cArr[45] = 13553;
                        c006300630063c00630063 = cArr;
                        ccc0063c00630063 = new ArrayList(10);
                        c0063c0063c00630063 = new ArrayList(8);
                        ccc0063c00630063.add(new pggppgp());
                        ccc0063c00630063.add(new pgpgggp());
                        ccc0063c00630063.add(new pgppggp());
                        ccc0063c00630063.add(new pggpppg());
                        ccc0063c00630063.add(new ppgppgp());
                        ccc0063c00630063.add(new pppgggp());
                        ccc0063c00630063.add(new ppgpggp());
                        ccc0063c00630063.add(new pppgppg());
                        ccc0063c00630063.add(new pgpppgp());
                        ccc0063c00630063.add(new pggpggp());
                        c0063c0063c00630063.add(new ppppggp());
                        c0063c0063c00630063.add(new ppgpppg());
                        c0063c0063c00630063.add(new pgpgpgp());
                        c0063c0063c00630063.add(new pgggggp());
                        List<ppppppg> list = c0063c0063c00630063;
                        pgggpgp pgggpgpVar = new pgggpgp();
                        int i3 = gggggg0067;
                        if ((i3 * (gg0067ggg0067 + i3)) % g00670067ggg0067 != 0) {
                            gggggg0067 = 36;
                            g0067gggg0067 = ggg0067gg0067();
                        }
                        list.add(pgggpgpVar);
                        c0063c0063c00630063.add(new pgppppg());
                        int i4 = gggggg0067;
                        if (((gg0067ggg0067 + i4) * i4) % g00670067ggg0067 != gg00670067gg0067()) {
                            gggggg0067 = 7;
                            g0067gggg0067 = ggg0067gg0067();
                        }
                        c0063c0063c00630063.add(new pppgpgp());
                        c0063c0063c00630063.add(new ppggggp());
                        Collections.shuffle(ccc0063c00630063, new Random(cc00630063c00630063));
                        Collections.shuffle(c0063c0063c00630063, new Random(cc00630063c00630063));
                    } catch (Exception e2) {
                        throw e2;
                    }
                }
            } catch (Exception e3) {
                throw e3;
            }
        } catch (Exception e4) {
            throw e4;
        }
    }

    public static void rr0072r00720072r(int i2) {
        if (i2 > 128 || i2 < 0) {
            i2 = 0;
        }
        int i3 = gggggg0067;
        int i4 = (gg0067ggg0067 + i3) * i3;
        int iGgg0067gg0067 = ggg0067gg0067();
        int iG0067g0067gg0067 = iGgg0067gg0067 * (g0067g0067gg0067() + iGgg0067gg0067);
        int i5 = g00670067ggg0067;
        if (iG0067g0067gg0067 % i5 != 0) {
            gggggg0067 = 28;
            g0067gggg0067 = 63;
        }
        if (i4 % i5 != g0067gggg0067) {
            gggggg0067 = ggg0067gg0067();
            g0067gggg0067 = 97;
        }
        cc00630063c00630063 = i2;
    }

    private static String rrr007200720072r(String str, char c2, char c3, char c4) {
        rr0072007200720072r();
        int i2 = gggggg0067;
        if ((i2 * (gg0067ggg0067 + i2)) % g006700670067gg0067() != 0) {
            gggggg0067 = ggg0067gg0067();
            g0067gggg0067 = 12;
        }
        try {
            return c0063c0063c00630063.get(c4).rrrr00720072r(str, c2, c3);
        } catch (Exception unused) {
            return "";
        }
    }
}