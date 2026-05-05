package com.google.android.libraries.places.internal;

import android.os.Bundle;
import androidx.appcompat.app.d;

/* JADX INFO: loaded from: classes.dex */
final class zzfk implements zzff {
    private d zza;
    private Bundle zzb;

    private zzfk() {
    }

    @Override // com.google.android.libraries.places.internal.zzff
    public final zzfg zza() {
        zzun.zza(this.zza, (Class<d>) d.class);
        return new zzfi(this.zza, this.zzb);
    }

    @Override // com.google.android.libraries.places.internal.zzff
    public final /* synthetic */ zzff zza(Bundle bundle) {
        this.zzb = bundle;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzff
    public final /* synthetic */ zzff zza(d dVar) {
        this.zza = (d) zzun.zza(dVar);
        return this;
    }
}
