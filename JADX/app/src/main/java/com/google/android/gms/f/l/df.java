package com.google.android.gms.f.l;

/* JADX INFO: loaded from: classes.dex */
public final class df {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ig f6458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Boolean f6459b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Boolean f6460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final hy f6461d;
    private final ka e;
    private final be<is> f;
    private final be<it> g;

    /* synthetic */ df(dd ddVar, db dbVar) {
        this.f6458a = ddVar.f6452a;
        this.f6460c = ddVar.f6453b;
        this.f6461d = ddVar.f6454c;
        this.e = ddVar.f6455d;
        this.f = ddVar.e;
        this.g = ddVar.f;
    }

    public final ig a() {
        return this.f6458a;
    }

    public final Boolean b() {
        return this.f6460c;
    }

    public final hy c() {
        return this.f6461d;
    }

    public final ka d() {
        return this.e;
    }

    public final be<is> e() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof df)) {
            return false;
        }
        df dfVar = (df) obj;
        if (com.google.android.gms.common.internal.p.a(this.f6458a, dfVar.f6458a)) {
            Boolean bool = dfVar.f6459b;
            if (com.google.android.gms.common.internal.p.a(null, null) && com.google.android.gms.common.internal.p.a(this.f6460c, dfVar.f6460c) && com.google.android.gms.common.internal.p.a(this.f6461d, dfVar.f6461d) && com.google.android.gms.common.internal.p.a(this.e, dfVar.e) && com.google.android.gms.common.internal.p.a(this.f, dfVar.f) && com.google.android.gms.common.internal.p.a(this.g, dfVar.g)) {
                return true;
            }
        }
        return false;
    }

    public final be<it> f() {
        return this.g;
    }

    public final int hashCode() {
        return com.google.android.gms.common.internal.p.a(this.f6458a, null, this.f6460c, this.f6461d, this.e, this.f, this.g);
    }
}
