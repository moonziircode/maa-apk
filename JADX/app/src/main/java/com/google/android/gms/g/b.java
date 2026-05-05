package com.google.android.gms.g;

import android.net.Uri;
import com.google.android.gms.common.api.a;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a.g<com.google.android.gms.f.n.e> f7390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a.AbstractC0126a<com.google.android.gms.f.n.e, a.d.C0128d> f7391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    private static final com.google.android.gms.common.api.a<a.d.C0128d> f7392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    private static final i f7393d;

    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.android.gms.f.n.d, com.google.android.gms.g.i] */
    static {
        a.g<com.google.android.gms.f.n.e> gVar = new a.g<>();
        f7390a = gVar;
        h hVar = new h();
        f7391b = hVar;
        f7392c = new com.google.android.gms.common.api.a<>("Phenotype.API", hVar, gVar);
        f7393d = new com.google.android.gms.f.n.d();
    }

    public static Uri a(String str) {
        String strValueOf = String.valueOf(Uri.encode(str));
        return Uri.parse(strValueOf.length() != 0 ? "content://com.google.android.gms.phenotype/".concat(strValueOf) : new String("content://com.google.android.gms.phenotype/"));
    }
}
