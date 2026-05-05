package com.google.android.libraries.places.internal;

import android.os.Bundle;
import androidx.appcompat.app.d;
import com.google.android.libraries.places.api.Places;
import com.google.android.libraries.places.api.net.PlacesClient;
import com.google.android.libraries.places.internal.zzdb;

/* JADX INFO: loaded from: classes.dex */
public final class zzfi implements zzfg {
    private final d zza;
    private final Bundle zzb;

    private zzfi(d dVar, Bundle bundle) {
        this.zza = dVar;
        this.zzb = bundle;
    }

    private final zzdb zzb() {
        return (zzdb) zzun.zza(zzdb.zza(this.zza).zza(zzdb.zzb.AUTOCOMPLETE_WIDGET).zzb(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // com.google.android.libraries.places.internal.zzfg
    public final zzdj zza() {
        d dVar = this.zza;
        return new zzdn(dVar, this.zzb, zzet.zza(zzen.zza(dVar, (PlacesClient) zzun.zza(Places.zza(dVar, zzb()), "Cannot return null from a non-@Nullable @Provides method"), (zzeq) zzun.zza(zzeq.zza(this.zza.getIntent()), "Cannot return null from a non-@Nullable @Provides method"))), zzfc.zza(zzct.zza(zzcw.zza(this.zza)), zzb()), zza.zza());
    }
}
