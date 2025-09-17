package com.threatmetrix.internal.rl.profiling;

import com.google.common.base.Ascii;
import com.threatmetrix.internal.rl.profiling.nnnnnen;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.sf.scuba.smartcards.ISO7816;
import org.objectweb.asm.signature.SignatureVisitor;

/* loaded from: classes8.dex */
public class nenenee {
    private static final String l006C006C006C006C006Cl = "special promotion";

    @Nullable
    private static final MessageDigest l006C006C006Cl006Cl;
    private static final Pattern l006C006Cl006C006Cl;
    private static final char[] l006C006Clll006C;
    private static final Pattern l006Cl006C006C006Cl;
    private static final char[] l006Cl006Cl006Cl;
    private static final int l006Cl006Cll006C = 8;
    private static final int l006Cll006C006Cl = 128;
    public static final int l006Cllll006C = -1;
    private static final Pattern ll006C006C006C006Cl;

    @Nullable
    private static final MessageDigest ll006C006Cl006Cl;
    private static final int ll006Cl006C006Cl = 262144;
    public static final int ll006Clll006C = 255;
    private static final Pattern lll006C006C006Cl;
    private static final String lll006Cl006Cl;
    private static final int lll006Cll006C = 5;

    @Nullable
    private static final MessageDigest llll006C006Cl;

    @Nullable
    private static final SecureRandom llllll006C;

    static {
        MessageDigest messageDigest;
        MessageDigest messageDigest2;
        String strYy0079y0079y0079 = nnnnnen.yy0079y0079y0079(nenenee.class);
        lll006Cl006Cl = strYy0079y0079y0079;
        l006Cl006Cl006Cl = "0123456789abcdef".toCharArray();
        l006C006Cl006C006Cl = Pattern.compile("^[a-fA-F0-9]{64}$");
        lll006C006C006Cl = Pattern.compile("^([0-9A-Fa-f]{2}[:])*([0-9A-Fa-f]{2})$");
        l006Cl006C006C006Cl = Pattern.compile("^([0]{1,2}[:])*([0]{1,2})$");
        ll006C006C006C006Cl = Pattern.compile("^[0-]+$");
        llllll006C = new SecureRandom();
        nnnnnen.y00790079y0079y0079(strYy0079y0079y0079, "Getting SHA1 digest");
        MessageDigest messageDigest3 = null;
        try {
            messageDigest = MessageDigest.getInstance("SHA1");
        } catch (NoSuchAlgorithmException e2) {
            nnnnnen.nennnen.yy00790079y0079y(lll006Cl006Cl, "SHA1 digest failed", e2);
            messageDigest = null;
        }
        l006C006C006Cl006Cl = messageDigest;
        if (neeenen.oo006Fooo006F().o006F006F006F006Fo006F()) {
            messageDigest2 = null;
        } else {
            nnnnnen.y00790079y0079y0079(lll006Cl006Cl, "Getting MD5 digest");
            try {
                messageDigest2 = MessageDigest.getInstance("MD5");
            } catch (NoSuchAlgorithmException e3) {
                nnnnnen.nennnen.yy00790079y0079y(lll006Cl006Cl, "MD5 digest failed", e3);
            }
        }
        ll006C006Cl006Cl = messageDigest2;
        if (!neeenen.oo006Fooo006F().o006F006F006F006Fo006F()) {
            nnnnnen.y00790079y0079y0079(lll006Cl006Cl, "Getting SHA256 digest");
            try {
                messageDigest3 = MessageDigest.getInstance("SHA-256");
            } catch (NoSuchAlgorithmException e4) {
                nnnnnen.nennnen.yy00790079y0079y(lll006Cl006Cl, "SHA256 digest failed", e4);
            }
        }
        llll006C006Cl = messageDigest3;
        l006C006Clll006C = new char[]{'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '2', '3', '4', '5', '6', '7', SignatureVisitor.INSTANCEOF};
    }

    private nenenee() {
    }

    public static String k006B006B006Bkkkk(String str) {
        if (rr00720072r00720072(str)) {
            return null;
        }
        if (neeenen.oo006Fooo006F().o006F006F006F006Fo006F()) {
            return neeenen.oo006Fooo006F().oo006Fo006F006F006F(str);
        }
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e2) {
            nnnnnen.nennnen.yy00790079y0079y(lll006Cl006Cl, "Failed url encoding", e2);
            return null;
        }
    }

