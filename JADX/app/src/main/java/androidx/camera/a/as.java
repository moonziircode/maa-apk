package androidx.camera.a;

import android.util.SparseArray;
import androidx.c.a.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class as implements androidx.camera.a.a.ag {
    private final List<Integer> e;
    private String f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f1136a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final SparseArray<b.a<ac>> f1137b = new SparseArray<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseArray<com.google.a.a.a.a<ac>> f1138c = new SparseArray<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<ac> f1139d = new ArrayList();
    private boolean g = false;

    as(List<Integer> list, String str) {
        this.f = null;
        this.e = list;
        this.f = str;
        d();
    }

    @Override // androidx.camera.a.a.ag
    public com.google.a.a.a.a<ac> a(int i) {
        com.google.a.a.a.a<ac> aVar;
        synchronized (this.f1136a) {
            if (this.g) {
                throw new IllegalStateException("ImageProxyBundle already closed.");
            }
            aVar = this.f1138c.get(i);
            if (aVar == null) {
                throw new IllegalArgumentException("ImageProxyBundle does not contain this id: " + i);
            }
        }
        return aVar;
    }

    @Override // androidx.camera.a.a.ag
    public List<Integer> a() {
        return Collections.unmodifiableList(this.e);
    }

    void a(ac acVar) {
        synchronized (this.f1136a) {
            if (this.g) {
                return;
            }
            Integer numA = acVar.f().a().a(this.f);
            if (numA == null) {
                throw new IllegalArgumentException("CaptureId is null.");
            }
            b.a<ac> aVar = this.f1137b.get(numA.intValue());
            if (aVar != null) {
                this.f1139d.add(acVar);
                aVar.a(acVar);
            } else {
                throw new IllegalArgumentException("ImageProxyBundle does not contain this id: " + numA);
            }
        }
    }

    void b() {
        synchronized (this.f1136a) {
            if (this.g) {
                return;
            }
            Iterator<ac> it = this.f1139d.iterator();
            while (it.hasNext()) {
                it.next().close();
            }
            this.f1139d.clear();
            this.f1138c.clear();
            this.f1137b.clear();
            this.g = true;
        }
    }

    void c() {
        synchronized (this.f1136a) {
            if (this.g) {
                return;
            }
            Iterator<ac> it = this.f1139d.iterator();
            while (it.hasNext()) {
                it.next().close();
            }
            this.f1139d.clear();
            this.f1138c.clear();
            this.f1137b.clear();
            d();
        }
    }

    private void d() {
        synchronized (this.f1136a) {
            Iterator<Integer> it = this.e.iterator();
            while (it.hasNext()) {
                final int iIntValue = it.next().intValue();
                this.f1138c.put(iIntValue, androidx.c.a.b.a(new b.c<ac>() { // from class: androidx.camera.a.as.1
                    @Override // androidx.c.a.b.c
                    public Object attachCompleter(b.a<ac> aVar) {
                        synchronized (as.this.f1136a) {
                            as.this.f1137b.put(iIntValue, aVar);
                        }
                        return "getImageProxy(id: " + iIntValue + ")";
                    }
                }));
            }
        }
    }
}
