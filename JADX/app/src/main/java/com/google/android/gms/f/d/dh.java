package com.google.android.gms.f.d;

import com.google.android.gms.f.d.bj;

/* JADX INFO: loaded from: classes.dex */
final class dh implements cq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final cs f5508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final di f5510c;

    dh(cs csVar, String str, Object[] objArr) {
        this.f5508a = csVar;
        this.f5509b = str;
        this.f5510c = new di(csVar.getClass(), str, objArr);
    }

    @Override // com.google.android.gms.f.d.cq
    public final int a() {
        return (this.f5510c.f5514d & 1) == 1 ? bj.g.h : bj.g.i;
    }

    @Override // com.google.android.gms.f.d.cq
    public final boolean b() {
        return (this.f5510c.f5514d & 2) == 2;
    }

    @Override // com.google.android.gms.f.d.cq
    public final cs c() {
        return this.f5508a;
    }

    final di d() {
        return this.f5510c;
    }

    public final int e() {
        return this.f5510c.h;
    }

    public final int f() {
        return this.f5510c.i;
    }

    public final int g() {
        return this.f5510c.e;
    }

    public final int h() {
        return this.f5510c.j;
    }

    public final int i() {
        return this.f5510c.m;
    }

    final int[] j() {
        return this.f5510c.n;
    }

    public final int k() {
        return this.f5510c.l;
    }

    public final int l() {
        return this.f5510c.k;
    }
}
