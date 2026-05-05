package com.google.android.gms.f.j;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class bv extends cl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f5864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ cw f5865b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    bv(cw cwVar, String str) {
        super(cwVar, true);
        this.f5865b = cwVar;
        this.f5864a = str;
    }

    @Override // com.google.android.gms.f.j.cl
    final void a() throws RemoteException {
        ((bf) com.google.android.gms.common.internal.q.a(this.f5865b.j)).beginAdUnitExposure(this.f5864a, this.i);
    }
}
