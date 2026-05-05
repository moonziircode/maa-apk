package com.google.c.f.a.a.a;

/* JADX INFO: loaded from: classes.dex */
final class p extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9311b;

    p(int i, int i2, int i3) throws com.google.c.g {
        super(i);
        if (i2 < 0 || i2 > 10 || i3 < 0 || i3 > 10) {
            throw com.google.c.g.a();
        }
        this.f9310a = i2;
        this.f9311b = i3;
    }

    int a() {
        return this.f9310a;
    }

    int b() {
        return this.f9311b;
    }

    boolean c() {
        return this.f9310a == 10;
    }

    boolean d() {
        return this.f9311b == 10;
    }
}
