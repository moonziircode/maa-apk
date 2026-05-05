package com.a.a;

import com.a.a.b;

/* JADX INFO: loaded from: classes.dex */
public class p<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f3649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b.a f3650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u f3651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3652d;

    public interface a {
        void onErrorResponse(u uVar);
    }

    public interface b<T> {
        void onResponse(T t);
    }

    public static <T> p<T> a(T t, b.a aVar) {
        return new p<>(t, aVar);
    }

    public static <T> p<T> a(u uVar) {
        return new p<>(uVar);
    }

    public boolean a() {
        return this.f3651c == null;
    }

    private p(T t, b.a aVar) {
        this.f3652d = false;
        this.f3649a = t;
        this.f3650b = aVar;
        this.f3651c = null;
    }

    private p(u uVar) {
        this.f3652d = false;
        this.f3649a = null;
        this.f3650b = null;
        this.f3651c = uVar;
    }
}
