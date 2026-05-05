package com.google.c.g.a;

/* JADX INFO: loaded from: classes.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f9399d;
    private int e = -1;

    d(int i, int i2, int i3, int i4) {
        this.f9396a = i;
        this.f9397b = i2;
        this.f9398c = i3;
        this.f9399d = i4;
    }

    boolean a() {
        return a(this.e);
    }

    boolean a(int i) {
        return i != -1 && this.f9398c == (i % 3) * 3;
    }

    void b() {
        this.e = ((this.f9399d / 30) * 3) + (this.f9398c / 3);
    }

    int c() {
        return this.f9397b - this.f9396a;
    }

    int d() {
        return this.f9396a;
    }

    int e() {
        return this.f9397b;
    }

    int f() {
        return this.f9398c;
    }

    int g() {
        return this.f9399d;
    }

    int h() {
        return this.e;
    }

    void b(int i) {
        this.e = i;
    }

    public String toString() {
        return this.e + "|" + this.f9399d;
    }
}
