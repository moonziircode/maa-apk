package com.google.android.libraries.places.internal;

import com.google.android.gms.c.a;
import com.google.android.libraries.places.internal.zzmm;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;

/* JADX INFO: loaded from: classes.dex */
public final class zzez implements zzfn {
    private final a zza;
    private final zzdb zzb;

    zzez(a aVar, zzdb zzdbVar) {
        this.zza = aVar;
        this.zzb = zzdbVar;
    }

    @Override // com.google.android.libraries.places.internal.zzfn
    public final void zza(zzfm zzfmVar) {
        zzmm.zzp.zzc zzcVarZzh = zzmm.zzp.zza().zza(zzfmVar.zzc()).zzb(zzfmVar.zzd()).zzc(zzfmVar.zze()).zza(zzfmVar.zzf()).zzb(zzfmVar.zzg()).zzc(zzfmVar.zzh()).zzd(zzfmVar.zzi()).zze(zzfmVar.zzj().length()).zzf(zzfmVar.zzk()).zzg(zzfmVar.zzl()).zzd(zzfmVar.zzm()).zzh(zzfmVar.zzn());
        if (zzfmVar.zza() == zzdf.FRAGMENT) {
            zzcVarZzh.zza(zzmm.zzp.zzd.ANDROID_AUTOCOMPLETE_FRAGMENT);
        } else if (zzfmVar.zza() == zzdf.INTENT) {
            zzcVarZzh.zza(zzmm.zzp.zzd.ANDROID_AUTOCOMPLETE_MANUAL_LAUNCHER);
        } else {
            zzcVarZzh.zza(zzmm.zzp.zzd.UNKNOWN_ORIGIN);
        }
        if (zzfmVar.zzb() == AutocompleteActivityMode.FULLSCREEN) {
            zzcVarZzh.zza(zzmm.zzp.zza.FULLSCREEN);
        } else if (zzfmVar.zzb() == AutocompleteActivityMode.OVERLAY) {
            zzcVarZzh.zza(zzmm.zzp.zza.OVERLAY);
        }
        this.zza.a(zzda.zza((zzmm.zzs) ((zzrb) zzda.zza(this.zzb).zza(zzmm.zzs.zzc.AUTOCOMPLETE_WIDGET_SESSION).zza((zzmm.zzp) ((zzrb) zzcVarZzh.zzf())).zzf())).zzd()).a();
    }
}
