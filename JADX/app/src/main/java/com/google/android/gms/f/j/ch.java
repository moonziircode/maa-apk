package com.google.android.gms.f.j;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class ch extends cl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f5892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ cw f5893b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ch(cw cwVar, boolean z) {
        super(cwVar, true);
        this.f5893b = cwVar;
        this.f5892a = z;
    }

    @Override // com.google.android.gms.f.j.cl
    final void a() throws RemoteException {
        ((bf) com.google.android.gms.common.internal.q.a(this.f5893b.j)).setDataCollectionEnabled(this.f5892a);
    }
}
