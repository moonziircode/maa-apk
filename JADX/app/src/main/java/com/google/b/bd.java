package com.google.b;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes.dex */
final class bd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final bd f8972a = new bd();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ConcurrentMap<Class<?>, bi<?>> f8974c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final bj f8973b = new aj();

    public static bd a() {
        return f8972a;
    }

    public <T> void a(T t, bh bhVar, p pVar) throws IOException {
        a(t).a(t, bhVar, pVar);
    }

    public <T> bi<T> a(Class<T> cls) {
        aa.a(cls, "messageType");
        bi<T> biVar = (bi) this.f8974c.get(cls);
        if (biVar != null) {
            return biVar;
        }
        bi<T> biVarA = this.f8973b.a(cls);
        bi<T> biVar2 = (bi<T>) a(cls, biVarA);
        return biVar2 != null ? biVar2 : biVarA;
    }

    public <T> bi<T> a(T t) {
        return a((Class) t.getClass());
    }

    public bi<?> a(Class<?> cls, bi<?> biVar) {
        aa.a(cls, "messageType");
        aa.a(biVar, "schema");
        return this.f8974c.putIfAbsent(cls, biVar);
    }

    private bd() {
    }
}
