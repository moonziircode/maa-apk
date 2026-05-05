package io.b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f17108a = Math.max(1, Integer.getInteger("rx2.buffer-size", 128).intValue());

    public static int a() {
        return f17108a;
    }

    public final e<T> b() {
        return a(a(), false, true);
    }

    public final e<T> a(int i, boolean z, boolean z2) {
        io.b.e.b.b.a(i, "bufferSize");
        return io.b.g.a.a(new io.b.e.e.a.c(this, i, z2, z, io.b.e.b.a.f17118c));
    }

    public final e<T> c() {
        return io.b.g.a.a(new io.b.e.e.a.d(this));
    }

    public final e<T> d() {
        return io.b.g.a.a(new io.b.e.e.a.f(this));
    }
}
