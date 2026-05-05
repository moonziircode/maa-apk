package com.google.android.libraries.places.internal;

import android.database.DataSetObserver;

/* JADX INFO: loaded from: classes.dex */
final class zzer extends DataSetObserver {
    private final /* synthetic */ zzes zza;

    zzer(zzes zzesVar) {
        this.zza = zzesVar;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        try {
            zzes zzesVar = this.zza;
            zzesVar.zzc = zzesVar.zzd;
            zzes zzesVar2 = this.zza;
            zzesVar2.zzd = zzesVar2.zza.getCount();
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        zzes zzesVar = this.zza;
        zzesVar.zzc = zzesVar.zzd = 0;
    }
}
