package com.google.android.gms.f.l;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class bd extends be {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final transient int f6397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final transient int f6398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ be f6399c;

    bd(be beVar, int i, int i2) {
        this.f6399c = beVar;
        this.f6397a = i;
        this.f6398b = i2;
    }

    @Override // com.google.android.gms.f.l.be
    /* JADX INFO: renamed from: a */
    public final be subList(int i, int i2) {
        r.a(i, i2, this.f6398b);
        be beVar = this.f6399c;
        int i3 = this.f6397a;
        return beVar.subList(i + i3, i2 + i3);
    }

    @Override // com.google.android.gms.f.l.ay
    final Object[] b() {
        return this.f6399c.b();
    }

    @Override // com.google.android.gms.f.l.ay
    final int c() {
        return this.f6399c.c() + this.f6397a;
    }

    @Override // com.google.android.gms.f.l.ay
    final int d() {
        return this.f6399c.c() + this.f6397a + this.f6398b;
    }

    @Override // java.util.List
    public final Object get(int i) {
        r.a(i, this.f6398b, "index");
        return this.f6399c.get(i + this.f6397a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6398b;
    }

    @Override // com.google.android.gms.f.l.be, java.util.List
    public final /* synthetic */ List subList(int i, int i2) {
        return subList(i, i2);
    }
}
