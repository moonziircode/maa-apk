package id.anteraja.maa.agent.utils;

import android.graphics.Bitmap;
import android.util.Base64;
import com.google.c.s;
import com.karumi.dexter.BuildConfig;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.Charsets;

/* JADX INFO: renamed from: id.anteraja.maa.agent.utils.b, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lid/anteraja/maa/agent/utils/CryptoUtil;", BuildConfig.FLAVOR, "()V", "encryptAES256ECB", BuildConfig.FLAVOR, "plainText", "key", "generateQRBitmap", "Landroid/graphics/Bitmap;", "data", "size", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public final class CryptoUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CryptoUtil f12701a = new CryptoUtil();

    private CryptoUtil() {
    }

    public final String a(String str, String str2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        j.c(str, "plainText");
        j.c(str2, "key");
        if (!(str2.length() == 32)) {
            throw new IllegalArgumentException("Key must be 32 characters (256-bit)".toString());
        }
        byte[] bytes = str2.getBytes(Charsets.f17438a);
        j.b(bytes, "(this as java.lang.String).getBytes(charset)");
        SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, "AES");
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(1, secretKeySpec);
        byte[] bytes2 = str.getBytes(Charsets.f17438a);
        j.b(bytes2, "(this as java.lang.String).getBytes(charset)");
        String strEncodeToString = Base64.encodeToString(cipher.doFinal(bytes2), 2);
        j.a((Object) strEncodeToString, "Base64.encodeToString(encrypted, Base64.NO_WRAP)");
        return strEncodeToString;
    }

    public static /* synthetic */ Bitmap a(CryptoUtil cryptoUtil, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 600;
        }
        return cryptoUtil.a(str, i);
    }

    public final Bitmap a(String str, int i) throws s {
        j.c(str, "data");
        com.google.c.c.b bVarA = new com.google.c.h.b().a(str, com.google.c.a.QR_CODE, i, i);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.RGB_565);
        for (int i2 = 0; i2 < i; i2++) {
            for (int i3 = 0; i3 < i; i3++) {
                bitmapCreateBitmap.setPixel(i2, i3, bVarA.a(i2, i3) ? -16777216 : -1);
            }
        }
        j.a((Object) bitmapCreateBitmap, "bmp");
        return bitmapCreateBitmap;
    }
}
