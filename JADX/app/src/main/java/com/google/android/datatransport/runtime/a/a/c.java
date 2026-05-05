package com.google.android.datatransport.runtime.a.a;

/* JADX INFO: loaded from: classes.dex */
public final class c<T> implements b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c<Object> f4703a = new c<>(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f4704b;

    public static <T> b<T> a(T t) {
        return new c(e.a(t, "instance cannot be null"));
    }

    private c(T t) {
        this.f4704b = t;
    }

    @Override // javax.a.a
    public T d() {
        return this.f4704b;
    }
}
