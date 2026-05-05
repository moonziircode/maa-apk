package androidx.camera.a;

import android.media.ImageReader;
import android.util.LongSparseArray;
import android.view.Surface;
import androidx.camera.a.a.ah;
import androidx.camera.a.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
class aj implements androidx.camera.a.a.ah, u.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ah.a f1098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f1099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.camera.a.a.e f1100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ah.a f1101d;
    private boolean e;
    private final androidx.camera.a.a.ah f;
    private Executor g;
    private final LongSparseArray<ab> h;
    private final LongSparseArray<ac> i;
    private int j;
    private final List<ac> k;
    private final List<ac> l;

    aj(int i, int i2, int i3, int i4) {
        this(a(i, i2, i3, i4));
    }

    private static androidx.camera.a.a.ah a(int i, int i2, int i3, int i4) {
        return new b(ImageReader.newInstance(i, i2, i3, i4));
    }

    aj(androidx.camera.a.a.ah ahVar) {
        this.f1099b = new Object();
        this.f1100c = new androidx.camera.a.a.e() { // from class: androidx.camera.a.aj.1
            @Override // androidx.camera.a.a.e
            public void a(androidx.camera.a.a.i iVar) {
                super.a(iVar);
                aj.this.a(iVar);
            }
        };
        this.f1101d = new ah.a() { // from class: androidx.camera.a.-$$Lambda$aj$ms7ExN-95dhwjqOOL0wpeU7sf7A
            @Override // androidx.camera.a.a.ah.a
            public final void onImageAvailable(androidx.camera.a.a.ah ahVar2) {
                this.f$0.b(ahVar2);
            }
        };
        this.e = false;
        this.h = new LongSparseArray<>();
        this.i = new LongSparseArray<>();
        this.l = new ArrayList();
        this.f = ahVar;
        this.j = 0;
        this.k = new ArrayList(f());
    }

    @Override // androidx.camera.a.a.ah
    public ac a() {
        synchronized (this.f1099b) {
            if (this.k.isEmpty()) {
                return null;
            }
            if (this.j >= this.k.size()) {
                throw new IllegalStateException("Maximum image number reached.");
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < this.k.size() - 1; i++) {
                if (!this.l.contains(this.k.get(i))) {
                    arrayList.add(this.k.get(i));
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((ac) it.next()).close();
            }
            int size = this.k.size() - 1;
            this.j = size;
            List<ac> list = this.k;
            this.j = size + 1;
            ac acVar = list.get(size);
            this.l.add(acVar);
            return acVar;
        }
    }

    @Override // androidx.camera.a.a.ah
    public ac b() {
        synchronized (this.f1099b) {
            if (this.k.isEmpty()) {
                return null;
            }
            if (this.j >= this.k.size()) {
                throw new IllegalStateException("Maximum image number reached.");
            }
            List<ac> list = this.k;
            int i = this.j;
            this.j = i + 1;
            ac acVar = list.get(i);
            this.l.add(acVar);
            return acVar;
        }
    }

    @Override // androidx.camera.a.a.ah
    public void c() {
        synchronized (this.f1099b) {
            if (this.e) {
                return;
            }
            Iterator it = new ArrayList(this.k).iterator();
            while (it.hasNext()) {
                ((ac) it.next()).close();
            }
            this.k.clear();
            this.f.c();
            this.e = true;
        }
    }

    @Override // androidx.camera.a.a.ah
    public int d() {
        int iD;
        synchronized (this.f1099b) {
            iD = this.f.d();
        }
        return iD;
    }

    @Override // androidx.camera.a.a.ah
    public int e() {
        int iE;
        synchronized (this.f1099b) {
            iE = this.f.e();
        }
        return iE;
    }

    @Override // androidx.camera.a.a.ah
    public int f() {
        int iF;
        synchronized (this.f1099b) {
            iF = this.f.f();
        }
        return iF;
    }

    @Override // androidx.camera.a.a.ah
    public Surface g() {
        Surface surfaceG;
        synchronized (this.f1099b) {
            surfaceG = this.f.g();
        }
        return surfaceG;
    }

    @Override // androidx.camera.a.a.ah
    public void a(ah.a aVar, Executor executor) {
        synchronized (this.f1099b) {
            this.f1098a = (ah.a) androidx.core.f.f.a(aVar);
            this.g = (Executor) androidx.core.f.f.a(executor);
            this.f.a(this.f1101d, executor);
        }
    }

    @Override // androidx.camera.a.a.ah
    public void h() {
        synchronized (this.f1099b) {
            this.f1098a = null;
            this.g = null;
        }
    }

    @Override // androidx.camera.a.u.a
    public void onImageClose(ac acVar) {
        synchronized (this.f1099b) {
            a(acVar);
        }
    }

    private void a(ar arVar) {
        final ah.a aVar;
        Executor executor;
        synchronized (this.f1099b) {
            aVar = null;
            if (this.k.size() < f()) {
                arVar.a(this);
                this.k.add(arVar);
                aVar = this.f1098a;
                executor = this.g;
            } else {
                ai.a("TAG", "Maximum image number reached.");
                arVar.close();
                executor = null;
            }
        }
        if (aVar != null) {
            if (executor != null) {
                executor.execute(new Runnable() { // from class: androidx.camera.a.-$$Lambda$aj$AcrIMWy8WUeNIe1FQCd__eOA6-w
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.a(aVar);
                    }
                });
            } else {
                aVar.onImageAvailable(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ah.a aVar) {
        aVar.onImageAvailable(this);
    }

    private void a(ac acVar) {
        synchronized (this.f1099b) {
            int iIndexOf = this.k.indexOf(acVar);
            if (iIndexOf >= 0) {
                this.k.remove(iIndexOf);
                int i = this.j;
                if (iIndexOf <= i) {
                    this.j = i - 1;
                }
            }
            this.l.remove(acVar);
        }
    }

    androidx.camera.a.a.e i() {
        return this.f1100c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(androidx.camera.a.a.ah ahVar) {
        synchronized (this.f1099b) {
            if (this.e) {
                return;
            }
            int i = 0;
            do {
                ac acVarB = null;
                try {
                    acVarB = ahVar.b();
                    if (acVarB != null) {
                        i++;
                        this.i.put(acVarB.f().b(), acVarB);
                        k();
                    }
                } catch (IllegalStateException e) {
                    ai.a("MetadataImageReader", "Failed to acquire next image.", e);
                }
                if (acVarB == null) {
                    break;
                }
            } while (i < ahVar.f());
        }
    }

    void a(androidx.camera.a.a.i iVar) {
        synchronized (this.f1099b) {
            if (this.e) {
                return;
            }
            this.h.put(iVar.f(), new androidx.camera.a.b.b(iVar));
            k();
        }
    }

    private void j() {
        synchronized (this.f1099b) {
            if (this.i.size() != 0 && this.h.size() != 0) {
                Long lValueOf = Long.valueOf(this.i.keyAt(0));
                Long lValueOf2 = Long.valueOf(this.h.keyAt(0));
                androidx.core.f.f.a(lValueOf2.equals(lValueOf) ? false : true);
                if (lValueOf2.longValue() > lValueOf.longValue()) {
                    for (int size = this.i.size() - 1; size >= 0; size--) {
                        if (this.i.keyAt(size) < lValueOf2.longValue()) {
                            this.i.valueAt(size).close();
                            this.i.removeAt(size);
                        }
                    }
                } else {
                    for (int size2 = this.h.size() - 1; size2 >= 0; size2--) {
                        if (this.h.keyAt(size2) < lValueOf.longValue()) {
                            this.h.removeAt(size2);
                        }
                    }
                }
            }
        }
    }

    private void k() {
        synchronized (this.f1099b) {
            for (int size = this.h.size() - 1; size >= 0; size--) {
                ab abVarValueAt = this.h.valueAt(size);
                long jB = abVarValueAt.b();
                ac acVar = this.i.get(jB);
                if (acVar != null) {
                    this.i.remove(jB);
                    this.h.removeAt(size);
                    a(new ar(acVar, abVarValueAt));
                }
            }
            j();
        }
    }
}
