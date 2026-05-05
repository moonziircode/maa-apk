package com.google.firebase.components;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
class l implements com.google.firebase.c.c, com.google.firebase.c.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, ConcurrentHashMap<com.google.firebase.c.b<Object>, Executor>> f9610a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Queue<com.google.firebase.c.a<?>> f9611b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f9612c;

    l(Executor executor) {
        this.f9612c = executor;
    }

    public void a(final com.google.firebase.c.a<?> aVar) {
        r.a(aVar);
        synchronized (this) {
            Queue<com.google.firebase.c.a<?>> queue = this.f9611b;
            if (queue != null) {
                queue.add(aVar);
                return;
            }
            for (final Map.Entry<com.google.firebase.c.b<Object>, Executor> entry : b(aVar)) {
                entry.getValue().execute(new Runnable() { // from class: com.google.firebase.components.-$$Lambda$l$aiwZ5KjEf4z6lUxpKaFGuEQzLqg
                    @Override // java.lang.Runnable
                    public final void run() {
                        l.a(entry, aVar);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Map.Entry entry, com.google.firebase.c.a aVar) {
        ((com.google.firebase.c.b) entry.getKey()).a(aVar);
    }

    private synchronized Set<Map.Entry<com.google.firebase.c.b<Object>, Executor>> b(com.google.firebase.c.a<?> aVar) {
        ConcurrentHashMap<com.google.firebase.c.b<Object>, Executor> concurrentHashMap;
        concurrentHashMap = this.f9610a.get(aVar.a());
        return concurrentHashMap == null ? Collections.emptySet() : concurrentHashMap.entrySet();
    }

    @Override // com.google.firebase.c.d
    public synchronized <T> void a(Class<T> cls, Executor executor, com.google.firebase.c.b<? super T> bVar) {
        r.a(cls);
        r.a(bVar);
        r.a(executor);
        if (!this.f9610a.containsKey(cls)) {
            this.f9610a.put(cls, new ConcurrentHashMap<>());
        }
        this.f9610a.get(cls).put(bVar, executor);
    }

    @Override // com.google.firebase.c.d
    public <T> void a(Class<T> cls, com.google.firebase.c.b<? super T> bVar) {
        a(cls, this.f9612c, bVar);
    }

    void a() {
        Queue<com.google.firebase.c.a<?>> queue;
        synchronized (this) {
            queue = this.f9611b;
            if (queue != null) {
                this.f9611b = null;
            } else {
                queue = null;
            }
        }
        if (queue != null) {
            Iterator<com.google.firebase.c.a<?>> it = queue.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
        }
    }
}
