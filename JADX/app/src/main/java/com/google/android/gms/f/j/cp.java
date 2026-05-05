package com.google.android.gms.f.j;

import android.app.Activity;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class cp extends cl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Activity f5910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ cv f5911b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    cp(cv cvVar, Activity activity) {
        super(cvVar.f5922a, true);
        this.f5911b = cvVar;
        this.f5910a = activity;
    }

    @Override // com.google.android.gms.f.j.cl
    final void a() throws RemoteException {
        ((bf) com.google.android.gms.common.internal.q.a(this.f5911b.f5922a.j)).onActivityResumed(com.google.android.gms.e.d.a(this.f5910a), this.i);
    }
}
