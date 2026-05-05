package com.google.mlkit.vision.common;

import android.graphics.Bitmap;
import android.media.Image;
import android.os.SystemClock;
import com.google.android.gms.common.internal.q;
import com.google.android.gms.f.m.hf;
import com.google.android.gms.f.m.hh;
import com.google.mlkit.common.b.h;
import com.google.mlkit.vision.common.internal.d;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Bitmap f10922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile ByteBuffer f10923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile b f10924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f10925d;
    private final int e;
    private final int f;
    private final int g;

    private a(Bitmap bitmap, int i) {
        this.f10922a = (Bitmap) q.a(bitmap);
        this.f10925d = bitmap.getWidth();
        this.e = bitmap.getHeight();
        this.f = i;
        this.g = -1;
    }

    public static a a(Image image, int i) {
        int i2;
        boolean z;
        a aVar;
        int iLimit;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        q.a(image, "Please provide a valid image");
        boolean z2 = true;
        if (i == 0 || i == 90 || i == 180) {
            i2 = i;
            z = true;
        } else if (i == 270) {
            z = true;
            i2 = 270;
        } else {
            i2 = i;
            z = false;
        }
        q.b(z, "Invalid rotation. Only 0, 90, 180, 270 are supported currently.");
        if (image.getFormat() != 256 && image.getFormat() != 35) {
            z2 = false;
        }
        q.b(z2, "Only JPEG and YUV_420_888 are supported now");
        Image.Plane[] planes = image.getPlanes();
        if (image.getFormat() == 256) {
            iLimit = image.getPlanes()[0].getBuffer().limit();
            aVar = new a(d.a().a(image, i2), 0);
        } else {
            for (Image.Plane plane : planes) {
                if (plane.getBuffer() != null) {
                    plane.getBuffer().rewind();
                }
            }
            aVar = new a(image, image.getWidth(), image.getHeight(), i2);
            iLimit = (image.getPlanes()[0].getBuffer().limit() * 3) / 2;
        }
        int i3 = iLimit;
        a aVar2 = aVar;
        a(image.getFormat(), 5, jElapsedRealtime, image.getHeight(), image.getWidth(), i3, i2);
        return aVar2;
    }

    private static void a(int i, int i2, long j, int i3, int i4, int i5, int i6) {
        hh.a(hf.a("vision-common"), i, i2, j, i3, i4, i5, i6);
    }

    public Bitmap a() {
        return this.f10922a;
    }

    public Image b() {
        if (this.f10924c == null) {
            return null;
        }
        return this.f10924c.a();
    }

    public Image.Plane[] c() {
        if (this.f10924c == null) {
            return null;
        }
        return this.f10924c.b();
    }

    public ByteBuffer d() {
        return this.f10923b;
    }

    public int e() {
        return this.f10925d;
    }

    public int f() {
        return this.e;
    }

    public int g() {
        return this.f;
    }

    public int h() {
        return this.g;
    }

    private a(Image image, int i, int i2, int i3) {
        q.a(image);
        this.f10924c = new b(image);
        this.f10925d = i;
        this.e = i2;
        this.f = i3;
        this.g = 35;
    }
}
