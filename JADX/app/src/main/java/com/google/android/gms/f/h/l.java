package com.google.android.gms.f.h;

import com.google.android.gms.common.api.internal.i;
import com.google.android.gms.location.LocationResult;

/* JADX INFO: loaded from: classes.dex */
final class l implements i.b<com.google.android.gms.location.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ LocationResult f5793a;

    l(k kVar, LocationResult locationResult) {
        this.f5793a = locationResult;
    }

    @Override // com.google.android.gms.common.api.internal.i.b
    public final void a() {
    }

    @Override // com.google.android.gms.common.api.internal.i.b
    public final /* synthetic */ void a(com.google.android.gms.location.d dVar) {
        dVar.onLocationResult(this.f5793a);
    }
}
