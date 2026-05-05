package com.google.b;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
abstract class bp<T, B> {
    abstract B a();

    abstract T a(B b2);

    abstract void a(B b2, int i, int i2);

    abstract void a(B b2, int i, long j);

    abstract void a(B b2, int i, h hVar);

    abstract void a(B b2, int i, T t);

    abstract void a(T t, bw bwVar) throws IOException;

    abstract void a(Object obj, T t);

    abstract boolean a(bh bhVar);

    abstract T b(Object obj);

    abstract void b(B b2, int i, long j);

    abstract void b(T t, bw bwVar) throws IOException;

    abstract void b(Object obj, B b2);

    abstract B c(Object obj);

    abstract T c(T t, T t2);

    abstract void d(Object obj);

    abstract int e(T t);

    abstract int f(T t);

    bp() {
    }

    final boolean a(B b2, bh bhVar) throws IOException {
        int iB = bhVar.b();
        int iB2 = bv.b(iB);
        int iA = bv.a(iB);
        if (iA == 0) {
            a(b2, iB2, bhVar.g());
            return true;
        }
        if (iA == 1) {
            b(b2, iB2, bhVar.i());
            return true;
        }
        if (iA == 2) {
            a((Object) b2, iB2, bhVar.n());
            return true;
        }
        if (iA != 3) {
            if (iA == 4) {
                return false;
            }
            if (iA == 5) {
                a((Object) b2, iB2, bhVar.j());
                return true;
            }
            throw ab.f();
        }
        B bA = a();
        int iA2 = bv.a(iB2, 4);
        b((Object) bA, bhVar);
        if (iA2 != bhVar.b()) {
            throw ab.e();
        }
        a(b2, iB2, a(bA));
        return true;
    }

    final void b(B b2, bh bhVar) throws IOException {
        while (bhVar.a() != Integer.MAX_VALUE && a((Object) b2, bhVar)) {
        }
    }
}
