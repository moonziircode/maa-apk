package com.google.mlkit.vision.common.internal;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import android.os.Build;
import com.google.android.gms.common.internal.q;
import com.karumi.dexter.BuildConfig;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.gms.common.internal.j f10936a = new com.google.android.gms.common.internal.j("MLKitImageUtils", BuildConfig.FLAVOR);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static e f10937b = new e();

    private e() {
    }

    public static e a() {
        return f10937b;
    }

    public Matrix a(int i, int i2, int i3) {
        if (i3 == 0) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.postTranslate((-i) / 2.0f, (-i2) / 2.0f);
        matrix.postRotate(i3 * 90);
        int i4 = i3 % 2;
        int i5 = i4 != 0 ? i2 : i;
        if (i4 == 0) {
            i = i2;
        }
        matrix.postTranslate(i5 / 2.0f, i / 2.0f);
        return matrix;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0012, code lost:
    
        if (r0 == 842094169) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.android.gms.e.b a(com.google.mlkit.vision.common.a r4) throws com.google.mlkit.common.a {
        /*
            r3 = this;
            int r0 = r4.h()
            r1 = -1
            if (r0 == r1) goto L51
            r1 = 17
            if (r0 == r1) goto L42
            r1 = 35
            if (r0 == r1) goto L15
            r1 = 842094169(0x32315659, float:1.0322389E-8)
            if (r0 != r1) goto L24
            goto L42
        L15:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 19
            if (r0 < r1) goto L24
            android.media.Image r4 = r4.b()
            com.google.android.gms.e.b r4 = com.google.android.gms.e.d.a(r4)
            return r4
        L24:
            com.google.mlkit.common.a r0 = new com.google.mlkit.common.a
            int r4 = r4.h()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r2 = 37
            r1.<init>(r2)
            java.lang.String r2 = "Unsupported image format: "
            r1.append(r2)
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r1 = 3
            r0.<init>(r4, r1)
            throw r0
        L42:
            java.nio.ByteBuffer r4 = r4.d()
            java.lang.Object r4 = com.google.android.gms.common.internal.q.a(r4)
            java.nio.ByteBuffer r4 = (java.nio.ByteBuffer) r4
            com.google.android.gms.e.b r4 = com.google.android.gms.e.d.a(r4)
            return r4
        L51:
            android.graphics.Bitmap r4 = r4.a()
            java.lang.Object r4 = com.google.android.gms.common.internal.q.a(r4)
            android.graphics.Bitmap r4 = (android.graphics.Bitmap) r4
            com.google.android.gms.e.b r4 = com.google.android.gms.e.d.a(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.mlkit.vision.common.internal.e.a(com.google.mlkit.vision.common.a):com.google.android.gms.e.b");
    }

    public int b(com.google.mlkit.vision.common.a aVar) {
        return aVar.h();
    }

    public int c(com.google.mlkit.vision.common.a aVar) {
        if (aVar.h() == -1) {
            return Build.VERSION.SDK_INT >= 19 ? ((Bitmap) q.a(aVar.a())).getAllocationByteCount() : ((Bitmap) q.a(aVar.a())).getByteCount();
        }
        if (aVar.h() == 17 || aVar.h() == 842094169) {
            return ((ByteBuffer) q.a(aVar.d())).limit();
        }
        if (aVar.h() != 35) {
            return 0;
        }
        return (((Image.Plane[]) q.a(aVar.c()))[0].getBuffer().limit() * 3) / 2;
    }
}
