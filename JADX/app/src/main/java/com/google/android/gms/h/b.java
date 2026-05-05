package com.google.android.gms.h;

import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.a;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a.AbstractC0126a<com.google.android.gms.h.a.a, a> f7407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.common.api.a<a> f7408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a.g<com.google.android.gms.h.a.a> f7409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final a.g<com.google.android.gms.h.a.a> f7410d;
    private static final a.AbstractC0126a<com.google.android.gms.h.a.a, f> e;
    private static final Scope f;
    private static final Scope g;
    private static final com.google.android.gms.common.api.a<f> h;

    static {
        a.g<com.google.android.gms.h.a.a> gVar = new a.g<>();
        f7409c = gVar;
        a.g<com.google.android.gms.h.a.a> gVar2 = new a.g<>();
        f7410d = gVar2;
        d dVar = new d();
        f7407a = dVar;
        c cVar = new c();
        e = cVar;
        f = new Scope("profile");
        g = new Scope("email");
        f7408b = new com.google.android.gms.common.api.a<>("SignIn.API", dVar, gVar);
        h = new com.google.android.gms.common.api.a<>("SignIn.INTERNAL_API", cVar, gVar2);
    }
}
