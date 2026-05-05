package com.google.android.datatransport.runtime.backends;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class l implements com.google.android.datatransport.runtime.a.a.b<k> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final javax.a.a<Context> f4738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final javax.a.a<i> f4739b;

    public l(javax.a.a<Context> aVar, javax.a.a<i> aVar2) {
        this.f4738a = aVar;
        this.f4739b = aVar2;
    }

    @Override // javax.a.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public k d() {
        return a(this.f4738a.d(), this.f4739b.d());
    }

    public static l a(javax.a.a<Context> aVar, javax.a.a<i> aVar2) {
        return new l(aVar, aVar2);
    }

    public static k a(Context context, Object obj) {
        return new k(context, (i) obj);
    }
}
