package com.google.firebase.components;

import android.util.Log;
import com.google.firebase.components.g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class g extends com.google.firebase.components.a implements com.google.firebase.a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.firebase.e.b<Set<Object>> f9594a = new com.google.firebase.e.b() { // from class: com.google.firebase.components.-$$Lambda$cI8hXnK4e_lxkNYuyVh0T_Jo7Y0
        @Override // com.google.firebase.e.b
        public final Object get() {
            return Collections.emptySet();
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<b<?>, com.google.firebase.e.b<?>> f9595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Class<?>, com.google.firebase.e.b<?>> f9596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Class<?>, o<?>> f9597d;
    private final List<com.google.firebase.e.b<f>> e;
    private final l f;
    private final AtomicReference<Boolean> g;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ f a(f fVar) {
        return fVar;
    }

    @Override // com.google.firebase.components.a, com.google.firebase.components.c
    public /* bridge */ /* synthetic */ Object a(Class cls) {
        return super.a(cls);
    }

    @Override // com.google.firebase.components.a, com.google.firebase.components.c
    public /* bridge */ /* synthetic */ Set b(Class cls) {
        return super.b(cls);
    }

    @Deprecated
    public g(Executor executor, Iterable<f> iterable, b<?>... bVarArr) {
        this(executor, a(iterable), Arrays.asList(bVarArr));
    }

    public static a a(Executor executor) {
        return new a(executor);
    }

    private g(Executor executor, Iterable<com.google.firebase.e.b<f>> iterable, Collection<b<?>> collection) {
        this.f9595b = new HashMap();
        this.f9596c = new HashMap();
        this.f9597d = new HashMap();
        this.g = new AtomicReference<>();
        l lVar = new l(executor);
        this.f = lVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(b.a(lVar, l.class, com.google.firebase.c.d.class, com.google.firebase.c.c.class));
        arrayList.add(b.a(this, com.google.firebase.a.a.class, new Class[0]));
        for (b<?> bVar : collection) {
            if (bVar != null) {
                arrayList.add(bVar);
            }
        }
        this.e = b(iterable);
        a((List<b<?>>) arrayList);
    }

    private void a(List<b<?>> list) {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<com.google.firebase.e.b<f>> it = this.e.iterator();
            while (it.hasNext()) {
                try {
                    f fVar = it.next().get();
                    if (fVar != null) {
                        list.addAll(fVar.getComponents());
                        it.remove();
                    }
                } catch (m e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            if (this.f9595b.isEmpty()) {
                h.a(list);
            } else {
                ArrayList arrayList2 = new ArrayList(this.f9595b.keySet());
                arrayList2.addAll(list);
                h.a(arrayList2);
            }
            for (final b<?> bVar : list) {
                this.f9595b.put(bVar, new n(new com.google.firebase.e.b() { // from class: com.google.firebase.components.-$$Lambda$g$g5zowwLxw39K52CSDbvNzj1g0WY
                    @Override // com.google.firebase.e.b
                    public final Object get() {
                        return this.f$0.a(bVar);
                    }
                }));
            }
            arrayList.addAll(b(list));
            arrayList.addAll(b());
            c();
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((Runnable) it2.next()).run();
        }
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object a(b bVar) {
        return bVar.c().create(new s(bVar, this));
    }

    private void a() {
        Boolean bool = this.g.get();
        if (bool != null) {
            a(this.f9595b, bool.booleanValue());
        }
    }

    private static Iterable<com.google.firebase.e.b<f>> a(Iterable<f> iterable) {
        ArrayList arrayList = new ArrayList();
        for (final f fVar : iterable) {
            arrayList.add(new com.google.firebase.e.b() { // from class: com.google.firebase.components.-$$Lambda$g$oKTQGt_osGfGK1rogHcEurlc-fQ
                @Override // com.google.firebase.e.b
                public final Object get() {
                    return g.a(fVar);
                }
            });
        }
        return arrayList;
    }

    private static <T> List<T> b(Iterable<T> iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    private List<Runnable> b(List<b<?>> list) {
        ArrayList arrayList = new ArrayList();
        for (b<?> bVar : list) {
            if (bVar.g()) {
                final com.google.firebase.e.b<?> bVar2 = this.f9595b.get(bVar);
                for (Class<? super Object> cls : bVar.a()) {
                    if (!this.f9596c.containsKey(cls)) {
                        this.f9596c.put(cls, bVar2);
                    } else {
                        final q qVar = (q) this.f9596c.get(cls);
                        arrayList.add(new Runnable() { // from class: com.google.firebase.components.-$$Lambda$g$csGgu2vtOr1NxcXg_x_N0Y6JKe8
                            @Override // java.lang.Runnable
                            public final void run() {
                                qVar.b(bVar2);
                            }
                        });
                    }
                }
            }
        }
        return arrayList;
    }

    private List<Runnable> b() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry<b<?>, com.google.firebase.e.b<?>> entry : this.f9595b.entrySet()) {
            b<?> key = entry.getKey();
            if (!key.g()) {
                com.google.firebase.e.b<?> value = entry.getValue();
                for (Class<? super Object> cls : key.a()) {
                    if (!map.containsKey(cls)) {
                        map.put(cls, new HashSet());
                    }
                    ((Set) map.get(cls)).add(value);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            if (!this.f9597d.containsKey(entry2.getKey())) {
                this.f9597d.put((Class) entry2.getKey(), o.a((Collection<com.google.firebase.e.b<?>>) entry2.getValue()));
            } else {
                final o<?> oVar = this.f9597d.get(entry2.getKey());
                for (final com.google.firebase.e.b bVar : (Set) entry2.getValue()) {
                    arrayList.add(new Runnable() { // from class: com.google.firebase.components.-$$Lambda$g$aD9WJmoeZeUZ0tn-HTdnEdmPdu0
                        @Override // java.lang.Runnable
                        public final void run() {
                            oVar.a(bVar);
                        }
                    });
                }
            }
        }
        return arrayList;
    }

    @Override // com.google.firebase.components.c
    public synchronized <T> com.google.firebase.e.b<T> c(Class<T> cls) {
        r.a(cls, "Null interface requested.");
        return (com.google.firebase.e.b) this.f9596c.get(cls);
    }

    @Override // com.google.firebase.components.c
    public <T> com.google.firebase.e.a<T> d(Class<T> cls) {
        com.google.firebase.e.b<T> bVarC = c(cls);
        if (bVarC == null) {
            return q.a();
        }
        if (bVarC instanceof q) {
            return (q) bVarC;
        }
        return q.a(bVarC);
    }

    @Override // com.google.firebase.components.c
    public synchronized <T> com.google.firebase.e.b<Set<T>> e(Class<T> cls) {
        o<?> oVar = this.f9597d.get(cls);
        if (oVar != null) {
            return oVar;
        }
        return (com.google.firebase.e.b<Set<T>>) f9594a;
    }

    public void a(boolean z) {
        HashMap map;
        if (this.g.compareAndSet(null, Boolean.valueOf(z))) {
            synchronized (this) {
                map = new HashMap(this.f9595b);
            }
            a(map, z);
        }
    }

    private void a(Map<b<?>, com.google.firebase.e.b<?>> map, boolean z) {
        for (Map.Entry<b<?>, com.google.firebase.e.b<?>> entry : map.entrySet()) {
            b<?> key = entry.getKey();
            com.google.firebase.e.b<?> value = entry.getValue();
            if (key.e() || (key.f() && z)) {
                value.get();
            }
        }
        this.f.a();
    }

    private void c() {
        for (b<?> bVar : this.f9595b.keySet()) {
            for (i iVar : bVar.b()) {
                if (iVar.c() && !this.f9597d.containsKey(iVar.a())) {
                    this.f9597d.put(iVar.a(), o.a(Collections.emptySet()));
                } else if (this.f9596c.containsKey(iVar.a())) {
                    continue;
                } else {
                    if (iVar.b()) {
                        throw new p(String.format("Unsatisfied dependency for component %s: %s", bVar, iVar.a()));
                    }
                    if (!iVar.c()) {
                        this.f9596c.put(iVar.a(), q.a());
                    }
                }
            }
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Executor f9598a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<com.google.firebase.e.b<f>> f9599b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<b<?>> f9600c = new ArrayList();

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ f b(f fVar) {
            return fVar;
        }

        a(Executor executor) {
            this.f9598a = executor;
        }

        public a a(Collection<com.google.firebase.e.b<f>> collection) {
            this.f9599b.addAll(collection);
            return this;
        }

        public a a(final f fVar) {
            this.f9599b.add(new com.google.firebase.e.b() { // from class: com.google.firebase.components.-$$Lambda$g$a$r88K6rc01gSHzymi9XZfYSTwkSg
                @Override // com.google.firebase.e.b
                public final Object get() {
                    return g.a.b(fVar);
                }
            });
            return this;
        }

        public a a(b<?> bVar) {
            this.f9600c.add(bVar);
            return this;
        }

        public g a() {
            return new g(this.f9598a, this.f9599b, this.f9600c);
        }
    }
}
