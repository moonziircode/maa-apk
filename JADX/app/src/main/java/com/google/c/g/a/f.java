package com.google.c.g.a;

import java.util.Formatter;

/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f9408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g[] f9409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f9410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f9411d;

    f(a aVar, c cVar) {
        this.f9408a = aVar;
        int iA = aVar.a();
        this.f9411d = iA;
        this.f9410c = cVar;
        this.f9409b = new g[iA + 2];
    }

    g[] a() {
        a(this.f9409b[0]);
        a(this.f9409b[this.f9411d + 1]);
        int i = 928;
        while (true) {
            int iF = f();
            if (iF <= 0 || iF >= i) {
                break;
            }
            i = iF;
        }
        return this.f9409b;
    }

    private void a(g gVar) {
        if (gVar != null) {
            ((h) gVar).a(this.f9408a);
        }
    }

    private int f() {
        int iG = g();
        if (iG == 0) {
            return 0;
        }
        for (int i = 1; i < this.f9411d + 1; i++) {
            d[] dVarArrB = this.f9409b[i].b();
            for (int i2 = 0; i2 < dVarArrB.length; i2++) {
                if (dVarArrB[i2] != null && !dVarArrB[i2].a()) {
                    a(i, i2, dVarArrB);
                }
            }
        }
        return iG;
    }

    private int g() {
        h();
        return j() + i();
    }

    private void h() {
        g[] gVarArr = this.f9409b;
        if (gVarArr[0] == null || gVarArr[this.f9411d + 1] == null) {
            return;
        }
        d[] dVarArrB = gVarArr[0].b();
        d[] dVarArrB2 = this.f9409b[this.f9411d + 1].b();
        for (int i = 0; i < dVarArrB.length; i++) {
            if (dVarArrB[i] != null && dVarArrB2[i] != null && dVarArrB[i].h() == dVarArrB2[i].h()) {
                for (int i2 = 1; i2 <= this.f9411d; i2++) {
                    d dVar = this.f9409b[i2].b()[i];
                    if (dVar != null) {
                        dVar.b(dVarArrB[i].h());
                        if (!dVar.a()) {
                            this.f9409b[i2].b()[i] = null;
                        }
                    }
                }
            }
        }
    }

    private int i() {
        g[] gVarArr = this.f9409b;
        int i = this.f9411d;
        if (gVarArr[i + 1] == null) {
            return 0;
        }
        d[] dVarArrB = gVarArr[i + 1].b();
        int i2 = 0;
        for (int i3 = 0; i3 < dVarArrB.length; i3++) {
            if (dVarArrB[i3] != null) {
                int iH = dVarArrB[i3].h();
                int iA = 0;
                for (int i4 = this.f9411d + 1; i4 > 0 && iA < 2; i4--) {
                    d dVar = this.f9409b[i4].b()[i3];
                    if (dVar != null) {
                        iA = a(iH, iA, dVar);
                        if (!dVar.a()) {
                            i2++;
                        }
                    }
                }
            }
        }
        return i2;
    }

    private int j() {
        g[] gVarArr = this.f9409b;
        if (gVarArr[0] == null) {
            return 0;
        }
        d[] dVarArrB = gVarArr[0].b();
        int i = 0;
        for (int i2 = 0; i2 < dVarArrB.length; i2++) {
            if (dVarArrB[i2] != null) {
                int iH = dVarArrB[i2].h();
                int iA = 0;
                for (int i3 = 1; i3 < this.f9411d + 1 && iA < 2; i3++) {
                    d dVar = this.f9409b[i3].b()[i2];
                    if (dVar != null) {
                        iA = a(iH, iA, dVar);
                        if (!dVar.a()) {
                            i++;
                        }
                    }
                }
            }
        }
        return i;
    }

    private static int a(int i, int i2, d dVar) {
        if (dVar == null || dVar.a()) {
            return i2;
        }
        if (!dVar.a(i)) {
            return i2 + 1;
        }
        dVar.b(i);
        return 0;
    }

    private void a(int i, int i2, d[] dVarArr) {
        d dVar = dVarArr[i2];
        d[] dVarArrB = this.f9409b[i - 1].b();
        g[] gVarArr = this.f9409b;
        int i3 = i + 1;
        d[] dVarArrB2 = gVarArr[i3] != null ? gVarArr[i3].b() : dVarArrB;
        d[] dVarArr2 = new d[14];
        dVarArr2[2] = dVarArrB[i2];
        dVarArr2[3] = dVarArrB2[i2];
        if (i2 > 0) {
            int i4 = i2 - 1;
            dVarArr2[0] = dVarArr[i4];
            dVarArr2[4] = dVarArrB[i4];
            dVarArr2[5] = dVarArrB2[i4];
        }
        if (i2 > 1) {
            int i5 = i2 - 2;
            dVarArr2[8] = dVarArr[i5];
            dVarArr2[10] = dVarArrB[i5];
            dVarArr2[11] = dVarArrB2[i5];
        }
        if (i2 < dVarArr.length - 1) {
            int i6 = i2 + 1;
            dVarArr2[1] = dVarArr[i6];
            dVarArr2[6] = dVarArrB[i6];
            dVarArr2[7] = dVarArrB2[i6];
        }
        if (i2 < dVarArr.length - 2) {
            int i7 = i2 + 2;
            dVarArr2[9] = dVarArr[i7];
            dVarArr2[12] = dVarArrB[i7];
            dVarArr2[13] = dVarArrB2[i7];
        }
        for (int i8 = 0; i8 < 14 && !a(dVar, dVarArr2[i8]); i8++) {
        }
    }

    private static boolean a(d dVar, d dVar2) {
        if (dVar2 == null || !dVar2.a() || dVar2.f() != dVar.f()) {
            return false;
        }
        dVar.b(dVar2.h());
        return true;
    }

    int b() {
        return this.f9411d;
    }

    int c() {
        return this.f9408a.c();
    }

    int d() {
        return this.f9408a.b();
    }

    void a(c cVar) {
        this.f9410c = cVar;
    }

    c e() {
        return this.f9410c;
    }

    void a(int i, g gVar) {
        this.f9409b[i] = gVar;
    }

    g a(int i) {
        return this.f9409b[i];
    }

    public String toString() {
        g[] gVarArr = this.f9409b;
        g gVar = gVarArr[0];
        if (gVar == null) {
            gVar = gVarArr[this.f9411d + 1];
        }
        Formatter formatter = new Formatter();
        for (int i = 0; i < gVar.b().length; i++) {
            try {
                formatter.format("CW %3d:", Integer.valueOf(i));
                for (int i2 = 0; i2 < this.f9411d + 2; i2++) {
                    g[] gVarArr2 = this.f9409b;
                    if (gVarArr2[i2] == null) {
                        formatter.format("    |   ", new Object[0]);
                    } else {
                        d dVar = gVarArr2[i2].b()[i];
                        if (dVar == null) {
                            formatter.format("    |   ", new Object[0]);
                        } else {
                            formatter.format(" %3d|%3d", Integer.valueOf(dVar.h()), Integer.valueOf(dVar.g()));
                        }
                    }
                }
                formatter.format("%n", new Object[0]);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    if (th != null) {
                        try {
                            formatter.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                    } else {
                        formatter.close();
                    }
                    throw th2;
                }
            }
        }
        String string = formatter.toString();
        formatter.close();
        return string;
    }
}
