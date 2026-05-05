package androidx.camera.lifecycle;

import androidx.camera.a.av;
import androidx.camera.a.b.c;
import androidx.camera.a.g;
import androidx.camera.a.l;
import androidx.lifecycle.i;
import androidx.lifecycle.o;
import androidx.lifecycle.p;
import androidx.lifecycle.y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class LifecycleCamera implements g, o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f1600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f1601c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f1599a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f1602d = false;
    private boolean e = false;
    private boolean f = false;

    LifecycleCamera(p pVar, c cVar) {
        this.f1600b = pVar;
        this.f1601c = cVar;
        if (pVar.getLifecycle().a().a(i.b.STARTED)) {
            cVar.c();
        } else {
            cVar.d();
        }
        pVar.getLifecycle().a(this);
    }

    @y(a = i.a.ON_START)
    public void onStart(p pVar) {
        synchronized (this.f1599a) {
            if (!this.e && !this.f) {
                this.f1601c.c();
                this.f1602d = true;
            }
        }
    }

    @y(a = i.a.ON_STOP)
    public void onStop(p pVar) {
        synchronized (this.f1599a) {
            if (!this.e && !this.f) {
                this.f1601c.d();
                this.f1602d = false;
            }
        }
    }

    @y(a = i.a.ON_DESTROY)
    public void onDestroy(p pVar) {
        synchronized (this.f1599a) {
            c cVar = this.f1601c;
            cVar.b((Collection<av>) cVar.b());
        }
    }

    public void a() {
        synchronized (this.f1599a) {
            if (this.e) {
                return;
            }
            onStop(this.f1600b);
            this.e = true;
        }
    }

    public void b() {
        synchronized (this.f1599a) {
            if (this.e) {
                this.e = false;
                if (this.f1600b.getLifecycle().a().a(i.b.STARTED)) {
                    onStart(this.f1600b);
                }
            }
        }
    }

    public boolean a(av avVar) {
        boolean zContains;
        synchronized (this.f1599a) {
            zContains = this.f1601c.b().contains(avVar);
        }
        return zContains;
    }

    public List<av> c() {
        List<av> listUnmodifiableList;
        synchronized (this.f1599a) {
            listUnmodifiableList = Collections.unmodifiableList(this.f1601c.b());
        }
        return listUnmodifiableList;
    }

    public p d() {
        p pVar;
        synchronized (this.f1599a) {
            pVar = this.f1600b;
        }
        return pVar;
    }

    public c e() {
        return this.f1601c;
    }

    void a(Collection<av> collection) throws c.a {
        synchronized (this.f1599a) {
            this.f1601c.a(collection);
        }
    }

    void b(Collection<av> collection) {
        synchronized (this.f1599a) {
            ArrayList arrayList = new ArrayList(collection);
            arrayList.retainAll(this.f1601c.b());
            this.f1601c.b((Collection<av>) arrayList);
        }
    }

    void f() {
        synchronized (this.f1599a) {
            c cVar = this.f1601c;
            cVar.b((Collection<av>) cVar.b());
        }
    }

    @Override // androidx.camera.a.g
    public androidx.camera.a.i j() {
        return this.f1601c.j();
    }

    @Override // androidx.camera.a.g
    public l k() {
        return this.f1601c.k();
    }
}
