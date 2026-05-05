package com.bumptech.glide.c;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class p implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<com.bumptech.glide.f.a.h<?>> f3795a = Collections.newSetFromMap(new WeakHashMap());

    public void a(com.bumptech.glide.f.a.h<?> hVar) {
        this.f3795a.add(hVar);
    }

    public void b(com.bumptech.glide.f.a.h<?> hVar) {
        this.f3795a.remove(hVar);
    }

    @Override // com.bumptech.glide.c.i
    public void e() {
        Iterator it = com.bumptech.glide.h.k.a(this.f3795a).iterator();
        while (it.hasNext()) {
            ((com.bumptech.glide.f.a.h) it.next()).e();
        }
    }

    @Override // com.bumptech.glide.c.i
    public void f() {
        Iterator it = com.bumptech.glide.h.k.a(this.f3795a).iterator();
        while (it.hasNext()) {
            ((com.bumptech.glide.f.a.h) it.next()).f();
        }
    }

    @Override // com.bumptech.glide.c.i
    public void g() {
        Iterator it = com.bumptech.glide.h.k.a(this.f3795a).iterator();
        while (it.hasNext()) {
            ((com.bumptech.glide.f.a.h) it.next()).g();
        }
    }

    public List<com.bumptech.glide.f.a.h<?>> a() {
        return com.bumptech.glide.h.k.a(this.f3795a);
    }

    public void b() {
        this.f3795a.clear();
    }
}
