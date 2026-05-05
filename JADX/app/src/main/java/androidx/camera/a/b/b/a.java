package androidx.camera.a.b.b;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.util.Rational;
import android.util.Size;
import androidx.camera.a.ac;
import androidx.camera.a.ai;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static float[] a(Size size) {
        return new float[]{0.0f, 0.0f, size.getWidth(), 0.0f, size.getWidth(), size.getHeight(), 0.0f, size.getHeight()};
    }

    public static float a(float f, float f2, float f3, float f4) {
        return Math.min(Math.min(f, f2), Math.min(f3, f4));
    }

    public static Rational a(int i, Rational rational) {
        if (i == 90 || i == 270) {
            return b(rational);
        }
        return new Rational(rational.getNumerator(), rational.getDenominator());
    }

    public static byte[] a(ac acVar) throws C0024a {
        if (acVar.b() == 256) {
            return d(acVar);
        }
        if (acVar.b() == 35) {
            return e(acVar);
        }
        ai.c("ImageUtil", "Unrecognized image format: " + acVar.b());
        return null;
    }

    public static byte[] b(ac acVar) {
        ac.a aVar = acVar.e()[0];
        ac.a aVar2 = acVar.e()[1];
        ac.a aVar3 = acVar.e()[2];
        ByteBuffer byteBufferC = aVar.c();
        ByteBuffer byteBufferC2 = aVar2.c();
        ByteBuffer byteBufferC3 = aVar3.c();
        byteBufferC.rewind();
        byteBufferC2.rewind();
        byteBufferC3.rewind();
        int iRemaining = byteBufferC.remaining();
        byte[] bArr = new byte[((acVar.d() * acVar.c()) / 2) + iRemaining];
        int iD = 0;
        for (int i = 0; i < acVar.c(); i++) {
            byteBufferC.get(bArr, iD, acVar.d());
            iD += acVar.d();
            byteBufferC.position(Math.min(iRemaining, (byteBufferC.position() - acVar.d()) + aVar.a()));
        }
        int iC = acVar.c() / 2;
        int iD2 = acVar.d() / 2;
        int iA = aVar3.a();
        int iA2 = aVar2.a();
        int iB = aVar3.b();
        int iB2 = aVar2.b();
        byte[] bArr2 = new byte[iA];
        byte[] bArr3 = new byte[iA2];
        for (int i2 = 0; i2 < iC; i2++) {
            byteBufferC3.get(bArr2, 0, Math.min(iA, byteBufferC3.remaining()));
            byteBufferC2.get(bArr3, 0, Math.min(iA2, byteBufferC2.remaining()));
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < iD2; i5++) {
                int i6 = iD + 1;
                bArr[iD] = bArr2[i3];
                iD = i6 + 1;
                bArr[i6] = bArr3[i4];
                i3 += iB;
                i4 += iB2;
            }
        }
        return bArr;
    }

    public static byte[] a(byte[] bArr, Rect rect) throws C0024a {
        if (rect == null) {
            return bArr;
        }
        try {
            BitmapRegionDecoder bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(bArr, 0, bArr.length, false);
            Bitmap bitmapDecodeRegion = bitmapRegionDecoderNewInstance.decodeRegion(rect, new BitmapFactory.Options());
            bitmapRegionDecoderNewInstance.recycle();
            if (bitmapDecodeRegion == null) {
                throw new C0024a("Decode byte array failed.", C0024a.EnumC0025a.DECODE_FAILED);
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            if (!bitmapDecodeRegion.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream)) {
                throw new C0024a("Encode bitmap failed.", C0024a.EnumC0025a.ENCODE_FAILED);
            }
            bitmapDecodeRegion.recycle();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            throw new C0024a("Decode byte array failed.", C0024a.EnumC0025a.DECODE_FAILED);
        } catch (IllegalArgumentException e) {
            throw new C0024a("Decode byte array failed with illegal argument." + e, C0024a.EnumC0025a.DECODE_FAILED);
        }
    }

    public static boolean a(Rational rational) {
        return (rational == null || rational.floatValue() <= 0.0f || rational.isNaN()) ? false : true;
    }

    public static boolean a(Size size, Rational rational) {
        return rational != null && rational.floatValue() > 0.0f && c(size, rational) && !rational.isNaN();
    }

    public static Rect b(Size size, Rational rational) {
        int i;
        if (!a(rational)) {
            ai.c("ImageUtil", "Invalid view ratio.");
            return null;
        }
        int width = size.getWidth();
        int height = size.getHeight();
        float f = width;
        float f2 = height;
        float f3 = f / f2;
        int numerator = rational.getNumerator();
        int denominator = rational.getDenominator();
        int i2 = 0;
        if (rational.floatValue() > f3) {
            int iRound = Math.round((f / numerator) * denominator);
            i = (height - iRound) / 2;
            height = iRound;
        } else {
            int iRound2 = Math.round((f2 / denominator) * numerator);
            i2 = (width - iRound2) / 2;
            width = iRound2;
            i = 0;
        }
        return new Rect(i2, i, width + i2, height + i);
    }

    private static byte[] a(byte[] bArr, int i, int i2, Rect rect) throws C0024a {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        YuvImage yuvImage = new YuvImage(bArr, 17, i, i2, null);
        if (rect == null) {
            rect = new Rect(0, 0, i, i2);
        }
        if (!yuvImage.compressToJpeg(rect, 100, byteArrayOutputStream)) {
            throw new C0024a("YuvImage failed to encode jpeg.", C0024a.EnumC0025a.ENCODE_FAILED);
        }
        return byteArrayOutputStream.toByteArray();
    }

    private static boolean c(Size size, Rational rational) {
        int width = size.getWidth();
        int height = size.getHeight();
        float numerator = rational.getNumerator();
        float denominator = rational.getDenominator();
        return (height == Math.round((((float) width) / numerator) * denominator) && width == Math.round((((float) height) / denominator) * numerator)) ? false : true;
    }

    private static Rational b(Rational rational) {
        return rational == null ? rational : new Rational(rational.getDenominator(), rational.getNumerator());
    }

    private static boolean c(ac acVar) {
        return !new Size(acVar.a().width(), acVar.a().height()).equals(new Size(acVar.d(), acVar.c()));
    }

    private static byte[] d(ac acVar) throws C0024a {
        ByteBuffer byteBufferC = acVar.e()[0].c();
        byte[] bArr = new byte[byteBufferC.capacity()];
        byteBufferC.rewind();
        byteBufferC.get(bArr);
        return c(acVar) ? a(bArr, acVar.a()) : bArr;
    }

    private static byte[] e(ac acVar) throws C0024a {
        return a(b(acVar), acVar.d(), acVar.c(), c(acVar) ? acVar.a() : null);
    }

    /* JADX INFO: renamed from: androidx.camera.a.b.b.a$a, reason: collision with other inner class name */
    public static final class C0024a extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private EnumC0025a f1197a;

        /* JADX INFO: renamed from: androidx.camera.a.b.b.a$a$a, reason: collision with other inner class name */
        public enum EnumC0025a {
            ENCODE_FAILED,
            DECODE_FAILED,
            UNKNOWN
        }

        C0024a(String str, EnumC0025a enumC0025a) {
            super(str);
            this.f1197a = enumC0025a;
        }

        public EnumC0025a a() {
            return this.f1197a;
        }
    }
}
