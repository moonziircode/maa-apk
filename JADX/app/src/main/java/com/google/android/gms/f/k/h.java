package com.google.android.gms.f.k;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class h extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final transient int f6338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final transient int f6339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ i f6340c;

    h(i iVar, int i, int i2) {
        this.f6340c = iVar;
        this.f6338a = i;
        this.f6339b = i2;
    }

    @Override // com.google.android.gms.f.k.i
    /* JADX INFO: renamed from: a */
    public final i subList(int i, int i2) {
        ay.a(i, i2, this.f6339b);
        i iVar = this.f6340c;
        int i3 = this.f6338a;
        return iVar.subList(i + i3, i2 + i3);
    }

    @Override // com.google.android.gms.f.k.f
    final Object[] b() {
        return this.f6340c.b();
    }

    @Override // com.google.android.gms.f.k.f
    final int c() {
        return this.f6340c.c() + this.f6338a;
    }

    @Override // com.google.android.gms.f.k.f
    final int d() {
        return this.f6340c.c() + this.f6338a + this.f6339b;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ay.a(i, this.f6339b, "index");
        return this.f6340c.get(i + this.f6338a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6339b;
    }

    @Override // com.google.android.gms.f.k.i, java.util.List
    public final /* synthetic */ List subList(int i, int i2) {
        return subList(i, i2);
    }
}
