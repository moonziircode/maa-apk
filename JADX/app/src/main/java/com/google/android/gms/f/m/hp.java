package com.google.android.gms.f.m;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class hp extends hq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final transient int f7344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final transient int f7345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ hq f7346c;

    hp(hq hqVar, int i, int i2) {
        this.f7346c = hqVar;
        this.f7344a = i;
        this.f7345b = i2;
    }

    @Override // com.google.android.gms.f.m.hq
    /* JADX INFO: renamed from: a */
    public final hq subList(int i, int i2) {
        ef.a(i, i2, this.f7345b);
        hq hqVar = this.f7346c;
        int i3 = this.f7344a;
        return hqVar.subList(i + i3, i2 + i3);
    }

    @Override // com.google.android.gms.f.m.hm
    final Object[] b() {
        return this.f7346c.b();
    }

    @Override // com.google.android.gms.f.m.hm
    final int c() {
        return this.f7346c.c() + this.f7344a;
    }

    @Override // com.google.android.gms.f.m.hm
    final int d() {
        return this.f7346c.c() + this.f7344a + this.f7345b;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ef.a(i, this.f7345b, "index");
        return this.f7346c.get(i + this.f7344a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7345b;
    }

    @Override // com.google.android.gms.f.m.hq, java.util.List
    public final /* synthetic */ List subList(int i, int i2) {
        return subList(i, i2);
    }
}
