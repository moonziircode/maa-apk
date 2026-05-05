package com.google.android.datatransport;

/* JADX INFO: loaded from: classes.dex */
public abstract class c<T> {
    public abstract Integer a();

    public abstract T b();

    public abstract d c();

    public static <T> c<T> a(T t) {
        return new a(null, t, d.DEFAULT);
    }

    public static <T> c<T> b(T t) {
        return new a(null, t, d.VERY_LOW);
    }

    public static <T> c<T> c(T t) {
        return new a(null, t, d.HIGHEST);
    }
}
