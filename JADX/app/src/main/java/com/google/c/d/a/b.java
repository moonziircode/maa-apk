package com.google.c.d.a;

import com.google.c.d.a.e;

/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f9251b;

    private b(int i, byte[] bArr) {
        this.f9250a = i;
        this.f9251b = bArr;
    }

    static b[] a(byte[] bArr, e eVar) {
        e.b bVarG = eVar.g();
        e.a[] aVarArrB = bVarG.b();
        int iA = 0;
        for (e.a aVar : aVarArrB) {
            iA += aVar.a();
        }
        b[] bVarArr = new b[iA];
        int i = 0;
        for (e.a aVar2 : aVarArrB) {
            int i2 = 0;
            while (i2 < aVar2.a()) {
                int iB = aVar2.b();
                bVarArr[i] = new b(iB, new byte[bVarG.a() + iB]);
                i2++;
                i++;
            }
        }
        int length = bVarArr[0].f9251b.length - bVarG.a();
        int i3 = length - 1;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            int i6 = 0;
            while (i6 < i) {
                bVarArr[i6].f9251b[i5] = bArr[i4];
                i6++;
                i4++;
            }
        }
        boolean z = eVar.a() == 24;
        int i7 = z ? 8 : i;
        int i8 = 0;
        while (i8 < i7) {
            bVarArr[i8].f9251b[i3] = bArr[i4];
            i8++;
            i4++;
        }
        int length2 = bVarArr[0].f9251b.length;
        while (length < length2) {
            int i9 = 0;
            while (i9 < i) {
                int i10 = z ? (i9 + 8) % i : i9;
                bVarArr[i10].f9251b[(!z || i10 <= 7) ? length : length - 1] = bArr[i4];
                i9++;
                i4++;
            }
            length++;
        }
        if (i4 == bArr.length) {
            return bVarArr;
        }
        throw new IllegalArgumentException();
    }

    int a() {
        return this.f9250a;
    }

    byte[] b() {
        return this.f9251b;
    }
}
