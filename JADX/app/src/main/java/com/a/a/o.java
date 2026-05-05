package com.a.a;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicInteger f3645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<n<?>> f3646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PriorityBlockingQueue<n<?>> f3647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PriorityBlockingQueue<n<?>> f3648d;
    private final com.a.a.b e;
    private final h f;
    private final q g;
    private final i[] h;
    private c i;
    private final List<b> j;
    private final List<a> k;

    public interface a {
        void a(n<?> nVar, int i);
    }

    @Deprecated
    public interface b<T> {
        void a(n<T> nVar);
    }

    public o(com.a.a.b bVar, h hVar, int i, q qVar) {
        this.f3645a = new AtomicInteger();
        this.f3646b = new HashSet();
        this.f3647c = new PriorityBlockingQueue<>();
        this.f3648d = new PriorityBlockingQueue<>();
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.e = bVar;
        this.f = hVar;
        this.h = new i[i];
        this.g = qVar;
    }

    public o(com.a.a.b bVar, h hVar, int i) {
        this(bVar, hVar, i, new f(new Handler(Looper.getMainLooper())));
    }

    public o(com.a.a.b bVar, h hVar) {
        this(bVar, hVar, 4);
    }

    public void a() {
        b();
        c cVar = new c(this.f3647c, this.f3648d, this.e, this.g);
        this.i = cVar;
        cVar.start();
        for (int i = 0; i < this.h.length; i++) {
            i iVar = new i(this.f3648d, this.f, this.e, this.g);
            this.h[i] = iVar;
            iVar.start();
        }
    }

    public void b() {
        c cVar = this.i;
        if (cVar != null) {
            cVar.a();
        }
        for (i iVar : this.h) {
            if (iVar != null) {
                iVar.a();
            }
        }
    }

    public int c() {
        return this.f3645a.incrementAndGet();
    }

    public <T> n<T> a(n<T> nVar) {
        nVar.setRequestQueue(this);
        synchronized (this.f3646b) {
            this.f3646b.add(nVar);
        }
        nVar.setSequence(c());
        nVar.addMarker("add-to-queue");
        a(nVar, 0);
        b(nVar);
        return nVar;
    }

    <T> void b(n<T> nVar) {
        if (!nVar.shouldCache()) {
            d(nVar);
        } else {
            this.f3647c.add(nVar);
        }
    }

    <T> void c(n<T> nVar) {
        synchronized (this.f3646b) {
            this.f3646b.remove(nVar);
        }
        synchronized (this.j) {
            Iterator<b> it = this.j.iterator();
            while (it.hasNext()) {
                it.next().a(nVar);
            }
        }
        a(nVar, 5);
    }

    void a(n<?> nVar, int i) {
        synchronized (this.k) {
            Iterator<a> it = this.k.iterator();
            while (it.hasNext()) {
                it.next().a(nVar, i);
            }
        }
    }

    <T> void d(n<T> nVar) {
        this.f3648d.add(nVar);
    }
}
