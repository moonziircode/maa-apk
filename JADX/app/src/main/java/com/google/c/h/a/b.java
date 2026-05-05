package com.google.c.h.a;

import com.google.c.h.a.j;

/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f9436b;

    private b(int i, byte[] bArr) {
        this.f9435a = i;
        this.f9436b = bArr;
    }

    static b[] a(byte[] bArr, j jVar, f fVar) {
        if (bArr.length != jVar.c()) {
            throw new IllegalArgumentException();
        }
        j.b bVarA = jVar.a(fVar);
        j.a[] aVarArrD = bVarA.d();
        int iA = 0;
        for (j.a aVar : aVarArrD) {
            iA += aVar.a();
        }
        b[] bVarArr = new b[iA];
        int i = 0;
        for (j.a aVar2 : aVarArrD) {
            int i2 = 0;
            while (i2 < aVar2.a()) {
                int iB = aVar2.b();
                bVarArr[i] = new b(iB, new byte[bVarA.a() + iB]);
                i2++;
                i++;
            }
        }
        int length = bVarArr[0].f9436b.length;
        int i3 = iA - 1;
        while (i3 >= 0 && bVarArr[i3].f9436b.length != length) {
            i3--;
        }
        int i4 = i3 + 1;
        int iA2 = length - bVarA.a();
        int i5 = 0;
        for (int i6 = 0; i6 < iA2; i6++) {
            int i7 = 0;
            while (i7 < i) {
                bVarArr[i7].f9436b[i6] = bArr[i5];
                i7++;
                i5++;
            }
        }
        int i8 = i4;
        while (i8 < i) {
            bVarArr[i8].f9436b[iA2] = bArr[i5];
            i8++;
            i5++;
        }
        int length2 = bVarArr[0].f9436b.length;
        while (iA2 < length2) {
            int i9 = 0;
            while (i9 < i) {
                bVarArr[i9].f9436b[i9 < i4 ? iA2 : iA2 + 1] = bArr[i5];
                i9++;
                i5++;
            }
            iA2++;
        }
        return bVarArr;
    }

    int a() {
        return this.f9435a;
    }

    byte[] b() {
        return this.f9436b;
    }
}
