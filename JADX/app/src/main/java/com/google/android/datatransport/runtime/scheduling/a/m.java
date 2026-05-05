package com.google.android.datatransport.runtime.scheduling.a;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class m implements com.google.android.datatransport.runtime.a.a.b<l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final javax.a.a<Context> f4807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final javax.a.a<String> f4808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final javax.a.a<Integer> f4809c;

    public m(javax.a.a<Context> aVar, javax.a.a<String> aVar2, javax.a.a<Integer> aVar3) {
        this.f4807a = aVar;
        this.f4808b = aVar2;
        this.f4809c = aVar3;
    }

    @Override // javax.a.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public l d() {
        return a(this.f4807a.d(), this.f4808b.d(), this.f4809c.d().intValue());
    }

    public static m a(javax.a.a<Context> aVar, javax.a.a<String> aVar2, javax.a.a<Integer> aVar3) {
        return new m(aVar, aVar2, aVar3);
    }

    public static l a(Context context, String str, int i) {
        return new l(context, str, i);
    }
}
