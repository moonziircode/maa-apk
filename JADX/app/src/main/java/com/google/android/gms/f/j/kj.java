package com.google.android.gms.f.j;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class kj<T> implements kq<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final kf f6098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final li<?, ?> f6099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f6100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ij<?> f6101d;

    private kj(li<?, ?> liVar, ij<?> ijVar, kf kfVar) {
        this.f6099b = liVar;
        this.f6100c = ijVar.a(kfVar);
        this.f6101d = ijVar;
        this.f6098a = kfVar;
    }

    static <T> kj<T> a(li<?, ?> liVar, ij<?> ijVar, kf kfVar) {
        return new kj<>(liVar, ijVar, kfVar);
    }

    @Override // com.google.android.gms.f.j.kq
    public final int a(T t) {
        li<?, ?> liVar = this.f6099b;
        int iB = liVar.b(liVar.c(t));
        if (!this.f6100c) {
            return iB;
        }
        this.f6101d.a(t);
        throw null;
    }

    @Override // com.google.android.gms.f.j.kq
    public final T a() {
        return (T) this.f6098a.ar().x();
    }

    @Override // com.google.android.gms.f.j.kq
    public final void a(T t, ie ieVar) throws IOException {
        this.f6101d.a(t);
        throw null;
    }

    @Override // com.google.android.gms.f.j.kq
    public final void a(T t, T t2) {
        ks.a(this.f6099b, t, t2);
        if (this.f6100c) {
            ks.a(this.f6101d, t, t2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.f.j.kq
    public final void a(T t, byte[] bArr, int i, int i2, hg hgVar) throws IOException {
        iw iwVar = (iw) t;
        if (iwVar.zzc == lj.c()) {
            iwVar.zzc = lj.d();
        }
        throw null;
    }

    @Override // com.google.android.gms.f.j.kq
    public final int b(T t) {
        int iHashCode = this.f6099b.c(t).hashCode();
        if (!this.f6100c) {
            return iHashCode;
        }
        this.f6101d.a(t);
        throw null;
    }

    @Override // com.google.android.gms.f.j.kq
    public final boolean b(T t, T t2) {
        if (!this.f6099b.c(t).equals(this.f6099b.c(t2))) {
            return false;
        }
        if (!this.f6100c) {
            return true;
        }
        this.f6101d.a(t);
        this.f6101d.a(t2);
        throw null;
    }

    @Override // com.google.android.gms.f.j.kq
    public final void d(T t) {
        this.f6099b.d(t);
        this.f6101d.b(t);
    }

    @Override // com.google.android.gms.f.j.kq
    public final boolean e(T t) {
        this.f6101d.a(t);
        throw null;
    }
}
