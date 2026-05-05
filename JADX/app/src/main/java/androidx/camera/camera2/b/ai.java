package androidx.camera.camera2.b;

import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;
import androidx.camera.camera2.b.ae;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class ai extends ae.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<ae.a> f1492a;

    static ae.a a(ae.a... aVarArr) {
        return new ai(Arrays.asList(aVarArr));
    }

    ai(List<ae.a> list) {
        ArrayList arrayList = new ArrayList();
        this.f1492a = arrayList;
        arrayList.addAll(list);
    }

    @Override // androidx.camera.camera2.b.ae.a
    public void a(ae aeVar, Surface surface) {
        Iterator<ae.a> it = this.f1492a.iterator();
        while (it.hasNext()) {
            it.next().a(aeVar, surface);
        }
    }

    @Override // androidx.camera.camera2.b.ae.a
    public void b(ae aeVar) {
        Iterator<ae.a> it = this.f1492a.iterator();
        while (it.hasNext()) {
            it.next().b(aeVar);
        }
    }

    @Override // androidx.camera.camera2.b.ae.a
    public void e(ae aeVar) {
        Iterator<ae.a> it = this.f1492a.iterator();
        while (it.hasNext()) {
            it.next().e(aeVar);
        }
    }

    @Override // androidx.camera.camera2.b.ae.a
    public void f(ae aeVar) {
        Iterator<ae.a> it = this.f1492a.iterator();
        while (it.hasNext()) {
            it.next().f(aeVar);
        }
    }

    @Override // androidx.camera.camera2.b.ae.a
    public void a(ae aeVar) {
        Iterator<ae.a> it = this.f1492a.iterator();
        while (it.hasNext()) {
            it.next().a(aeVar);
        }
    }

    @Override // androidx.camera.camera2.b.ae.a
    public void d(ae aeVar) {
        Iterator<ae.a> it = this.f1492a.iterator();
        while (it.hasNext()) {
            it.next().d(aeVar);
        }
    }

    @Override // androidx.camera.camera2.b.ae.a
    public void c(ae aeVar) {
        Iterator<ae.a> it = this.f1492a.iterator();
        while (it.hasNext()) {
            it.next().c(aeVar);
        }
    }

    static class a extends ae.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CameraCaptureSession.StateCallback f1493a;

        a(CameraCaptureSession.StateCallback stateCallback) {
            this.f1493a = stateCallback;
        }

        a(List<CameraCaptureSession.StateCallback> list) {
            this(o.a(list));
        }

        @Override // androidx.camera.camera2.b.ae.a
        public void a(ae aeVar, Surface surface) {
            this.f1493a.onSurfacePrepared(aeVar.c().a(), surface);
        }

        @Override // androidx.camera.camera2.b.ae.a
        public void b(ae aeVar) {
            this.f1493a.onReady(aeVar.c().a());
        }

        @Override // androidx.camera.camera2.b.ae.a
        public void e(ae aeVar) {
            this.f1493a.onActive(aeVar.c().a());
        }

        @Override // androidx.camera.camera2.b.ae.a
        public void f(ae aeVar) {
            this.f1493a.onCaptureQueueEmpty(aeVar.c().a());
        }

        @Override // androidx.camera.camera2.b.ae.a
        public void a(ae aeVar) {
            this.f1493a.onConfigured(aeVar.c().a());
        }

        @Override // androidx.camera.camera2.b.ae.a
        public void d(ae aeVar) {
            this.f1493a.onConfigureFailed(aeVar.c().a());
        }

        @Override // androidx.camera.camera2.b.ae.a
        public void c(ae aeVar) {
            this.f1493a.onClosed(aeVar.c().a());
        }
    }
}
