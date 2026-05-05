package com.google.android.gms.f.l;

/* JADX INFO: loaded from: classes.dex */
public final class ka {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final be<jx> f6854a;

    /* synthetic */ ka(jz jzVar, jy jyVar) {
        this.f6854a = jzVar.f6849a;
    }

    public final be<jx> a() {
        return this.f6854a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ka) {
            return com.google.android.gms.common.internal.p.a(this.f6854a, ((ka) obj).f6854a);
        }
        return false;
    }

    public final int hashCode() {
        return com.google.android.gms.common.internal.p.a(this.f6854a);
    }
}
