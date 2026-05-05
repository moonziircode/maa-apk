package com.google.android.gms.f.h;

import android.os.DeadObjectException;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
final class ac implements w<h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ ab f5777a;

    ac(ab abVar) {
        this.f5777a = abVar;
    }

    @Override // com.google.android.gms.f.h.w
    public final /* synthetic */ IInterface a() throws DeadObjectException {
        return (h) this.f5777a.v();
    }

    @Override // com.google.android.gms.f.h.w
    public final void b() {
        this.f5777a.t();
    }
}