    @Nullable
    public static String k006B006Bkkkkk(@Nullable byte[] bArr) {
        String strR007200720072rr0072;
        if (bArr != null && bArr.length != 0) {
            if (neeenen.oo006Fooo006F().o006F006F006F006Fo006F()) {
                return neeenen.oo006Fooo006F().o006Foo006F006F006F(bArr);
            }
            MessageDigest messageDigest = llll006C006Cl;
            if (messageDigest != null) {
                synchronized (messageDigest) {
                    messageDigest.update(bArr);
                    byte[] bArrDigest = messageDigest.digest();
                    messageDigest.reset();
                    strR007200720072rr0072 = r007200720072rr0072(bArrDigest);
                }
                return strR007200720072rr0072;
            }
        }
        return null;
    }

    public static String k006Bk006Bkkkk(String str) {
        return str != null ? str.toLowerCase(Locale.US) : str;
    }

    public static boolean k006Bkk006Bkkk(@Nullable String str) {
        return r0072r0072r00720072(str) && l006C006Cl006C006Cl.matcher(str).find();
    }

    @Nullable
    public static String k006Bkkkkkk(@Nullable byte[] bArr) {
        String strR007200720072rr0072;
        if (bArr != null && bArr.length != 0) {
            if (neeenen.oo006Fooo006F().o006F006F006F006Fo006F()) {
                return neeenen.oo006Fooo006F().oooo006F006F006F(bArr);
            }
            MessageDigest messageDigest = l006C006C006Cl006Cl;
            if (messageDigest != null) {
                synchronized (messageDigest) {
                    messageDigest.update(bArr);
                    byte[] bArrDigest = messageDigest.digest();
                    messageDigest.reset();
                    strR007200720072rr0072 = r007200720072rr0072(bArrDigest);
                }
                return strR007200720072rr0072;
            }
        }
        return null;
    }

    public static String kk006B006Bkkkk(String str, int i2) {
        return (str == null || i2 < 0 || str.length() <= i2) ? str : str.substring(0, i2);
    }

