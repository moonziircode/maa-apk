package com.google.android.gms.f.h;

import com.google.android.gms.common.api.internal.i;
import com.google.android.gms.location.LocationAvailability;

/* JADX INFO: loaded from: classes.dex */
final class m implements i.b<com.google.android.gms.location.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ LocationAvailability f5794a;

    m(k kVar, LocationAvailability locationAvailability) {
        this.f5794a = locationAvailability;
    }

    @Override // com.google.android.gms.common.api.internal.i.b
    public final void a() {
    }

    @Override // com.google.android.gms.common.api.internal.i.b
    public final /* synthetic */ void a(com.google.android.gms.location.d dVar) {
        dVar.onLocationAvailability(this.f5794a);
    }
}
