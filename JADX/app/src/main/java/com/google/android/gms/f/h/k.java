package com.google.android.gms.f.h;

import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;

/* JADX INFO: loaded from: classes.dex */
final class k extends com.google.android.gms.location.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.common.api.internal.i<com.google.android.gms.location.d> f5792a;

    k(com.google.android.gms.common.api.internal.i<com.google.android.gms.location.d> iVar) {
        this.f5792a = iVar;
    }

    public final synchronized void a() {
        this.f5792a.a();
    }

    @Override // com.google.android.gms.location.w
    public final void a(LocationAvailability locationAvailability) {
        this.f5792a.a(new m(this, locationAvailability));
    }

    @Override // com.google.android.gms.location.w
    public final void a(LocationResult locationResult) {
        this.f5792a.a(new l(this, locationResult));
    }
}
