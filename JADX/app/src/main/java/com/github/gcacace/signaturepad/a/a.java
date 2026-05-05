package com.github.gcacace.signaturepad.a;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f4575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f4576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f4577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f f4578d;

    public double a(float f, float f2, float f3, float f4, float f5) {
        double d2 = f;
        double d3 = 1.0d - d2;
        return (((double) f2) * d3 * d3 * d3) + (((double) f3) * 3.0d * d3 * d3 * d2) + (((double) f4) * 3.0d * d3 * d2 * d2) + ((double) (f5 * f * f * f));
    }

    public a a(f fVar, f fVar2, f fVar3, f fVar4) {
        this.f4575a = fVar;
        this.f4576b = fVar2;
        this.f4577c = fVar3;
        this.f4578d = fVar4;
        return this;
    }

    public float a() {
        double d2 = 0.0d;
        double d3 = 0.0d;
        float fSqrt = 0.0f;
        int i = 0;
        while (i <= 10) {
            float f = i / 10;
            double dA = a(f, this.f4575a.f4589a, this.f4576b.f4589a, this.f4577c.f4589a, this.f4578d.f4589a);
            double dA2 = a(f, this.f4575a.f4590b, this.f4576b.f4590b, this.f4577c.f4590b, this.f4578d.f4590b);
            if (i > 0) {
                double d4 = dA - d2;
                double d5 = dA2 - d3;
                fSqrt = (float) (((double) fSqrt) + Math.sqrt((d4 * d4) + (d5 * d5)));
            }
            i++;
            d3 = dA2;
            d2 = dA;
        }
        return fSqrt;
    }
}
