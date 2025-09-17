package com.threatmetrix.internal.rl.profiling;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/* loaded from: classes8.dex */
public class vvwwwvw {
    private static int b00620062b0062b0062 = 0;
    private static List<vvvwvww> b0062bb0062b0062 = null;
    private static List<vvwwwww> bb0062b0062b0062 = null;
    private static char[] bbb00620062b0062 = null;
    public static boolean bbbb0062b0062 = false;
    public static int h006800680068h0068hh = 2;
    public static int h0068h0068h0068hh = 0;
    public static int hh00680068h0068hh = 1;
    public static int hhh0068h0068hh = 46;

    public static class jhhjjjj extends vvvwvww {
        public static int h0068006800680068h00680068 = 0;
        public static int h0068hhh006800680068 = 2;
        public static int hh006800680068h00680068 = 37;
        public static int hhhhh006800680068 = 1;

        public static int hh0068hh006800680068() {
            return 76;
        }

        @Override // com.threatmetrix.internal.rl.profiling.vvwwwvw.vvvwvww
        public String qq0071qqqq0071(String str, char c2) {
            int[] iArr = new int[str.length()];
            vwvwwvw vwvwwvwVar = new vwvwwvw(str);
            int i2 = 0;
            while (vwvwwvwVar.q0071qqqqq0071()) {
                int i3 = hh006800680068h00680068;
                if (((hhhhh006800680068 + i3) * i3) % h0068hhh006800680068 != h0068006800680068h00680068) {
                    hh006800680068h00680068 = 66;
                    h0068006800680068h00680068 = hh0068hh006800680068();
                }
                int iQqqqqqq0071 = vwvwwvwVar.qqqqqqq0071();
                jhhhjjj jhhhjjjVarQqq00710071qq0071 = jhhhjjj.qqq00710071qq0071(iQqqqqqq0071);
                iArr[i2] = jhhhjjjVarQqq00710071qq0071.qqq0071007100710071q(jhhhjjjVarQqq00710071qq0071.qq00710071007100710071q(iQqqqqqq0071) + c2 + i2);
                i2++;
                int iHh0068hh006800680068 = hh0068hh006800680068();
                if ((iHh0068hh006800680068 * (hhhhh006800680068 + iHh0068hh006800680068)) % h0068hhh006800680068 != 0) {
                    hh006800680068h00680068 = hh0068hh006800680068();
                    h0068006800680068h00680068 = hh0068hh006800680068();
                }
            }
            return new String(iArr, 0, i2);
        }
    }

    public static class jhjjjjj extends vvwwwww {
        public static int h0068h0068hh00680068 = 1;
        public static int hhh0068hh00680068 = 24;
        public static int hhhh0068h00680068 = 2;

        public static int h006800680068hh00680068() {
            return 60;
        }

        public static int hh00680068hh00680068() {
            return 2;
        }

        @Override // com.threatmetrix.internal.rl.profiling.vvwwwvw.vvwwwww
        public String q00710071qqqq0071(String str, char c2, char c3) {
            int[] iArr = new int[str.length()];
            vwvwwvw vwvwwvwVar = new vwvwwvw(str);
            int i2 = 0;
            while (true) {
                boolean zQ0071qqqqq0071 = vwvwwvwVar.q0071qqqqq0071();
                int i3 = hhh0068hh00680068;
                if ((i3 * (h0068h0068hh00680068 + i3)) % hhhh0068h00680068 != 0) {
                    hhh0068hh00680068 = h006800680068hh00680068();
                    h0068h0068hh00680068 = h006800680068hh00680068();
                }
                if (!zQ0071qqqqq0071) {
                    return new String(iArr, 0, i2);
                }
                int iQqqqqqq0071 = vwvwwvwVar.qqqqqqq0071();
                jhhhjjj jhhhjjjVarQqq00710071qq0071 = jhhhjjj.qqq00710071qq0071(iQqqqqqq0071);
                iArr[i2] = jhhhjjjVarQqq00710071qq0071.qqq0071007100710071q(jhhhjjjVarQqq00710071qq0071.qq00710071007100710071q(iQqqqqqq0071) - ((i2 * c3) ^ c2));
                i2++;
                int i4 = hhh0068hh00680068;
                if ((i4 * (h0068h0068hh00680068 + i4)) % hh00680068hh00680068() != 0) {
                    hhh0068hh00680068 = h006800680068hh00680068();
                    h0068h0068hh00680068 = h006800680068hh00680068();
                }
            }
        }
    }

    public static class jjhjjjj extends vvwwwww {
        public static int h00680068h0068h00680068 = 1;
        public static int h0068hh0068h00680068 = 99;
        public static int hh0068h0068h00680068 = 0;
        public static int hhh00680068h00680068 = 2;

        public static int h0068h00680068h00680068() {
            return 60;
        }

