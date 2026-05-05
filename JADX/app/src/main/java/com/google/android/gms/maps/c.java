package com.google.android.gms.maps;

import android.os.RemoteException;
import com.google.android.gms.common.internal.q;
import com.google.android.gms.maps.a.u;
import com.google.android.gms.maps.a.z;
import com.google.android.gms.maps.model.CameraPosition;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.maps.a.b f7523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j f7524b;

    public interface a {
        void a();

        void b();
    }

    @Deprecated
    public interface b {
        void a(CameraPosition cameraPosition);
    }

    public c(com.google.android.gms.maps.a.b bVar) {
        this.f7523a = (com.google.android.gms.maps.a.b) q.a(bVar);
    }

    /* JADX INFO: renamed from: com.google.android.gms.maps.c$c, reason: collision with other inner class name */
    private static final class BinderC0145c extends u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f7525a;

        BinderC0145c(a aVar) {
            this.f7525a = aVar;
        }

        @Override // com.google.android.gms.maps.a.t
        public final void a() {
            this.f7525a.a();
        }

        @Override // com.google.android.gms.maps.a.t
        public final void b() {
            this.f7525a.b();
        }
    }

    public final CameraPosition a() {
        try {
            return this.f7523a.a();
        } catch (RemoteException e) {
            throw new com.google.android.gms.maps.model.e(e);
        }
    }

    public final void a(com.google.android.gms.maps.a aVar, int i, a aVar2) {
        try {
            this.f7523a.a(aVar.a(), i, aVar2 == null ? null : new BinderC0145c(aVar2));
        } catch (RemoteException e) {
            throw new com.google.android.gms.maps.model.e(e);
        }
    }

    public final com.google.android.gms.maps.model.c a(com.google.android.gms.maps.model.d dVar) {
        try {
            com.google.android.gms.f.i.h hVarA = this.f7523a.a(dVar);
            if (hVarA != null) {
                return new com.google.android.gms.maps.model.c(hVarA);
            }
            return null;
        } catch (RemoteException e) {
            throw new com.google.android.gms.maps.model.e(e);
        }
    }

    public final boolean b() {
        try {
            return this.f7523a.b();
        } catch (RemoteException e) {
            throw new com.google.android.gms.maps.model.e(e);
        }
    }

    public final j c() {
        try {
            if (this.f7524b == null) {
                this.f7524b = new j(this.f7523a.c());
            }
            return this.f7524b;
        } catch (RemoteException e) {
            throw new com.google.android.gms.maps.model.e(e);
        }
    }

    @Deprecated
    public final void a(b bVar) {
        try {
            if (bVar == null) {
                this.f7523a.a((z) null);
            } else {
                this.f7523a.a(new o(this, bVar));
            }
        } catch (RemoteException e) {
            throw new com.google.android.gms.maps.model.e(e);
        }
    }
}
