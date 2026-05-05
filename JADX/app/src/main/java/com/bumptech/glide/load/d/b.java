package com.bumptech.glide.load.d;

import com.bumptech.glide.h.j;
import com.bumptech.glide.load.b.v;

/* JADX INFO: loaded from: classes.dex */
public class b<T> implements v<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final T f4356a;

    @Override // com.bumptech.glide.load.b.v
    public final int e() {
        return 1;
    }

    @Override // com.bumptech.glide.load.b.v
    public void f() {
    }

    public b(T t) {
        this.f4356a = (T) j.a(t);
    }

    @Override // com.bumptech.glide.load.b.v
    public Class<T> c() {
        return (Class<T>) this.f4356a.getClass();
    }

    @Override // com.bumptech.glide.load.b.v
    public final T d() {
        return this.f4356a;
    }
}
