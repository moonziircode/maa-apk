package com.github.gcacace.signaturepad.a;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f4589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f4590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f4591c;

    public f a(float f, float f2) {
        this.f4589a = f;
        this.f4590b = f2;
        this.f4591c = System.currentTimeMillis();
        return this;
    }

    public float a(f fVar) {
        float fB = b(fVar) / (this.f4591c - fVar.f4591c);
        if (fB != fB) {
            return 0.0f;
        }
        return fB;
    }

    public float b(f fVar) {
        return (float) Math.sqrt(Math.pow(fVar.f4589a - this.f4589a, 2.0d) + Math.pow(fVar.f4590b - this.f4590b, 2.0d));
    }
}
