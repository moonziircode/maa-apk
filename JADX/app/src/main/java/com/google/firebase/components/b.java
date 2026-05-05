package com.google.firebase.components;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<Class<? super T>> f9583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<i> f9584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f9586d;
    private final e<T> e;
    private final Set<Class<?>> f;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object a(Object obj, c cVar) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object b(Object obj, c cVar) {
        return obj;
    }

    private b(Set<Class<? super T>> set, Set<i> set2, int i, int i2, e<T> eVar, Set<Class<?>> set3) {
        this.f9583a = Collections.unmodifiableSet(set);
        this.f9584b = Collections.unmodifiableSet(set2);
        this.f9585c = i;
        this.f9586d = i2;
        this.e = eVar;
        this.f = Collections.unmodifiableSet(set3);
    }

    public Set<Class<? super T>> a() {
        return this.f9583a;
    }

    public Set<i> b() {
        return this.f9584b;
    }

    public e<T> c() {
        return this.e;
    }

    public Set<Class<?>> d() {
        return this.f;
    }

    public boolean e() {
        return this.f9585c == 1;
    }

    public boolean f() {
        return this.f9585c == 2;
    }

    public boolean g() {
        return this.f9586d == 0;
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.f9583a.toArray()) + ">{" + this.f9585c + ", type=" + this.f9586d + ", deps=" + Arrays.toString(this.f9584b.toArray()) + "}";
    }

    public static <T> a<T> a(Class<T> cls) {
        return new a<>(cls, new Class[0]);
    }

    @SafeVarargs
    public static <T> a<T> a(Class<T> cls, Class<? super T>... clsArr) {
        return new a<>(cls, clsArr);
    }

    @SafeVarargs
    public static <T> b<T> a(final T t, Class<T> cls, Class<? super T>... clsArr) {
        return a(cls, clsArr).a(new e() { // from class: com.google.firebase.components.-$$Lambda$b$s9hBiyGZWa9JDCgVPEPid66d2Vk
            @Override // com.google.firebase.components.e
            public final Object create(c cVar) {
                return b.b(t, cVar);
            }
        }).c();
    }

    public static <T> a<T> b(Class<T> cls) {
        return a(cls).d();
    }

    public static <T> b<T> a(final T t, Class<T> cls) {
        return b(cls).a(new e() { // from class: com.google.firebase.components.-$$Lambda$b$GWU3rF6ZvB8BY7B7uIBcyHusE40
            @Override // com.google.firebase.components.e
            public final Object create(c cVar) {
                return b.a(t, cVar);
            }
        }).c();
    }

    public static class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set<Class<? super T>> f9587a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set<i> f9588b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f9589c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f9590d;
        private e<T> e;
        private Set<Class<?>> f;

        @SafeVarargs
        private a(Class<T> cls, Class<? super T>... clsArr) {
            HashSet hashSet = new HashSet();
            this.f9587a = hashSet;
            this.f9588b = new HashSet();
            this.f9589c = 0;
            this.f9590d = 0;
            this.f = new HashSet();
            r.a(cls, "Null interface");
            hashSet.add(cls);
            for (Class<? super T> cls2 : clsArr) {
                r.a(cls2, "Null interface");
            }
            Collections.addAll(this.f9587a, clsArr);
        }

        public a<T> a(i iVar) {
            r.a(iVar, "Null dependency");
            a(iVar.a());
            this.f9588b.add(iVar);
            return this;
        }

        public a<T> a() {
            return a(1);
        }

        public a<T> b() {
            return a(2);
        }

        private a<T> a(int i) {
            r.b(this.f9589c == 0, "Instantiation type has already been set.");
            this.f9589c = i;
            return this;
        }

        private void a(Class<?> cls) {
            r.a(!this.f9587a.contains(cls), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        public a<T> a(e<T> eVar) {
            this.e = (e) r.a(eVar, "Null factory");
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public a<T> d() {
            this.f9590d = 1;
            return this;
        }

        public b<T> c() {
            r.b(this.e != null, "Missing required property: factory.");
            return new b<>(new HashSet(this.f9587a), new HashSet(this.f9588b), this.f9589c, this.f9590d, this.e, this.f);
        }
    }
}
