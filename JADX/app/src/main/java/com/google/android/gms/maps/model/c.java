package com.google.android.gms.maps.model;

import android.os.RemoteException;
import com.google.android.gms.common.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.f.i.h f7559a;

    public c(com.google.android.gms.f.i.h hVar) {
        this.f7559a = (com.google.android.gms.f.i.h) q.a(hVar);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        try {
            return this.f7559a.a(((c) obj).f7559a);
        } catch (RemoteException e) {
            throw new e(e);
        }
    }

    public final int hashCode() {
        try {
            return this.f7559a.m_();
        } catch (RemoteException e) {
            throw new e(e);
        }
    }
}
