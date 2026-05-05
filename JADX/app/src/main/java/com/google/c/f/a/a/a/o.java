package com.google.c.f.a.a.a;

/* JADX INFO: loaded from: classes.dex */
final class o extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f9309c;

    o(int i, String str) {
        super(i);
        this.f9307a = str;
        this.f9309c = false;
        this.f9308b = 0;
    }

    o(int i, String str, int i2) {
        super(i);
        this.f9309c = true;
        this.f9308b = i2;
        this.f9307a = str;
    }

    String a() {
        return this.f9307a;
    }

    boolean b() {
        return this.f9309c;
    }

    int c() {
        return this.f9308b;
    }
}
