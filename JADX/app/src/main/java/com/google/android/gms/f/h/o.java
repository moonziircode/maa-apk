package com.google.android.gms.f.h;

import android.location.Location;

/* JADX INFO: loaded from: classes.dex */
final class o extends com.google.android.gms.location.aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.common.api.internal.i<com.google.android.gms.location.e> f5795a;

    @Override // com.google.android.gms.location.z
    public final synchronized void a(Location location) {
        this.f5795a.a(new p(this, location));
    }
}
