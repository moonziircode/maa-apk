package com.google.android.libraries.places.api.model;

import com.google.android.libraries.places.api.model.Period;

/* JADX INFO: loaded from: classes.dex */
final class zzm extends Period.Builder {
    private TimeOfWeek zza;
    private TimeOfWeek zzb;

    zzm() {
    }

    @Override // com.google.android.libraries.places.api.model.Period.Builder
    public final Period.Builder setOpen(TimeOfWeek timeOfWeek) {
        this.zza = timeOfWeek;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Period.Builder
    public final Period.Builder setClose(TimeOfWeek timeOfWeek) {
        this.zzb = timeOfWeek;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Period.Builder
    public final Period build() {
        return new zzal(this.zza, this.zzb);
    }
}
