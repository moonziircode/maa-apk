package com.google.c.g.a.a;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f9385a = new b(929, 3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f9386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int[] f9387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f9388d;
    private final c e;
    private final int f;

    private b(int i, int i2) {
        this.f = i;
        this.f9386b = new int[i];
        this.f9387c = new int[i];
        int i3 = 1;
        for (int i4 = 0; i4 < i; i4++) {
            this.f9386b[i4] = i3;
            i3 = (i3 * i2) % i;
        }
        for (int i5 = 0; i5 < i - 1; i5++) {
            this.f9387c[this.f9386b[i5]] = i5;
        }
        this.f9388d = new c(this, new int[]{0});
        this.e = new c(this, new int[]{1});
    }

    c a() {
        return this.f9388d;
    }

    c b() {
        return this.e;
    }

    c a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        if (i2 == 0) {
            return this.f9388d;
        }
        int[] iArr = new int[i + 1];
        iArr[0] = i2;
        return new c(this, iArr);
    }

    int b(int i, int i2) {
        return (i + i2) % this.f;
    }

    int c(int i, int i2) {
        int i3 = this.f;
        return ((i + i3) - i2) % i3;
    }

    int a(int i) {
        return this.f9386b[i];
    }

    int b(int i) {
        if (i == 0) {
            throw new IllegalArgumentException();
        }
        return this.f9387c[i];
    }

    int c(int i) {
        if (i == 0) {
            throw new ArithmeticException();
        }
        return this.f9386b[(this.f - this.f9387c[i]) - 1];
    }

    int d(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return 0;
        }
        int[] iArr = this.f9386b;
        int[] iArr2 = this.f9387c;
        return iArr[(iArr2[i] + iArr2[i2]) % (this.f - 1)];
    }

    int c() {
        return this.f;
    }
}
