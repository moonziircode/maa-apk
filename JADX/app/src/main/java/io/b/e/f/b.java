package io.b.e.f;

import io.b.e.c.d;
import io.b.e.h.g;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes2.dex */
public final class b<T> implements d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f17200a = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();
    private static final Object j = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f17202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    long f17203d;
    final int e;
    AtomicReferenceArray<Object> f;
    final int g;
    AtomicReferenceArray<Object> h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicLong f17201b = new AtomicLong();
    final AtomicLong i = new AtomicLong();

    private static int b(int i) {
        return i;
    }

    public b(int i) {
        int iA = g.a(Math.max(8, i));
        int i2 = iA - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(iA + 1);
        this.f = atomicReferenceArray;
        this.e = i2;
        a(iA);
        this.h = atomicReferenceArray;
        this.g = i2;
        this.f17203d = i2 - 1;
        a(0L);
    }

    @Override // io.b.e.c.e
    public boolean a(T t) {
        Objects.requireNonNull(t, "Null is not a valid element");
        AtomicReferenceArray<Object> atomicReferenceArray = this.f;
        long jF = f();
        int i = this.e;
        int iA = a(jF, i);
        if (jF < this.f17203d) {
            return a(atomicReferenceArray, t, jF, iA);
        }
        long j2 = ((long) this.f17202c) + jF;
        if (b(atomicReferenceArray, a(j2, i)) == null) {
            this.f17203d = j2 - 1;
            return a(atomicReferenceArray, t, jF, iA);
        }
        if (b(atomicReferenceArray, a(1 + jF, i)) == null) {
            return a(atomicReferenceArray, t, jF, iA);
        }
        a(atomicReferenceArray, jF, iA, t, i);
        return true;
    }

    private boolean a(AtomicReferenceArray<Object> atomicReferenceArray, T t, long j2, int i) {
        a(atomicReferenceArray, i, t);
        a(j2 + 1);
        return true;
    }

    private void a(AtomicReferenceArray<Object> atomicReferenceArray, long j2, int i, T t, long j3) {
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.f = atomicReferenceArray2;
        this.f17203d = (j3 + j2) - 1;
        a(atomicReferenceArray2, i, t);
        a(atomicReferenceArray, atomicReferenceArray2);
        a(atomicReferenceArray, i, j);
        a(j2 + 1);
    }

    private void a(AtomicReferenceArray<Object> atomicReferenceArray, AtomicReferenceArray<Object> atomicReferenceArray2) {
        a(atomicReferenceArray, b(atomicReferenceArray.length() - 1), atomicReferenceArray2);
    }

    private AtomicReferenceArray<Object> a(AtomicReferenceArray<Object> atomicReferenceArray, int i) {
        int iB = b(i);
        AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) b(atomicReferenceArray, iB);
        a(atomicReferenceArray, iB, (Object) null);
        return atomicReferenceArray2;
    }

    @Override // io.b.e.c.d, io.b.e.c.e
    public T b() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.h;
        long jG = g();
        int i = this.g;
        int iA = a(jG, i);
        T t = (T) b(atomicReferenceArray, iA);
        boolean z = t == j;
        if (t == null || z) {
            if (z) {
                return a(a(atomicReferenceArray, i + 1), jG, i);
            }
            return null;
        }
        a(atomicReferenceArray, iA, (Object) null);
        b(jG + 1);
        return t;
    }

    private T a(AtomicReferenceArray<Object> atomicReferenceArray, long j2, int i) {
        this.h = atomicReferenceArray;
        int iA = a(j2, i);
        T t = (T) b(atomicReferenceArray, iA);
        if (t != null) {
            a(atomicReferenceArray, iA, (Object) null);
            b(j2 + 1);
        }
        return t;
    }

    @Override // io.b.e.c.e
    public void d() {
        while (true) {
            if (b() == null && c()) {
                return;
            }
        }
    }

    @Override // io.b.e.c.e
    public boolean c() {
        return a() == e();
    }

    private void a(int i) {
        this.f17202c = Math.min(i / 4, f17200a);
    }

    private long a() {
        return this.f17201b.get();
    }

    private long e() {
        return this.i.get();
    }

    private long f() {
        return this.f17201b.get();
    }

    private long g() {
        return this.i.get();
    }

    private void a(long j2) {
        this.f17201b.lazySet(j2);
    }

    private void b(long j2) {
        this.i.lazySet(j2);
    }

    private static int a(long j2, int i) {
        return b(((int) j2) & i);
    }

    private static void a(AtomicReferenceArray<Object> atomicReferenceArray, int i, Object obj) {
        atomicReferenceArray.lazySet(i, obj);
    }

    private static <E> Object b(AtomicReferenceArray<Object> atomicReferenceArray, int i) {
        return atomicReferenceArray.get(i);
    }
}
