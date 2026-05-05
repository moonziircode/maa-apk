package androidx.camera.camera2.b;

import androidx.camera.a.az;

/* JADX INFO: loaded from: classes.dex */
class al implements az {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f1504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f1505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f1506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f1507d;

    al(float f, float f2) {
        this.f1505b = f;
        this.f1506c = f2;
    }

    void a(float f) throws IllegalArgumentException {
        if (f > this.f1505b || f < this.f1506c) {
            throw new IllegalArgumentException("Requested zoomRatio " + f + " is not within valid range [" + this.f1506c + " , " + this.f1505b + "]");
        }
        this.f1504a = f;
        this.f1507d = b(f);
    }

    @Override // androidx.camera.a.az
    public float a() {
        return this.f1504a;
    }

    @Override // androidx.camera.a.az
    public float b() {
        return this.f1505b;
    }

    @Override // androidx.camera.a.az
    public float c() {
        return this.f1506c;
    }

    @Override // androidx.camera.a.az
    public float d() {
        return this.f1507d;
    }

    private float b(float f) {
        float f2 = this.f1505b;
        float f3 = this.f1506c;
        if (f2 == f3) {
            return 0.0f;
        }
        if (f == f2) {
            return 1.0f;
        }
        if (f == f3) {
            return 0.0f;
        }
        float f4 = 1.0f / f3;
        return ((1.0f / f) - f4) / ((1.0f / f2) - f4);
    }
}
