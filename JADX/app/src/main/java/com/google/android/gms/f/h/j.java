package com.google.android.gms.f.h;

import android.content.ContentProviderClient;
import android.content.Context;
import android.location.Location;
import android.os.RemoteException;
import com.google.android.gms.common.api.internal.i;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w<h> f5788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f5789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ContentProviderClient f5790c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f5791d = false;
    private final Map<i.a<com.google.android.gms.location.e>, o> e = new HashMap();
    private final Map<i.a<Object>, n> f = new HashMap();
    private final Map<i.a<com.google.android.gms.location.d>, k> g = new HashMap();

    public j(Context context, w<h> wVar) {
        this.f5789b = context;
        this.f5788a = wVar;
    }

    private final k a(com.google.android.gms.common.api.internal.i<com.google.android.gms.location.d> iVar) {
        k kVar;
        synchronized (this.g) {
            kVar = this.g.get(iVar.b());
            if (kVar == null) {
                kVar = new k(iVar);
            }
            this.g.put(iVar.b(), kVar);
        }
        return kVar;
    }

    public final Location a() throws RemoteException {
        this.f5788a.b();
        return ((h) this.f5788a.a()).a(this.f5789b.getPackageName());
    }

    public final void a(i.a<com.google.android.gms.location.d> aVar, e eVar) throws RemoteException {
        this.f5788a.b();
        com.google.android.gms.common.internal.q.a(aVar, "Invalid null listener key");
        synchronized (this.g) {
            k kVarRemove = this.g.remove(aVar);
            if (kVarRemove != null) {
                kVarRemove.a();
                ((h) this.f5788a.a()).a(u.a(kVarRemove, eVar));
            }
        }
    }

    public final void a(s sVar, com.google.android.gms.common.api.internal.i<com.google.android.gms.location.d> iVar, e eVar) throws RemoteException {
        this.f5788a.b();
        ((h) this.f5788a.a()).a(new u(1, sVar, null, null, a(iVar).asBinder(), eVar != null ? eVar.asBinder() : null));
    }

    public final void a(boolean z) throws RemoteException {
        this.f5788a.b();
        ((h) this.f5788a.a()).a(z);
        this.f5791d = z;
    }

    public final void b() throws RemoteException {
        synchronized (this.e) {
            for (o oVar : this.e.values()) {
                if (oVar != null) {
                    ((h) this.f5788a.a()).a(u.a(oVar, (e) null));
                }
            }
            this.e.clear();
        }
        synchronized (this.g) {
            for (k kVar : this.g.values()) {
                if (kVar != null) {
                    ((h) this.f5788a.a()).a(u.a(kVar, (e) null));
                }
            }
            this.g.clear();
        }
        synchronized (this.f) {
            for (n nVar : this.f.values()) {
                if (nVar != null) {
                    ((h) this.f5788a.a()).a(new af(2, null, nVar.asBinder(), null));
                }
            }
            this.f.clear();
        }
    }

    public final void c() throws RemoteException {
        if (this.f5791d) {
            a(false);
        }
    }
}