        @Override // com.threatmetrix.internal.rl.profiling.vvwwwvw.vvwwwww
        public String q00710071qqqq0071(String str, char c2, char c3) {
            int[] iArr = new int[str.length()];
            vwvwwvw vwvwwvwVar = new vwvwwvw(str);
            int i2 = 0;
            while (vwvwwvwVar.q0071qqqqq0071()) {
                int iQqqqqqq0071 = vwvwwvwVar.qqqqqqq0071();
                jhhhjjj jhhhjjjVarQqq00710071qq0071 = jhhhjjj.qqq00710071qq0071(iQqqqqqq0071);
                int iQq00710071007100710071q = jhhhjjjVarQqq00710071qq0071.qq00710071007100710071q(iQqqqqqq0071);
                int i3 = h0068hh0068h00680068;
                if (((h00680068h0068h00680068 + i3) * i3) % hhh00680068h00680068 != hh0068h0068h00680068) {
                    h0068hh0068h00680068 = 85;
                    hh0068h0068h00680068 = h0068h00680068h00680068();
                }
                int iQqq0071007100710071q = jhhhjjjVarQqq00710071qq0071.qqq0071007100710071q((iQq00710071007100710071q + (c2 + i2)) - c3);
                int i4 = h0068hh0068h00680068;
                if ((i4 * (h00680068h0068h00680068 + i4)) % hhh00680068h00680068 != 0) {
                    h0068hh0068h00680068 = h0068h00680068h00680068();
                    hh0068h0068h00680068 = 64;
                }
                iArr[i2] = iQqq0071007100710071q;
                i2++;
            }
            return new String(iArr, 0, i2);
        }
    }

    public static class jjjhjjj extends vvvwvww {
        public static int h0068h0068h006800680068 = 2;
        public static int hh00680068h006800680068 = 42;
        public static int hhh0068h006800680068 = 1;

        public static int h00680068hh006800680068() {
            return 11;
        }

        @Override // com.threatmetrix.internal.rl.profiling.vvwwwvw.vvvwvww
        public String qq0071qqqq0071(String str, char c2) {
            int[] iArr = new int[str.length()];
            vwvwwvw vwvwwvwVar = new vwvwwvw(str);
            int i2 = 0;
            while (vwvwwvwVar.q0071qqqqq0071()) {
                int iQqqqqqq0071 = vwvwwvwVar.qqqqqqq0071();
                jhhhjjj jhhhjjjVarQqq00710071qq0071 = jhhhjjj.qqq00710071qq0071(iQqqqqqq0071);
                int iQqq0071007100710071q = jhhhjjjVarQqq00710071qq0071.qqq0071007100710071q(jhhhjjjVarQqq00710071qq0071.qq00710071007100710071q(iQqqqqqq0071) - (c2 ^ i2));
                int i3 = hh00680068h006800680068;
                if ((i3 * (hhh0068h006800680068 + i3)) % h0068h0068h006800680068 != 0) {
                    hh00680068h006800680068 = 58;
                    hhh0068h006800680068 = h00680068hh006800680068();
                }
                iArr[i2] = iQqq0071007100710071q;
                i2++;
            }
            return new String(iArr, 0, i2);
        }
    }

    public static class vvvvvww extends vvvwvww {
        public static int h00680068hhh0068h = 2;
        public static int h0068hhhh0068h = 0;
        public static int hh0068hhh0068h = 1;
        public static int hhhhhh0068h = 2;

        public static int hhh0068hh0068h() {
            return 76;
        }

        @Override // com.threatmetrix.internal.rl.profiling.vvwwwvw.vvvwvww
        public String qq0071qqqq0071(String str, char c2) {
            int[] iArr = new int[str.length()];
            vwvwwvw vwvwwvwVar = new vwvwwvw(str);
            int i2 = hhhhhh0068h;
            if (((hh0068hhh0068h + i2) * i2) % h00680068hhh0068h != h0068hhhh0068h) {
                hhhhhh0068h = 80;
                h0068hhhh0068h = hhh0068hh0068h();
            }
            int i3 = 0;
            while (vwvwwvwVar.q0071qqqqq0071()) {
                int iQqqqqqq0071 = vwvwwvwVar.qqqqqqq0071();
                jhhhjjj jhhhjjjVarQqq00710071qq0071 = jhhhjjj.qqq00710071qq0071(iQqqqqqq0071);
                int iQq00710071007100710071q = jhhhjjjVarQqq00710071qq0071.qq00710071007100710071q(iQqqqqqq0071);
                int i4 = hhhhhh0068h;
                if (((hh0068hhh0068h + i4) * i4) % h00680068hhh0068h != h0068hhhh0068h) {
                    hhhhhh0068h = 65;
                    h0068hhhh0068h = hhh0068hh0068h();
                }
                iArr[i3] = jhhhjjjVarQqq00710071qq0071.qqq0071007100710071q(iQq00710071007100710071q + c2 + c2 + i3);
                i3++;
            }
            return new String(iArr, 0, i3);
        }
    }

    public static class vvvvwww extends vvvwvww {
        public static int h006800680068hhh0068 = 0;
        public static int h0068hh0068hh0068 = 2;
        public static int hh00680068hhh0068 = 17;
        public static int hhhh0068hh0068 = 1;

        public static int hh0068h0068hh0068() {
            return 67;
        }

