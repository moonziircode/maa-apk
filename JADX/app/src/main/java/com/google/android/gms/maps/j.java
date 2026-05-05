package com.google.android.gms.maps;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.maps.a.f f7539a;

    j(com.google.android.gms.maps.a.f fVar) {
        this.f7539a = fVar;
    }

    public final void a(boolean z) {
        try {
            this.f7539a.a(z);
        } catch (RemoteException e) {
            throw new com.google.android.gms.maps.model.e(e);
        }
    }
}
