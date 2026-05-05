package com.bumptech.glide.c;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<i> f3770a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3772c;

    a() {
    }

    @Override // com.bumptech.glide.c.h
    public void a(i iVar) {
        this.f3770a.add(iVar);
        if (this.f3772c) {
            iVar.g();
        } else if (this.f3771b) {
            iVar.e();
        } else {
            iVar.f();
        }
    }

    @Override // com.bumptech.glide.c.h
    public void b(i iVar) {
        this.f3770a.remove(iVar);
    }

    void a() {
        this.f3771b = true;
        Iterator it = com.bumptech.glide.h.k.a(this.f3770a).iterator();
        while (it.hasNext()) {
            ((i) it.next()).e();
        }
    }

    void b() {
        this.f3771b = false;
        Iterator it = com.bumptech.glide.h.k.a(this.f3770a).iterator();
        while (it.hasNext()) {
            ((i) it.next()).f();
        }
    }

    void c() {
        this.f3772c = true;
        Iterator it = com.bumptech.glide.h.k.a(this.f3770a).iterator();
        while (it.hasNext()) {
            ((i) it.next()).g();
        }
    }
}
