package androidx.camera.camera2.b.a.a;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f1360a;

    private interface c {
        int a();

        void a(CaptureRequest captureRequest);

        List<androidx.camera.camera2.b.a.a.b> b();

        CameraCaptureSession.StateCallback c();

        Executor d();

        androidx.camera.camera2.b.a.a.a e();

        Object f();
    }

    public g(int i, List<androidx.camera.camera2.b.a.a.b> list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
        if (Build.VERSION.SDK_INT < 28) {
            this.f1360a = new b(i, list, executor, stateCallback);
        } else {
            this.f1360a = new a(i, list, executor, stateCallback);
        }
    }

    static List<androidx.camera.camera2.b.a.a.b> a(List<OutputConfiguration> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<OutputConfiguration> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(androidx.camera.camera2.b.a.a.b.a(it.next()));
        }
        return arrayList;
    }

    public static List<OutputConfiguration> b(List<androidx.camera.camera2.b.a.a.b> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<androidx.camera.camera2.b.a.a.b> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((OutputConfiguration) it.next().c());
        }
        return arrayList;
    }

    public int a() {
        return this.f1360a.a();
    }

    public List<androidx.camera.camera2.b.a.a.b> b() {
        return this.f1360a.b();
    }

    public CameraCaptureSession.StateCallback c() {
        return this.f1360a.c();
    }

    public Executor d() {
        return this.f1360a.d();
    }

    public androidx.camera.camera2.b.a.a.a e() {
        return this.f1360a.e();
    }

    public void a(CaptureRequest captureRequest) {
        this.f1360a.a(captureRequest);
    }

    public Object f() {
        return this.f1360a.f();
    }

    public boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f1360a.equals(((g) obj).f1360a);
        }
        return false;
    }

    public int hashCode() {
        return this.f1360a.hashCode();
    }

    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<androidx.camera.camera2.b.a.a.b> f1363a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CameraCaptureSession.StateCallback f1364b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Executor f1365c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f1366d;
        private androidx.camera.camera2.b.a.a.a e = null;
        private CaptureRequest f = null;

        @Override // androidx.camera.camera2.b.a.a.g.c
        public Object f() {
            return null;
        }

        b(int i, List<androidx.camera.camera2.b.a.a.b> list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
            this.f1366d = i;
            this.f1363a = Collections.unmodifiableList(new ArrayList(list));
            this.f1364b = stateCallback;
            this.f1365c = executor;
        }

        @Override // androidx.camera.camera2.b.a.a.g.c
        public int a() {
            return this.f1366d;
        }

        @Override // androidx.camera.camera2.b.a.a.g.c
        public List<androidx.camera.camera2.b.a.a.b> b() {
            return this.f1363a;
        }

        @Override // androidx.camera.camera2.b.a.a.g.c
        public CameraCaptureSession.StateCallback c() {
            return this.f1364b;
        }

        @Override // androidx.camera.camera2.b.a.a.g.c
        public Executor d() {
            return this.f1365c;
        }

        @Override // androidx.camera.camera2.b.a.a.g.c
        public androidx.camera.camera2.b.a.a.a e() {
            return this.e;
        }

        @Override // androidx.camera.camera2.b.a.a.g.c
        public void a(CaptureRequest captureRequest) {
            this.f = captureRequest;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (Objects.equals(this.e, bVar.e) && this.f1366d == bVar.f1366d && this.f1363a.size() == bVar.f1363a.size()) {
                    for (int i = 0; i < this.f1363a.size(); i++) {
                        if (!this.f1363a.get(i).equals(bVar.f1363a.get(i))) {
                            return false;
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int iHashCode = this.f1363a.hashCode() ^ 31;
            int i = (iHashCode << 5) - iHashCode;
            androidx.camera.camera2.b.a.a.a aVar = this.e;
            int iHashCode2 = (aVar == null ? 0 : aVar.hashCode()) ^ i;
            return this.f1366d ^ ((iHashCode2 << 5) - iHashCode2);
        }
    }

    private static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SessionConfiguration f1361a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<androidx.camera.camera2.b.a.a.b> f1362b;

        a(Object obj) {
            SessionConfiguration sessionConfiguration = (SessionConfiguration) obj;
            this.f1361a = sessionConfiguration;
            this.f1362b = Collections.unmodifiableList(g.a(sessionConfiguration.getOutputConfigurations()));
        }

        a(int i, List<androidx.camera.camera2.b.a.a.b> list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
            this(new SessionConfiguration(i, g.b(list), executor, stateCallback));
        }

        @Override // androidx.camera.camera2.b.a.a.g.c
        public int a() {
            return this.f1361a.getSessionType();
        }

        @Override // androidx.camera.camera2.b.a.a.g.c
        public List<androidx.camera.camera2.b.a.a.b> b() {
            return this.f1362b;
        }

        @Override // androidx.camera.camera2.b.a.a.g.c
        public CameraCaptureSession.StateCallback c() {
            return this.f1361a.getStateCallback();
        }

        @Override // androidx.camera.camera2.b.a.a.g.c
        public Executor d() {
            return this.f1361a.getExecutor();
        }

        @Override // androidx.camera.camera2.b.a.a.g.c
        public androidx.camera.camera2.b.a.a.a e() {
            return androidx.camera.camera2.b.a.a.a.a(this.f1361a.getInputConfiguration());
        }

        @Override // androidx.camera.camera2.b.a.a.g.c
        public void a(CaptureRequest captureRequest) {
            this.f1361a.setSessionParameters(captureRequest);
        }

        @Override // androidx.camera.camera2.b.a.a.g.c
        public Object f() {
            return this.f1361a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return Objects.equals(this.f1361a, ((a) obj).f1361a);
            }
            return false;
        }

        public int hashCode() {
            return this.f1361a.hashCode();
        }
    }
}
