package androidx.camera.camera2.b;

import androidx.camera.a.a.aq;
import androidx.camera.a.a.bc;
import androidx.camera.a.a.v;

/* JADX INFO: loaded from: classes.dex */
class i implements v.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final i f1551a = new i();

    i() {
    }

    @Override // androidx.camera.a.a.v.b
    public void a(bc<?> bcVar, v.a aVar) {
        androidx.camera.a.a.v vVarA = bcVar.a((androidx.camera.a.a.v) null);
        androidx.camera.a.a.y yVarB = aq.b();
        int iD = androidx.camera.a.a.v.a().d();
        if (vVarA != null) {
            iD = vVarA.d();
            aVar.a(vVarA.f());
            yVarB = vVarA.c();
        }
        aVar.a(yVarB);
        androidx.camera.camera2.a.a aVar2 = new androidx.camera.camera2.a.a(bcVar);
        aVar.a(aVar2.a(iD));
        aVar.a(t.a(aVar2.a(h.a())));
        aVar.b(aVar2.a());
    }
}
