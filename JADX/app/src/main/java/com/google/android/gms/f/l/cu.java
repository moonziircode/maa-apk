package com.google.android.gms.f.l;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class cu implements com.google.firebase.b.a.b<cu> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f6439a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.b.e<Object> f6440b = ct.f6438a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Class<?>, com.google.firebase.b.e<?>> f6441c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Class<?>, com.google.firebase.b.g<?>> f6442d = new HashMap();
    private final com.google.firebase.b.e<Object> e = f6440b;

    public final cv a() {
        return new cv(new HashMap(this.f6441c), new HashMap(this.f6442d), this.e);
    }

    @Override // com.google.firebase.b.a.b
    public final /* synthetic */ com.google.firebase.b.a.b a(Class cls, com.google.firebase.b.e eVar) {
        this.f6441c.put(cls, eVar);
        this.f6442d.remove(cls);
        return this;
    }
}
