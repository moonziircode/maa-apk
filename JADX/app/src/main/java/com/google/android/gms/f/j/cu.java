package com.google.android.gms.f.j;

import android.app.Activity;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class cu extends cl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Activity f5920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ cv f5921b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    cu(cv cvVar, Activity activity) {
        super(cvVar.f5922a, true);
        this.f5921b = cvVar;
        this.f5920a = activity;
    }

    @Override // com.google.android.gms.f.j.cl
    final void a() throws RemoteException {
        ((bf) com.google.android.gms.common.internal.q.a(this.f5921b.f5922a.j)).onActivityDestroyed(com.google.android.gms.e.d.a(this.f5920a), this.i);
    }
}
