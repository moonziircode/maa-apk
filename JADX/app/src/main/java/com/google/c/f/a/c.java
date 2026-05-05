package com.google.c.f.a;

import com.google.c.q;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f9333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q[] f9334c;

    public c(int i, int[] iArr, int i2, int i3, int i4) {
        this.f9332a = i;
        this.f9333b = iArr;
        float f = i4;
        this.f9334c = new q[]{new q(i2, f), new q(i3, f)};
    }

    public int a() {
        return this.f9332a;
    }

    public int[] b() {
        return this.f9333b;
    }

    public q[] c() {
        return this.f9334c;
    }

    public boolean equals(Object obj) {
        return (obj instanceof c) && this.f9332a == ((c) obj).f9332a;
    }

    public int hashCode() {
        return this.f9332a;
    }
}
