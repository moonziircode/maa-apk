package com.google.android.gms.f.m;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class p implements com.google.firebase.b.a.b<p> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f7372a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.b.e<Object> f7373b = o.f7371a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Class<?>, com.google.firebase.b.e<?>> f7374c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Class<?>, com.google.firebase.b.g<?>> f7375d = new HashMap();
    private final com.google.firebase.b.e<Object> e = f7373b;

    public final q a() {
        return new q(new HashMap(this.f7374c), new HashMap(this.f7375d), this.e);
    }

    @Override // com.google.firebase.b.a.b
    public final /* synthetic */ com.google.firebase.b.a.b a(Class cls, com.google.firebase.b.e eVar) {
        this.f7374c.put(cls, eVar);
        this.f7375d.remove(cls);
        return this;
    }
}
