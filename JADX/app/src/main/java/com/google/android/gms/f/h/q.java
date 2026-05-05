package com.google.android.gms.f.h;

import android.content.Context;
import android.location.Location;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.f;
import com.google.android.gms.common.api.internal.i;

/* JADX INFO: loaded from: classes.dex */
public final class q extends ab {
    private final j f;

    public q(Context context, Looper looper, f.a aVar, f.b bVar, String str, com.google.android.gms.common.internal.e eVar) {
        super(context, looper, aVar, bVar, str, eVar);
        this.f = new j(context, this.e);
    }

    public final Location B() throws RemoteException {
        return this.f.a();
    }

    @Override // com.google.android.gms.common.internal.c, com.google.android.gms.common.api.a.f
    public final void a() {
        synchronized (this.f) {
            if (b()) {
                try {
                    this.f.b();
                    this.f.c();
                } catch (Exception e) {
                    Log.e("LocationClientImpl", "Client disconnected before listeners could be cleaned up", e);
                }
                super.a();
            } else {
                super.a();
            }
        }
    }

    public final void a(i.a<com.google.android.gms.location.d> aVar, e eVar) throws RemoteException {
        this.f.a(aVar, eVar);
    }

    public final void a(s sVar, com.google.android.gms.common.api.internal.i<com.google.android.gms.location.d> iVar, e eVar) throws RemoteException {
        synchronized (this.f) {
            this.f.a(sVar, iVar, eVar);
        }
    }
}
