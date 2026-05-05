package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.b;
import com.google.android.gms.common.api.internal.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class l<A extends a.b, L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i<L> f5045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.common.d[] f5046b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f5047c = false;

    protected l(i<L> iVar) {
        this.f5045a = iVar;
    }

    protected abstract void a(A a2, com.google.android.gms.j.m<Void> mVar) throws RemoteException;

    public i.a<L> a() {
        return this.f5045a.b();
    }

    public void b() {
        this.f5045a.a();
    }

    public com.google.android.gms.common.d[] c() {
        return this.f5046b;
    }

    public final boolean d() {
        return this.f5047c;
    }
}