        @Override // com.threatmetrix.internal.rl.profiling.vvwwwvw.vvvwvww
        public String qq0071qqqq0071(String str, char c2) {
            int[] iArr = new int[str.length()];
            vwvwwvw vwvwwvwVar = new vwvwwvw(str);
            int i2 = 0;
            while (vwvwwvwVar.q0071qqqqq0071()) {
                int iQqqqqqq0071 = vwvwwvwVar.qqqqqqq0071();
                jhhhjjj jhhhjjjVarQqq00710071qq0071 = jhhhjjj.qqq00710071qq0071(iQqqqqqq0071);
                iArr[i2] = jhhhjjjVarQqq00710071qq0071.qqq0071007100710071q(jhhhjjjVarQqq00710071qq0071.qq00710071007100710071q(iQqqqqqq0071) + (c2 ^ i2));
                i2++;
                int i3 = hh00680068hhh0068;
                if (((hhhh0068hh0068 + i3) * i3) % h0068hh0068hh0068 != h006800680068hhh0068) {
                    hh00680068hhh0068 = 2;
                    h006800680068hhh0068 = hh0068h0068hh0068();
                    int i4 = hh00680068hhh0068;
                    if ((i4 * (hhhh0068hh0068 + i4)) % h0068hh0068hh0068 != 0) {
                        hh00680068hhh0068 = hh0068h0068hh0068();
                        h006800680068hhh0068 = hh0068h0068hh0068();
                    }
                }
            }
            return new String(iArr, 0, i2);
        }
    }

    public static abstract class vvvwvww {
        public abstract String qq0071qqqq0071(String str, char c2);
    }

    public static class vvvwwww extends vvwwwww {
        public static int h00680068h00680068h0068 = 0;
        public static int h0068h006800680068h0068 = 2;
        public static int hh0068h00680068h0068 = 43;
        public static int hhh006800680068h0068 = 1;

        public static int h00680068006800680068h0068() {
            return 1;
        }

        public static int hh0068006800680068h0068() {
            return 59;
        }

        @Override // com.threatmetrix.internal.rl.profiling.vvwwwvw.vvwwwww
        public String q00710071qqqq0071(String str, char c2, char c3) {
            int[] iArr = new int[str.length()];
            vwvwwvw vwvwwvwVar = new vwvwwvw(str);
            int i2 = 0;
            while (vwvwwvwVar.q0071qqqqq0071()) {
                int i3 = hh0068h00680068h0068;
                if (((hhh006800680068h0068 + i3) * i3) % h0068h006800680068h0068 != h00680068h00680068h0068) {
                    hh0068h00680068h0068 = hh0068006800680068h0068();
                    h00680068h00680068h0068 = 96;
                }
                int iQqqqqqq0071 = vwvwwvwVar.qqqqqqq0071();
                jhhhjjj jhhhjjjVarQqq00710071qq0071 = jhhhjjj.qqq00710071qq0071(iQqqqqqq0071);
                iArr[i2] = jhhhjjjVarQqq00710071qq0071.qqq0071007100710071q(jhhhjjjVarQqq00710071qq0071.qq00710071007100710071q(iQqqqqqq0071) + (vvwwwvw.qq00710071qqq0071()[i2 % vvwwwvw.qq00710071qqq0071().length] ^ ((c2 + c2) + (i2 * c3))));
                i2++;
            }
            return new String(iArr, 0, i2);
        }
    }

    public static class vvwvvww extends vvwwwww {
        public static int h00680068h0068h0068h = 1;
        public static int hh006800680068h0068h = 0;
        public static int hh0068h0068h0068h = 54;
        public static int hhh00680068h0068h = 2;

        public static int h0068h00680068h0068h() {
            return 24;
        }

        @Override // com.threatmetrix.internal.rl.profiling.vvwwwvw.vvwwwww
        public String q00710071qqqq0071(String str, char c2, char c3) {
            int[] iArr = new int[str.length()];
            vwvwwvw vwvwwvwVar = new vwvwwvw(str);
            int i2 = 0;
            while (vwvwwvwVar.q0071qqqqq0071()) {
                int iQqqqqqq0071 = vwvwwvwVar.qqqqqqq0071();
                jhhhjjj jhhhjjjVarQqq00710071qq0071 = jhhhjjj.qqq00710071qq0071(iQqqqqqq0071);
                int i3 = hh0068h0068h0068h;
                if ((i3 * (h00680068h0068h0068h + i3)) % hhh00680068h0068h != 0) {
                    hh0068h0068h0068h = h0068h00680068h0068h();
                    h00680068h0068h0068h = 71;
                }
                int iQqq0071007100710071q = jhhhjjjVarQqq00710071qq0071.qqq0071007100710071q(jhhhjjjVarQqq00710071qq0071.qq00710071007100710071q(iQqqqqqq0071) - (vvwwwvw.qq00710071qqq0071()[i2 % vvwwwvw.qq00710071qqq0071().length] ^ ((i2 * c3) + c2)));
                int i4 = hh0068h0068h0068h;
                if (((h00680068h0068h0068h + i4) * i4) % hhh00680068h0068h != hh006800680068h0068h) {
                    hh0068h0068h0068h = 63;
                    hh006800680068h0068h = h0068h00680068h0068h();
                }
                iArr[i2] = iQqq0071007100710071q;
                i2++;
            }
            return new String(iArr, 0, i2);
        }
    }

