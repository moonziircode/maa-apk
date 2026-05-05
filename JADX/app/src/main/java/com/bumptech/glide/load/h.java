package com.bumptech.glide.load;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a<Object> f4412a = new a<Object>() { // from class: com.bumptech.glide.load.h.1
        @Override // com.bumptech.glide.load.h.a
        public void a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f4413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a<T> f4414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f4415d;
    private volatile byte[] e;

    public interface a<T> {
        void a(byte[] bArr, T t, MessageDigest messageDigest);
    }

    public static <T> h<T> a(String str) {
        return new h<>(str, null, c());
    }

    public static <T> h<T> a(String str, T t) {
        return new h<>(str, t, c());
    }

    public static <T> h<T> a(String str, T t, a<T> aVar) {
        return new h<>(str, t, aVar);
    }

    private h(String str, T t, a<T> aVar) {
        this.f4415d = com.bumptech.glide.h.j.a(str);
        this.f4413b = t;
        this.f4414c = (a) com.bumptech.glide.h.j.a(aVar);
    }

    public T a() {
        return this.f4413b;
    }

    public void a(T t, MessageDigest messageDigest) {
        this.f4414c.a(b(), t, messageDigest);
    }

    private byte[] b() {
        if (this.e == null) {
            this.e = this.f4415d.getBytes(g.f4411a);
        }
        return this.e;
    }

    public boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f4415d.equals(((h) obj).f4415d);
        }
        return false;
    }

    public int hashCode() {
        return this.f4415d.hashCode();
    }

    private static <T> a<T> c() {
        return (a<T>) f4412a;
    }

    public String toString() {
        return "Option{key='" + this.f4415d + "'}";
    }
}
