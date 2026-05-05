package com.journeyapps.barcodescanner;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.YuvImage;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes2.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private l f11057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Rect f11060d;
    private int e = 1;
    private boolean f;

    public p(byte[] bArr, int i, int i2, int i3, int i4) {
        this.f11057a = new l(bArr, i, i2);
        this.f11059c = i4;
        this.f11058b = i3;
        if (i * i2 <= bArr.length) {
            return;
        }
        throw new IllegalArgumentException("Image data does not match the resolution. " + i + "x" + i2 + " > " + bArr.length);
    }

    public void a(Rect rect) {
        this.f11060d = rect;
    }

    public void a(boolean z) {
        this.f = z;
    }

    public com.google.c.q a(com.google.c.q qVar) {
        float fA = (qVar.a() * this.e) + this.f11060d.left;
        float fB = (qVar.b() * this.e) + this.f11060d.top;
        if (this.f) {
            fA = this.f11057a.b() - fA;
        }
        return new com.google.c.q(fA, fB);
    }

    public boolean a() {
        return this.f11059c % 180 != 0;
    }

    public com.google.c.l b() {
        l lVarA = this.f11057a.a(this.f11059c).a(this.f11060d, this.e);
        return new com.google.c.l(lVarA.a(), lVarA.b(), lVarA.c(), 0, 0, lVarA.b(), lVarA.c(), false);
    }

    public Bitmap a(Rect rect, int i) {
        if (rect == null) {
            rect = new Rect(0, 0, this.f11057a.b(), this.f11057a.c());
        } else if (a()) {
            rect = new Rect(rect.top, rect.left, rect.bottom, rect.right);
        }
        YuvImage yuvImage = new YuvImage(this.f11057a.a(), this.f11058b, this.f11057a.b(), this.f11057a.c(), null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        yuvImage.compressToJpeg(rect, 90, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = i;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options);
        if (this.f11059c == 0) {
            return bitmapDecodeByteArray;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(this.f11059c);
        return Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, false);
    }
}
