package com.google.android.gms.f.j;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class cc extends cl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bb f5879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ cw f5880b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    cc(cw cwVar, bb bbVar) {
        super(cwVar, true);
        this.f5880b = cwVar;
        this.f5879a = bbVar;
    }

    @Override // com.google.android.gms.f.j.cl
    final void a() throws RemoteException {
        ((bf) com.google.android.gms.common.internal.q.a(this.f5880b.j)).getCurrentScreenClass(this.f5879a);
    }

    @Override // com.google.android.gms.f.j.cl
    protected final void b() {
        this.f5879a.a((Bundle) null);
    }
}
