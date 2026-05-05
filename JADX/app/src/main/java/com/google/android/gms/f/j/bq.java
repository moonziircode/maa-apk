package com.google.android.gms.f.j;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class bq extends cl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Bundle f5846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ cw f5847b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    bq(cw cwVar, Bundle bundle) {
        super(cwVar, true);
        this.f5847b = cwVar;
        this.f5846a = bundle;
    }

    @Override // com.google.android.gms.f.j.cl
    final void a() throws RemoteException {
        ((bf) com.google.android.gms.common.internal.q.a(this.f5847b.j)).setConditionalUserProperty(this.f5846a, this.h);
    }
}
