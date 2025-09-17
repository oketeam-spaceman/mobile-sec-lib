package com.threatmetrix.internal.rl.profiling;

import android.util.Base64;
import com.threatmetrix.internal.rl.profiling.nnnnnen;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.UUID;
import java.util.zip.CRC32;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes8.dex */
public class nneeeen {
    private static final String k006B006B006Bkkk = nnnnnen.yy0079y0079y0079(nneeeen.class);
    private static final int k006Bkk006Bkk = 16;
    private static final int kkkk006Bkk = 16;

    private nneeeen() {
    }

    @Nullable
    public static byte[] j006A006A006A006A006Aj(@Nullable byte[] bArr, @Nullable byte[] bArr2, @Nullable byte[] bArr3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (bArr != null && bArr2 != null && bArr3 != null) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                cipher.init(1, secretKeySpec, new IvParameterSpec(bArr3));
                return cipher.doFinal(bArr);
            } catch (IllegalArgumentException | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e2) {
                nnnnnen.nennnen.yy00790079y0079y(k006B006B006Bkkk, "Obfuscation Error", e2);
            }
        }
        return null;
    }

    @Nullable
    public static String j006A006Ajjj006A(@Nullable String str, @Nullable String str2, @Nullable String str3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (!nenenee.rr00720072r00720072(str) && !nenenee.rr00720072r00720072(str2) && !nenenee.rr00720072r00720072(str3)) {
            try {
                byte[] bArrKk006Bkkkkk = nenenee.kk006Bkkkkk((str3 + str2).getBytes(StandardCharsets.UTF_8));
                if (bArrKk006Bkkkkk == null) {
                    return null;
                }
                byte[] bytes = str3.getBytes(StandardCharsets.UTF_8);
                byte[] bArrJ006A006A006A006A006Aj = j006A006A006A006A006Aj(str.getBytes(StandardCharsets.UTF_8), Arrays.copyOfRange(bArrKk006Bkkkkk, 0, 16), Arrays.copyOfRange(bArrKk006Bkkkkk, 16, bArrKk006Bkkkkk.length));
                if (bArrJ006A006A006A006A006Aj == null) {
                    nnnnnen.nennnen.y00790079yy0079y(k006B006B006Bkkk, "Failure: failed to encrypt the payload");
                    return null;
                }
                byte[] bArrEncode = Base64.encode(jj006A006Ajj006A(bArrJ006A006A006A006A006Aj, bytes), 2);
                if (bArrEncode != null) {
                    return new String(bArrEncode, StandardCharsets.UTF_8);
                }
                nnnnnen.nennnen.y00790079yy0079y(k006B006B006Bkkk, "Failure: Base64 failed");
                return null;
            } catch (IllegalArgumentException e2) {
                nnnnnen.nennnen.yy00790079y0079y(k006B006B006Bkkk, "Obfuscation Error", e2);
            }
        }
        return null;
    }

    @Nullable
    public static byte[] j006Aj006A006A006Aj(@Nullable byte[] bArr, @Nullable byte[] bArr2) {
        return jj006A006A006A006Aj(bArr, bArr2, new byte[16]);
    }

    public static int j006Aj006Ajj006A(@Nullable byte[] bArr, @Nullable byte[] bArr2) throws IOException, IllegalArgumentException {
        if (bArr == null || bArr2 == null) {
            throw new IllegalArgumentException("Illegal argument for CRC32 key");
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(bArr);
        byteArrayOutputStream.write(bArr2);
        CRC32 crc32 = new CRC32();
        crc32.update(byteArrayOutputStream.toByteArray());
        return (int) crc32.getValue();
    }

    @Nullable
    public static String j006Ajjjj006A(@Nullable byte[] bArr, @Nullable String str, @Nullable String str2) {
        if (bArr != null && !nenenee.rr00720072r00720072(str) && !nenenee.rr00720072r00720072(str2)) {
            try {
                byte[] bArrDecode = Base64.decode(bArr, 0);
                if (bArrDecode != null && bArrDecode.length >= 32) {
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArrDecode.length - 16);
                    ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(16);
                    if (jjjjjj006A(bArrDecode, 16, byteBufferAllocate, byteBufferAllocate2) && byteBufferAllocate.hasArray() && byteBufferAllocate2.hasArray()) {
                        byte[] bArrJ006Aj006A006A006Aj = j006Aj006A006A006Aj(byteBufferAllocate.array(), jjj006Ajj006A(byteBufferAllocate2.array(), str, str2));
                        if (bArrJ006Aj006A006A006Aj == null) {
                            nnnnnen.nennnen.y00790079yy0079y(k006B006B006Bkkk, "failed to decrypt the conf response");
                            return null;
                        }
                        String str3 = new String(bArrJ006Aj006A006A006Aj, StandardCharsets.UTF_8);
                        nnnnnen.nennnen.y0079007900790079yy(k006B006B006Bkkk, "conf response ".concat(str3));
                        return str3;
                    }
                    nnnnnen.nennnen.y00790079yy0079y(k006B006B006Bkkk, "Failure: failed to deinterlace nonce from input");
                }
                return null;
            } catch (IOException | IllegalArgumentException e2) {
                nnnnnen.nennnen.yy00790079y0079y(k006B006B006Bkkk, "Deobfuscate Error", e2);
            }
        }
        return null;
    }

    @Nullable
    public static byte[] jj006A006A006A006Aj(@Nullable byte[] bArr, @Nullable byte[] bArr2, @Nullable byte[] bArr3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (bArr != null && bArr2 != null && bArr3 != null) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                cipher.init(2, secretKeySpec, new IvParameterSpec(bArr3));
                return cipher.doFinal(bArr);
            } catch (IllegalArgumentException | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e2) {
                nnnnnen.yyyy0079y0079(k006B006B006Bkkk, "decrypt error: ", e2);
            }
        }
        return null;
    }

    public static byte[] jj006A006Ajj006A(@Nonnull byte[] bArr, @Nonnull byte[] bArr2) {
        int length = bArr.length;
        int length2 = bArr2.length;
        boolean z = length >= length2;
        int i2 = z ? length2 * 2 : length * 2;
        int i3 = z ? length : length2;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length + length2);
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5 += 2) {
            byteBufferAllocate.put(bArr[i4]);
            byteBufferAllocate.put(bArr2[i4]);
            i4++;
        }
        while (i4 < i3) {
            byteBufferAllocate.put(z ? bArr[i4] : bArr2[i4]);
            i4++;
        }
        return byteBufferAllocate.array();
    }

    @Nullable
    public static String jj006Ajjj006A(@Nullable String str, @Nullable String str2) {
        return j006A006Ajjj006A(str, str2, UUID.randomUUID().toString());
    }

    public static byte[] jjj006Ajj006A(byte[] bArr, String str, String str2) throws IOException, IllegalArgumentException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
        byteBufferAllocate.putInt(j006Aj006Ajj006A(bArr, str2.getBytes(StandardCharsets.UTF_8)));
        byteBufferAllocate.putInt(j006Aj006Ajj006A(bArr, str.getBytes(StandardCharsets.UTF_8)));
        byteBufferAllocate.putInt(j006Aj006Ajj006A(str2.getBytes(StandardCharsets.UTF_8), bArr));
        byteBufferAllocate.putInt(j006Aj006Ajj006A(str.getBytes(StandardCharsets.UTF_8), bArr));
        return byteBufferAllocate.array();
    }

    public static boolean jjjjjj006A(@Nonnull byte[] bArr, int i2, @Nonnull ByteBuffer byteBuffer, @Nonnull ByteBuffer byteBuffer2) {
        boolean z;
        int i3 = 0;
        if (bArr == null || bArr.length < i2) {
            return false;
        }
        int length = i2 * 2;
        if (bArr.length < length) {
            length = (bArr.length - i2) * 2;
            z = true;
        } else {
            z = false;
        }
        while (i3 < length) {
            byteBuffer.put(bArr[i3]);
            byteBuffer2.put(bArr[i3 + 1]);
            i3 += 2;
        }
        while (i3 < bArr.length) {
            if (z) {
                byteBuffer2.put(bArr[i3]);
            } else {
                byteBuffer.put(bArr[i3]);
            }
            i3++;
        }
        return true;
    }
}