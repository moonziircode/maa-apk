package com.google.android.gms.f.j;

import android.app.Activity;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class ct extends cl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Activity f5917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ bb f5918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ cv f5919c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ct(cv cvVar, Activity activity, bb bbVar) {
        super(cvVar.f5922a, true);
        this.f5919c = cvVar;
        this.f5917a = activity;
        this.f5918b = bbVar;
    }

    @Override // com.google.android.gms.f.j.cl
    final void a() throws RemoteException {
        ((bf) com.google.android.gms.common.internal.q.a(this.f5919c.f5922a.j)).onActivitySaveInstanceState(com.google.android.gms.e.d.a(this.f5917a), this.f5918b, this.i);
    }
}
