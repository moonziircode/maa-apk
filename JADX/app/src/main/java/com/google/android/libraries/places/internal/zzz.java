package com.google.android.libraries.places.internal;

import com.a.a.a.l;
import com.google.android.gms.j.i;

/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class zzz implements i {
    private final l zza;

    private zzz(l lVar) {
        this.zza = lVar;
    }

    static i zza(l lVar) {
        return new zzz(lVar);
    }

    @Override // com.google.android.gms.j.i
    public final void onCanceled() {
        this.zza.cancel();
    }
}
