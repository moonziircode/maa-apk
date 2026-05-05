package com.google.android.libraries.places.internal;

import com.a.a.a.k;
import com.google.android.gms.j.i;

/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class zzaf implements i {
    private final k zza;

    private zzaf(k kVar) {
        this.zza = kVar;
    }

    static i zza(k kVar) {
        return new zzaf(kVar);
    }

    @Override // com.google.android.gms.j.i
    public final void onCanceled() {
        this.zza.cancel();
    }
}
