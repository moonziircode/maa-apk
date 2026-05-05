package androidx.camera.a;

import androidx.camera.a.a.a.e;
import androidx.camera.a.a.ba;

/* JADX INFO: loaded from: classes.dex */
abstract class ag implements ab {
    @Override // androidx.camera.a.ab
    public abstract ba a();

    @Override // androidx.camera.a.ab
    public abstract long b();

    @Override // androidx.camera.a.ab
    public abstract int c();

    ag() {
    }

    public static ab a(ba baVar, long j, int i) {
        return new d(baVar, j, i);
    }

    @Override // androidx.camera.a.ab
    public void a(e.a aVar) {
        aVar.c(c());
    }
}