    public static class vvwvwww extends vvvwvww {
        public static int h0068006800680068hh0068 = 29;
        public static int h0068hhh0068h0068 = 1;
        public static int hh0068hh0068h0068 = 2;
        public static int hhhhh0068h0068;

        public static int h00680068hh0068h0068() {
            return 28;
        }

        @Override // com.threatmetrix.internal.rl.profiling.vvwwwvw.vvvwvww
        public String qq0071qqqq0071(String str, char c2) {
            int[] iArr = new int[str.length()];
            vwvwwvw vwvwwvwVar = new vwvwwvw(str);
            int i2 = 0;
            while (vwvwwvwVar.q0071qqqqq0071()) {
                int iQqqqqqq0071 = vwvwwvwVar.qqqqqqq0071();
                jhhhjjj jhhhjjjVarQqq00710071qq0071 = jhhhjjj.qqq00710071qq0071(iQqqqqqq0071);
                int iQq00710071007100710071q = jhhhjjjVarQqq00710071qq0071.qq00710071007100710071q(iQqqqqqq0071);
                int i3 = c2 + c2 + c2;
                int iH00680068hh0068h0068 = h00680068hh0068h0068();
                if ((iH00680068hh0068h0068 * (h0068hhh0068h0068 + iH00680068hh0068h0068)) % hh0068hh0068h0068 != 0) {
                    h0068006800680068hh0068 = h00680068hh0068h0068();
                    hhhhh0068h0068 = h00680068hh0068h0068();
                }
                int i4 = iQq00710071007100710071q + i3 + i2;
                int i5 = h0068006800680068hh0068;
                if (((h0068hhh0068h0068 + i5) * i5) % hh0068hh0068h0068 != hhhhh0068h0068) {
                    h0068006800680068hh0068 = h00680068hh0068h0068();
                    hhhhh0068h0068 = h00680068hh0068h0068();
                }
                iArr[i2] = jhhhjjjVarQqq00710071qq0071.qqq0071007100710071q(i4);
                i2++;
            }
            return new String(iArr, 0, i2);
        }
    }

    public static class vvwwvww extends vvwwwww {
        public static int h006800680068006800680068h = 2;
        public static int h0068h0068006800680068h = 0;
        public static int hh00680068006800680068h = 1;
        public static int hhh0068006800680068h = 9;

        public static int hhhhhhh0068() {
            return 72;
        }

        @Override // com.threatmetrix.internal.rl.profiling.vvwwwvw.vvwwwww
        public String q00710071qqqq0071(String str, char c2, char c3) {
            int[] iArr = new int[str.length()];
            vwvwwvw vwvwwvwVar = new vwvwwvw(str);
            int i2 = 0;
            while (vwvwwvwVar.q0071qqqqq0071()) {
                int iQqqqqqq0071 = vwvwwvwVar.qqqqqqq0071();
                jhhhjjj jhhhjjjVarQqq00710071qq0071 = jhhhjjj.qqq00710071qq0071(iQqqqqqq0071);
                iArr[i2] = jhhhjjjVarQqq00710071qq0071.qqq0071007100710071q((jhhhjjjVarQqq00710071qq0071.qq00710071007100710071q(iQqqqqqq0071) - (c2 + i2)) + c3);
                i2++;
                int i3 = hhh0068006800680068h;
                int i4 = hh00680068006800680068h;
                int i5 = h006800680068006800680068h;
                if (((i3 + i4) * i3) % i5 != h0068h0068006800680068h) {
                    if ((i3 * (i4 + i3)) % i5 != 0) {
                        hhh0068006800680068h = hhhhhhh0068();
                        h0068h0068006800680068h = hhhhhhh0068();
                    }
                    hhh0068006800680068h = 68;
                    h0068h0068006800680068h = 48;
                }
            }
            return new String(iArr, 0, i2);
        }
    }

    public static abstract class vvwwwww {
        public abstract String q00710071qqqq0071(String str, char c2, char c3);
    }

    public static class vwvvvww extends vvvwvww {
        public static int h006800680068hh0068h = 2;
        public static int h0068h0068hh0068h = 41;
        public static int hh00680068hh0068h = 1;

        public static int h0068hh0068h0068h() {
            return 80;
        }

        public static int hhhh0068h0068h() {
            return 2;
        }

        @Override // com.threatmetrix.internal.rl.profiling.vvwwwvw.vvvwvww
        public String qq0071qqqq0071(String str, char c2) {
            int[] iArr = new int[str.length()];
            vwvwwvw vwvwwvwVar = new vwvwwvw(str);
            int i2 = 0;
            while (vwvwwvwVar.q0071qqqqq0071()) {
                int iQqqqqqq0071 = vwvwwvwVar.qqqqqqq0071();
                jhhhjjj jhhhjjjVarQqq00710071qq0071 = jhhhjjj.qqq00710071qq0071(iQqqqqqq0071);
                int iQq00710071007100710071q = jhhhjjjVarQqq00710071qq0071.qq00710071007100710071q(iQqqqqqq0071);
                int i3 = h0068h0068hh0068h;
                if ((i3 * (hh00680068hh0068h + i3)) % h006800680068hh0068h != 0) {
                    h0068h0068hh0068h = 93;
                    hh00680068hh0068h = 51;
                    if ((93 * (51 + 93)) % hhhh0068h0068h() != 0) {
                        h0068h0068hh0068h = 28;
                        hh00680068hh0068h = h0068hh0068h0068h();
                    }
                }
                iArr[i2] = jhhhjjjVarQqq00710071qq0071.qqq0071007100710071q(iQq00710071007100710071q - (c2 + i2));
                i2++;
            }
            return new String(iArr, 0, i2);
        }
    }

