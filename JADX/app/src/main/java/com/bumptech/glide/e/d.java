package com.bumptech.glide.e;

import com.bumptech.glide.h.i;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference<i> f3812a = new AtomicReference<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.b.a<i, List<Class<?>>> f3813b = new androidx.b.a<>();

    public List<Class<?>> a(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        List<Class<?>> list;
        i andSet = this.f3812a.getAndSet(null);
        if (andSet == null) {
            andSet = new i(cls, cls2, cls3);
        } else {
            andSet.a(cls, cls2, cls3);
        }
        synchronized (this.f3813b) {
            list = this.f3813b.get(andSet);
        }
        this.f3812a.set(andSet);
        return list;
    }

    public void a(Class<?> cls, Class<?> cls2, Class<?> cls3, List<Class<?>> list) {
        synchronized (this.f3813b) {
            this.f3813b.put(new i(cls, cls2, cls3), list);
        }
    }
}
