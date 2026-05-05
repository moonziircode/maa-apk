package com.google.android.material.bottomappbar;

import com.google.android.material.q.f;
import com.google.android.material.q.m;

/* JADX INFO: loaded from: classes.dex */
public class a extends f implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f8345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f8346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f8347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f8348d;
    private float e;

    public a(float f, float f2, float f3) {
        this.f8346b = f;
        this.f8345a = f2;
        c(f3);
        this.e = 0.0f;
    }

    @Override // com.google.android.material.q.f
    public void a(float f, float f2, float f3, m mVar) {
        float f4 = this.f8347c;
        if (f4 == 0.0f) {
            mVar.b(f, 0.0f);
            return;
        }
        float f5 = ((this.f8346b * 2.0f) + f4) / 2.0f;
        float f6 = f3 * this.f8345a;
        float f7 = f2 + this.e;
        float f8 = (this.f8348d * f3) + ((1.0f - f3) * f5);
        if (f8 / f5 >= 1.0f) {
            mVar.b(f, 0.0f);
            return;
        }
        float f9 = f5 + f6;
        float f10 = f8 + f6;
        float fSqrt = (float) Math.sqrt((f9 * f9) - (f10 * f10));
        float f11 = f7 - fSqrt;
        float f12 = f7 + fSqrt;
        float degrees = (float) Math.toDegrees(Math.atan(fSqrt / f10));
        float f13 = 90.0f - degrees;
        mVar.b(f11, 0.0f);
        float f14 = f6 * 2.0f;
        mVar.a(f11 - f6, 0.0f, f11 + f6, f14, 270.0f, degrees);
        mVar.a(f7 - f5, (-f5) - f8, f7 + f5, f5 - f8, 180.0f - f13, (f13 * 2.0f) - 180.0f);
        mVar.a(f12 - f6, 0.0f, f12 + f6, f14, 270.0f - degrees, degrees);
        mVar.b(f, 0.0f);
    }

    public float a() {
        return this.f8347c;
    }

    public void a(float f) {
        this.f8347c = f;
    }

    void b(float f) {
        this.e = f;
    }

    public float b() {
        return this.e;
    }

    float c() {
        return this.f8348d;
    }

    void c(float f) {
        if (f < 0.0f) {
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
        this.f8348d = f;
    }

    float d() {
        return this.f8346b;
    }

    void d(float f) {
        this.f8346b = f;
    }

    float e() {
        return this.f8345a;
    }

    void e(float f) {
        this.f8345a = f;
    }
}
