package com.bumptech.glide.c;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<com.bumptech.glide.f.c> f3787a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<com.bumptech.glide.f.c> f3788b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3789c;

    public void a(com.bumptech.glide.f.c cVar) {
        this.f3787a.add(cVar);
        if (!this.f3789c) {
            cVar.a();
            return;
        }
        cVar.b();
        if (Log.isLoggable("RequestTracker", 2)) {
            Log.v("RequestTracker", "Paused, delaying request");
        }
        this.f3788b.add(cVar);
    }

    public boolean b(com.bumptech.glide.f.c cVar) {
        boolean z = true;
        if (cVar == null) {
            return true;
        }
        boolean zRemove = this.f3787a.remove(cVar);
        if (!this.f3788b.remove(cVar) && !zRemove) {
            z = false;
        }
        if (z) {
            cVar.b();
        }
        return z;
    }

    public void a() {
        this.f3789c = true;
        for (com.bumptech.glide.f.c cVar : com.bumptech.glide.h.k.a(this.f3787a)) {
            if (cVar.d()) {
                cVar.c();
                this.f3788b.add(cVar);
            }
        }
    }

    public void b() {
        this.f3789c = true;
        for (com.bumptech.glide.f.c cVar : com.bumptech.glide.h.k.a(this.f3787a)) {
            if (cVar.d() || cVar.e()) {
                cVar.b();
                this.f3788b.add(cVar);
            }
        }
    }

    public void c() {
        this.f3789c = false;
        for (com.bumptech.glide.f.c cVar : com.bumptech.glide.h.k.a(this.f3787a)) {
            if (!cVar.e() && !cVar.d()) {
                cVar.a();
            }
        }
        this.f3788b.clear();
    }

    public void d() {
        Iterator it = com.bumptech.glide.h.k.a(this.f3787a).iterator();
        while (it.hasNext()) {
            b((com.bumptech.glide.f.c) it.next());
        }
        this.f3788b.clear();
    }

    public void e() {
        for (com.bumptech.glide.f.c cVar : com.bumptech.glide.h.k.a(this.f3787a)) {
            if (!cVar.e() && !cVar.f()) {
                cVar.b();
                if (!this.f3789c) {
                    cVar.a();
                } else {
                    this.f3788b.add(cVar);
                }
            }
        }
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f3787a.size() + ", isPaused=" + this.f3789c + "}";
    }
}
