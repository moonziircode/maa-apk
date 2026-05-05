package androidx.camera.camera2.b;

import androidx.camera.a.a.an;
import androidx.camera.a.a.aq;
import androidx.camera.a.a.av;
import androidx.camera.a.a.bc;

/* JADX INFO: loaded from: classes.dex */
final class l implements av.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final l f1554a = new l();

    l() {
    }

    @Override // androidx.camera.a.a.av.d
    public void a(bc<?> bcVar, av.b bVar) {
        av avVarA = bcVar.a((av) null);
        androidx.camera.a.a.y yVarB = aq.b();
        int iD = av.a().d();
        if (avVarA != null) {
            iD = avVarA.d();
            bVar.a(avVarA.e());
            bVar.a(avVarA.f());
            bVar.b(avVarA.g());
            yVarB = avVarA.c();
        }
        bVar.a(yVarB);
        androidx.camera.camera2.a.a aVar = new androidx.camera.camera2.a.a(bcVar);
        bVar.a(aVar.a(iD));
        bVar.a(aVar.a(p.a()));
        bVar.a(aVar.a(o.a()));
        bVar.b(t.a(aVar.a(h.a())));
        an anVarA = an.a();
        anVarA.b(androidx.camera.camera2.a.a.e, aVar.a(androidx.camera.camera2.a.c.b()));
        bVar.b(anVarA);
        bVar.b(aVar.a());
    }
}