    public static class vwvvwww extends vvvwvww {
        public static int h00680068h0068hh0068 = 22;
        public static int h0068h00680068hh0068 = 2;
        public static int hhh00680068hh0068 = 1;

        public static int hh006800680068hh0068() {
            return 33;
        }

        @Override // com.threatmetrix.internal.rl.profiling.vvwwwvw.vvvwvww
        public String qq0071qqqq0071(String str, char c2) {
            int[] iArr = new int[str.length()];
            vwvwwvw vwvwwvwVar = new vwvwwvw(str);
            int i2 = 0;
            while (vwvwwvwVar.q0071qqqqq0071()) {
                int iQqqqqqq0071 = vwvwwvwVar.qqqqqqq0071();
                jhhhjjj jhhhjjjVarQqq00710071qq0071 = jhhhjjj.qqq00710071qq0071(iQqqqqqq0071);
                int iQq00710071007100710071q = jhhhjjjVarQqq00710071qq0071.qq00710071007100710071q(iQqqqqqq0071);
                char c3 = vvwwwvw.qq00710071qqq0071()[i2 % vvwwwvw.qq00710071qqq0071().length];
                int i3 = h00680068h0068hh0068;
                if ((i3 * (hhh00680068hh0068 + i3)) % h0068h00680068hh0068 != 0) {
                    h00680068h0068hh0068 = hh006800680068hh0068();
                    hhh00680068hh0068 = 8;
                }
                iArr[i2] = jhhhjjjVarQqq00710071qq0071.qqq0071007100710071q(iQq00710071007100710071q + (c3 ^ ((c2 + c2) + i2)));
                i2++;
                int i4 = h00680068h0068hh0068;
                if ((i4 * (hhh00680068hh0068 + i4)) % h0068h00680068hh0068 != 0) {
                    h00680068h0068hh0068 = 9;
                    hhh00680068hh0068 = hh006800680068hh0068();
                }
            }
            return new String(iArr, 0, i2);
        }
    }

    public static class vwvwvww extends vvwwwww {
        public static int h006800680068h00680068h = 49;
        public static int h0068hh006800680068h = 1;
        public static int hh0068h006800680068h = 2;
        public static int hhhh006800680068h;

        public static int h00680068h006800680068h() {
            return 96;
        }

        @Override // com.threatmetrix.internal.rl.profiling.vvwwwvw.vvwwwww
        public String q00710071qqqq0071(String str, char c2, char c3) {
            int length = str.length();
            int i2 = h006800680068h00680068h;
            if (((h0068hh006800680068h + i2) * i2) % hh0068h006800680068h != hhhh006800680068h) {
                h006800680068h00680068h = 79;
                hhhh006800680068h = h00680068h006800680068h();
            }
            int[] iArr = new int[length];
            vwvwwvw vwvwwvwVar = new vwvwwvw(str);
            int i3 = 0;
            while (vwvwwvwVar.q0071qqqqq0071()) {
                int iQqqqqqq0071 = vwvwwvwVar.qqqqqqq0071();
                jhhhjjj jhhhjjjVarQqq00710071qq0071 = jhhhjjj.qqq00710071qq0071(iQqqqqqq0071);
                iArr[i3] = jhhhjjjVarQqq00710071qq0071.qqq0071007100710071q(jhhhjjjVarQqq00710071qq0071.qq00710071007100710071q(iQqqqqqq0071) + ((i3 * c3) ^ c2));
                i3++;
                int i4 = h006800680068h00680068h;
                if ((i4 * (h0068hh006800680068h + i4)) % hh0068h006800680068h != 0) {
                    h006800680068h00680068h = h00680068h006800680068h();
                    hhhh006800680068h = 35;
                }
            }
            return new String(iArr, 0, i3);
        }
    }

    public static class vwvwwww extends vvwwwww {
        public static int h0068hhhh00680068 = 1;
        public static int hh0068hhh00680068 = 2;
        public static int hhhhhh00680068 = 8;

        public static int h00680068hhh00680068() {
            return 38;
        }

