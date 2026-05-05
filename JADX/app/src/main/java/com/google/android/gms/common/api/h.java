package com.google.android.gms.common.api;

/* JADX INFO: loaded from: classes.dex */
public final class h {
    public static g<Status> a(Status status, f fVar) {
        com.google.android.gms.common.internal.q.a(status, "Result must not be null");
        com.google.android.gms.common.api.internal.n nVar = new com.google.android.gms.common.api.internal.n(fVar);
        nVar.b(status);
        return nVar;
    }
}
