package androidx.camera.camera2.b;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Executor f1576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f1577b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Set<ae> f1578c = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Set<ae> f1579d = new LinkedHashSet();
    final Set<ae> e = new LinkedHashSet();
    final Map<ae, List<androidx.camera.a.a.z>> f = new HashMap();
    private final CameraDevice.StateCallback g = new AnonymousClass1();

    w(Executor executor) {
        this.f1576a = executor;
    }

    /* JADX INFO: renamed from: androidx.camera.camera2.b.w$1, reason: invalid class name */
    class AnonymousClass1 extends CameraDevice.StateCallback {
        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
        }

        AnonymousClass1() {
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i) {
            a();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            a();
        }

        private void a() {
            w.this.f1576a.execute(new Runnable() { // from class: androidx.camera.camera2.b.-$$Lambda$w$1$vpTmC4iAgAS1DQTH3GbKaJZuIHY
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.b();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            synchronized (w.this.f1577b) {
                linkedHashSet.addAll(new LinkedHashSet(w.this.e));
                linkedHashSet.addAll(new LinkedHashSet(w.this.f1578c));
            }
            w.a(linkedHashSet);
        }
    }

    CameraDevice.StateCallback a() {
        return this.g;
    }

    static void a(Set<ae> set) {
        for (ae aeVar : set) {
            aeVar.b().c(aeVar);
        }
    }

    List<ae> b() {
        ArrayList arrayList;
        synchronized (this.f1577b) {
            arrayList = new ArrayList(this.f1578c);
        }
        return arrayList;
    }

    List<ae> c() {
        ArrayList arrayList;
        synchronized (this.f1577b) {
            arrayList = new ArrayList(this.f1579d);
        }
        return arrayList;
    }

    List<ae> d() {
        ArrayList arrayList;
        synchronized (this.f1577b) {
            arrayList = new ArrayList(this.e);
        }
        return arrayList;
    }

    Map<ae, List<androidx.camera.a.a.z>> a(ae aeVar, List<androidx.camera.a.a.z> list) {
        HashMap map;
        synchronized (this.f1577b) {
            this.f.put(aeVar, list);
            map = new HashMap(this.f);
        }
        return map;
    }

    void a(ae aeVar) {
        synchronized (this.f1577b) {
            this.f.remove(aeVar);
        }
    }

    void b(ae aeVar) {
        synchronized (this.f1577b) {
            this.e.add(aeVar);
        }
    }

    void c(ae aeVar) {
        synchronized (this.f1577b) {
            this.e.remove(aeVar);
        }
    }

    void d(ae aeVar) {
        synchronized (this.f1577b) {
            this.f1578c.add(aeVar);
            this.e.remove(aeVar);
        }
    }

    void e(ae aeVar) {
        synchronized (this.f1577b) {
            this.f1578c.remove(aeVar);
            this.f1579d.remove(aeVar);
        }
    }

    void f(ae aeVar) {
        synchronized (this.f1577b) {
            this.f1579d.add(aeVar);
        }
    }
}
