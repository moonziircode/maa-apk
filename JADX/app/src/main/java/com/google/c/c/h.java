package com.google.c.c;

/* JADX INFO: loaded from: classes.dex */
public class h extends com.google.c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f9233a = new byte[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f9234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int[] f9235c;

    public h(com.google.c.i iVar) {
        super(iVar);
        this.f9234b = f9233a;
        this.f9235c = new int[32];
    }

    @Override // com.google.c.b
    public a a(int i, a aVar) throws com.google.c.k {
        com.google.c.i iVarA = a();
        int iE = iVarA.e();
        if (aVar == null || aVar.a() < iE) {
            aVar = new a(iE);
        } else {
            aVar.c();
        }
        a(iE);
        byte[] bArrA = iVarA.a(i, this.f9234b);
        int[] iArr = this.f9235c;
        for (int i2 = 0; i2 < iE; i2++) {
            int i3 = (bArrA[i2] & 255) >> 3;
            iArr[i3] = iArr[i3] + 1;
        }
        int iA = a(iArr);
        if (iE < 3) {
            for (int i4 = 0; i4 < iE; i4++) {
                if ((bArrA[i4] & 255) < iA) {
                    aVar.b(i4);
                }
            }
        } else {
            int i5 = 1;
            int i6 = bArrA[0] & 255;
            int i7 = bArrA[1] & 255;
            while (i5 < iE - 1) {
                int i8 = i5 + 1;
                int i9 = bArrA[i8] & 255;
                if ((((i7 << 2) - i6) - i9) / 2 < iA) {
                    aVar.b(i5);
                }
                i6 = i7;
                i5 = i8;
                i7 = i9;
            }
        }
        return aVar;
    }

    @Override // com.google.c.b
    public b b() throws com.google.c.k {
        com.google.c.i iVarA = a();
        int iE = iVarA.e();
        int iF = iVarA.f();
        b bVar = new b(iE, iF);
        a(iE);
        int[] iArr = this.f9235c;
        for (int i = 1; i < 5; i++) {
            byte[] bArrA = iVarA.a((iF * i) / 5, this.f9234b);
            int i2 = (iE << 2) / 5;
            for (int i3 = iE / 5; i3 < i2; i3++) {
                int i4 = (bArrA[i3] & 255) >> 3;
                iArr[i4] = iArr[i4] + 1;
            }
        }
        int iA = a(iArr);
        byte[] bArrA2 = iVarA.a();
        for (int i5 = 0; i5 < iF; i5++) {
            int i6 = i5 * iE;
            for (int i7 = 0; i7 < iE; i7++) {
                if ((bArrA2[i6 + i7] & 255) < iA) {
                    bVar.b(i7, i5);
                }
            }
        }
        return bVar;
    }

    @Override // com.google.c.b
    public com.google.c.b a(com.google.c.i iVar) {
        return new h(iVar);
    }

    private void a(int i) {
        if (this.f9234b.length < i) {
            this.f9234b = new byte[i];
        }
        for (int i2 = 0; i2 < 32; i2++) {
            this.f9235c[i2] = 0;
        }
    }

    private static int a(int[] iArr) throws com.google.c.k {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            if (iArr[i4] > i) {
                i = iArr[i4];
                i3 = i4;
            }
            if (iArr[i4] > i2) {
                i2 = iArr[i4];
            }
        }
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < length; i7++) {
            int i8 = i7 - i3;
            int i9 = iArr[i7] * i8 * i8;
            if (i9 > i6) {
                i5 = i7;
                i6 = i9;
            }
        }
        if (i3 <= i5) {
            int i10 = i3;
            i3 = i5;
            i5 = i10;
        }
        if (i3 - i5 <= length / 16) {
            throw com.google.c.k.a();
        }
        int i11 = i3 - 1;
        int i12 = i11;
        int i13 = -1;
        while (i11 > i5) {
            int i14 = i11 - i5;
            int i15 = i14 * i14 * (i3 - i11) * (i2 - iArr[i11]);
            if (i15 > i13) {
                i12 = i11;
                i13 = i15;
            }
            i11--;
        }
        return i12 << 3;
    }
}
