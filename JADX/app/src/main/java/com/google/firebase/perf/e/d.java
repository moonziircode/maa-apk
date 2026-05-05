package com.google.firebase.perf.e;

import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f10433a;

    private d() {
        this.f10433a = null;
    }

    private d(T t) {
        Objects.requireNonNull(t, "value for optional is empty.");
        this.f10433a = t;
    }

    public static <T> d<T> a() {
        return new d<>();
    }

    public static <T> d<T> a(T t) {
        return new d<>(t);
    }

    public static <T> d<T> b(T t) {
        return t == null ? a() : a(t);
    }

    public T b() {
        T t = this.f10433a;
        if (t != null) {
            return t;
        }
        throw new NoSuchElementException("No value present");
    }

    public boolean c() {
        return this.f10433a != null;
    }
}
