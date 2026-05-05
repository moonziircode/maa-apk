package com.google.android.gms.f.j;

import android.app.Activity;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class bt extends cl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Activity f5856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f5857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f5858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ cw f5859d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    bt(cw cwVar, Activity activity, String str, String str2) {
        super(cwVar, true);
        this.f5859d = cwVar;
        this.f5856a = activity;
        this.f5857b = str;
        this.f5858c = str2;
    }

    @Override // com.google.android.gms.f.j.cl
    final void a() throws RemoteException {
        ((bf) com.google.android.gms.common.internal.q.a(this.f5859d.j)).setCurrentScreen(com.google.android.gms.e.d.a(this.f5856a), this.f5857b, this.f5858c, this.h);
    }
}
