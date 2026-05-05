package com.google.android.gms.f.g;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e implements com.google.firebase.b.a.b<e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f5747a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.b.e<Object> f5748b = d.f5746a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Class<?>, com.google.firebase.b.e<?>> f5749c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Class<?>, com.google.firebase.b.g<?>> f5750d = new HashMap();
    private final com.google.firebase.b.e<Object> e = f5748b;

    public final f a() {
        return new f(new HashMap(this.f5749c), new HashMap(this.f5750d), this.e);
    }

    @Override // com.google.firebase.b.a.b
    public final /* synthetic */ com.google.firebase.b.a.b a(Class cls, com.google.firebase.b.e eVar) {
        this.f5749c.put(cls, eVar);
        this.f5750d.remove(cls);
        return this;
    }
}
