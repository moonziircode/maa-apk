package com.google.android.libraries.places.internal;

import android.location.Location;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.b;
import com.google.android.gms.j.c;
import com.google.android.gms.j.l;
import com.google.android.gms.j.o;
import com.google.android.libraries.places.api.net.FetchPhotoRequest;
import com.google.android.libraries.places.api.net.FetchPhotoResponse;
import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import com.google.android.libraries.places.api.net.FetchPlaceResponse;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse;
import com.google.android.libraries.places.api.net.FindCurrentPlaceRequest;
import com.google.android.libraries.places.api.net.FindCurrentPlaceResponse;
import com.google.android.libraries.places.api.net.PlacesStatusCodes;

/* JADX INFO: loaded from: classes.dex */
public final class zzbo implements zzv {
    private final zzcr zza;
    private final zzcu zzb;
    private final zzy zzc;
    private final zzae zzd;
    private final zzcp zze;
    private final zzb zzf;

    zzbo(zzcr zzcrVar, zzcu zzcuVar, zzy zzyVar, zzae zzaeVar, zzcp zzcpVar, zzb zzbVar) {
        this.zza = zzcrVar;
        this.zzb = zzcuVar;
        this.zzc = zzyVar;
        this.zzd = zzaeVar;
        this.zze = zzcpVar;
        this.zzf = zzbVar;
    }

    @Override // com.google.android.libraries.places.internal.zzv
    public final l<FindAutocompletePredictionsResponse> zza(FindAutocompletePredictionsRequest findAutocompletePredictionsRequest) {
        String query = findAutocompletePredictionsRequest.getQuery();
        if (query == null || TextUtils.isEmpty(query.trim())) {
            return o.a(FindAutocompletePredictionsResponse.newInstance(zzgv.zza()));
        }
        zzbf zzbfVar = new zzbf(findAutocompletePredictionsRequest, this.zza.zzc(), this.zza.zzb(), this.zza.zzd(), this.zzb);
        final long jZza = this.zzf.zza();
        return this.zzc.zza(zzbfVar, zzbi.class).a(zzbn.zza).a(new c(this, jZza) { // from class: com.google.android.libraries.places.internal.zzbq
            private final zzbo zza;
            private final long zzb;

            {
                this.zza = this;
                this.zzb = jZza;
            }

            @Override // com.google.android.gms.j.c
            public final Object then(l lVar) {
                return this.zza.zzd(this.zzb, lVar);
            }
        });
    }

    @Override // com.google.android.libraries.places.internal.zzv
    public final l<FetchPhotoResponse> zza(FetchPhotoRequest fetchPhotoRequest) {
        Integer maxWidth = fetchPhotoRequest.getMaxWidth();
        Integer maxHeight = fetchPhotoRequest.getMaxHeight();
        if (maxWidth == null && maxHeight == null) {
            return o.a((Exception) new b(new Status(PlacesStatusCodes.INVALID_REQUEST, "Must include max width or max height in request.")));
        }
        if (maxWidth != null && maxWidth.intValue() <= 0) {
            return o.a((Exception) new b(new Status(PlacesStatusCodes.INVALID_REQUEST, String.format("Max Width must not be < 1, but was: %d.", maxWidth))));
        }
        if (maxHeight != null && maxHeight.intValue() <= 0) {
            return o.a((Exception) new b(new Status(PlacesStatusCodes.INVALID_REQUEST, String.format("Max Height must not be < 1, but was: %d.", maxHeight))));
        }
        zzba zzbaVar = new zzba(fetchPhotoRequest, this.zza.zzb(), this.zza.zzd(), this.zzb);
        final long jZza = this.zzf.zza();
        return this.zzd.zza(zzbaVar, new zzbe()).a(zzbp.zza).a(new c(this, jZza) { // from class: com.google.android.libraries.places.internal.zzbs
            private final zzbo zza;
            private final long zzb;

            {
                this.zza = this;
                this.zzb = jZza;
            }

            @Override // com.google.android.gms.j.c
            public final Object then(l lVar) {
                return this.zza.zzc(this.zzb, lVar);
            }
        });
    }

    @Override // com.google.android.libraries.places.internal.zzv
    public final l<FetchPlaceResponse> zza(FetchPlaceRequest fetchPlaceRequest) {
        if (TextUtils.isEmpty(fetchPlaceRequest.getPlaceId())) {
            return o.a((Exception) new b(new Status(PlacesStatusCodes.INVALID_REQUEST, "Place ID must not be empty.")));
        }
        if (fetchPlaceRequest.getPlaceFields().isEmpty()) {
            return o.a((Exception) new b(new Status(PlacesStatusCodes.INVALID_REQUEST, "Place Fields must not be empty.")));
        }
        zzbd zzbdVar = new zzbd(fetchPlaceRequest, this.zza.zzc(), this.zza.zzb(), this.zza.zzd(), this.zzb);
        final long jZza = this.zzf.zza();
        return this.zzc.zza(zzbdVar, zzbg.class).a(zzbr.zza).a(new c(this, jZza) { // from class: com.google.android.libraries.places.internal.zzbu
            private final zzbo zza;
            private final long zzb;

            {
                this.zza = this;
                this.zzb = jZza;
            }

            @Override // com.google.android.gms.j.c
            public final Object then(l lVar) {
                return this.zza.zzb(this.zzb, lVar);
            }
        });
    }

    @Override // com.google.android.libraries.places.internal.zzv
    public final l<FindCurrentPlaceResponse> zza(FindCurrentPlaceRequest findCurrentPlaceRequest, Location location, zzgv<zzq> zzgvVar) {
        if (findCurrentPlaceRequest.getPlaceFields().isEmpty()) {
            return o.a((Exception) new b(new Status(PlacesStatusCodes.INVALID_REQUEST, "Place Fields must not be empty.")));
        }
        zzbh zzbhVar = new zzbh(findCurrentPlaceRequest, location, zzgvVar, this.zza.zzc(), this.zza.zzb(), this.zza.zzd(), this.zzb);
        final long jZza = this.zzf.zza();
        return this.zzc.zza(zzbhVar, zzbk.class).a(zzbt.zza).a(new c(this, jZza) { // from class: com.google.android.libraries.places.internal.zzbw
            private final zzbo zza;
            private final long zzb;

            {
                this.zza = this;
                this.zzb = jZza;
            }

            @Override // com.google.android.gms.j.c
            public final Object then(l lVar) {
                return this.zza.zza(this.zzb, lVar);
            }
        });
    }

    final /* synthetic */ FindCurrentPlaceResponse zza(long j, l lVar) throws Exception {
        this.zze.zzc(lVar, j, this.zzf.zza());
        return (FindCurrentPlaceResponse) lVar.d();
    }

    final /* synthetic */ FetchPlaceResponse zzb(long j, l lVar) throws Exception {
        this.zze.zzb(lVar, j, this.zzf.zza());
        return (FetchPlaceResponse) lVar.d();
    }

    final /* synthetic */ FetchPhotoResponse zzc(long j, l lVar) throws Exception {
        this.zze.zzd(lVar, j, this.zzf.zza());
        return (FetchPhotoResponse) lVar.d();
    }

    final /* synthetic */ FindAutocompletePredictionsResponse zzd(long j, l lVar) throws Exception {
        this.zze.zza(lVar, j, this.zzf.zza());
        return (FindAutocompletePredictionsResponse) lVar.d();
    }
}
