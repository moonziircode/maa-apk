package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.f;

/* JADX INFO: loaded from: classes.dex */
public final class an<ResultT> extends s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o<a.b, ResultT> f4975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.j.m<ResultT> f4976c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m f4977d;

    public an(int i, o<a.b, ResultT> oVar, com.google.android.gms.j.m<ResultT> mVar, m mVar2) {
        super(i);
        this.f4976c = mVar;
        this.f4975b = oVar;
        this.f4977d = mVar2;
        if (i == 2 && oVar.b()) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // com.google.android.gms.common.api.internal.ae
    public final void c(f.a<?> aVar) throws DeadObjectException {
        try {
            this.f4975b.a(aVar.b(), this.f4976c);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(ae.b(e2));
        } catch (RuntimeException e3) {
            a(e3);
        }
    }

    @Override // com.google.android.gms.common.api.internal.ae
    public final void a(Status status) {
        this.f4976c.b(this.f4977d.a(status));
    }

    @Override // com.google.android.gms.common.api.internal.ae
    public final void a(Exception exc) {
        this.f4976c.b(exc);
    }

    @Override // com.google.android.gms.common.api.internal.ae
    public final void a(ay ayVar, boolean z) {
        ayVar.a(this.f4976c, z);
    }

    @Override // com.google.android.gms.common.api.internal.s
    public final com.google.android.gms.common.d[] a(f.a<?> aVar) {
        return this.f4975b.a();
    }

    @Override // com.google.android.gms.common.api.internal.s
    public final boolean b(f.a<?> aVar) {
        return this.f4975b.b();
    }
}
