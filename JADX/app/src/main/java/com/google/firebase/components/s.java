package com.google.firebase.components;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class s extends com.google.firebase.components.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<Class<?>> f9622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<Class<?>> f9623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<Class<?>> f9624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set<Class<?>> f9625d;
    private final Set<Class<?>> e;
    private final Set<Class<?>> f;
    private final c g;

    s(b<?> bVar, c cVar) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (i iVar : bVar.b()) {
            if (iVar.d()) {
                if (iVar.c()) {
                    hashSet4.add(iVar.a());
                } else {
                    hashSet.add(iVar.a());
                }
            } else if (iVar.e()) {
                hashSet3.add(iVar.a());
            } else if (iVar.c()) {
                hashSet5.add(iVar.a());
            } else {
                hashSet2.add(iVar.a());
            }
        }
        if (!bVar.d().isEmpty()) {
            hashSet.add(com.google.firebase.c.c.class);
        }
        this.f9622a = Collections.unmodifiableSet(hashSet);
        this.f9623b = Collections.unmodifiableSet(hashSet2);
        this.f9624c = Collections.unmodifiableSet(hashSet3);
        this.f9625d = Collections.unmodifiableSet(hashSet4);
        this.e = Collections.unmodifiableSet(hashSet5);
        this.f = bVar.d();
        this.g = cVar;
    }

    @Override // com.google.firebase.components.a, com.google.firebase.components.c
    public <T> T a(Class<T> cls) {
        if (!this.f9622a.contains(cls)) {
            throw new k(String.format("Attempting to request an undeclared dependency %s.", cls));
        }
        T t = (T) this.g.a(cls);
        return !cls.equals(com.google.firebase.c.c.class) ? t : (T) new a(this.f, (com.google.firebase.c.c) t);
    }

    @Override // com.google.firebase.components.c
    public <T> com.google.firebase.e.b<T> c(Class<T> cls) {
        if (!this.f9623b.contains(cls)) {
            throw new k(String.format("Attempting to request an undeclared dependency Provider<%s>.", cls));
        }
        return this.g.c(cls);
    }

    @Override // com.google.firebase.components.c
    public <T> com.google.firebase.e.a<T> d(Class<T> cls) {
        if (!this.f9624c.contains(cls)) {
            throw new k(String.format("Attempting to request an undeclared dependency Deferred<%s>.", cls));
        }
        return this.g.d(cls);
    }

    @Override // com.google.firebase.components.c
    public <T> com.google.firebase.e.b<Set<T>> e(Class<T> cls) {
        if (!this.e.contains(cls)) {
            throw new k(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", cls));
        }
        return this.g.e(cls);
    }

    @Override // com.google.firebase.components.a, com.google.firebase.components.c
    public <T> Set<T> b(Class<T> cls) {
        if (!this.f9625d.contains(cls)) {
            throw new k(String.format("Attempting to request an undeclared dependency Set<%s>.", cls));
        }
        return this.g.b(cls);
    }

    private static class a implements com.google.firebase.c.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set<Class<?>> f9626a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.firebase.c.c f9627b;

        public a(Set<Class<?>> set, com.google.firebase.c.c cVar) {
            this.f9626a = set;
            this.f9627b = cVar;
        }
    }
}
