package com.google.android.gms.f.j;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class bw extends cl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f5866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ cw f5867b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    bw(cw cwVar, String str) {
        super(cwVar, true);
        this.f5867b = cwVar;
        this.f5866a = str;
    }

    @Override // com.google.android.gms.f.j.cl
    final void a() throws RemoteException {
        ((bf) com.google.android.gms.common.internal.q.a(this.f5867b.j)).endAdUnitExposure(this.f5866a, this.i);
    }
}
