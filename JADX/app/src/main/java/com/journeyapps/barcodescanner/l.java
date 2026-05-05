package com.journeyapps.barcodescanner;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes2.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f11047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11049c;

    public l(byte[] bArr, int i, int i2) {
        this.f11047a = bArr;
        this.f11048b = i;
        this.f11049c = i2;
    }

    public byte[] a() {
        return this.f11047a;
    }

    public int b() {
        return this.f11048b;
    }

    public int c() {
        return this.f11049c;
    }

    public l a(Rect rect, int i) {
        int iWidth = rect.width() / i;
        int iHeight = rect.height() / i;
        int i2 = rect.top;
        byte[] bArr = new byte[iWidth * iHeight];
        if (i == 1) {
            int i3 = (i2 * this.f11048b) + rect.left;
            for (int i4 = 0; i4 < iHeight; i4++) {
                System.arraycopy(this.f11047a, i3, bArr, i4 * iWidth, iWidth);
                i3 += this.f11048b;
            }
        } else {
            int i5 = (i2 * this.f11048b) + rect.left;
            for (int i6 = 0; i6 < iHeight; i6++) {
                int i7 = i6 * iWidth;
                int i8 = i5;
                for (int i9 = 0; i9 < iWidth; i9++) {
                    bArr[i7] = this.f11047a[i8];
                    i8 += i;
                    i7++;
                }
                i5 += this.f11048b * i;
            }
        }
        return new l(bArr, iWidth, iHeight);
    }

    public l a(int i) {
        if (i == 90) {
            return new l(a(this.f11047a, this.f11048b, this.f11049c), this.f11049c, this.f11048b);
        }
        if (i != 180) {
            return i != 270 ? this : new l(c(this.f11047a, this.f11048b, this.f11049c), this.f11049c, this.f11048b);
        }
        return new l(b(this.f11047a, this.f11048b, this.f11049c), this.f11048b, this.f11049c);
    }

    public static byte[] a(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i * i2];
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            for (int i5 = i2 - 1; i5 >= 0; i5--) {
                bArr2[i3] = bArr[(i5 * i) + i4];
                i3++;
            }
        }
        return bArr2;
    }

    public static byte[] b(byte[] bArr, int i, int i2) {
        int i3 = i * i2;
        byte[] bArr2 = new byte[i3];
        int i4 = i3 - 1;
        for (int i5 = 0; i5 < i3; i5++) {
            bArr2[i4] = bArr[i5];
            i4--;
        }
        return bArr2;
    }

    public static byte[] c(byte[] bArr, int i, int i2) {
        int i3 = i * i2;
        byte[] bArr2 = new byte[i3];
        int i4 = i3 - 1;
        for (int i5 = 0; i5 < i; i5++) {
            for (int i6 = i2 - 1; i6 >= 0; i6--) {
                bArr2[i4] = bArr[(i6 * i) + i5];
                i4--;
            }
        }
        return bArr2;
    }
}
