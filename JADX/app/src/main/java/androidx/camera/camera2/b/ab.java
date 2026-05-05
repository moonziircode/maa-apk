package androidx.camera.camera2.b;

import androidx.camera.a.a.bc;
import androidx.camera.a.a.v;
import androidx.camera.camera2.a.a;

/* JADX INFO: loaded from: classes.dex */
final class ab extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final ab f1467b = new ab(new androidx.camera.camera2.b.a.c.d());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.camera.camera2.b.a.c.d f1468c;

    private ab(androidx.camera.camera2.b.a.c.d dVar) {
        this.f1468c = dVar;
    }

    @Override // androidx.camera.camera2.b.i, androidx.camera.a.a.v.b
    public void a(bc<?> bcVar, v.a aVar) {
        super.a(bcVar, aVar);
        if (!(bcVar instanceof androidx.camera.a.a.ac)) {
            throw new IllegalArgumentException("config is not ImageCaptureConfig");
        }
        androidx.camera.a.a.ac acVar = (androidx.camera.a.a.ac) bcVar;
        a.C0028a c0028a = new a.C0028a();
        if (acVar.b()) {
            this.f1468c.a(acVar.e(), c0028a);
        }
        aVar.b(c0028a.b());
    }
}
