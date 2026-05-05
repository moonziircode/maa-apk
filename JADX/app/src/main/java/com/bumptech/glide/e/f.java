package com.bumptech.glide.e;

import com.bumptech.glide.load.l;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<a<?>> f3819a = new ArrayList();

    public synchronized <Z> void a(Class<Z> cls, l<Z> lVar) {
        this.f3819a.add(new a<>(cls, lVar));
    }

    public synchronized <Z> l<Z> a(Class<Z> cls) {
        int size = this.f3819a.size();
        for (int i = 0; i < size; i++) {
            a<?> aVar = this.f3819a.get(i);
            if (aVar.a(cls)) {
                return (l<Z>) aVar.f3820a;
            }
        }
        return null;
    }

    private static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final l<T> f3820a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class<T> f3821b;

        a(Class<T> cls, l<T> lVar) {
            this.f3821b = cls;
            this.f3820a = lVar;
        }

        boolean a(Class<?> cls) {
            return this.f3821b.isAssignableFrom(cls);
        }
    }
}
