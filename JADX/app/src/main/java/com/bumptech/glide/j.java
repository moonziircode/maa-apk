package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.bumptech.glide.c.c;
import com.bumptech.glide.c.m;
import com.bumptech.glide.c.n;
import com.bumptech.glide.c.p;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class j implements ComponentCallbacks2, com.bumptech.glide.c.i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.bumptech.glide.f.f f3920d = com.bumptech.glide.f.f.b((Class<?>) Bitmap.class).k();
    private static final com.bumptech.glide.f.f e = com.bumptech.glide.f.f.b((Class<?>) com.bumptech.glide.load.d.e.c.class).k();
    private static final com.bumptech.glide.f.f f = com.bumptech.glide.f.f.b(com.bumptech.glide.load.b.j.f4103c).a(f.LOW).b(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final b f3921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Context f3922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final com.bumptech.glide.c.h f3923c;
    private final n g;
    private final m h;
    private final p i;
    private final Runnable j;
    private final Handler k;
    private final com.bumptech.glide.c.c l;
    private final CopyOnWriteArrayList<com.bumptech.glide.f.e<Object>> m;
    private com.bumptech.glide.f.f n;
    private boolean o;

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    public j(b bVar, com.bumptech.glide.c.h hVar, m mVar, Context context) {
        this(bVar, hVar, mVar, new n(), bVar.d(), context);
    }

    j(b bVar, com.bumptech.glide.c.h hVar, m mVar, n nVar, com.bumptech.glide.c.d dVar, Context context) {
        this.i = new p();
        Runnable runnable = new Runnable() { // from class: com.bumptech.glide.j.1
            @Override // java.lang.Runnable
            public void run() {
                j.this.f3923c.a(j.this);
            }
        };
        this.j = runnable;
        Handler handler = new Handler(Looper.getMainLooper());
        this.k = handler;
        this.f3921a = bVar;
        this.f3923c = hVar;
        this.h = mVar;
        this.g = nVar;
        this.f3922b = context;
        com.bumptech.glide.c.c cVarA = dVar.a(context.getApplicationContext(), new a(nVar));
        this.l = cVarA;
        if (com.bumptech.glide.h.k.c()) {
            handler.post(runnable);
        } else {
            hVar.a(this);
        }
        hVar.a(cVarA);
        this.m = new CopyOnWriteArrayList<>(bVar.e().a());
        a(bVar.e().b());
        bVar.a(this);
    }

    protected synchronized void a(com.bumptech.glide.f.f fVar) {
        this.n = fVar.clone().l();
    }

    public synchronized void a() {
        this.g.a();
    }

    public synchronized void b() {
        this.g.b();
    }

    public synchronized void c() {
        b();
        Iterator<j> it = this.h.a().iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    public synchronized void d() {
        this.g.c();
    }

    @Override // com.bumptech.glide.c.i
    public synchronized void e() {
        d();
        this.i.e();
    }

    @Override // com.bumptech.glide.c.i
    public synchronized void f() {
        a();
        this.i.f();
    }

    @Override // com.bumptech.glide.c.i
    public synchronized void g() {
        this.i.g();
        Iterator<com.bumptech.glide.f.a.h<?>> it = this.i.a().iterator();
        while (it.hasNext()) {
            a(it.next());
        }
        this.i.b();
        this.g.d();
        this.f3923c.b(this);
        this.f3923c.b(this.l);
        this.k.removeCallbacks(this.j);
        this.f3921a.b(this);
    }

    public i<Bitmap> h() {
        return a(Bitmap.class).a((com.bumptech.glide.f.a<?>) f3920d);
    }

    public i<Drawable> i() {
        return a(Drawable.class);
    }

    public i<Drawable> a(Bitmap bitmap) {
        return i().a(bitmap);
    }

    public i<Drawable> a(String str) {
        return i().a(str);
    }

    public i<Drawable> a(Uri uri) {
        return i().a(uri);
    }

    public i<Drawable> a(File file) {
        return i().a(file);
    }

    public i<Drawable> a(Integer num) {
        return i().a(num);
    }

    public <ResourceType> i<ResourceType> a(Class<ResourceType> cls) {
        return new i<>(this.f3921a, this, cls, this.f3922b);
    }

    public void a(com.bumptech.glide.f.a.h<?> hVar) {
        if (hVar == null) {
            return;
        }
        c(hVar);
    }

    private void c(com.bumptech.glide.f.a.h<?> hVar) {
        boolean zB = b(hVar);
        com.bumptech.glide.f.c cVarA = hVar.a();
        if (zB || this.f3921a.a(hVar) || cVarA == null) {
            return;
        }
        hVar.a((com.bumptech.glide.f.c) null);
        cVarA.b();
    }

    synchronized boolean b(com.bumptech.glide.f.a.h<?> hVar) {
        com.bumptech.glide.f.c cVarA = hVar.a();
        if (cVarA == null) {
            return true;
        }
        if (!this.g.b(cVarA)) {
            return false;
        }
        this.i.b(hVar);
        hVar.a((com.bumptech.glide.f.c) null);
        return true;
    }

    synchronized void a(com.bumptech.glide.f.a.h<?> hVar, com.bumptech.glide.f.c cVar) {
        this.i.a(hVar);
        this.g.a(cVar);
    }

    List<com.bumptech.glide.f.e<Object>> j() {
        return this.m;
    }

    synchronized com.bumptech.glide.f.f k() {
        return this.n;
    }

    <T> k<?, T> b(Class<T> cls) {
        return this.f3921a.e().a(cls);
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.g + ", treeNode=" + this.h + "}";
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        if (i == 60 && this.o) {
            c();
        }
    }

    private class a implements c.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final n f3926b;

        a(n nVar) {
            this.f3926b = nVar;
        }

        @Override // com.bumptech.glide.c.c.a
        public void a(boolean z) {
            if (z) {
                synchronized (j.this) {
                    this.f3926b.e();
                }
            }
        }
    }
}
