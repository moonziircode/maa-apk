package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.internal.zzdb;
import com.karumi.dexter.BuildConfig;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzcx extends zzdb.zza {
    private String zza;
    private Integer zzb;
    private zzdb.zzb zzc;

    zzcx() {
    }

    @Override // com.google.android.libraries.places.internal.zzdb.zza
    final zzdb.zza zza(String str) {
        Objects.requireNonNull(str, "Null packageName");
        this.zza = str;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzdb.zza
    final zzdb.zza zza(int i) {
        this.zzb = Integer.valueOf(i);
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzdb.zza
    public final zzdb.zza zza(zzdb.zzb zzbVar) {
        Objects.requireNonNull(zzbVar, "Null requestSource");
        this.zzc = zzbVar;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzdb.zza
    final zzdb zza() {
        String str = this.zza;
        String strConcat = BuildConfig.FLAVOR;
        if (str == null) {
            strConcat = BuildConfig.FLAVOR.concat(" packageName");
        }
        if (this.zzb == null) {
            strConcat = String.valueOf(strConcat).concat(" versionCode");
        }
        if (this.zzc == null) {
            strConcat = String.valueOf(strConcat).concat(" requestSource");
        }
        if (!strConcat.isEmpty()) {
            String strValueOf = String.valueOf(strConcat);
            throw new IllegalStateException(strValueOf.length() != 0 ? "Missing required properties:".concat(strValueOf) : new String("Missing required properties:"));
        }
        return new zzcv(this.zza, this.zzb.intValue(), this.zzc);
    }
}
