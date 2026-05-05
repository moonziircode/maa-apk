package com.google.c.h.b;

import com.google.c.q;

/* JADX INFO: loaded from: classes.dex */
public final class a extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f9464a;

    a(float f, float f2, float f3) {
        super(f, f2);
        this.f9464a = f3;
    }

    boolean a(float f, float f2, float f3) {
        if (Math.abs(f2 - b()) > f || Math.abs(f3 - a()) > f) {
            return false;
        }
        float fAbs = Math.abs(f - this.f9464a);
        return fAbs <= 1.0f || fAbs <= this.f9464a;
    }

    a b(float f, float f2, float f3) {
        return new a((a() + f2) / 2.0f, (b() + f) / 2.0f, (this.f9464a + f3) / 2.0f);
    }
}
