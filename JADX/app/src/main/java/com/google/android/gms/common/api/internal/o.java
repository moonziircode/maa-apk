package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class o<A extends a.b, ResultT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.common.d[] f5048a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f5049b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5050c = 0;

    @Deprecated
    public o() {
    }

    protected abstract void a(A a2, com.google.android.gms.j.m<ResultT> mVar) throws RemoteException;

    public final com.google.android.gms.common.d[] a() {
        return this.f5048a;
    }

    public boolean b() {
        return this.f5049b;
    }
}
