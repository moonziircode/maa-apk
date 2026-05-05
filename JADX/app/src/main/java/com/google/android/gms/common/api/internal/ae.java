package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class ae {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4965a;

    public ae(int i) {
        this.f4965a = i;
    }

    public abstract void a(Status status);

    public abstract void a(ay ayVar, boolean z);

    public abstract void a(Exception exc);

    public abstract void c(f.a<?> aVar) throws DeadObjectException;

    /* JADX INFO: Access modifiers changed from: private */
    public static Status b(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage());
    }
}
