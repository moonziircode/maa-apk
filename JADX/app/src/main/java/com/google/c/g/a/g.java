package com.google.c.g.a;

import java.util.Formatter;

/* JADX INFO: loaded from: classes.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f9412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d[] f9413b;

    g(c cVar) {
        this.f9412a = new c(cVar);
        this.f9413b = new d[(cVar.d() - cVar.c()) + 1];
    }

    final d a(int i) {
        d dVar;
        d dVar2;
        d dVarC = c(i);
        if (dVarC != null) {
            return dVarC;
        }
        for (int i2 = 1; i2 < 5; i2++) {
            int iB = b(i) - i2;
            if (iB >= 0 && (dVar2 = this.f9413b[iB]) != null) {
                return dVar2;
            }
            int iB2 = b(i) + i2;
            d[] dVarArr = this.f9413b;
            if (iB2 < dVarArr.length && (dVar = dVarArr[iB2]) != null) {
                return dVar;
            }
        }
        return null;
    }

    final int b(int i) {
        return i - this.f9412a.c();
    }

    final void a(int i, d dVar) {
        this.f9413b[b(i)] = dVar;
    }

    final d c(int i) {
        return this.f9413b[b(i)];
    }

    final c a() {
        return this.f9412a;
    }

    final d[] b() {
        return this.f9413b;
    }

    public String toString() {
        Formatter formatter = new Formatter();
        try {
            int i = 0;
            for (d dVar : this.f9413b) {
                if (dVar == null) {
                    formatter.format("%3d:    |   %n", Integer.valueOf(i));
                    i++;
                } else {
                    formatter.format("%3d: %3d|%3d%n", Integer.valueOf(i), Integer.valueOf(dVar.h()), Integer.valueOf(dVar.g()));
                    i++;
                }
            }
            String string = formatter.toString();
            formatter.close();
            return string;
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
}
