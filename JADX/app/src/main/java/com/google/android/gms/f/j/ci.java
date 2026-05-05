package com.google.android.gms.f.j;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class ci extends cl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cm f5894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ cw f5895b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ci(cw cwVar, cm cmVar) {
        super(cwVar, true);
        this.f5895b = cwVar;
        this.f5894a = cmVar;
    }

    @Override // com.google.android.gms.f.j.cl
    final void a() throws RemoteException {
        ((bf) com.google.android.gms.common.internal.q.a(this.f5895b.j)).registerOnMeasurementEventListener(this.f5894a);
    }
}
