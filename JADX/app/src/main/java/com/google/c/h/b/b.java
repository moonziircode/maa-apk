package com.google.c.h.b;

import com.google.c.k;
import com.google.c.r;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.c.c.b f9465a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9467c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f9468d;
    private final int e;
    private final int f;
    private final float g;
    private final r i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<a> f9466b = new ArrayList(5);
    private final int[] h = new int[3];

    b(com.google.c.c.b bVar, int i, int i2, int i3, int i4, float f, r rVar) {
        this.f9465a = bVar;
        this.f9467c = i;
        this.f9468d = i2;
        this.e = i3;
        this.f = i4;
        this.g = f;
        this.i = rVar;
    }

    a a() throws k {
        a aVarA;
        a aVarA2;
        int i = this.f9467c;
        int i2 = this.f;
        int i3 = this.e + i;
        int i4 = this.f9468d + (i2 / 2);
        int[] iArr = new int[3];
        for (int i5 = 0; i5 < i2; i5++) {
            int i6 = ((i5 & 1) == 0 ? (i5 + 1) / 2 : -((i5 + 1) / 2)) + i4;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i7 = i;
            while (i7 < i3 && !this.f9465a.a(i7, i6)) {
                i7++;
            }
            int i8 = 0;
            while (i7 < i3) {
                if (!this.f9465a.a(i7, i6)) {
                    if (i8 == 1) {
                        i8++;
                    }
                    iArr[i8] = iArr[i8] + 1;
                } else if (i8 == 1) {
                    iArr[1] = iArr[1] + 1;
                } else if (i8 == 2) {
                    if (a(iArr) && (aVarA2 = a(iArr, i6, i7)) != null) {
                        return aVarA2;
                    }
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i8 = 1;
                } else {
                    i8++;
                    iArr[i8] = iArr[i8] + 1;
                }
                i7++;
            }
            if (a(iArr) && (aVarA = a(iArr, i6, i3)) != null) {
                return aVarA;
            }
        }
        if (!this.f9466b.isEmpty()) {
            return this.f9466b.get(0);
        }
        throw k.a();
    }

    private static float a(int[] iArr, int i) {
        return (i - iArr[2]) - (iArr[1] / 2.0f);
    }

    private boolean a(int[] iArr) {
        float f = this.g;
        float f2 = f / 2.0f;
        for (int i = 0; i < 3; i++) {
            if (Math.abs(f - iArr[i]) >= f2) {
                return false;
            }
        }
        return true;
    }

    private float a(int i, int i2, int i3, int i4) {
        com.google.c.c.b bVar = this.f9465a;
        int iF = bVar.f();
        int[] iArr = this.h;
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        int i5 = i;
        while (i5 >= 0 && bVar.a(i2, i5) && iArr[1] <= i3) {
            iArr[1] = iArr[1] + 1;
            i5--;
        }
        if (i5 >= 0 && iArr[1] <= i3) {
            while (i5 >= 0 && !bVar.a(i2, i5) && iArr[0] <= i3) {
                iArr[0] = iArr[0] + 1;
                i5--;
            }
            if (iArr[0] > i3) {
                return Float.NaN;
            }
            int i6 = i + 1;
            while (i6 < iF && bVar.a(i2, i6) && iArr[1] <= i3) {
                iArr[1] = iArr[1] + 1;
                i6++;
            }
            if (i6 != iF && iArr[1] <= i3) {
                while (i6 < iF && !bVar.a(i2, i6) && iArr[2] <= i3) {
                    iArr[2] = iArr[2] + 1;
                    i6++;
                }
                if (iArr[2] <= i3 && Math.abs(((iArr[0] + iArr[1]) + iArr[2]) - i4) * 5 < i4 * 2 && a(iArr)) {
                    return a(iArr, i6);
                }
            }
        }
        return Float.NaN;
    }

    private a a(int[] iArr, int i, int i2) {
        int i3 = iArr[0] + iArr[1] + iArr[2];
        float fA = a(iArr, i2);
        float fA2 = a(i, (int) fA, iArr[1] * 2, i3);
        if (Float.isNaN(fA2)) {
            return null;
        }
        float f = ((iArr[0] + iArr[1]) + iArr[2]) / 3.0f;
        for (a aVar : this.f9466b) {
            if (aVar.a(f, fA2, fA)) {
                return aVar.b(fA2, fA, f);
            }
        }
        a aVar2 = new a(fA, fA2, f);
        this.f9466b.add(aVar2);
        r rVar = this.i;
        if (rVar == null) {
            return null;
        }
        rVar.a(aVar2);
        return null;
    }
}
