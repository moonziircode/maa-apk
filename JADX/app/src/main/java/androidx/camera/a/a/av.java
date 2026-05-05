package androidx.camera.a.a;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import androidx.camera.a.a.v;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class av {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<z> f978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<CameraDevice.StateCallback> f979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<CameraCaptureSession.StateCallback> f980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<androidx.camera.a.a.e> f981d;
    private final List<c> e;
    private final v f;

    public interface c {
        void onError(av avVar, e eVar);
    }

    public interface d {
        void a(bc<?> bcVar, b bVar);
    }

    public enum e {
        SESSION_ERROR_SURFACE_NEEDS_RESET,
        SESSION_ERROR_UNKNOWN
    }

    av(List<z> list, List<CameraDevice.StateCallback> list2, List<CameraCaptureSession.StateCallback> list3, List<androidx.camera.a.a.e> list4, List<c> list5, v vVar) {
        this.f978a = list;
        this.f979b = Collections.unmodifiableList(list2);
        this.f980c = Collections.unmodifiableList(list3);
        this.f981d = Collections.unmodifiableList(list4);
        this.e = Collections.unmodifiableList(list5);
        this.f = vVar;
    }

    public static av a() {
        return new av(new ArrayList(), new ArrayList(0), new ArrayList(0), new ArrayList(0), new ArrayList(0), new v.a().c());
    }

    public List<z> b() {
        return Collections.unmodifiableList(this.f978a);
    }

    public y c() {
        return this.f.c();
    }

    public int d() {
        return this.f.d();
    }

    public List<CameraDevice.StateCallback> e() {
        return this.f979b;
    }

    public List<CameraCaptureSession.StateCallback> f() {
        return this.f980c;
    }

    public List<androidx.camera.a.a.e> g() {
        return this.f.f();
    }

    public List<c> h() {
        return this.e;
    }

    public List<androidx.camera.a.a.e> i() {
        return this.f981d;
    }

    public v j() {
        return this.f;
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Set<z> f982a = new HashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final v.a f983b = new v.a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final List<CameraDevice.StateCallback> f984c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final List<CameraCaptureSession.StateCallback> f985d = new ArrayList();
        final List<c> e = new ArrayList();
        final List<androidx.camera.a.a.e> f = new ArrayList();

        a() {
        }
    }

    public static class b extends a {
        public static b a(bc<?> bcVar) {
            d dVarA = bcVar.a((d) null);
            if (dVarA == null) {
                throw new IllegalStateException("Implementation is missing option unpacker for " + bcVar.a(bcVar.toString()));
            }
            b bVar = new b();
            dVarA.a(bcVar, bVar);
            return bVar;
        }

        public void a(int i) {
            this.f983b.a(i);
        }

        public void a(String str, Integer num) {
            this.f983b.a(str, num);
        }

        public void a(CameraDevice.StateCallback stateCallback) {
            if (this.f984c.contains(stateCallback)) {
                throw new IllegalArgumentException("Duplicate device state callback.");
            }
            this.f984c.add(stateCallback);
        }

        public void a(Collection<CameraDevice.StateCallback> collection) {
            Iterator<CameraDevice.StateCallback> it = collection.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
        }

        public void a(CameraCaptureSession.StateCallback stateCallback) {
            if (this.f985d.contains(stateCallback)) {
                throw new IllegalArgumentException("Duplicate session state callback.");
            }
            this.f985d.add(stateCallback);
        }

        public void a(List<CameraCaptureSession.StateCallback> list) {
            Iterator<CameraCaptureSession.StateCallback> it = list.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
        }

        public void a(androidx.camera.a.a.e eVar) {
            this.f983b.a(eVar);
        }

        public void b(Collection<androidx.camera.a.a.e> collection) {
            this.f983b.a(collection);
        }

        public void b(androidx.camera.a.a.e eVar) {
            this.f983b.a(eVar);
            this.f.add(eVar);
        }

        public List<androidx.camera.a.a.e> a() {
            return Collections.unmodifiableList(this.f);
        }

        public void a(c cVar) {
            this.e.add(cVar);
        }

        public void a(z zVar) {
            this.f982a.add(zVar);
            this.f983b.a(zVar);
        }

        public void b(z zVar) {
            this.f982a.add(zVar);
        }

        public void a(y yVar) {
            this.f983b.a(yVar);
        }

        public void b(y yVar) {
            this.f983b.b(yVar);
        }

        public av b() {
            return new av(new ArrayList(this.f982a), this.f984c, this.f985d, this.f, this.e, this.f983b.c());
        }
    }

    public static final class f extends a {
        private boolean g = true;
        private boolean h = false;

        public void a(av avVar) {
            v vVarJ = avVar.j();
            if (vVarJ.d() != -1) {
                if (!this.h) {
                    this.f983b.a(vVarJ.d());
                    this.h = true;
                } else if (this.f983b.a() != vVarJ.d()) {
                    androidx.camera.a.ai.a("ValidatingBuilder", "Invalid configuration due to template type: " + this.f983b.a() + " != " + vVarJ.d());
                    this.g = false;
                }
            }
            this.f983b.a(avVar.j().g());
            this.f984c.addAll(avVar.e());
            this.f985d.addAll(avVar.f());
            this.f983b.a(avVar.g());
            this.f.addAll(avVar.i());
            this.e.addAll(avVar.h());
            this.f982a.addAll(avVar.b());
            this.f983b.b().addAll(vVarJ.b());
            if (!this.f982a.containsAll(this.f983b.b())) {
                androidx.camera.a.ai.a("ValidatingBuilder", "Invalid configuration due to capture request surfaces are not a subset of surfaces");
                this.g = false;
            }
            this.f983b.b(vVarJ.c());
        }

        public boolean a() {
            return this.h && this.g;
        }

        public av b() {
            if (!this.g) {
                throw new IllegalArgumentException("Unsupported session configuration combination");
            }
            return new av(new ArrayList(this.f982a), this.f984c, this.f985d, this.f, this.e, this.f983b.c());
        }
    }
}
