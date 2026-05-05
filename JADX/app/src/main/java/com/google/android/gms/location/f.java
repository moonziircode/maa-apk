package com.google.android.gms.location;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.api.a;
import com.google.android.gms.f.h.ah;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.common.api.a<a.d.C0128d> f7487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public static final a f7488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public static final c f7489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public static final g f7490d;
    private static final a.g<com.google.android.gms.f.h.q> e;
    private static final a.AbstractC0126a<com.google.android.gms.f.h.q, a.d.C0128d> f;

    static {
        a.g<com.google.android.gms.f.h.q> gVar = new a.g<>();
        e = gVar;
        k kVar = new k();
        f = kVar;
        f7487a = new com.google.android.gms.common.api.a<>("LocationServices.API", kVar, gVar);
        f7488b = new ah();
        f7489c = new com.google.android.gms.f.h.d();
        f7490d = new com.google.android.gms.f.h.x();
    }

    public static b a(Activity activity) {
        return new b(activity);
    }

    public static b a(Context context) {
        return new b(context);
    }
}
