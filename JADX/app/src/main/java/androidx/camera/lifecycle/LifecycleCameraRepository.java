package androidx.camera.lifecycle;

import androidx.camera.a.av;
import androidx.camera.a.ay;
import androidx.camera.a.b.c;
import androidx.core.f.f;
import androidx.lifecycle.i;
import androidx.lifecycle.o;
import androidx.lifecycle.p;
import androidx.lifecycle.y;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class LifecycleCameraRepository {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f1603a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<a, LifecycleCamera> f1604b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<LifecycleCameraRepositoryObserver, Set<a>> f1605c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayDeque<p> f1606d = new ArrayDeque<>();

    LifecycleCameraRepository() {
    }

    LifecycleCamera a(p pVar, c cVar) {
        LifecycleCamera lifecycleCamera;
        synchronized (this.f1603a) {
            f.a(this.f1604b.get(a.a(pVar, cVar.a())) == null, (Object) "LifecycleCamera already exists for the given LifecycleOwner and set of cameras");
            if (pVar.getLifecycle().a() == i.b.DESTROYED) {
                throw new IllegalArgumentException("Trying to create LifecycleCamera with destroyed lifecycle.");
            }
            lifecycleCamera = new LifecycleCamera(pVar, cVar);
            if (cVar.b().isEmpty()) {
                lifecycleCamera.a();
            }
            a(lifecycleCamera);
        }
        return lifecycleCamera;
    }

    LifecycleCamera a(p pVar, c.b bVar) {
        LifecycleCamera lifecycleCamera;
        synchronized (this.f1603a) {
            lifecycleCamera = this.f1604b.get(a.a(pVar, bVar));
        }
        return lifecycleCamera;
    }

    Collection<LifecycleCamera> a() {
        Collection<LifecycleCamera> collectionUnmodifiableCollection;
        synchronized (this.f1603a) {
            collectionUnmodifiableCollection = Collections.unmodifiableCollection(this.f1604b.values());
        }
        return collectionUnmodifiableCollection;
    }

    private void a(LifecycleCamera lifecycleCamera) {
        Set<a> hashSet;
        synchronized (this.f1603a) {
            p pVarD = lifecycleCamera.d();
            a aVarA = a.a(pVarD, lifecycleCamera.e().a());
            LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserverD = d(pVarD);
            if (lifecycleCameraRepositoryObserverD != null) {
                hashSet = this.f1605c.get(lifecycleCameraRepositoryObserverD);
            } else {
                hashSet = new HashSet<>();
            }
            hashSet.add(aVarA);
            this.f1604b.put(aVarA, lifecycleCamera);
            if (lifecycleCameraRepositoryObserverD == null) {
                LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserver = new LifecycleCameraRepositoryObserver(pVarD, this);
                this.f1605c.put(lifecycleCameraRepositoryObserver, hashSet);
                pVarD.getLifecycle().a(lifecycleCameraRepositoryObserver);
            }
        }
    }

    void a(p pVar) {
        synchronized (this.f1603a) {
            LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserverD = d(pVar);
            if (lifecycleCameraRepositoryObserverD == null) {
                return;
            }
            c(pVar);
            Iterator<a> it = this.f1605c.get(lifecycleCameraRepositoryObserverD).iterator();
            while (it.hasNext()) {
                this.f1604b.remove(it.next());
            }
            this.f1605c.remove(lifecycleCameraRepositoryObserverD);
            lifecycleCameraRepositoryObserverD.a().getLifecycle().b(lifecycleCameraRepositoryObserverD);
        }
    }

    private LifecycleCameraRepositoryObserver d(p pVar) {
        synchronized (this.f1603a) {
            for (LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserver : this.f1605c.keySet()) {
                if (pVar.equals(lifecycleCameraRepositoryObserver.a())) {
                    return lifecycleCameraRepositoryObserver;
                }
            }
            return null;
        }
    }

    void a(LifecycleCamera lifecycleCamera, ay ayVar, Collection<av> collection) {
        synchronized (this.f1603a) {
            f.a(!collection.isEmpty());
            p pVarD = lifecycleCamera.d();
            Iterator<a> it = this.f1605c.get(d(pVarD)).iterator();
            while (it.hasNext()) {
                LifecycleCamera lifecycleCamera2 = (LifecycleCamera) f.a(this.f1604b.get(it.next()));
                if (!lifecycleCamera2.equals(lifecycleCamera) && !lifecycleCamera2.c().isEmpty()) {
                    throw new IllegalArgumentException("Multiple LifecycleCameras with use cases are registered to the same LifecycleOwner.");
                }
            }
            try {
                lifecycleCamera.e().a(ayVar);
                lifecycleCamera.a(collection);
                if (pVarD.getLifecycle().a().a(i.b.STARTED)) {
                    b(pVarD);
                }
            } catch (c.a e) {
                throw new IllegalArgumentException(e.getMessage());
            }
        }
    }

    void a(Collection<av> collection) {
        synchronized (this.f1603a) {
            Iterator<a> it = this.f1604b.keySet().iterator();
            while (it.hasNext()) {
                LifecycleCamera lifecycleCamera = this.f1604b.get(it.next());
                boolean z = !lifecycleCamera.c().isEmpty();
                lifecycleCamera.b(collection);
                if (z && lifecycleCamera.c().isEmpty()) {
                    c(lifecycleCamera.d());
                }
            }
        }
    }

    void b() {
        synchronized (this.f1603a) {
            Iterator<a> it = this.f1604b.keySet().iterator();
            while (it.hasNext()) {
                LifecycleCamera lifecycleCamera = this.f1604b.get(it.next());
                lifecycleCamera.f();
                c(lifecycleCamera.d());
            }
        }
    }

    void b(p pVar) {
        synchronized (this.f1603a) {
            if (e(pVar)) {
                if (this.f1606d.isEmpty()) {
                    this.f1606d.push(pVar);
                } else {
                    p pVarPeek = this.f1606d.peek();
                    if (!pVar.equals(pVarPeek)) {
                        f(pVarPeek);
                        this.f1606d.remove(pVar);
                        this.f1606d.push(pVar);
                    }
                }
                g(pVar);
            }
        }
    }

    void c(p pVar) {
        synchronized (this.f1603a) {
            this.f1606d.remove(pVar);
            f(pVar);
            if (!this.f1606d.isEmpty()) {
                g(this.f1606d.peek());
            }
        }
    }

    private boolean e(p pVar) {
        synchronized (this.f1603a) {
            LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserverD = d(pVar);
            if (lifecycleCameraRepositoryObserverD == null) {
                return false;
            }
            Iterator<a> it = this.f1605c.get(lifecycleCameraRepositoryObserverD).iterator();
            while (it.hasNext()) {
                if (!((LifecycleCamera) f.a(this.f1604b.get(it.next()))).c().isEmpty()) {
                    return true;
                }
            }
            return false;
        }
    }

    private void f(p pVar) {
        synchronized (this.f1603a) {
            Iterator<a> it = this.f1605c.get(d(pVar)).iterator();
            while (it.hasNext()) {
                ((LifecycleCamera) f.a(this.f1604b.get(it.next()))).a();
            }
        }
    }

    private void g(p pVar) {
        synchronized (this.f1603a) {
            Iterator<a> it = this.f1605c.get(d(pVar)).iterator();
            while (it.hasNext()) {
                LifecycleCamera lifecycleCamera = this.f1604b.get(it.next());
                if (!((LifecycleCamera) f.a(lifecycleCamera)).c().isEmpty()) {
                    lifecycleCamera.b();
                }
            }
        }
    }

    static abstract class a {
        public abstract p a();

        public abstract c.b b();

        a() {
        }

        static a a(p pVar, c.b bVar) {
            return new androidx.camera.lifecycle.a(pVar, bVar);
        }
    }

    private static class LifecycleCameraRepositoryObserver implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final LifecycleCameraRepository f1607a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p f1608b;

        LifecycleCameraRepositoryObserver(p pVar, LifecycleCameraRepository lifecycleCameraRepository) {
            this.f1608b = pVar;
            this.f1607a = lifecycleCameraRepository;
        }

        p a() {
            return this.f1608b;
        }

        @y(a = i.a.ON_START)
        public void onStart(p pVar) {
            this.f1607a.b(pVar);
        }

        @y(a = i.a.ON_STOP)
        public void onStop(p pVar) {
            this.f1607a.c(pVar);
        }

        @y(a = i.a.ON_DESTROY)
        public void onDestroy(p pVar) {
            this.f1607a.a(pVar);
        }
    }
}
