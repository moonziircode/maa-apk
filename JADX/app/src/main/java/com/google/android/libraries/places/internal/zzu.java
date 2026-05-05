package com.google.android.libraries.places.internal;

import com.google.android.gms.c.a;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.b;
import com.google.android.gms.j.l;
import com.google.android.libraries.places.api.net.FetchPhotoRequest;
import com.google.android.libraries.places.api.net.FetchPhotoResponse;
import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import com.google.android.libraries.places.api.net.FetchPlaceResponse;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse;
import com.google.android.libraries.places.api.net.FindCurrentPlaceRequest;
import com.google.android.libraries.places.api.net.FindCurrentPlaceResponse;
import com.google.android.libraries.places.internal.zzmm;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class zzu implements zzcp {
    private final a zza;
    private final zzdb zzb;
    private final zzdd zzc;

    zzu(a aVar, zzdb zzdbVar, zzdd zzddVar) {
        this.zza = aVar;
        this.zzb = zzdbVar;
        this.zzc = zzddVar;
    }

    @Override // com.google.android.libraries.places.internal.zzcp
    public final void zza(FindAutocompletePredictionsRequest findAutocompletePredictionsRequest) {
        zzmm.zzk.zza zzaVarZza = zzmm.zzk.zza();
        if (findAutocompletePredictionsRequest.getTypeFilter() != null) {
            zzaVarZza.zza(zzcc.zza(findAutocompletePredictionsRequest.getTypeFilter()));
        }
        zzmm.zzk zzkVar = (zzmm.zzk) ((zzrb) zzaVarZza.zzf());
        zzmm.zzo.zza zzaVarZza2 = zzmm.zzo.zza();
        if (zzkVar != null) {
            zzaVarZza2.zza(zzkVar);
        }
        zzmm.zzs.zza zzaVarZza3 = zzda.zza(this.zzb).zza(zzmm.zzs.zzc.PLACES_QUERY).zza((zzmm.zzah) ((zzrb) zza().zza(zzmm.zzah.zza.AUTOCOMPLETE).zza((zzmm.zzo) ((zzrb) zzaVarZza2.zzf())).zzf()));
        if (findAutocompletePredictionsRequest.getSessionToken() != null) {
            zzaVarZza3.zza(findAutocompletePredictionsRequest.getSessionToken().toString());
        }
        zza((zzmm.zzs) ((zzrb) zzaVarZza3.zzf()));
    }

    @Override // com.google.android.libraries.places.internal.zzcp
    public final void zza(l<FindAutocompletePredictionsResponse> lVar, long j, long j2) {
        zza((zzmm.zzi) ((zzrb) zzmm.zzi.zza().zza(zzmm.zzi.zzd.GET_AUTOCOMPLETE_PREDICTIONS).zza((zzmm.zzd) ((zzrb) zzmm.zzd.zza().zza(lVar.b() ? lVar.d().getAutocompletePredictions().size() : 0).zzf())).zza(zza(lVar)).zza((int) (j2 - j)).zzf()));
    }

    @Override // com.google.android.libraries.places.internal.zzcp
    public final void zza(FetchPlaceRequest fetchPlaceRequest) {
        zzmm.zzs.zza zzaVarZza = zzda.zza(this.zzb).zza(zzmm.zzs.zzc.PLACES_QUERY).zza((zzmm.zzah) ((zzrb) zza().zza(zzmm.zzah.zza.BY_ID).zza((zzmm.zzv) ((zzrb) zzmm.zzv.zza().zza(1).zza((zzmm.zzaf) ((zzrb) zzmm.zzaf.zza().zza(zzcd.zza(fetchPlaceRequest.getPlaceFields())).zzf())).zzf())).zzf()));
        if (fetchPlaceRequest.getSessionToken() != null) {
            zzaVarZza.zza(fetchPlaceRequest.getSessionToken().toString());
        }
        zza((zzmm.zzs) ((zzrb) zzaVarZza.zzf()));
    }

    @Override // com.google.android.libraries.places.internal.zzcp
    public final void zzb(l<FetchPlaceResponse> lVar, long j, long j2) {
        zza((zzmm.zzi) ((zzrb) zzmm.zzi.zza().zza(zzmm.zzi.zzd.GET_PLACE_BY_ID).zza((zzmm.zzf) ((zzrb) zzmm.zzf.zza().zza(1).zzb(lVar.b() ? 1 : 0).zzf())).zza(zza(lVar)).zza((int) (j2 - j)).zzf()));
    }

    @Override // com.google.android.libraries.places.internal.zzcp
    public final void zza(FindCurrentPlaceRequest findCurrentPlaceRequest, l<FindCurrentPlaceResponse> lVar, long j, long j2) {
        zzmm.zzy.zza zzaVar;
        if (lVar.b()) {
            zzaVar = zzmm.zzy.zza.NEARBY_SEARCH;
        } else {
            zzaVar = zzmm.zzy.zza.NO_RESULT;
        }
        zza((zzmm.zzs) ((zzrb) zzda.zza(this.zzb).zza(zzmm.zzs.zzc.GET_CURRENT_PLACE).zza((zzmm.zzy) ((zzrb) zzmm.zzy.zza().zza((zzmm.zzaf) ((zzrb) zzmm.zzaf.zza().zza(zzcd.zza(findCurrentPlaceRequest.getPlaceFields())).zzf())).zza((int) (j2 - j)).zza(zzaVar).zzf())).zzf()));
    }

    @Override // com.google.android.libraries.places.internal.zzcp
    public final void zzc(l<FindCurrentPlaceResponse> lVar, long j, long j2) {
        zza((zzmm.zzi) ((zzrb) zzmm.zzi.zza().zza(zzmm.zzi.zzd.ESTIMATE_PLACES_BY_LOCATION).zza((zzmm.zzb) ((zzrb) zzmm.zzb.zza().zza(lVar.b() ? lVar.d().getPlaceLikelihoods().size() : 0).zzf())).zza(zza(lVar)).zza((int) (j2 - j)).zzf()));
    }

    @Override // com.google.android.libraries.places.internal.zzcp
    public final void zza(FetchPhotoRequest fetchPhotoRequest) {
        zza((zzmm.zzs) ((zzrb) zzda.zza(this.zzb).zza(zzmm.zzs.zzc.PLACE_PHOTO_QUERY).zza((zzmm.zzae) ((zzrb) zzmm.zzae.zza().zza(zzmm.zzae.zza.PHOTO_IMAGE).zzf())).zzf()));
    }

    @Override // com.google.android.libraries.places.internal.zzcp
    public final void zzd(l<FetchPhotoResponse> lVar, long j, long j2) {
        zza((zzmm.zzi) ((zzrb) zzmm.zzi.zza().zza(zzmm.zzi.zzd.GET_PHOTO).zza(zza(lVar)).zza((int) (j2 - j)).zzf()));
    }

    private final zzmm.zzah.zzb zza() {
        Locale localeZzc = this.zzc.zzc();
        Locale locale = Locale.getDefault();
        zzmm.zzah.zzb zzbVarZza = zzmm.zzah.zza().zza(localeZzc.toString());
        if (!localeZzc.equals(locale)) {
            zzbVarZza.zzb(locale.toString());
        }
        return zzbVarZza;
    }

    private final void zza(zzmm.zzi zziVar) {
        zza((zzmm.zzs) ((zzrb) zzda.zza(this.zzb).zza(zzmm.zzs.zzc.NETWORK_REQUEST_EVENT).zza(zziVar).zzf()));
    }

    private final void zza(zzmm.zzs zzsVar) {
        this.zza.a(zzda.zza(zzsVar).zzd()).a();
    }

    private static <ResponseT> zzmm.zzi.zzf zza(l<ResponseT> lVar) {
        b bVar;
        if (lVar.b()) {
            return zzmm.zzi.zzf.SUCCESS;
        }
        Exception excE = lVar.e();
        if (excE instanceof b) {
            bVar = (b) excE;
        } else {
            bVar = new b(new Status(13, excE.getMessage()));
        }
        int iA = bVar.a();
        if (iA == 7) {
            return zzmm.zzi.zzf.NETWORK_ERROR;
        }
        if (iA == 15) {
            return zzmm.zzi.zzf.TIMEOUT;
        }
        return zzmm.zzi.zzf.INVALID;
    }
}
