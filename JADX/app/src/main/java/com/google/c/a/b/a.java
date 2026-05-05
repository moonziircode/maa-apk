package com.google.c.a.b;

import com.google.c.c.b;
import com.google.c.c.b.c;
import com.google.c.c.b.e;
import com.google.c.c.i;
import com.google.c.k;
import com.google.c.q;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f9154a = {3808, 476, 2107, 1799};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f9155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f9156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9157d;
    private int e;
    private int f;
    private int g;

    public a(b bVar) {
        this.f9155b = bVar;
    }

    public com.google.c.a.a a(boolean z) throws k {
        q[] qVarArrA = a(a());
        if (z) {
            q qVar = qVarArrA[0];
            qVarArrA[0] = qVarArrA[2];
            qVarArrA[2] = qVar;
        }
        a(qVarArrA);
        b bVar = this.f9155b;
        int i = this.g;
        return new com.google.c.a.a(a(bVar, qVarArrA[i % 4], qVarArrA[(i + 1) % 4], qVarArrA[(i + 2) % 4], qVarArrA[(i + 3) % 4]), b(qVarArrA), this.f9156c, this.e, this.f9157d);
    }

    private void a(q[] qVarArr) throws k {
        long j;
        long j2;
        if (!a(qVarArr[0]) || !a(qVarArr[1]) || !a(qVarArr[2]) || !a(qVarArr[3])) {
            throw k.a();
        }
        int i = this.f * 2;
        int[] iArr = {a(qVarArr[0], qVarArr[1], i), a(qVarArr[1], qVarArr[2], i), a(qVarArr[2], qVarArr[3], i), a(qVarArr[3], qVarArr[0], i)};
        this.g = a(iArr, i);
        long j3 = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = iArr[(this.g + i2) % 4];
            if (this.f9156c) {
                j = j3 << 7;
                j2 = (i3 >> 1) & 127;
            } else {
                j = j3 << 10;
                j2 = ((i3 >> 2) & 992) + ((i3 >> 1) & 31);
            }
            j3 = j + j2;
        }
        int iA = a(j3, this.f9156c);
        if (this.f9156c) {
            this.f9157d = (iA >> 6) + 1;
            this.e = (iA & 63) + 1;
        } else {
            this.f9157d = (iA >> 11) + 1;
            this.e = (iA & 2047) + 1;
        }
    }

    private static int a(int[] iArr, int i) throws k {
        int i2 = 0;
        for (int i3 : iArr) {
            i2 = (i2 << 3) + ((i3 >> (i - 2)) << 1) + (i3 & 1);
        }
        int i4 = ((i2 & 1) << 11) + (i2 >> 1);
        for (int i5 = 0; i5 < 4; i5++) {
            if (Integer.bitCount(f9154a[i5] ^ i4) <= 2) {
                return i5;
            }
        }
        throw k.a();
    }

    private static int a(long j, boolean z) throws k {
        int i;
        int i2;
        if (z) {
            i = 7;
            i2 = 2;
        } else {
            i = 10;
            i2 = 4;
        }
        int i3 = i - i2;
        int[] iArr = new int[i];
        for (int i4 = i - 1; i4 >= 0; i4--) {
            iArr[i4] = ((int) j) & 15;
            j >>= 4;
        }
        try {
            new c(com.google.c.c.b.a.f9214d).a(iArr, i3);
            int i5 = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                i5 = (i5 << 4) + iArr[i6];
            }
            return i5;
        } catch (e unused) {
            throw k.a();
        }
    }

    private q[] a(C0194a c0194a) throws k {
        this.f = 1;
        C0194a c0194a2 = c0194a;
        C0194a c0194a3 = c0194a2;
        C0194a c0194a4 = c0194a3;
        C0194a c0194a5 = c0194a4;
        boolean z = true;
        while (this.f < 9) {
            C0194a c0194aA = a(c0194a2, z, 1, -1);
            C0194a c0194aA2 = a(c0194a3, z, 1, 1);
            C0194a c0194aA3 = a(c0194a4, z, -1, 1);
            C0194a c0194aA4 = a(c0194a5, z, -1, -1);
            if (this.f > 2) {
                double dB = (b(c0194aA4, c0194aA) * this.f) / (b(c0194a5, c0194a2) * (this.f + 2));
                if (dB < 0.75d || dB > 1.25d || !a(c0194aA, c0194aA2, c0194aA3, c0194aA4)) {
                    break;
                }
            }
            z = !z;
            this.f++;
            c0194a5 = c0194aA4;
            c0194a2 = c0194aA;
            c0194a3 = c0194aA2;
            c0194a4 = c0194aA3;
        }
        int i = this.f;
        if (i != 5 && i != 7) {
            throw k.a();
        }
        this.f9156c = i == 5;
        q[] qVarArr = {new q(c0194a2.b() + 0.5f, c0194a2.c() - 0.5f), new q(c0194a3.b() + 0.5f, c0194a3.c() + 0.5f), new q(c0194a4.b() - 0.5f, c0194a4.c() + 0.5f), new q(c0194a5.b() - 0.5f, c0194a5.c() - 0.5f)};
        int i2 = this.f;
        return a(qVarArr, (i2 * 2) - 3, i2 * 2);
    }

    private C0194a a() {
        q qVarA;
        q qVar;
        q qVar2;
        q qVar3;
        q qVarA2;
        q qVarA3;
        q qVarA4;
        q qVarA5;
        try {
            q[] qVarArrA = new com.google.c.c.a.b(this.f9155b).a();
            qVar2 = qVarArrA[0];
            qVar3 = qVarArrA[1];
            qVar = qVarArrA[2];
            qVarA = qVarArrA[3];
        } catch (k unused) {
            int iE = this.f9155b.e() / 2;
            int iF = this.f9155b.f() / 2;
            int i = iE + 7;
            int i2 = iF - 7;
            q qVarA6 = a(new C0194a(i, i2), false, 1, -1).a();
            int i3 = iF + 7;
            q qVarA7 = a(new C0194a(i, i3), false, 1, 1).a();
            int i4 = iE - 7;
            q qVarA8 = a(new C0194a(i4, i3), false, -1, 1).a();
            qVarA = a(new C0194a(i4, i2), false, -1, -1).a();
            qVar = qVarA8;
            qVar2 = qVarA6;
            qVar3 = qVarA7;
        }
        int iA = com.google.c.c.a.a.a((((qVar2.a() + qVarA.a()) + qVar3.a()) + qVar.a()) / 4.0f);
        int iA2 = com.google.c.c.a.a.a((((qVar2.b() + qVarA.b()) + qVar3.b()) + qVar.b()) / 4.0f);
        try {
            q[] qVarArrA2 = new com.google.c.c.a.b(this.f9155b, 15, iA, iA2).a();
            qVarA2 = qVarArrA2[0];
            qVarA3 = qVarArrA2[1];
            qVarA4 = qVarArrA2[2];
            qVarA5 = qVarArrA2[3];
        } catch (k unused2) {
            int i5 = iA + 7;
            int i6 = iA2 - 7;
            qVarA2 = a(new C0194a(i5, i6), false, 1, -1).a();
            int i7 = iA2 + 7;
            qVarA3 = a(new C0194a(i5, i7), false, 1, 1).a();
            int i8 = iA - 7;
            qVarA4 = a(new C0194a(i8, i7), false, -1, 1).a();
            qVarA5 = a(new C0194a(i8, i6), false, -1, -1).a();
        }
        return new C0194a(com.google.c.c.a.a.a((((qVarA2.a() + qVarA5.a()) + qVarA3.a()) + qVarA4.a()) / 4.0f), com.google.c.c.a.a.a((((qVarA2.b() + qVarA5.b()) + qVarA3.b()) + qVarA4.b()) / 4.0f));
    }

    private q[] b(q[] qVarArr) {
        return a(qVarArr, this.f * 2, b());
    }

    private b a(b bVar, q qVar, q qVar2, q qVar3, q qVar4) throws k {
        i iVarA = i.a();
        int iB = b();
        float f = iB / 2.0f;
        int i = this.f;
        float f2 = f - i;
        float f3 = f + i;
        return iVarA.a(bVar, iB, iB, f2, f2, f3, f2, f3, f3, f2, f3, qVar.a(), qVar.b(), qVar2.a(), qVar2.b(), qVar3.a(), qVar3.b(), qVar4.a(), qVar4.b());
    }

    private int a(q qVar, q qVar2, int i) {
        float fA = a(qVar, qVar2);
        float f = fA / i;
        float fA2 = qVar.a();
        float fB = qVar.b();
        float fA3 = ((qVar2.a() - qVar.a()) * f) / fA;
        float fB2 = (f * (qVar2.b() - qVar.b())) / fA;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            float f2 = i3;
            if (this.f9155b.a(com.google.c.c.a.a.a((f2 * fA3) + fA2), com.google.c.c.a.a.a((f2 * fB2) + fB))) {
                i2 |= 1 << ((i - i3) - 1);
            }
        }
        return i2;
    }

    private boolean a(C0194a c0194a, C0194a c0194a2, C0194a c0194a3, C0194a c0194a4) {
        C0194a c0194a5 = new C0194a(c0194a.b() - 3, c0194a.c() + 3);
        C0194a c0194a6 = new C0194a(c0194a2.b() - 3, c0194a2.c() - 3);
        C0194a c0194a7 = new C0194a(c0194a3.b() + 3, c0194a3.c() - 3);
        C0194a c0194a8 = new C0194a(c0194a4.b() + 3, c0194a4.c() + 3);
        int iA = a(c0194a8, c0194a5);
        return iA != 0 && a(c0194a5, c0194a6) == iA && a(c0194a6, c0194a7) == iA && a(c0194a7, c0194a8) == iA;
    }

    private int a(C0194a c0194a, C0194a c0194a2) {
        float fB = b(c0194a, c0194a2);
        float fB2 = (c0194a2.b() - c0194a.b()) / fB;
        float fC = (c0194a2.c() - c0194a.c()) / fB;
        float fB3 = c0194a.b();
        float fC2 = c0194a.c();
        boolean zA = this.f9155b.a(c0194a.b(), c0194a.c());
        int iCeil = (int) Math.ceil(fB);
        int i = 0;
        for (int i2 = 0; i2 < iCeil; i2++) {
            fB3 += fB2;
            fC2 += fC;
            if (this.f9155b.a(com.google.c.c.a.a.a(fB3), com.google.c.c.a.a.a(fC2)) != zA) {
                i++;
            }
        }
        float f = i / fB;
        if (f <= 0.1f || f >= 0.9f) {
            return (f <= 0.1f) == zA ? 1 : -1;
        }
        return 0;
    }

    private C0194a a(C0194a c0194a, boolean z, int i, int i2) {
        int iB = c0194a.b() + i;
        int iC = c0194a.c();
        while (true) {
            iC += i2;
            if (!a(iB, iC) || this.f9155b.a(iB, iC) != z) {
                break;
            }
            iB += i;
        }
        int i3 = iB - i;
        int i4 = iC - i2;
        while (a(i3, i4) && this.f9155b.a(i3, i4) == z) {
            i3 += i;
        }
        int i5 = i3 - i;
        while (a(i5, i4) && this.f9155b.a(i5, i4) == z) {
            i4 += i2;
        }
        return new C0194a(i5, i4 - i2);
    }

    private static q[] a(q[] qVarArr, int i, int i2) {
        float f = i2 / (i * 2.0f);
        float fA = qVarArr[0].a() - qVarArr[2].a();
        float fB = qVarArr[0].b() - qVarArr[2].b();
        float fA2 = (qVarArr[0].a() + qVarArr[2].a()) / 2.0f;
        float fB2 = (qVarArr[0].b() + qVarArr[2].b()) / 2.0f;
        float f2 = fA * f;
        float f3 = fB * f;
        q qVar = new q(fA2 + f2, fB2 + f3);
        q qVar2 = new q(fA2 - f2, fB2 - f3);
        float fA3 = qVarArr[1].a() - qVarArr[3].a();
        float fB3 = qVarArr[1].b() - qVarArr[3].b();
        float fA4 = (qVarArr[1].a() + qVarArr[3].a()) / 2.0f;
        float fB4 = (qVarArr[1].b() + qVarArr[3].b()) / 2.0f;
        float f4 = fA3 * f;
        float f5 = f * fB3;
        return new q[]{qVar, new q(fA4 + f4, fB4 + f5), qVar2, new q(fA4 - f4, fB4 - f5)};
    }

    private boolean a(int i, int i2) {
        return i >= 0 && i < this.f9155b.e() && i2 > 0 && i2 < this.f9155b.f();
    }

    private boolean a(q qVar) {
        return a(com.google.c.c.a.a.a(qVar.a()), com.google.c.c.a.a.a(qVar.b()));
    }

    private static float b(C0194a c0194a, C0194a c0194a2) {
        return com.google.c.c.a.a.a(c0194a.b(), c0194a.c(), c0194a2.b(), c0194a2.c());
    }

    private static float a(q qVar, q qVar2) {
        return com.google.c.c.a.a.a(qVar.a(), qVar.b(), qVar2.a(), qVar2.b());
    }

    private int b() {
        if (this.f9156c) {
            return (this.f9157d * 4) + 11;
        }
        int i = this.f9157d;
        return i <= 4 ? (i * 4) + 15 : (i * 4) + ((((i - 4) / 8) + 1) * 2) + 15;
    }

    /* JADX INFO: renamed from: com.google.c.a.b.a$a, reason: collision with other inner class name */
    static final class C0194a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f9158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f9159b;

        q a() {
            return new q(this.f9158a, this.f9159b);
        }

        C0194a(int i, int i2) {
            this.f9158a = i;
            this.f9159b = i2;
        }

        int b() {
            return this.f9158a;
        }

        int c() {
            return this.f9159b;
        }

        public String toString() {
            return "<" + this.f9158a + ' ' + this.f9159b + '>';
        }
    }
}