        @Override // com.threatmetrix.internal.rl.profiling.vvwwwvw.vvwwwww
        public String q00710071qqqq0071(String str, char c2, char c3) {
            int[] iArr = new int[str.length()];
            vwvwwvw vwvwwvwVar = new vwvwwvw(str);
            int i2 = hhhhhh00680068;
            if ((i2 * (h0068hhhh00680068 + i2)) % hh0068hhh00680068 != 0) {
                hhhhhh00680068 = h00680068hhh00680068();
                h0068hhhh00680068 = 54;
            }
            int i3 = 0;
            while (vwvwwvwVar.q0071qqqqq0071()) {
                int iQqqqqqq0071 = vwvwwvwVar.qqqqqqq0071();
                jhhhjjj jhhhjjjVarQqq00710071qq0071 = jhhhjjj.qqq00710071qq0071(iQqqqqqq0071);
                iArr[i3] = jhhhjjjVarQqq00710071qq0071.qqq0071007100710071q(jhhhjjjVarQqq00710071qq0071.qq00710071007100710071q(iQqqqqqq0071) + c2 + i3 + c3);
                i3++;
                int i4 = hhhhhh00680068;
                if ((i4 * (h0068hhhh00680068 + i4)) % hh0068hhh00680068 != 0) {
                    hhhhhh00680068 = 50;
                    h0068hhhh00680068 = 18;
                }
            }
            return new String(iArr, 0, i3);
        }
    }

    public static class vwwvvww extends vvwwwww {
        public static int h0068006800680068h0068h = 49;
        public static int h0068hhh00680068h = 1;
        public static int hh0068hh00680068h = 2;
        public static int hhhhh00680068h;

        public static int h00680068hh00680068h() {
            return 89;
        }

        public static int h0068h0068h00680068h() {
            return 1;
        }

        public static int hh00680068h00680068h() {
            return 2;
        }

        public static int hhh0068h00680068h() {
            return 0;
        }

        @Override // com.threatmetrix.internal.rl.profiling.vvwwwvw.vvwwwww
        public String q00710071qqqq0071(String str, char c2, char c3) {
            int[] iArr = new int[str.length()];
            vwvwwvw vwvwwvwVar = new vwvwwvw(str);
            int i2 = 0;
            while (vwvwwvwVar.q0071qqqqq0071()) {
                int iQqqqqqq0071 = vwvwwvwVar.qqqqqqq0071();
                int i3 = h0068006800680068h0068h;
                if (((h0068hhh00680068h + i3) * i3) % hh0068hh00680068h != hhhhh00680068h) {
                    h0068006800680068h0068h = 60;
                    hhhhh00680068h = h00680068hh00680068h();
                }
                jhhhjjj jhhhjjjVarQqq00710071qq0071 = jhhhjjj.qqq00710071qq0071(iQqqqqqq0071);
                int iQqq0071007100710071q = jhhhjjjVarQqq00710071qq0071.qqq0071007100710071q((jhhhjjjVarQqq00710071qq0071.qq00710071007100710071q(iQqqqqqq0071) - (c2 + i2)) - c3);
                if (((h0068006800680068h0068h + h0068h0068h00680068h()) * h0068006800680068h0068h) % hh00680068h00680068h() != hhh0068h00680068h()) {
                    h0068006800680068h0068h = 35;
                    hhhhh00680068h = h00680068hh00680068h();
                }
                iArr[i2] = iQqq0071007100710071q;
                i2++;
            }
            return new String(iArr, 0, i2);
        }
    }

    public static class vwwvwww extends vvvwvww {
        public static int h006800680068h0068h0068 = 2;
        public static int h0068hh00680068h0068 = 0;
        public static int hh00680068h0068h0068 = 1;
        public static int hhh0068h0068h0068 = 47;

        public static int h0068h0068h0068h0068() {
            return 0;
        }

        public static int hhhh00680068h0068() {
            return 93;
        }

        @Override // com.threatmetrix.internal.rl.profiling.vvwwwvw.vvvwvww
        public String qq0071qqqq0071(String str, char c2) {
            int[] iArr = new int[str.length()];
            vwvwwvw vwvwwvwVar = new vwvwwvw(str);
            int i2 = hhh0068h0068h0068;
            if (((hh00680068h0068h0068 + i2) * i2) % h006800680068h0068h0068 != h0068hh00680068h0068) {
                hhh0068h0068h0068 = hhhh00680068h0068();
                h0068hh00680068h0068 = hhhh00680068h0068();
            }
            int i3 = 0;
            while (vwvwwvwVar.q0071qqqqq0071()) {
                int iQqqqqqq0071 = vwvwwvwVar.qqqqqqq0071();
                jhhhjjj jhhhjjjVarQqq00710071qq0071 = jhhhjjj.qqq00710071qq0071(iQqqqqqq0071);
                int iQq00710071007100710071q = jhhhjjjVarQqq00710071qq0071.qq00710071007100710071q(iQqqqqqq0071) - ((c2 + c2) + i3);
                int i4 = hhh0068h0068h0068;
                if (((hh00680068h0068h0068 + i4) * i4) % h006800680068h0068h0068 != h0068h0068h0068h0068()) {
                    hhh0068h0068h0068 = hhhh00680068h0068();
                    hh00680068h0068h0068 = 45;
                }
                iArr[i3] = jhhhjjjVarQqq00710071qq0071.qqq0071007100710071q(iQq00710071007100710071q);
                i3++;
            }
            return new String(iArr, 0, i3);
        }
    }

    public static class vwwwvww extends vvvwvww {
        public static int h00680068hhhh0068 = 1;
        public static int h0068h0068hhh0068 = 89;
        public static int hh0068hhhh0068 = 0;
        public static int hhh0068hhh0068 = 2;

