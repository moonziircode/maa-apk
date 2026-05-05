package com.google.android.gms.location;

import android.os.RemoteException;
import com.google.android.gms.common.api.a;
import com.google.android.gms.location.b;

/* JADX INFO: loaded from: classes.dex */
final class q extends com.google.android.gms.common.api.internal.l<com.google.android.gms.f.h.q, d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ com.google.android.gms.f.h.s f7499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ com.google.android.gms.common.api.internal.i f7500b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    q(b bVar, com.google.android.gms.common.api.internal.i iVar, com.google.android.gms.f.h.s sVar, com.google.android.gms.common.api.internal.i iVar2) {
        super(iVar);
        this.f7499a = sVar;
        this.f7500b = iVar2;
    }

    @Override // com.google.android.gms.common.api.internal.l
    protected final /* synthetic */ void a(a.b bVar, com.google.android.gms.j.m mVar) throws RemoteException {
        ((com.google.android.gms.f.h.q) bVar).a(this.f7499a, this.f7500b, new b.a(mVar));
    }
}
