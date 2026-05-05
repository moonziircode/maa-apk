package com.bumptech.glide.f.b;

import com.bumptech.glide.f.b.d;

/* JADX INFO: loaded from: classes.dex */
public class c<R> implements d<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final c<?> f3855a = new c<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final e<?> f3856b = new a();

    @Override // com.bumptech.glide.f.b.d
    public boolean a(Object obj, d.a aVar) {
        return false;
    }

    public static class a<R> implements e<R> {
        @Override // com.bumptech.glide.f.b.e
        public d<R> a(com.bumptech.glide.load.a aVar, boolean z) {
            return c.f3855a;
        }
    }

    public static <R> e<R> a() {
        return (e<R>) f3856b;
    }

    public static <R> d<R> b() {
        return f3855a;
    }
}