    public static String kk006Bk006Bkkk(@Nullable String str, @Nullable String str2) {
        if (str == null || str.length() > 262144 || str2 == null) {
            return null;
        }
        if (neeenen.oo006Fooo006F().o006F006F006F006Fo006F()) {
            return neeenen.oo006Fooo006F().o006Fo006F006F006F006F(str, str2);
        }
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        byte[] bytes2 = str2.getBytes(StandardCharsets.UTF_8);
        byte[] bytes3 = (bytes.length + "&").getBytes(StandardCharsets.UTF_8);
        byte[] bArr = new byte[bytes.length + bytes3.length];
        int length = bytes2.length;
        int length2 = bytes3.length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < length2) {
            int i5 = i3 + 1;
            int i6 = i4 + 1;
            bArr[i3] = (byte) ((bytes2[i4] & 10) ^ bytes3[i2]);
            i4 = i6 >= length ? 0 : i6;
            i2++;
            i3 = i5;
        }
        int length3 = bytes.length;
        int i7 = 0;
        while (i7 < length3) {
            int i8 = i3 + 1;
            int i9 = i4 + 1;
            bArr[i3] = (byte) (bytes[i7] ^ (bytes2[i4] & 10));
            i4 = i9 >= length ? 0 : i9;
            i7++;
            i3 = i8;
        }
        return r007200720072rr0072(bArr);
    }

    @Nullable
    public static byte[] kk006Bkkkkk(@Nullable byte[] bArr) {
        MessageDigest messageDigest;
        byte[] bArrDigest;
        if (bArr == null || bArr.length == 0 || (messageDigest = llll006C006Cl) == null) {
            return null;
        }
        synchronized (messageDigest) {
            messageDigest.update(bArr);
            bArrDigest = messageDigest.digest();
            messageDigest.reset();
        }
        return bArrDigest;
    }

    @Nonnull
    public static List<String> kkk006Bkkkk(@Nonnull String str, @Nonnull String str2) {
        ArrayList arrayList = new ArrayList();
        while (true) {
            int iIndexOf = str.indexOf(str2);
            if (iIndexOf == -1) {
                break;
            }
            if (iIndexOf >= 1) {
                arrayList.add(str.substring(0, iIndexOf));
            }
            str = str.substring(iIndexOf + str2.length());
        }
        if (!str.isEmpty()) {
            arrayList.add(str);
        }
        return arrayList;
    }

    public static void kkkk006Bkkk(String str, String str2, @Nonnull Map<String, String> map) {
        if (r0072r0072r00720072(str)) {
            map.put(str2, str);
        }
    }

    @Nullable
    public static String r0072007200720072r0072(@Nonnull String str, @Nonnull String str2, @Nonnull String str3, boolean z) {
        String lowerCase;
        if (rr00720072r00720072(str) || rr00720072r00720072(str3)) {
            return null;
        }
        if (rr00720072r00720072(str2)) {
            return str;
        }
        if (z) {
            lowerCase = str.toLowerCase();
            str2 = str2.toLowerCase();
        } else {
            lowerCase = str;
        }
        int iIndexOf = lowerCase.indexOf(str2);
        if (iIndexOf == -1) {
            return null;
        }
        int iIndexOf2 = lowerCase.indexOf(str3, iIndexOf + 1);
        return iIndexOf2 != -1 ? str.substring(iIndexOf, iIndexOf2) : str.substring(iIndexOf);
    }

    @Nonnull
    public static String r007200720072r00720072(@Nonnull List<String> list, @Nonnull String str) {
        return rrrr007200720072(list, str, false);
    }

    @Nonnull
    public static String r007200720072rr0072(@Nonnull byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i2 = 0; i2 < bArr.length; i2++) {
            int i3 = bArr[i2] & 255;
            int i4 = i2 * 2;
            char[] cArr2 = l006Cl006Cl006Cl;
            cArr[i4] = cArr2[i3 >>> 4];
            cArr[i4 + 1] = cArr2[i3 & 15];
        }
        return new String(cArr);
    }

    public static String r00720072r007200720072(@Nonnull String str) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        for (int i3 = 0; i3 < str.length() && i2 < 128; i3++) {
            char cCharAt = str.charAt(i3);
            if ((cCharAt >= '0' && cCharAt <= '9') || ((cCharAt >= 'a' && cCharAt <= 'z') || cCharAt == '_' || cCharAt == '/' || cCharAt == '-')) {
                sb.append(cCharAt);
                i2++;
            } else if (cCharAt >= 'A' && cCharAt <= 'Z') {
                cCharAt = Character.toLowerCase(cCharAt);
                sb.append(cCharAt);
                i2++;
            }
        }
        return sb.toString();
    }

    public static String r00720072r0072r0072(Map<String, Object> map, boolean z, int i2) {
        if (map == null) {
            return null;
        }
        if (map.isEmpty()) {
            return "";
        }
        if (i2 > 262144) {
            i2 = 262144;
        }
        StringBuilder sb = new StringBuilder(i2 <= 0 ? 128 : i2);
        int length = 1;
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (i2 != -1 && length >= i2) {
                break;
            }
            String str = ",\"" + entry.getKey() + "\":";
            Object value = entry.getValue();
            if (z) {
                value = k006Bkkkkkk(String.valueOf(value).getBytes());
            }
            if (!(value instanceof Number)) {
                value = "\"" + value + "\"";
            }
            String str2 = str + String.valueOf(value);
            if (i2 != -1 && str2.length() + length > i2) {
                break;
            }
            sb.append(str2);
            length += str2.length();
        }
        sb.replace(0, 1, "{").append("}");
        return sb.toString();
    }

    public static boolean r00720072rr00720072(@Nullable String str) {
        return (!r0072r0072r00720072(str) || str.equals("special promotion") || ll006C006C006C006Cl.matcher(str).find()) ? false : true;
    }

    @Nullable
    public static String r0072r0072007200720072(@Nullable String str) {
        if (rr00720072r00720072(str)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (byte b2 : str.getBytes(StandardCharsets.UTF_8)) {
            if (b2 < 32) {
                sb.append("\\x");
                sb.append(String.format("%02x", Byte.valueOf(b2)));
            } else {
                sb.append((char) b2);
            }
        }
        return sb.toString();
    }

    @Nonnull
    public static String r0072r00720072r0072(int i2) {
        String strO006F006F006Foo006F;
        nnnnnen.nennnen.yyyyy0079y(lll006Cl006Cl, "getting a random string with length of {} ", Integer.valueOf(i2));
        if (neeenen.oo006Fooo006F().o006F006F006F006Fo006F() && (strO006F006F006Foo006F = neeenen.oo006Fooo006F().o006F006F006Foo006F(i2)) != null) {
            return strO006F006F006Foo006F;
        }
        byte[] bArr = new byte[(i2 + 1) / 2];
        llllll006C.nextBytes(bArr);
        String strR007200720072rr0072 = r007200720072rr0072(bArr);
        return strR007200720072rr0072.length() <= i2 ? strR007200720072rr0072 : strR007200720072rr0072.substring(0, i2);
    }

    public static boolean r0072r0072r00720072(@Nullable String str) {
        return (str == null || str.isEmpty()) ? false : true;
    }

    @Nullable
    public static String r0072rr007200720072(@Nullable String str) {
        String strR007200720072rr0072;
        if (rr00720072r00720072(str)) {
            return null;
        }
        if (neeenen.oo006Fooo006F().o006F006F006F006Fo006F()) {
            return neeenen.oo006Fooo006F().oo006Foo006F006F(str);
        }
        MessageDigest messageDigest = ll006C006Cl006Cl;
        if (messageDigest == null) {
            return null;
        }
        synchronized (messageDigest) {
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            messageDigest.reset();
            strR007200720072rr0072 = r007200720072rr0072(bArrDigest);
        }
        return strR007200720072rr0072;
    }

    @Nullable
    public static String r0072rr0072r0072(Map<String, Object> map) {
        return rr0072r0072r0072(map, false);
    }

    private static byte r0072rrr00720072(char c2) throws IllegalArgumentException {
        switch (c2) {
            case '0':
                return (byte) 0;
            case '1':
                return (byte) 1;
            case '2':
                return (byte) 2;
            case '3':
                return (byte) 3;
            case '4':
                return (byte) 4;
            case '5':
                return (byte) 5;
            case '6':
                return (byte) 6;
            case '7':
                return (byte) 7;
            case '8':
                return (byte) 8;
            case '9':
                return (byte) 9;
            default:
                switch (c2) {
                    case 'A':
                        return (byte) 10;
                    case 'B':
                        return (byte) 11;
                    case 'C':
                        return (byte) 12;
                    case 'D':
                        return (byte) 13;
                    case 'E':
                        return (byte) 14;
                    case 'F':
                        return (byte) 15;
                    default:
                        switch (c2) {
                            case 'a':
                                return (byte) 10;
                            case 'b':
                                return (byte) 11;
                            case 'c':
                                return (byte) 12;
                            case 'd':
                                return (byte) 13;
                            case 'e':
                                return (byte) 14;
                            case 'f':
                                return (byte) 15;
                            default:
                                throw new IllegalArgumentException("\"" + c2 + "\" is not a valid hexidecimal character");
                        }
                }
        }
    }

    public static String rr00720072007200720072(@Nullable byte[] bArr) {
        String strRr00720072rr0072;
        if (bArr != null && bArr.length != 0) {
            if (neeenen.oo006Fooo006F().o006F006F006F006Fo006F()) {
                return neeenen.oo006Fooo006F().o006F006F006Fo006F006F(bArr);
            }
            MessageDigest messageDigest = l006C006C006Cl006Cl;
            if (messageDigest != null) {
                synchronized (messageDigest) {
                    messageDigest.update(bArr);
                    byte[] bArrDigest = messageDigest.digest();
                    messageDigest.reset();
                    strRr00720072rr0072 = rr00720072rr0072(bArrDigest);
                }
                return strRr00720072rr0072;
            }
        }
        return null;
    }

    public static int rr007200720072r0072(String str) {
        if (str == null) {
            return 0;
        }
        int i2 = 0;
        for (byte b2 : str.getBytes(StandardCharsets.UTF_8)) {
            i2 += b2;
        }
        return i2;
    }

    public static boolean rr00720072r00720072(@Nullable String str) {
        return str == null || str.isEmpty();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String rr00720072rr0072(byte[] bArr) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        int length = bArr.length;
        int i14 = 5;
        StringBuilder sb = new StringBuilder(((((length + 5) - 1) / 5) * 8) + 1);
        int i15 = 0;
        while (length >= 1) {
            int i16 = length < i14 ? length : 5;
            if (i16 != 1) {
                if (i16 != 2) {
                    if (i16 != 3) {
                        if (i16 == 4) {
                            i13 = 0;
                            i4 = 0;
                        } else if (i16 != i14) {
                            i9 = 0;
                            i10 = 0;
                            i3 = 0;
                            i4 = 0;
                            i5 = 0;
                            i6 = 0;
                            i7 = 0;
                            i8 = 0;
                            i15 += i16;
                            length -= i16;
                            if (i16 == 1) {
                                if (i16 != 2) {
                                    if (i16 != 3) {
                                        if (i16 != 4) {
                                        }
                                        char[] cArr = l006C006Clll006C;
                                        sb.append(cArr[i10]);
                                        sb.append(cArr[i9]);
                                        sb.append(cArr[i8]);
                                        sb.append(cArr[i7]);
                                        sb.append(cArr[i5]);
                                        sb.append(cArr[i6]);
                                        sb.append(cArr[i3]);
                                        sb.append(cArr[i4]);
                                        i14 = 5;
                                    }
                                    i4 = 32;
                                    char[] cArr2 = l006C006Clll006C;
                                    sb.append(cArr2[i10]);
                                    sb.append(cArr2[i9]);
                                    sb.append(cArr2[i8]);
                                    sb.append(cArr2[i7]);
                                    sb.append(cArr2[i5]);
                                    sb.append(cArr2[i6]);
                                    sb.append(cArr2[i3]);
                                    sb.append(cArr2[i4]);
                                    i14 = 5;
                                }
                                i3 = 32;
                                i6 = 32;
                                i4 = 32;
                                char[] cArr22 = l006C006Clll006C;
                                sb.append(cArr22[i10]);
                                sb.append(cArr22[i9]);
                                sb.append(cArr22[i8]);
                                sb.append(cArr22[i7]);
                                sb.append(cArr22[i5]);
                                sb.append(cArr22[i6]);
                                sb.append(cArr22[i3]);
                                sb.append(cArr22[i4]);
                                i14 = 5;
                            } else {
                                i7 = 32;
                                i8 = 32;
                            }
                            i5 = 32;
                            i3 = 32;
                            i6 = 32;
                            i4 = 32;
                            char[] cArr222 = l006C006Clll006C;
                            sb.append(cArr222[i10]);
                            sb.append(cArr222[i9]);
                            sb.append(cArr222[i8]);
                            sb.append(cArr222[i7]);
                            sb.append(cArr222[i5]);
                            sb.append(cArr222[i6]);
                            sb.append(cArr222[i3]);
                            sb.append(cArr222[i4]);
                            i14 = 5;
                        } else {
                            byte b2 = bArr[i15 + 4];
                            i4 = b2 & Ascii.US;
                            i13 = (b2 & ISO7816.INS_CREATE_FILE) >> i14;
                        }
                        byte b3 = bArr[i15 + 3];
                        i3 = i13 | ((b3 & 3) << 3);
                        i6 = (b3 & 124) >> 2;
                        i12 = (b3 & 128) >> 7;
                    } else {
                        i3 = 0;
                        i4 = 0;
                        i12 = 0;
                        i6 = 0;
                    }
                    byte b4 = bArr[i15 + 2];
                    i5 = i12 | ((b4 & 15) << 1);
                    i11 = (b4 & 240) >> 4;
                } else {
                    i3 = 0;
                    i4 = 0;
                    i5 = 0;
                    i6 = 0;
                    i11 = 0;
                }
                byte b5 = bArr[i15 + 1];
                i7 = i11 | ((b5 & 1) << 4);
                i8 = (b5 & 62) >> 1;
                i2 = (b5 & ISO7816.INS_GET_RESPONSE) >> 6;
            } else {
                i2 = 0;
                i3 = 0;
                i4 = 0;
                i5 = 0;
                i6 = 0;
                i7 = 0;
                i8 = 0;
            }
            byte b6 = bArr[i15];
            i9 = i2 | ((b6 & 7) << 2);
            i10 = (b6 & 248) >> 3;
            i15 += i16;
            length -= i16;
            if (i16 == 1) {
            }
            i5 = 32;
            i3 = 32;
            i6 = 32;
            i4 = 32;
            char[] cArr2222 = l006C006Clll006C;
            sb.append(cArr2222[i10]);
            sb.append(cArr2222[i9]);
            sb.append(cArr2222[i8]);
            sb.append(cArr2222[i7]);
            sb.append(cArr2222[i5]);
            sb.append(cArr2222[i6]);
            sb.append(cArr2222[i3]);
            sb.append(cArr2222[i4]);
            i14 = 5;
        }
        return sb.toString();
    }

    @Nonnull
    public static String rr0072r007200720072() {
        nnnnnen.nennnen.y0079007900790079yy(lll006Cl006Cl, "getting UUID");
        return r0072r00720072r0072(32);
    }

    public static String rr0072r0072r0072(Map<String, Object> map, boolean z) {
        return r00720072r0072r0072(map, z, 255);
    }

    @Nonnull
    public static byte[] rr0072rr00720072(@Nonnull String str) throws IllegalArgumentException {
        int length = str.length() / 2;
        if (length * 2 != str.length()) {
            throw new IllegalArgumentException("\"" + str + "\" has an odd number of characters");
        }
        byte[] bArr = new byte[length];
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2 * 2;
            bArr[i2] = (byte) (r0072rrr00720072(str.charAt(i3 + 1)) | (r0072rrr00720072(str.charAt(i3)) << 4));
        }
        return bArr;
    }

    public static String rrr0072007200720072(@Nonnull String str) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        for (int i3 = 0; i3 < str.length() && i2 < 128; i3++) {
            char cCharAt = str.charAt(i3);
            if ((cCharAt >= '0' && cCharAt <= '9') || ((cCharAt >= 'a' && cCharAt <= 'z') || ((cCharAt >= 'A' && cCharAt <= 'Z') || cCharAt == '_' || cCharAt == '/' || cCharAt == '-'))) {
                sb.append(cCharAt);
                i2++;
            }
        }
        return sb.toString();
    }

    @Nullable
    public static String rrr00720072r0072(String... strArr) {
        if (strArr == null || strArr.length % 2 > 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder("{\"");
        for (int i2 = 0; i2 < strArr.length - 1; i2 += 2) {
            int i3 = i2 + 1;
            if (r0072r0072r00720072(strArr[i3])) {
                if (i2 > 0) {
                    sb.append("\",\"");
                }
                sb.append(strArr[i2]);
                sb.append("\":\"");
                sb.append(strArr[i3]);
            }
        }
        sb.append("\"}");
        return sb.toString();
    }

    public static boolean rrr0072r00720072(@Nullable String str) {
        return r0072r0072r00720072(str) && !"02:00:00:00:00:00".equals(str) && lll006C006C006Cl.matcher(str).find() && !l006Cl006C006C006Cl.matcher(str).find();
    }

    @Nonnull
    public static String rrrr007200720072(@Nonnull List<String> list, @Nonnull String str, boolean z) {
        StringBuilder sb = new StringBuilder();
        for (String str2 : list) {
            if (!str2.isEmpty()) {
                if (sb.length() > 0) {
                    sb.append(str);
                }
                sb.append(str2);
            }
        }
        if (z && sb.length() > 0) {
            sb.append(str);
        }
        return sb.toString();
    }

    @Nonnull
    public static String rrrr0072r0072(@Nonnull byte[] bArr) {
        char[] cArr = new char[(bArr.length * 3) - 1];
        for (int i2 = 0; i2 < bArr.length; i2++) {
            int i3 = bArr[i2] & 255;
            int i4 = i2 * 3;
            char[] cArr2 = l006Cl006Cl006Cl;
            cArr[i4] = cArr2[i3 >>> 4];
            cArr[i4 + 1] = cArr2[i3 & 15];
            if (i2 < bArr.length - 1) {
                cArr[i4 + 2] = ':';
            }
        }
        return new String(cArr);
    }

    @Nonnull
    public static List<URI> rrrrr00720072(@Nonnull List<String> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            try {
                URI uri = new URI(it.next());
                if (uri.getScheme() != null) {
                    arrayList.add(uri);
                } else {
                    nnnnnen.nennnen.y0079007900790079yy(lll006Cl006Cl, "Failed to get url scheme from: " + uri);
                }
            } catch (URISyntaxException e2) {
                nnnnnen.nennnen.yy00790079y0079y(lll006Cl006Cl, "malformed check url", e2);
            }
        }
        return arrayList;
    }
}