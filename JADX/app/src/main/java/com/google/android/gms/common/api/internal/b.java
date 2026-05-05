package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.d;

/* JADX INFO: loaded from: classes.dex */
public final class b<O extends a.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f4997a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.common.api.a<O> f4999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final O f5000d;

    private b(com.google.android.gms.common.api.a<O> aVar, O o) {
        this.f4999c = aVar;
        this.f5000d = o;
        this.f4998b = com.google.android.gms.common.internal.p.a(aVar, o);
    }

    public static <O extends a.d> b<O> a(com.google.android.gms.common.api.a<O> aVar, O o) {
        return new b<>(aVar, o);
    }

    public final String a() {
        return this.f4999c.c();
    }

    public final int hashCode() {
        return this.f4998b;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return com.google.android.gms.common.internal.p.a(this.f4999c, bVar.f4999c) && com.google.android.gms.common.internal.p.a(this.f5000d, bVar.f5000d);
    }
}