        public static int h0068hhhhh0068() {
            return 77;
        }

        @Override // com.threatmetrix.internal.rl.profiling.vvwwwvw.vvvwvww
        public String qq0071qqqq0071(String str, char c2) {
            int[] iArr = new int[str.length()];
            vwvwwvw vwvwwvwVar = new vwvwwvw(str);
            int i2 = 0;
            while (vwvwwvwVar.q0071qqqqq0071()) {
                int iQqqqqqq0071 = vwvwwvwVar.qqqqqqq0071();
                jhhhjjj jhhhjjjVarQqq00710071qq0071 = jhhhjjj.qqq00710071qq0071(iQqqqqqq0071);
                int iQq00710071007100710071q = jhhhjjjVarQqq00710071qq0071.qq00710071007100710071q(iQqqqqqq0071);
                if (((h0068hhhhh0068() + h00680068hhhh0068) * h0068hhhhh0068()) % hhh0068hhh0068 != hh0068hhhh0068) {
                    int iH0068hhhhh0068 = h0068hhhhh0068();
                    hh0068hhhh0068 = iH0068hhhhh0068;
                    int i3 = h0068h0068hhh0068;
                    if (((h00680068hhhh0068 + i3) * i3) % hhh0068hhh0068 != iH0068hhhhh0068) {
                        h0068h0068hhh0068 = 94;
                        hh0068hhhh0068 = h0068hhhhh0068();
                    }
                }
                iArr[i2] = jhhhjjjVarQqq00710071qq0071.qqq0071007100710071q(iQq00710071007100710071q - (((c2 + c2) + c2) + i2));
                i2++;
            }
            return new String(iArr, 0, i2);
        }
    }

    public static class vwwwwvw extends vvvwvww {
        public static int h00680068h00680068hh = 51;
        public static int h0068h006800680068hh = 1;
        public static int hh0068006800680068hh = 2;
        public static int hhh006800680068hh;

        public static int h00680068006800680068hh() {
            return 19;
        }

        @Override // com.threatmetrix.internal.rl.profiling.vvwwwvw.vvvwvww
        public String qq0071qqqq0071(String str, char c2) {
            int length = str.length();
            int i2 = h00680068h00680068hh;
            if (((h0068h006800680068hh + i2) * i2) % hh0068006800680068hh != hhh006800680068hh) {
                h00680068h00680068hh = 23;
                hhh006800680068hh = h00680068006800680068hh();
            }
            int[] iArr = new int[length];
            vwvwwvw vwvwwvwVar = new vwvwwvw(str);
            int i3 = 0;
            while (vwvwwvwVar.q0071qqqqq0071()) {
                int iQqqqqqq0071 = vwvwwvwVar.qqqqqqq0071();
                int i4 = h00680068h00680068hh;
                if (((h0068h006800680068hh + i4) * i4) % hh0068006800680068hh != hhh006800680068hh) {
                    h00680068h00680068hh = h00680068006800680068hh();
                    hhh006800680068hh = h00680068006800680068hh();
                }
                jhhhjjj jhhhjjjVarQqq00710071qq0071 = jhhhjjj.qqq00710071qq0071(iQqqqqqq0071);
                iArr[i3] = jhhhjjjVarQqq00710071qq0071.qqq0071007100710071q(jhhhjjjVarQqq00710071qq0071.qq00710071007100710071q(iQqqqqqq0071) - (vvwwwvw.qq00710071qqq0071()[i3 % vvwwwvw.qq00710071qqq0071().length] ^ (c2 + i3)));
                i3++;
            }
            return new String(iArr, 0, i3);
        }
    }

    static {
        int i2 = hhh0068h0068hh;
        if (((hh00680068h0068hh + i2) * i2) % h0068hh00680068hh() != h0068h0068h0068hh) {
            hhh0068h0068hh = 64;
            h0068h0068h0068hh = 25;
            if (((hh00680068h0068hh + 64) * 64) % h006800680068h0068hh != 25) {
                hhh0068h0068hh = hhhh00680068hh();
                h0068h0068h0068hh = 38;
            }
        }
        bbbb0062b0062 = true;
        b00620062b0062b0062 = 69;
    }

    public static int h0068hh00680068hh() {
        return 2;
    }

    public static int hh0068h00680068hh() {
        return 1;
    }

    public static int hhhh00680068hh() {
        return 9;
    }

    private static String q007100710071qqq0071(String str, char c2, char c3, char c4) {
        q0071qq0071qq0071();
        try {
            List<vvwwwww> list = bb0062b0062b0062;
            int i2 = hhh0068h0068hh;
            if (((hh00680068h0068hh + i2) * i2) % h006800680068h0068hh != h0068h0068h0068hh) {
                hhh0068h0068hh = 42;
                h0068h0068h0068hh = 59;
            }
            return list.get(c4).q00710071qqqq0071(str, c2, c3);
        } catch (Exception unused) {
            int i3 = hhh0068h0068hh;
            if ((i3 * (hh00680068h0068hh + i3)) % h0068hh00680068hh() == 0) {
                return "";
            }
            hhh0068h0068hh = hhhh00680068hh();
            h0068h0068h0068hh = hhhh00680068hh();
            return "";
        }
    }

