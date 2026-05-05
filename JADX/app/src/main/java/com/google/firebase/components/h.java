package com.google.firebase.components;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
class h {

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<?> f9604a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f9605b;

        private b(Class<?> cls, boolean z) {
            this.f9604a = cls;
            this.f9605b = z;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return bVar.f9604a.equals(this.f9604a) && bVar.f9605b == this.f9605b;
        }

        public int hashCode() {
            return ((this.f9604a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f9605b).hashCode();
        }
    }

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.firebase.components.b<?> f9601a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set<a> f9602b = new HashSet();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Set<a> f9603c = new HashSet();

        a(com.google.firebase.components.b<?> bVar) {
            this.f9601a = bVar;
        }

        void a(a aVar) {
            this.f9602b.add(aVar);
        }

        void b(a aVar) {
            this.f9603c.add(aVar);
        }

        Set<a> a() {
            return this.f9602b;
        }

        void c(a aVar) {
            this.f9603c.remove(aVar);
        }

        com.google.firebase.components.b<?> b() {
            return this.f9601a;
        }

        boolean c() {
            return this.f9603c.isEmpty();
        }

        boolean d() {
            return this.f9602b.isEmpty();
        }
    }

    static void a(List<com.google.firebase.components.b<?>> list) {
        Set<a> setB = b(list);
        Set<a> setA = a(setB);
        int i = 0;
        while (!setA.isEmpty()) {
            a next = setA.iterator().next();
            setA.remove(next);
            i++;
            for (a aVar : next.a()) {
                aVar.c(next);
                if (aVar.c()) {
                    setA.add(aVar);
                }
            }
        }
        if (i == list.size()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (a aVar2 : setB) {
            if (!aVar2.c() && !aVar2.d()) {
                arrayList.add(aVar2.b());
            }
        }
        throw new j(arrayList);
    }

    private static Set<a> b(List<com.google.firebase.components.b<?>> list) {
        Set<a> set;
        HashMap map = new HashMap(list.size());
        Iterator<com.google.firebase.components.b<?>> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                com.google.firebase.components.b<?> next = it.next();
                a aVar = new a(next);
                for (Class<? super Object> cls : next.a()) {
                    b bVar = new b(cls, !next.g());
                    if (!map.containsKey(bVar)) {
                        map.put(bVar, new HashSet());
                    }
                    Set set2 = (Set) map.get(bVar);
                    if (!set2.isEmpty() && !bVar.f9605b) {
                        throw new IllegalArgumentException(String.format("Multiple components provide %s.", cls));
                    }
                    set2.add(aVar);
                }
            } else {
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    for (a aVar2 : (Set) it2.next()) {
                        for (i iVar : aVar2.b().b()) {
                            if (iVar.d() && (set = (Set) map.get(new b(iVar.a(), iVar.c()))) != null) {
                                for (a aVar3 : set) {
                                    aVar2.a(aVar3);
                                    aVar3.b(aVar2);
                                }
                            }
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                Iterator it3 = map.values().iterator();
                while (it3.hasNext()) {
                    hashSet.addAll((Set) it3.next());
                }
                return hashSet;
            }
        }
    }

    private static Set<a> a(Set<a> set) {
        HashSet hashSet = new HashSet();
        for (a aVar : set) {
            if (aVar.c()) {
                hashSet.add(aVar);
            }
        }
        return hashSet;
    }
}
