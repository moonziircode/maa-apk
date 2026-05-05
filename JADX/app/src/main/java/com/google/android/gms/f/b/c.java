package com.google.android.gms.f.b;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.o;
import com.google.android.gms.common.api.internal.p;

/* JADX INFO: loaded from: classes.dex */
abstract class c extends o<l, Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.android.gms.j.m<Void> f5349a;

    private c() {
    }

    protected abstract void a(h hVar) throws RemoteException;

    protected final void a(Status status) {
        p.a(status, this.f5349a);
    }

    @Override // com.google.android.gms.common.api.internal.o
    protected /* synthetic */ void a(a.b bVar, com.google.android.gms.j.m<Void> mVar) throws RemoteException {
        this.f5349a = mVar;
        a((h) ((l) bVar).v());
    }

    /* synthetic */ c(m mVar) {
        this();
    }
}
