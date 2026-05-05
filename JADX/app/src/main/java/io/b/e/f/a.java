package io.b.e.f;

import io.b.e.c.d;
import io.b.e.h.g;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes2.dex */
public final class a<E> extends AtomicReferenceArray<E> implements d<E> {
    private static final Integer f = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f17196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicLong f17197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f17198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final AtomicLong f17199d;
    final int e;

    int a(long j, int i) {
        return ((int) j) & i;
    }

    public a(int i) {
        super(g.a(i));
        this.f17196a = length() - 1;
        this.f17197b = new AtomicLong();
        this.f17199d = new AtomicLong();
        this.e = Math.min(i / 4, f.intValue());
    }

    @Override // io.b.e.c.e
    public boolean a(E e) {
        Objects.requireNonNull(e, "Null is not a valid element");
        int i = this.f17196a;
        long j = this.f17197b.get();
        int iA = a(j, i);
        if (j >= this.f17198c) {
            long j2 = ((long) this.e) + j;
            if (a(a(j2, i)) == null) {
                this.f17198c = j2;
            } else if (a(iA) != null) {
                return false;
            }
        }
        a(iA, e);
        a(j + 1);
        return true;
    }

    @Override // io.b.e.c.d, io.b.e.c.e
    public E b() {
        long j = this.f17199d.get();
        int iC = c(j);
        E eA = a(iC);
        if (eA == null) {
            return null;
        }
        b(j + 1);
        a(iC, (Object) null);
        return eA;
    }

    @Override // io.b.e.c.e
    public boolean c() {
        return this.f17197b.get() == this.f17199d.get();
    }

    void a(long j) {
        this.f17197b.lazySet(j);
    }

    void b(long j) {
        this.f17199d.lazySet(j);
    }

    @Override // io.b.e.c.e
    public void d() {
        while (true) {
            if (b() == null && c()) {
                return;
            }
        }
    }

    int c(long j) {
        return this.f17196a & ((int) j);
    }

    void a(int i, E e) {
        lazySet(i, e);
    }

    E a(int i) {
        return get(i);
    }
}
