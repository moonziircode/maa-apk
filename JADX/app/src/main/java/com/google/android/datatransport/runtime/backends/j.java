package com.google.android.datatransport.runtime.backends;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class j implements com.google.android.datatransport.runtime.a.a.b<i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final javax.a.a<Context> f4730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final javax.a.a<com.google.android.datatransport.runtime.e.a> f4731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final javax.a.a<com.google.android.datatransport.runtime.e.a> f4732c;

    public j(javax.a.a<Context> aVar, javax.a.a<com.google.android.datatransport.runtime.e.a> aVar2, javax.a.a<com.google.android.datatransport.runtime.e.a> aVar3) {
        this.f4730a = aVar;
        this.f4731b = aVar2;
        this.f4732c = aVar3;
    }

    @Override // javax.a.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public i d() {
        return a(this.f4730a.d(), this.f4731b.d(), this.f4732c.d());
    }

    public static j a(javax.a.a<Context> aVar, javax.a.a<com.google.android.datatransport.runtime.e.a> aVar2, javax.a.a<com.google.android.datatransport.runtime.e.a> aVar3) {
        return new j(aVar, aVar2, aVar3);
    }

    public static i a(Context context, com.google.android.datatransport.runtime.e.a aVar, com.google.android.datatransport.runtime.e.a aVar2) {
        return new i(context, aVar, aVar2);
    }
}
