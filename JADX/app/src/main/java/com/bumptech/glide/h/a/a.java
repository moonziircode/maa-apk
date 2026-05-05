package com.bumptech.glide.h.a;

import android.util.Log;
import androidx.core.f.e;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final d<Object> f3889a = new d<Object>() { // from class: com.bumptech.glide.h.a.a.1
        @Override // com.bumptech.glide.h.a.a.d
        public void a(Object obj) {
        }
    };

    /* JADX INFO: renamed from: com.bumptech.glide.h.a.a$a, reason: collision with other inner class name */
    public interface InterfaceC0097a<T> {
        T b();
    }

    public interface c {
        com.bumptech.glide.h.a.c e_();
    }

    public interface d<T> {
        void a(T t);
    }

    public static <T extends c> e.a<T> a(int i, InterfaceC0097a<T> interfaceC0097a) {
        return a(new e.c(i), interfaceC0097a);
    }

    public static <T> e.a<List<T>> a() {
        return a(20);
    }

    public static <T> e.a<List<T>> a(int i) {
        return a(new e.c(i), new InterfaceC0097a<List<T>>() { // from class: com.bumptech.glide.h.a.a.2
            @Override // com.bumptech.glide.h.a.a.InterfaceC0097a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public List<T> b() {
                return new ArrayList();
            }
        }, new d<List<T>>() { // from class: com.bumptech.glide.h.a.a.3
            @Override // com.bumptech.glide.h.a.a.d
            public void a(List<T> list) {
                list.clear();
            }
        });
    }

    private static <T extends c> e.a<T> a(e.a<T> aVar, InterfaceC0097a<T> interfaceC0097a) {
        return a(aVar, interfaceC0097a, b());
    }

    private static <T> e.a<T> a(e.a<T> aVar, InterfaceC0097a<T> interfaceC0097a, d<T> dVar) {
        return new b(aVar, interfaceC0097a, dVar);
    }

    private static <T> d<T> b() {
        return (d<T>) f3889a;
    }

    private static final class b<T> implements e.a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC0097a<T> f3890a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d<T> f3891b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e.a<T> f3892c;

        b(e.a<T> aVar, InterfaceC0097a<T> interfaceC0097a, d<T> dVar) {
            this.f3892c = aVar;
            this.f3890a = interfaceC0097a;
            this.f3891b = dVar;
        }

        @Override // androidx.core.f.e.a
        public T a() {
            T tA = this.f3892c.a();
            if (tA == null) {
                tA = this.f3890a.b();
                if (Log.isLoggable("FactoryPools", 2)) {
                    Log.v("FactoryPools", "Created new " + tA.getClass());
                }
            }
            if (tA instanceof c) {
                ((c) tA).e_().a(false);
            }
            return tA;
        }

        @Override // androidx.core.f.e.a
        public boolean a(T t) {
            if (t instanceof c) {
                ((c) t).e_().a(true);
            }
            this.f3891b.a(t);
            return this.f3892c.a(t);
        }
    }
}
