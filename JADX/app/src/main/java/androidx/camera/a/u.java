package androidx.camera.a;

import android.graphics.Rect;
import android.media.Image;
import androidx.camera.a.ac;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
abstract class u implements ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final ac f1257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<a> f1258b = new HashSet();

    interface a {
        void onImageClose(ac acVar);
    }

    protected u(ac acVar) {
        this.f1257a = acVar;
    }

    @Override // androidx.camera.a.ac, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            this.f1257a.close();
        }
        h();
    }

    @Override // androidx.camera.a.ac
    public synchronized Rect a() {
        return this.f1257a.a();
    }

    @Override // androidx.camera.a.ac
    public synchronized void a(Rect rect) {
        this.f1257a.a(rect);
    }

    @Override // androidx.camera.a.ac
    public synchronized int b() {
        return this.f1257a.b();
    }

    @Override // androidx.camera.a.ac
    public synchronized int c() {
        return this.f1257a.c();
    }

    @Override // androidx.camera.a.ac
    public synchronized int d() {
        return this.f1257a.d();
    }

    @Override // androidx.camera.a.ac
    public synchronized ac.a[] e() {
        return this.f1257a.e();
    }

    @Override // androidx.camera.a.ac
    public synchronized ab f() {
        return this.f1257a.f();
    }

    @Override // androidx.camera.a.ac
    public synchronized Image g() {
        return this.f1257a.g();
    }

    synchronized void a(a aVar) {
        this.f1258b.add(aVar);
    }

    protected void h() {
        HashSet hashSet;
        synchronized (this) {
            hashSet = new HashSet(this.f1258b);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((a) it.next()).onImageClose(this);
        }
    }
}
