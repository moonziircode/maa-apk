package com.bumptech.glide.load.c;

import androidx.core.f.e;
import com.bumptech.glide.h;
import com.bumptech.glide.load.c.n;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c f4254a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final n<Object, Object> f4255b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<b<?, ?>> f4256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f4257d;
    private final Set<b<?, ?>> e;
    private final e.a<List<Throwable>> f;

    public r(e.a<List<Throwable>> aVar) {
        this(aVar, f4254a);
    }

    r(e.a<List<Throwable>> aVar, c cVar) {
        this.f4256c = new ArrayList();
        this.e = new HashSet();
        this.f = aVar;
        this.f4257d = cVar;
    }

    synchronized <Model, Data> void a(Class<Model> cls, Class<Data> cls2, o<? extends Model, ? extends Data> oVar) {
        a(cls, cls2, oVar, true);
    }

    private <Model, Data> void a(Class<Model> cls, Class<Data> cls2, o<? extends Model, ? extends Data> oVar, boolean z) {
        b<?, ?> bVar = new b<>(cls, cls2, oVar);
        List<b<?, ?>> list = this.f4256c;
        list.add(z ? list.size() : 0, bVar);
    }

    synchronized <Model> List<n<Model, ?>> a(Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b<?, ?> bVar : this.f4256c) {
                if (!this.e.contains(bVar) && bVar.a(cls)) {
                    this.e.add(bVar);
                    arrayList.add(a(bVar));
                    this.e.remove(bVar);
                }
            }
        } catch (Throwable th) {
            this.e.clear();
            throw th;
        }
        return arrayList;
    }

    synchronized List<Class<?>> b(Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b<?, ?> bVar : this.f4256c) {
            if (!arrayList.contains(bVar.f4258a) && bVar.a(cls)) {
                arrayList.add(bVar.f4258a);
            }
        }
        return arrayList;
    }

    public synchronized <Model, Data> n<Model, Data> a(Class<Model> cls, Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (b<?, ?> bVar : this.f4256c) {
                if (this.e.contains(bVar)) {
                    z = true;
                } else if (bVar.a(cls, cls2)) {
                    this.e.add(bVar);
                    arrayList.add(a(bVar));
                    this.e.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                return this.f4257d.a(arrayList, this.f);
            }
            if (arrayList.size() == 1) {
                return (n) arrayList.get(0);
            }
            if (z) {
                return a();
            }
            throw new h.c((Class<?>) cls, (Class<?>) cls2);
        } catch (Throwable th) {
            this.e.clear();
            throw th;
        }
    }

    private <Model, Data> n<Model, Data> a(b<?, ?> bVar) {
        return (n) com.bumptech.glide.h.j.a(bVar.f4259b.a(this));
    }

    private static <Model, Data> n<Model, Data> a() {
        return (n<Model, Data>) f4255b;
    }

    private static class b<Model, Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Class<Data> f4258a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final o<? extends Model, ? extends Data> f4259b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Class<Model> f4260c;

        public b(Class<Model> cls, Class<Data> cls2, o<? extends Model, ? extends Data> oVar) {
            this.f4260c = cls;
            this.f4258a = cls2;
            this.f4259b = oVar;
        }

        public boolean a(Class<?> cls, Class<?> cls2) {
            return a(cls) && this.f4258a.isAssignableFrom(cls2);
        }

        public boolean a(Class<?> cls) {
            return this.f4260c.isAssignableFrom(cls);
        }
    }

    static class c {
        c() {
        }

        public <Model, Data> q<Model, Data> a(List<n<Model, Data>> list, e.a<List<Throwable>> aVar) {
            return new q<>(list, aVar);
        }
    }

    private static class a implements n<Object, Object> {
        @Override // com.bumptech.glide.load.c.n
        public n.a<Object> a(Object obj, int i, int i2, com.bumptech.glide.load.i iVar) {
            return null;
        }

        @Override // com.bumptech.glide.load.c.n
        public boolean a(Object obj) {
            return false;
        }

        a() {
        }
    }
}
