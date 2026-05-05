package com.google.android.libraries.places.internal;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzdb {

    public static abstract class zza {
        abstract zza zza(int i);

        public abstract zza zza(zzb zzbVar);

        abstract zza zza(String str);

        abstract zzdb zza();

        public final zzdb zzb() {
            zzdb zzdbVarZza = zza();
            zzgg.zzb(!zzdbVarZza.zza().isEmpty(), "Package name must not be empty.");
            return zzdbVarZza;
        }
    }

    public enum zzb {
        PROGRAMMATIC_API,
        AUTOCOMPLETE_WIDGET
    }

    public abstract String zza();

    public abstract int zzb();

    public abstract zzb zzc();

    public static zza zza(Context context) {
        zzcu zzcuVar = new zzcu(context);
        return new zzcx().zza(zzcuVar.zzb()).zza(zzcuVar.zzc()).zza(zzb.PROGRAMMATIC_API);
    }
}
