package com.google.android.gms.maps;

import android.os.RemoteException;
import com.google.android.gms.maps.SupportMapFragment;

/* JADX INFO: loaded from: classes.dex */
final class m extends com.google.android.gms.maps.a.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ e f7540a;

    m(SupportMapFragment.a aVar, e eVar) {
        this.f7540a = eVar;
    }

    @Override // com.google.android.gms.maps.a.j
    public final void a(com.google.android.gms.maps.a.b bVar) throws RemoteException {
        this.f7540a.a(new c(bVar));
    }
}
