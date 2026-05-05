package com.google.c.f.a.a.a;

/* JADX INFO: loaded from: classes.dex */
final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f9300a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f9301b = a.NUMERIC;

    private enum a {
        NUMERIC,
        ALPHA,
        ISO_IEC_646
    }

    m() {
    }

    int a() {
        return this.f9300a;
    }

    void a(int i) {
        this.f9300a = i;
    }

    void b(int i) {
        this.f9300a += i;
    }

    boolean b() {
        return this.f9301b == a.ALPHA;
    }

    boolean c() {
        return this.f9301b == a.ISO_IEC_646;
    }

    void d() {
        this.f9301b = a.NUMERIC;
    }

    void e() {
        this.f9301b = a.ALPHA;
    }

    void f() {
        this.f9301b = a.ISO_IEC_646;
    }
}
