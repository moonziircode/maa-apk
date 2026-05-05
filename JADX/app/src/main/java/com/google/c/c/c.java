package com.google.c.c;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f9220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9222c;

    public c(byte[] bArr) {
        this.f9220a = bArr;
    }

    public int a() {
        return this.f9222c;
    }

    public int b() {
        return this.f9221b;
    }

    public int a(int i) {
        if (i <= 0 || i > 32 || i > c()) {
            throw new IllegalArgumentException(String.valueOf(i));
        }
        int i2 = this.f9222c;
        int i3 = 0;
        if (i2 > 0) {
            int i4 = 8 - i2;
            int iMin = Math.min(i, i4);
            int i5 = i4 - iMin;
            byte[] bArr = this.f9220a;
            int i6 = this.f9221b;
            int i7 = (((255 >> (8 - iMin)) << i5) & bArr[i6]) >> i5;
            i -= iMin;
            int i8 = this.f9222c + iMin;
            this.f9222c = i8;
            if (i8 == 8) {
                this.f9222c = 0;
                this.f9221b = i6 + 1;
            }
            i3 = i7;
        }
        if (i <= 0) {
            return i3;
        }
        while (i >= 8) {
            int i9 = i3 << 8;
            byte[] bArr2 = this.f9220a;
            int i10 = this.f9221b;
            i3 = (bArr2[i10] & 255) | i9;
            this.f9221b = i10 + 1;
            i -= 8;
        }
        if (i <= 0) {
            return i3;
        }
        int i11 = 8 - i;
        int i12 = (i3 << i) | ((((255 >> i11) << i11) & this.f9220a[this.f9221b]) >> i11);
        this.f9222c += i;
        return i12;
    }

    public int c() {
        return ((this.f9220a.length - this.f9221b) * 8) - this.f9222c;
    }
}
