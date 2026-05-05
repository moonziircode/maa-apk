package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class kj implements ga {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.f.j.bl f8138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f8139b;

    kj(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.f.j.bl blVar) {
        this.f8139b = appMeasurementDynamiteService;
        this.f8138a = blVar;
    }

    @Override // com.google.android.gms.measurement.internal.ga
    public final void a(String str, String str2, Bundle bundle, long j) {
        try {
            this.f8138a.a(str, str2, bundle, j);
        } catch (RemoteException e) {
            ey eyVar = this.f8139b.f7583a;
            if (eyVar != null) {
                eyVar.y_().i().a("Event listener threw exception", e);
            }
        }
    }
}
