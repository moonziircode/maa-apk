package com.google.android.gms.f.j;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class ce extends cl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f5885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Object f5886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ cw f5887c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ce(cw cwVar, boolean z, int i, String str, Object obj, Object obj2, Object obj3) {
        super(cwVar, false);
        this.f5887c = cwVar;
        this.f5885a = str;
        this.f5886b = obj;
    }

    @Override // com.google.android.gms.f.j.cl
    final void a() throws RemoteException {
        ((bf) com.google.android.gms.common.internal.q.a(this.f5887c.j)).logHealthData(5, this.f5885a, com.google.android.gms.e.d.a(this.f5886b), com.google.android.gms.e.d.a((Object) null), com.google.android.gms.e.d.a((Object) null));
    }
}
