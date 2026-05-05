package com.google.android.gms.f.j;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class bz extends cl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bb f5870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ cw f5871b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    bz(cw cwVar, bb bbVar) {
        super(cwVar, true);
        this.f5871b = cwVar;
        this.f5870a = bbVar;
    }

    @Override // com.google.android.gms.f.j.cl
    final void a() throws RemoteException {
        ((bf) com.google.android.gms.common.internal.q.a(this.f5871b.j)).getCachedAppInstanceId(this.f5870a);
    }

    @Override // com.google.android.gms.f.j.cl
    protected final void b() {
        this.f5870a.a((Bundle) null);
    }
}
