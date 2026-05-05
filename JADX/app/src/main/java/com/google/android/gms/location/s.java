package com.google.android.gms.location;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
final class s extends com.google.android.gms.f.h.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ com.google.android.gms.j.m f7502a;

    s(b bVar, com.google.android.gms.j.m mVar) {
        this.f7502a = mVar;
    }

    @Override // com.google.android.gms.f.h.e
    public final void a(com.google.android.gms.f.h.b bVar) throws RemoteException {
        Status statusA = bVar.a();
        if (statusA == null) {
            this.f7502a.b((Exception) new com.google.android.gms.common.api.b(new Status(8, "Got null status from location service")));
        } else if (statusA.f() == 0) {
            this.f7502a.a(true);
        } else {
            this.f7502a.b((Exception) com.google.android.gms.common.internal.b.a(statusA));
        }
    }
}
