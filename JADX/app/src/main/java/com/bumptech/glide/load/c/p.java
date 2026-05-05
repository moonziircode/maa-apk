package com.bumptech.glide.load.c;

import androidx.core.f.e;
import com.bumptech.glide.h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f4244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f4245b;

    public p(e.a<List<Throwable>> aVar) {
        this(new r(aVar));
    }

    private p(r rVar) {
        this.f4245b = new a();
        this.f4244a = rVar;
    }

    public synchronized <Model, Data> void a(Class<Model> cls, Class<Data> cls2, o<? extends Model, ? extends Data> oVar) {
        this.f4244a.a(cls, cls2, oVar);
        this.f4245b.a();
    }

    public <A> List<n<A, ?>> a(A a2) {
        List<n<A, ?>> listB = b((Class) b(a2));
        if (listB.isEmpty()) {
            throw new h.c(a2);
        }
        int size = listB.size();
        List<n<A, ?>> listEmptyList = Collections.emptyList();
        boolean z = true;
        for (int i = 0; i < size; i++) {
            n<A, ?> nVar = listB.get(i);
            if (nVar.a(a2)) {
                if (z) {
                    listEmptyList = new ArrayList<>(size - i);
                    z = false;
                }
                listEmptyList.add(nVar);
            }
        }
        if (listEmptyList.isEmpty()) {
            throw new h.c(a2, listB);
        }
        return listEmptyList;
    }

    public synchronized List<Class<?>> a(Class<?> cls) {
        return this.f4244a.b(cls);
    }

    private synchronized <A> List<n<A, ?>> b(Class<A> cls) {
        List<n<A, ?>> listA;
        listA = this.f4245b.a(cls);
        if (listA == null) {
            listA = Collections.unmodifiableList(this.f4244a.a(cls));
            this.f4245b.a(cls, listA);
        }
        return listA;
    }

    private static <A> Class<A> b(A a2) {
        return (Class<A>) a2.getClass();
    }

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<Class<?>, C0105a<?>> f4246a = new HashMap();

        a() {
        }

        public void a() {
            this.f4246a.clear();
        }

        public <Model> void a(Class<Model> cls, List<n<Model, ?>> list) {
            if (this.f4246a.put(cls, new C0105a<>(list)) == null) {
                return;
            }
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }

        public <Model> List<n<Model, ?>> a(Class<Model> cls) {
            C0105a<?> c0105a = this.f4246a.get(cls);
            if (c0105a == null) {
                return null;
            }
            return (List<n<Model, ?>>) c0105a.f4247a;
        }

        /* JADX INFO: renamed from: com.bumptech.glide.load.c.p$a$a, reason: collision with other inner class name */
        private static class C0105a<Model> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final List<n<Model, ?>> f4247a;

            public C0105a(List<n<Model, ?>> list) {
                this.f4247a = list;
            }
        }
    }
}
