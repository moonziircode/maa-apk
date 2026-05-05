package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.f;

/* JADX INFO: loaded from: classes.dex */
abstract class am<T> extends s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final com.google.android.gms.j.m<T> f4974b;

    public am(int i, com.google.android.gms.j.m<T> mVar) {
        super(i);
        this.f4974b = mVar;
    }

    @Override // com.google.android.gms.common.api.internal.ae
    public void a(ay ayVar, boolean z) {
    }

    protected abstract void d(f.a<?> aVar) throws RemoteException;

    @Override // com.google.android.gms.common.api.internal.ae
    public void a(Status status) {
        this.f4974b.b(new com.google.android.gms.common.api.b(status));
    }

    @Override // com.google.android.gms.common.api.internal.ae
    public void a(Exception exc) {
        this.f4974b.b(exc);
    }

    @Override // com.google.android.gms.common.api.internal.ae
    public final void c(f.a<?> aVar) throws DeadObjectException {
        try {
            d(aVar);
        } catch (DeadObjectException e) {
            a(ae.b(e));
            throw e;
        } catch (RemoteException e2) {
            a(ae.b(e2));
        } catch (RuntimeException e3) {
            a(e3);
        }
    }
}
