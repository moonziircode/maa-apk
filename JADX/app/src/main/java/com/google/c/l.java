package com.google.c;

/* JADX INFO: loaded from: classes.dex */
public final class l extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f9501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9503c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f9504d;
    private final int e;

    public l(byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        super(i5, i6);
        if (i3 + i5 > i || i4 + i6 > i2) {
            throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
        }
        this.f9501a = bArr;
        this.f9502b = i;
        this.f9503c = i2;
        this.f9504d = i3;
        this.e = i4;
        if (z) {
            a(i5, i6);
        }
    }

    @Override // com.google.c.i
    public byte[] a(int i, byte[] bArr) {
        if (i < 0 || i >= f()) {
            throw new IllegalArgumentException("Requested row is outside the image: ".concat(String.valueOf(i)));
        }
        int iE = e();
        if (bArr == null || bArr.length < iE) {
            bArr = new byte[iE];
        }
        System.arraycopy(this.f9501a, ((i + this.e) * this.f9502b) + this.f9504d, bArr, 0, iE);
        return bArr;
    }

    @Override // com.google.c.i
    public byte[] a() {
        int iE = e();
        int iF = f();
        int i = this.f9502b;
        if (iE == i && iF == this.f9503c) {
            return this.f9501a;
        }
        int i2 = iE * iF;
        byte[] bArr = new byte[i2];
        int i3 = (this.e * i) + this.f9504d;
        if (iE == i) {
            System.arraycopy(this.f9501a, i3, bArr, 0, i2);
            return bArr;
        }
        for (int i4 = 0; i4 < iF; i4++) {
            System.arraycopy(this.f9501a, i3, bArr, i4 * iE, iE);
            i3 += this.f9502b;
        }
        return bArr;
    }

    private void a(int i, int i2) {
        byte[] bArr = this.f9501a;
        int i3 = (this.e * this.f9502b) + this.f9504d;
        int i4 = 0;
        while (i4 < i2) {
            int i5 = (i / 2) + i3;
            int i6 = (i3 + i) - 1;
            int i7 = i3;
            while (i7 < i5) {
                byte b2 = bArr[i7];
                bArr[i7] = bArr[i6];
                bArr[i6] = b2;
                i7++;
                i6--;
            }
            i4++;
            i3 += this.f9502b;
        }
    }
}