    public static void q0071q0071qqq0071(int i2) {
        if (i2 > 128 || i2 < 0) {
            i2 = 0;
        }
        b00620062b0062b0062 = i2;
    }

    private static synchronized void q0071qq0071qq0071() {
        try {
            if (bbbb0062b0062) {
                bbbb0062b0062 = false;
                char[] cArr = new char[46];
                cArr[0] = 0;
                cArr[1] = 25237;
                cArr[2] = 25127;
                try {
                    cArr[3] = 25031;
                    cArr[4] = 24443;
                    cArr[5] = 24359;
                    cArr[6] = 24203;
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
                    int i2 = hhh0068h0068hh;
                    if (((hh00680068h0068hh + i2) * i2) % h0068hh00680068hh() != h0068h0068h0068hh) {
                        hhh0068h0068hh = hhhh00680068hh();
                        h0068h0068h0068hh = 89;
                    }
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
                    bbb00620062b0062 = cArr;
                    b0062bb0062b0062 = new ArrayList(10);
                    bb0062b0062b0062 = new ArrayList(8);
                    b0062bb0062b0062.add(new vwvvvww());
                    b0062bb0062b0062.add(new vwwvwww());
                    b0062bb0062b0062.add(new vwwwvww());
                    b0062bb0062b0062.add(new jhhjjjj());
                    int i3 = hhh0068h0068hh;
                    if ((i3 * (hh00680068h0068hh + i3)) % h006800680068h0068hh != 0) {
                        hhh0068h0068hh = hhhh00680068hh();
                        h0068h0068h0068hh = 14;
                    }
                    b0062bb0062b0062.add(new vvvvvww());
                    b0062bb0062b0062.add(new vvwvwww());
                    b0062bb0062b0062.add(new vvvvwww());
                    b0062bb0062b0062.add(new jjjhjjj());
                    b0062bb0062b0062.add(new vwwwwvw());
                    b0062bb0062b0062.add(new vwvvwww());
                    bb0062b0062b0062.add(new vvwwvww());
                    bb0062b0062b0062.add(new jjhjjjj());
                    bb0062b0062b0062.add(new vwwvvww());
                    bb0062b0062b0062.add(new vwvwwww());
                    List<vvwwwww> list = bb0062b0062b0062;
                    int i4 = hhh0068h0068hh;
                    if ((i4 * (hh00680068h0068hh + i4)) % h006800680068h0068hh != 0) {
                        hhh0068h0068hh = hhhh00680068hh();
                        h0068h0068h0068hh = 57;
                    }
                    list.add(new vwvwvww());
                    bb0062b0062b0062.add(new jhjjjjj());
                    bb0062b0062b0062.add(new vvwvvww());
                    bb0062b0062b0062.add(new vvvwwww());
                    Collections.shuffle(b0062bb0062b0062, new Random(b00620062b0062b0062));
                    Collections.shuffle(bb0062b0062b0062, new Random(b00620062b0062b0062));
                } catch (Exception e2) {
                    throw e2;
                }
            }
        } catch (Exception e3) {
            throw e3;
        }
    }

    public static /* synthetic */ char[] qq00710071qqq0071() {
        int i2 = hhh0068h0068hh;
        int i3 = hh00680068h0068hh;
        int i4 = i2 + i3;
        int i5 = (i3 + i2) * i2;
        int i6 = h006800680068h0068hh;
        if (i5 % i6 != h0068h0068h0068hh) {
            hhh0068h0068hh = 78;
            h0068h0068h0068hh = 68;
        }
        if ((i4 * hhh0068h0068hh) % i6 != h0068h0068h0068hh) {
            hhh0068h0068hh = 74;
            h0068h0068h0068hh = hhhh00680068hh();
        }
        return bbb00620062b0062;
    }

    public static String qq0071q0071qq0071(String str, char c2, char c3, char c4) {
        return q007100710071qqq0071(str, c2, c3, c4).intern();
    }

    private static String qqq0071qqq0071(String str, char c2, char c3) {
        q0071qq0071qq0071();
        try {
            vvvwvww vvvwvwwVar = b0062bb0062b0062.get(c3);
            int i2 = hhh0068h0068hh;
            if ((i2 * (hh0068h00680068hh() + i2)) % h006800680068h0068hh != 0) {
                hhh0068h0068hh = 10;
                h0068h0068h0068hh = 27;
            }
            return vvvwvwwVar.qq0071qqqq0071(str, c2);
        } catch (Exception unused) {
            return "";
        }
    }

    public static String qqqq0071qq0071(String str, char c2, char c3) {
        int i2 = hhh0068h0068hh;
        int i3 = hh00680068h0068hh;
        int i4 = i2 * (i2 + i3);
        int i5 = h006800680068h0068hh;
        if (i4 % i5 != 0) {
            hhh0068h0068hh = 51;
            h0068h0068h0068hh = 3;
            if (((i3 + 51) * 51) % i5 != 3) {
                hhh0068h0068hh = hhhh00680068hh();
                h0068h0068h0068hh = 81;
            }
        }
        return qqq0071qqq0071(str, c2, c3).intern();
    }
}