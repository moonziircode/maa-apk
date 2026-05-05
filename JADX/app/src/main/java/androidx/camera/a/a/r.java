package androidx.camera.a.a;

import androidx.camera.a.a.p;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1064c;
    private int e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StringBuilder f1062a = new StringBuilder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f1063b = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<androidx.camera.a.g, a> f1065d = new HashMap();

    public interface b {
        void a();
    }

    public r(int i) {
        this.f1064c = i;
        synchronized ("mLock") {
            this.e = i;
        }
    }

    public void a(androidx.camera.a.g gVar, Executor executor, b bVar) {
        synchronized (this.f1063b) {
            androidx.core.f.f.a(!this.f1065d.containsKey(gVar), "Camera is already registered: " + gVar);
            this.f1065d.put(gVar, new a(null, executor, bVar));
        }
    }

    public boolean a(androidx.camera.a.g gVar) {
        boolean z;
        synchronized (this.f1063b) {
            a aVar = (a) androidx.core.f.f.a(this.f1065d.get(gVar), "Camera must first be registered with registerCamera()");
            if (androidx.camera.a.ai.a("CameraStateRegistry")) {
                this.f1062a.setLength(0);
                this.f1062a.append(String.format(Locale.US, "tryOpenCamera(%s) [Available Cameras: %d, Already Open: %b (Previous state: %s)]", gVar, Integer.valueOf(this.e), Boolean.valueOf(a(aVar.a())), aVar.a()));
            }
            if (this.e > 0 || a(aVar.a())) {
                aVar.a(p.a.OPENING);
                z = true;
            } else {
                z = false;
            }
            if (androidx.camera.a.ai.a("CameraStateRegistry")) {
                StringBuilder sb = this.f1062a;
                Locale locale = Locale.US;
                Object[] objArr = new Object[1];
                objArr[0] = z ? "SUCCESS" : "FAIL";
                sb.append(String.format(locale, " --> %s", objArr));
                androidx.camera.a.ai.a("CameraStateRegistry", this.f1062a.toString());
            }
            if (z) {
                a();
            }
        }
        return z;
    }

    public void a(androidx.camera.a.g gVar, p.a aVar, boolean z) {
        p.a aVarA;
        HashMap map;
        synchronized (this.f1063b) {
            int i = this.e;
            if (aVar == p.a.RELEASED) {
                aVarA = b(gVar);
            } else {
                aVarA = a(gVar, aVar);
            }
            if (aVarA == aVar) {
                return;
            }
            if (i < 1 && this.e > 0) {
                map = new HashMap();
                for (Map.Entry<androidx.camera.a.g, a> entry : this.f1065d.entrySet()) {
                    if (entry.getValue().a() == p.a.PENDING_OPEN) {
                        map.put(entry.getKey(), entry.getValue());
                    }
                }
            } else if (aVar != p.a.PENDING_OPEN || this.e <= 0) {
                map = null;
            } else {
                map = new HashMap();
                map.put(gVar, this.f1065d.get(gVar));
            }
            if (map != null && !z) {
                map.remove(gVar);
            }
            if (map != null) {
                Iterator it = map.values().iterator();
                while (it.hasNext()) {
                    ((a) it.next()).b();
                }
            }
        }
    }

    private p.a b(androidx.camera.a.g gVar) {
        a aVarRemove = this.f1065d.remove(gVar);
        if (aVarRemove == null) {
            return null;
        }
        a();
        return aVarRemove.a();
    }

    private p.a a(androidx.camera.a.g gVar, p.a aVar) {
        p.a aVarA = ((a) androidx.core.f.f.a(this.f1065d.get(gVar), "Cannot update state of camera which has not yet been registered. Register with CameraStateRegistry.registerCamera()")).a(aVar);
        if (aVar == p.a.OPENING) {
            androidx.core.f.f.a(a(aVar) || aVarA == p.a.OPENING, "Cannot mark camera as opening until camera was successful at calling CameraStateRegistry.tryOpenCamera()");
        }
        if (aVarA != aVar) {
            a();
        }
        return aVarA;
    }

    private static boolean a(p.a aVar) {
        return aVar != null && aVar.a();
    }

    private void a() {
        if (androidx.camera.a.ai.a("CameraStateRegistry")) {
            this.f1062a.setLength(0);
            this.f1062a.append("Recalculating open cameras:\n");
            this.f1062a.append(String.format(Locale.US, "%-45s%-22s\n", "Camera", "State"));
            this.f1062a.append("-------------------------------------------------------------------\n");
        }
        int i = 0;
        for (Map.Entry<androidx.camera.a.g, a> entry : this.f1065d.entrySet()) {
            if (androidx.camera.a.ai.a("CameraStateRegistry")) {
                this.f1062a.append(String.format(Locale.US, "%-45s%-22s\n", entry.getKey().toString(), entry.getValue().a() != null ? entry.getValue().a().toString() : "UNKNOWN"));
            }
            if (a(entry.getValue().a())) {
                i++;
            }
        }
        if (androidx.camera.a.ai.a("CameraStateRegistry")) {
            this.f1062a.append("-------------------------------------------------------------------\n");
            this.f1062a.append(String.format(Locale.US, "Open count: %d (Max allowed: %d)", Integer.valueOf(i), Integer.valueOf(this.f1064c)));
            androidx.camera.a.ai.a("CameraStateRegistry", this.f1062a.toString());
        }
        this.e = Math.max(this.f1064c - i, 0);
    }

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private p.a f1066a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f1067b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final b f1068c;

        a(p.a aVar, Executor executor, b bVar) {
            this.f1066a = aVar;
            this.f1067b = executor;
            this.f1068c = bVar;
        }

        p.a a(p.a aVar) {
            p.a aVar2 = this.f1066a;
            this.f1066a = aVar;
            return aVar2;
        }

        p.a a() {
            return this.f1066a;
        }

        void b() {
            try {
                Executor executor = this.f1067b;
                final b bVar = this.f1068c;
                Objects.requireNonNull(bVar);
                executor.execute(new Runnable() { // from class: androidx.camera.a.a.-$$Lambda$Dv-9O0khvoMxhBjcOksZ2pB36DM
                    @Override // java.lang.Runnable
                    public final void run() {
                        bVar.a();
                    }
                });
            } catch (RejectedExecutionException e) {
                androidx.camera.a.ai.d("CameraStateRegistry", "Unable to notify camera.", e);
            }
        }
    }
}
