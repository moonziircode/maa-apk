package com.google.firebase.components;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
class o<T> implements com.google.firebase.e.b<Set<T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Set<T> f9617b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Set<com.google.firebase.e.b<T>> f9616a = Collections.newSetFromMap(new ConcurrentHashMap());

    o(Collection<com.google.firebase.e.b<T>> collection) {
        this.f9616a.addAll(collection);
    }

    static o<?> a(Collection<com.google.firebase.e.b<?>> collection) {
        return new o<>((Set) collection);
    }

    @Override // com.google.firebase.e.b
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Set<T> get() {
        if (this.f9617b == null) {
            synchronized (this) {
                if (this.f9617b == null) {
                    this.f9617b = Collections.newSetFromMap(new ConcurrentHashMap());
                    b();
                }
            }
        }
        return Collections.unmodifiableSet(this.f9617b);
    }

    synchronized void a(com.google.firebase.e.b<T> bVar) {
        if (this.f9617b == null) {
            this.f9616a.add(bVar);
        } else {
            this.f9617b.add(bVar.get());
        }
    }

    private synchronized void b() {
        Iterator<com.google.firebase.e.b<T>> it = this.f9616a.iterator();
        while (it.hasNext()) {
            this.f9617b.add(it.next().get());
        }
        this.f9616a = null;
    }
}
