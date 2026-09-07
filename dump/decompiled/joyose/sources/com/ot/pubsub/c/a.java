package com.ot.pubsub.c;

import android.util.Base64;
import com.ot.pubsub.util.i;
import com.ot.pubsub.util.j;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f461a = b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f462b = c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f463c = "AES";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f464d = "AES/ECB/PKCS5Padding";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f465e = "AES";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static KeyGenerator f466f;

    static {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
            f466f = keyGenerator;
            keyGenerator.init(128);
        } catch (Exception e2) {
            j.b("AES", "AesUtil e", e2);
        }
    }

    public static byte[] a() {
        return f466f.generateKey().getEncoded();
    }

    public static byte[] b(byte[] bArr, byte[] bArr2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
            Cipher cipher = Cipher.getInstance(f464d);
            cipher.init(2, secretKeySpec);
            return cipher.doFinal(bArr);
        } catch (Exception e2) {
            j.b("AES", "decrypt exception:", e2);
            j.b("AES", "content len=" + bArr.length + ", passwd len=" + bArr2.length);
            return null;
        }
    }

    private static byte[] c(String str) {
        if (str == null || str.length() < 1) {
            return null;
        }
        byte[] bArr = new byte[str.length() / 2];
        for (int i2 = 0; i2 < str.length() / 2; i2++) {
            int i3 = i2 * 2;
            int i4 = i3 + 1;
            bArr[i2] = (byte) ((Integer.parseInt(str.substring(i3, i4), 16) * 16) + Integer.parseInt(str.substring(i4, i3 + 2), 16));
        }
        return bArr;
    }

    public static String d(String str, String str2) {
        return new String(a(Base64.decode(str, 10), str2));
    }

    private static byte[] e(String str, String str2) {
        return a(str.getBytes(), str2.getBytes());
    }

    public static byte[] a(byte[] bArr, byte[] bArr2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
            Cipher cipher = Cipher.getInstance(f464d);
            cipher.init(1, secretKeySpec);
            return cipher.doFinal(bArr);
        } catch (Exception e2) {
            j.b("AES", "encrypt exception:", e2);
            return null;
        }
    }

    private static byte[] a(byte[] bArr, String str) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(b(str), "AES");
            Cipher cipher = Cipher.getInstance(f464d);
            cipher.init(2, secretKeySpec);
            return cipher.doFinal(bArr);
        } catch (Exception e2) {
            j.a("AES", "decrypt exception:", e2);
            return null;
        }
    }

    private static byte[] b(String str) {
        if (str != null) {
            return str.getBytes();
        }
        return null;
    }

    public static String c(String str, String str2) {
        return new String(a(c(str), str2));
    }

    public static String b(String str, String str2) {
        return Base64.encodeToString(e(str, str2), 10);
    }

    private static String b() {
        try {
            return new String("6AiSfshj3pD/9r91".getBytes(), "UTF-8");
        } catch (Exception e2) {
            j.b("AES", e2.getMessage());
            return "";
        }
    }

    private static String c() {
        try {
            return new String("h*Y31]c!@5Ns_jPsvej!@3[(*w(!l".getBytes(), "UTF-8");
        } catch (Exception e2) {
            j.b("AES", e2.getMessage());
            return "";
        }
    }

    public static String a(String str, String str2) {
        return i.a(e(str, str2));
    }

    public static String a(String str) {
        try {
            char[] charArray = (str + b.f467a).toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                for (int i3 = 0; i3 < charArray.length - 1; i3++) {
                    char c2 = charArray[i2];
                    char c3 = charArray[i3];
                    if (c2 < c3) {
                        charArray[i2] = c3;
                        charArray[i3] = c2;
                    }
                }
            }
            return d.h(new String(charArray));
        } catch (Exception unused) {
            j.b("AES", "encodeFromSalt ");
            return "";
        }
    }
}
