package com.google.android.gms.f.l;

/* JADX INFO: loaded from: classes.dex */
public final class hy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final hx f6788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f6789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Integer f6790c = null;

    /* synthetic */ hy(hw hwVar, hv hvVar) {
        this.f6788a = hwVar.f6782a;
        this.f6789b = hwVar.f6783b;
    }

    public final hx a() {
        return this.f6788a;
    }

    public final Integer b() {
        return this.f6789b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hy)) {
            return false;
        }
        hy hyVar = (hy) obj;
        if (com.google.android.gms.common.internal.p.a(this.f6788a, hyVar.f6788a) && com.google.android.gms.common.internal.p.a(this.f6789b, hyVar.f6789b)) {
            Integer num = hyVar.f6790c;
            if (com.google.android.gms.common.internal.p.a(null, null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return com.google.android.gms.common.internal.p.a(this.f6788a, this.f6789b, null);
    }
}
