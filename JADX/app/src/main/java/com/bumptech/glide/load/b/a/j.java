package com.bumptech.glide.load.b.a;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class j implements com.bumptech.glide.load.b.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h<a, Object> f3997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f3998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Class<?>, NavigableMap<Integer, Integer>> f3999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Class<?>, com.bumptech.glide.load.b.a.a<?>> f4000d;
    private final int e;
    private int f;

    public j() {
        this.f3997a = new h<>();
        this.f3998b = new b();
        this.f3999c = new HashMap();
        this.f4000d = new HashMap();
        this.e = 4194304;
    }

    public j(int i) {
        this.f3997a = new h<>();
        this.f3998b = new b();
        this.f3999c = new HashMap();
        this.f4000d = new HashMap();
        this.e = i;
    }

    @Override // com.bumptech.glide.load.b.a.b
    public synchronized <T> void a(T t) {
        Class<?> cls = t.getClass();
        com.bumptech.glide.load.b.a.a<T> aVarB = b((Class) cls);
        int iA = aVarB.a(t);
        int iB = aVarB.b() * iA;
        if (b(iB)) {
            a aVarA = this.f3998b.a(iA, cls);
            this.f3997a.a(aVarA, t);
            NavigableMap<Integer, Integer> navigableMapA = a(cls);
            Integer num = (Integer) navigableMapA.get(Integer.valueOf(aVarA.f4001a));
            Integer numValueOf = Integer.valueOf(aVarA.f4001a);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapA.put(numValueOf, Integer.valueOf(iIntValue));
            this.f += iB;
            c();
        }
    }

    @Override // com.bumptech.glide.load.b.a.b
    public synchronized <T> T b(int i, Class<T> cls) {
        return (T) a(this.f3998b.a(i, cls), cls);
    }

    @Override // com.bumptech.glide.load.b.a.b
    public synchronized <T> T a(int i, Class<T> cls) {
        a aVarA;
        Integer numCeilingKey = a((Class<?>) cls).ceilingKey(Integer.valueOf(i));
        if (a(i, numCeilingKey)) {
            aVarA = this.f3998b.a(numCeilingKey.intValue(), cls);
        } else {
            aVarA = this.f3998b.a(i, cls);
        }
        return (T) a(aVarA, cls);
    }

    private <T> T a(a aVar, Class<T> cls) {
        com.bumptech.glide.load.b.a.a<T> aVarB = b((Class) cls);
        T t = (T) a(aVar);
        if (t != null) {
            this.f -= aVarB.a(t) * aVarB.b();
            c(aVarB.a(t), cls);
        }
        if (t != null) {
            return t;
        }
        if (Log.isLoggable(aVarB.a(), 2)) {
            Log.v(aVarB.a(), "Allocated " + aVar.f4001a + " bytes");
        }
        return aVarB.a(aVar.f4001a);
    }

    private <T> T a(a aVar) {
        return (T) this.f3997a.a(aVar);
    }

    private boolean b(int i) {
        return i <= this.e / 2;
    }

    private boolean a(int i, Integer num) {
        return num != null && (b() || num.intValue() <= i * 8);
    }

    private boolean b() {
        int i = this.f;
        return i == 0 || this.e / i >= 2;
    }

    @Override // com.bumptech.glide.load.b.a.b
    public synchronized void a() {
        c(0);
    }

    @Override // com.bumptech.glide.load.b.a.b
    public synchronized void a(int i) {
        try {
            if (i >= 40) {
                a();
            } else if (i >= 20 || i == 15) {
                c(this.e / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void c() {
        c(this.e);
    }

    private void c(int i) {
        while (this.f > i) {
            Object objA = this.f3997a.a();
            com.bumptech.glide.h.j.a(objA);
            com.bumptech.glide.load.b.a.a aVarB = b(objA);
            this.f -= aVarB.a(objA) * aVarB.b();
            c(aVarB.a(objA), objA.getClass());
            if (Log.isLoggable(aVarB.a(), 2)) {
                Log.v(aVarB.a(), "evicted: " + aVarB.a(objA));
            }
        }
    }

    private void c(int i, Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMapA = a(cls);
        Integer num = (Integer) navigableMapA.get(Integer.valueOf(i));
        if (num == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
        }
        if (num.intValue() == 1) {
            navigableMapA.remove(Integer.valueOf(i));
        } else {
            navigableMapA.put(Integer.valueOf(i), Integer.valueOf(num.intValue() - 1));
        }
    }

    private NavigableMap<Integer, Integer> a(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.f3999c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f3999c.put(cls, treeMap);
        return treeMap;
    }

    private <T> com.bumptech.glide.load.b.a.a<T> b(T t) {
        return b((Class) t.getClass());
    }

    private <T> com.bumptech.glide.load.b.a.a<T> b(Class<T> cls) {
        com.bumptech.glide.load.b.a.a<T> gVar = (com.bumptech.glide.load.b.a.a) this.f4000d.get(cls);
        if (gVar == null) {
            if (cls.equals(int[].class)) {
                gVar = new i();
            } else if (cls.equals(byte[].class)) {
                gVar = new g();
            } else {
                throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
            }
            this.f4000d.put(cls, gVar);
        }
        return gVar;
    }

    private static final class b extends d<a> {
        b() {
        }

        a a(int i, Class<?> cls) {
            a aVarC = c();
            aVarC.a(i, cls);
            return aVarC;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.bumptech.glide.load.b.a.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a b() {
            return new a(this);
        }
    }

    private static final class a implements m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f4001a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b f4002b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Class<?> f4003c;

        a(b bVar) {
            this.f4002b = bVar;
        }

        void a(int i, Class<?> cls) {
            this.f4001a = i;
            this.f4003c = cls;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f4001a == aVar.f4001a && this.f4003c == aVar.f4003c;
        }

        public String toString() {
            return "Key{size=" + this.f4001a + "array=" + this.f4003c + '}';
        }

        @Override // com.bumptech.glide.load.b.a.m
        public void a() {
            this.f4002b.a(this);
        }

        public int hashCode() {
            int i = this.f4001a * 31;
            Class<?> cls = this.f4003c;
            return i + (cls != null ? cls.hashCode() : 0);
        }
    }
}
