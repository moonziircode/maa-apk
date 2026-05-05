package com.google.android.gms.auth.api.a;

import android.app.Activity;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.e;
import com.google.android.gms.f.b.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends e<a.d.C0128d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a.g<l> f4894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a.AbstractC0126a<l, a.d.C0128d> f4895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a<a.d.C0128d> f4896c;

    public abstract com.google.android.gms.j.l<Void> a();

    public b(Activity activity) {
        super(activity, (com.google.android.gms.common.api.a<a.d>) f4896c, (a.d) null, e.a.f4946a);
    }

    static {
        a.g<l> gVar = new a.g<>();
        f4894a = gVar;
        c cVar = new c();
        f4895b = cVar;
        f4896c = new com.google.android.gms.common.api.a<>("SmsRetriever.API", cVar, gVar);
    }
}
