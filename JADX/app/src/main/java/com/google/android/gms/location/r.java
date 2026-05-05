package com.google.android.gms.location;

import android.os.RemoteException;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.i;

/* JADX INFO: loaded from: classes.dex */
final class r extends com.google.android.gms.common.api.internal.q<com.google.android.gms.f.h.q, d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ b f7501a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    r(b bVar, i.a aVar) {
        super(aVar);
        this.f7501a = bVar;
    }

    @Override // com.google.android.gms.common.api.internal.q
    protected final /* synthetic */ void a(a.b bVar, com.google.android.gms.j.m mVar) throws RemoteException {
        try {
            ((com.google.android.gms.f.h.q) bVar).a(a(), this.f7501a.a((com.google.android.gms.j.m<Boolean>) mVar));
        } catch (RuntimeException e) {
            mVar.b((Exception) e);
        }
    }
}
