package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
final class aj implements com.google.android.gms.j.c<Boolean, Void> {
    aj() {
    }

    @Override // com.google.android.gms.j.c
    public final /* synthetic */ Void then(com.google.android.gms.j.l<Boolean> lVar) throws Exception {
        if (lVar.d().booleanValue()) {
            return null;
        }
        throw new com.google.android.gms.common.api.b(new Status(13, "listener already unregistered"));
    }
}
