package com.google.gson.b;

import com.google.gson.internal.b;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Class<? super T> f10615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Type f10616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f10617c;

    protected a() {
        Type typeA = a(getClass());
        this.f10616b = typeA;
        this.f10615a = (Class<? super T>) b.e(typeA);
        this.f10617c = typeA.hashCode();
    }

    a(Type type) {
        Type typeD = b.d((Type) com.google.gson.internal.a.a(type));
        this.f10616b = typeD;
        this.f10615a = (Class<? super T>) b.e(typeD);
        this.f10617c = typeD.hashCode();
    }

    static Type a(Class<?> cls) {
        Type genericSuperclass = cls.getGenericSuperclass();
        if (genericSuperclass instanceof Class) {
            throw new RuntimeException("Missing type parameter.");
        }
        return b.d(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
    }

    public final Class<? super T> a() {
        return this.f10615a;
    }

    public final Type b() {
        return this.f10616b;
    }

    public final int hashCode() {
        return this.f10617c;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof a) && b.a(this.f10616b, ((a) obj).f10616b);
    }

    public final String toString() {
        return b.f(this.f10616b);
    }

    public static a<?> a(Type type) {
        return new a<>(type);
    }

    public static <T> a<T> b(Class<T> cls) {
        return new a<>(cls);
    }
}
