package com.bumptech.glide.e;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<C0093a<?>> f3805a = new ArrayList();

    public synchronized <T> com.bumptech.glide.load.d<T> a(Class<T> cls) {
        for (C0093a<?> c0093a : this.f3805a) {
            if (c0093a.a(cls)) {
                return (com.bumptech.glide.load.d<T>) c0093a.f3806a;
            }
        }
        return null;
    }

    public synchronized <T> void a(Class<T> cls, com.bumptech.glide.load.d<T> dVar) {
        this.f3805a.add(new C0093a<>(cls, dVar));
    }

    /* JADX INFO: renamed from: com.bumptech.glide.e.a$a, reason: collision with other inner class name */
    private static final class C0093a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.bumptech.glide.load.d<T> f3806a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class<T> f3807b;

        C0093a(Class<T> cls, com.bumptech.glide.load.d<T> dVar) {
            this.f3807b = cls;
            this.f3806a = dVar;
        }

        boolean a(Class<?> cls) {
            return this.f3807b.isAssignableFrom(cls);
        }
    }
}
