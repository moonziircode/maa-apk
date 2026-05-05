package com.google.android.libraries.places.internal;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public final class zzbe implements zzao<zzbc> {
    private Bitmap zza;

    @Override // com.google.android.libraries.places.internal.zzao
    public final zzao<zzbc> zza(Bitmap bitmap) {
        this.zza = bitmap;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzao
    public final /* synthetic */ zzaj zza() {
        zzgg.zzb(this.zza != null, "Photo must be set to non-null value.");
        return new zzbc(this.zza);
    }
}
