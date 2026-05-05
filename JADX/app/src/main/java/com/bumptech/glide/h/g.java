package com.bumptech.glide.h;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class g<T, Y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<T, Y> f3903a = new LinkedHashMap(100, 0.75f, true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f3904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f3905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f3906d;

    protected int a(Y y) {
        return 1;
    }

    protected void a(T t, Y y) {
    }

    public g(long j) {
        this.f3904b = j;
        this.f3905c = j;
    }

    public synchronized long b() {
        return this.f3905c;
    }

    public synchronized Y b(T t) {
        return this.f3903a.get(t);
    }

    public synchronized Y b(T t, Y y) {
        long jA = a(y);
        if (jA >= this.f3905c) {
            a(t, y);
            return null;
        }
        if (y != null) {
            this.f3906d += jA;
        }
        Y yPut = this.f3903a.put(t, y);
        if (yPut != null) {
            this.f3906d -= (long) a(yPut);
            if (!yPut.equals(y)) {
                a(t, yPut);
            }
        }
        c();
        return yPut;
    }

    public synchronized Y c(T t) {
        Y yRemove;
        yRemove = this.f3903a.remove(t);
        if (yRemove != null) {
            this.f3906d -= (long) a(yRemove);
        }
        return yRemove;
    }

    public void a() {
        a(0L);
    }

    protected synchronized void a(long j) {
        while (this.f3906d > j) {
            Iterator<Map.Entry<T, Y>> it = this.f3903a.entrySet().iterator();
            Map.Entry<T, Y> next = it.next();
            Y value = next.getValue();
            this.f3906d -= (long) a(value);
            T key = next.getKey();
            it.remove();
            a(key, value);
        }
    }

    private void c() {
        a(this.f3905c);
    }
}
