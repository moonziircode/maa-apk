package androidx.camera.a;

/* JADX INFO: loaded from: classes.dex */
final class x extends w {
    @Override // androidx.camera.a.w
    void a() {
    }

    x() {
    }

    @Override // androidx.camera.a.w
    ac a(androidx.camera.a.a.ah ahVar) {
        return ahVar.b();
    }

    @Override // androidx.camera.a.w
    void a(final ac acVar) {
        androidx.camera.a.a.a.b.e.a(b(acVar), new androidx.camera.a.a.a.b.c<Void>() { // from class: androidx.camera.a.x.1
            @Override // androidx.camera.a.a.a.b.c
            public void a(Void r1) {
            }

            @Override // androidx.camera.a.a.a.b.c
            public void a(Throwable th) {
                acVar.close();
            }
        }, androidx.camera.a.a.a.a.a.c());
    }
}
