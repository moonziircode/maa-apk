package com.google.firebase.components;

/* JADX INFO: loaded from: classes.dex */
public class n<T> implements com.google.firebase.e.b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f9613a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f9614b = f9613a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile com.google.firebase.e.b<T> f9615c;

    public n(com.google.firebase.e.b<T> bVar) {
        this.f9615c = bVar;
    }

    @Override // com.google.firebase.e.b
    public T get() {
        T t = (T) this.f9614b;
        Object obj = f9613a;
        if (t == obj) {
            synchronized (this) {
                t = (T) this.f9614b;
                if (t == obj) {
                    t = this.f9615c.get();
                    this.f9614b = t;
                    this.f9615c = null;
                }
            }
        }
        return t;
    }
}
