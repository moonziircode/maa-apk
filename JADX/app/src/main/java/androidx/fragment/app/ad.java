package androidx.fragment.app;

import androidx.lifecycle.i;

/* JADX INFO: loaded from: classes.dex */
class ad implements androidx.lifecycle.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private androidx.lifecycle.r f2347a = null;

    ad() {
    }

    void a() {
        if (this.f2347a == null) {
            this.f2347a = new androidx.lifecycle.r(this);
        }
    }

    boolean b() {
        return this.f2347a != null;
    }

    @Override // androidx.lifecycle.p
    public androidx.lifecycle.i getLifecycle() {
        a();
        return this.f2347a;
    }

    void a(i.b bVar) {
        this.f2347a.b(bVar);
    }

    void a(i.a aVar) {
        this.f2347a.a(aVar);
    }
}
