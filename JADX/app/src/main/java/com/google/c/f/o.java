package com.google.c.f;

/* JADX INFO: loaded from: classes.dex */
final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f9368a = {1, 1, 2};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f9369b = new m();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f9370c = new n();

    o() {
    }

    com.google.c.o a(int i, com.google.c.c.a aVar, int i2) throws com.google.c.k {
        int[] iArrA = p.a(aVar, i2, false, f9368a);
        try {
            return this.f9370c.a(i, aVar, iArrA);
        } catch (com.google.c.n unused) {
            return this.f9369b.a(i, aVar, iArrA);
        }
    }
}
