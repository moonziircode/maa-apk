package com.google.android.gms.f.j;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class ck extends cl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f5900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f5901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Object f5902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ boolean f5903d;
    final /* synthetic */ cw e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ck(cw cwVar, String str, String str2, Object obj, boolean z) {
        super(cwVar, true);
        this.e = cwVar;
        this.f5900a = str;
        this.f5901b = str2;
        this.f5902c = obj;
        this.f5903d = z;
    }

    @Override // com.google.android.gms.f.j.cl
    final void a() throws RemoteException {
        ((bf) com.google.android.gms.common.internal.q.a(this.e.j)).setUserProperty(this.f5900a, this.f5901b, com.google.android.gms.e.d.a(this.f5902c), this.f5903d, this.h);
    }
}
