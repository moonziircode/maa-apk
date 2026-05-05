package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.b;
import com.google.android.gms.common.api.internal.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class q<A extends a.b, L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i.a<L> f5051a;

    protected q(i.a<L> aVar) {
        this.f5051a = aVar;
    }

    protected abstract void a(A a2, com.google.android.gms.j.m<Boolean> mVar) throws RemoteException;

    public i.a<L> a() {
        return this.f5051a;
    }
}
