package com.google.c.h.b;

import com.google.c.q;

/* JADX INFO: loaded from: classes.dex */
public final class d extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f9471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9472b;

    d(float f, float f2, float f3) {
        this(f, f2, f3, 1);
    }

    private d(float f, float f2, float f3, int i) {
        super(f, f2);
        this.f9471a = f3;
        this.f9472b = i;
    }

    public float c() {
        return this.f9471a;
    }

    int d() {
        return this.f9472b;
    }

    boolean a(float f, float f2, float f3) {
        if (Math.abs(f2 - b()) > f || Math.abs(f3 - a()) > f) {
            return false;
        }
        float fAbs = Math.abs(f - this.f9471a);
        return fAbs <= 1.0f || fAbs <= this.f9471a;
    }

    d b(float f, float f2, float f3) {
        int i = this.f9472b;
        int i2 = i + 1;
        float fA = (i * a()) + f2;
        float f4 = i2;
        return new d(fA / f4, ((this.f9472b * b()) + f) / f4, ((this.f9472b * this.f9471a) + f3) / f4, i2);
    }
}
