package com.google.android.libraries.places.internal;

import android.location.Location;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.b;
import com.google.android.gms.j.c;
import com.google.android.gms.j.k;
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
import com.google.android.libraries.places.api.net.PlacesClient;

/* JADX INFO: loaded from: classes.dex */
public final class zzan implements PlacesClient {
    private final zzv zza;
    private final zzk zzb;
    private final zzs zzc;
    private final zzcp zzd;
    private final zzb zze;

    zzan(zzv zzvVar, zzk zzkVar, zzs zzsVar, zzcp zzcpVar, zzb zzbVar) {
        this.zza = zzvVar;
        this.zzb = zzkVar;
        this.zzc = zzsVar;
        this.zzd = zzcpVar;
        this.zze = zzbVar;
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final l<FindAutocompletePredictionsResponse> findAutocompletePredictions(final FindAutocompletePredictionsRequest findAutocompletePredictionsRequest) {
        try {
            zzgg.zza(findAutocompletePredictionsRequest, "Request must not be null.");
            return this.zza.zza(findAutocompletePredictionsRequest).a(new c(this, findAutocompletePredictionsRequest) { // from class: com.google.android.libraries.places.internal.zzaq
                private final zzan zza;
                private final FindAutocompletePredictionsRequest zzb;

                {
                    this.zza = this;
                    this.zzb = findAutocompletePredictionsRequest;
                }

                @Override // com.google.android.gms.j.c
                public final Object then(l lVar) {
                    return this.zza.zza(this.zzb, lVar);
                }
            }).b(new c(this) { // from class: com.google.android.libraries.places.internal.zzap
                private final zzan zza;

                {
                    this.zza = this;
                }

                @Override // com.google.android.gms.j.c
                public final Object then(l lVar) {
                    return zzan.zzc(lVar);
                }
            });
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final l<FetchPhotoResponse> fetchPhoto(final FetchPhotoRequest fetchPhotoRequest) {
        try {
            zzgg.zza(fetchPhotoRequest, "Request must not be null.");
            return this.zza.zza(fetchPhotoRequest).a(new c(this, fetchPhotoRequest) { // from class: com.google.android.libraries.places.internal.zzas
                private final zzan zza;
                private final FetchPhotoRequest zzb;

                {
                    this.zza = this;
                    this.zzb = fetchPhotoRequest;
                }

                @Override // com.google.android.gms.j.c
                public final Object then(l lVar) {
                    return this.zza.zza(this.zzb, lVar);
                }
            }).b(new c(this) { // from class: com.google.android.libraries.places.internal.zzar
                private final zzan zza;

                {
                    this.zza = this;
                }

                @Override // com.google.android.gms.j.c
                public final Object then(l lVar) {
                    return zzan.zzc(lVar);
                }
            });
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final l<FetchPlaceResponse> fetchPlace(final FetchPlaceRequest fetchPlaceRequest) {
        try {
            zzgg.zza(fetchPlaceRequest, "Request must not be null.");
            return this.zza.zza(fetchPlaceRequest).a(new c(this, fetchPlaceRequest) { // from class: com.google.android.libraries.places.internal.zzau
                private final zzan zza;
                private final FetchPlaceRequest zzb;

                {
                    this.zza = this;
                    this.zzb = fetchPlaceRequest;
                }

                @Override // com.google.android.gms.j.c
                public final Object then(l lVar) {
                    return this.zza.zza(this.zzb, lVar);
                }
            }).b(new c(this) { // from class: com.google.android.libraries.places.internal.zzat
                private final zzan zza;

                {
                    this.zza = this;
                }

                @Override // com.google.android.gms.j.c
                public final Object then(l lVar) {
                    return zzan.zzc(lVar);
                }
            });
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final l<FindCurrentPlaceResponse> findCurrentPlace(final FindCurrentPlaceRequest findCurrentPlaceRequest) {
        try {
            zzgg.zza(findCurrentPlaceRequest, "Request must not be null.");
            final long jZza = this.zze.zza();
            final zzg zzgVarZzb = zzf.zza().zzb();
            return this.zzb.zza(findCurrentPlaceRequest.getCancellationToken()).a(new k(this, findCurrentPlaceRequest) { // from class: com.google.android.libraries.places.internal.zzaw
                private final zzan zza;
                private final FindCurrentPlaceRequest zzb;

                {
                    this.zza = this;
                    this.zzb = findCurrentPlaceRequest;
                }

                @Override // com.google.android.gms.j.k
                public final l then(Object obj) {
                    return this.zza.zza(this.zzb, (Location) obj);
                }
            }).a((c<TContinuationResult, TContinuationResult>) new c(this, findCurrentPlaceRequest, jZza, zzgVarZzb) { // from class: com.google.android.libraries.places.internal.zzav
                private final zzan zza;
                private final FindCurrentPlaceRequest zzb;
                private final long zzc;
                private final zzg zzd;

                {
                    this.zza = this;
                    this.zzb = findCurrentPlaceRequest;
                    this.zzc = jZza;
                    this.zzd = zzgVarZzb;
                }

                @Override // com.google.android.gms.j.c
                public final Object then(l lVar) {
                    return this.zza.zza(this.zzb, this.zzc, this.zzd, lVar);
                }
            }).b(new c(this) { // from class: com.google.android.libraries.places.internal.zzay
                private final zzan zza;

                {
                    this.zza = this;
                }

                @Override // com.google.android.gms.j.c
                public final Object then(l lVar) {
                    return zzan.zzc(lVar);
                }
            });
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <ResponseT> l<ResponseT> zzc(l<ResponseT> lVar) {
        b bVar;
        Exception excE = lVar.e();
        if (excE == null) {
            return lVar;
        }
        if (excE instanceof b) {
            bVar = (b) excE;
        } else {
            bVar = new b(new Status(13, excE.toString()));
        }
        return o.a((Exception) bVar);
    }

    final /* synthetic */ FindCurrentPlaceResponse zza(FindCurrentPlaceRequest findCurrentPlaceRequest, long j, zzg zzgVar, l lVar) throws Exception {
        this.zzd.zza(findCurrentPlaceRequest, lVar, j, this.zze.zza());
        zzf.zza().zza(zzgVar, zzh.zza("FindCurrentPlace", "Duration"));
        zzf.zza().zza(zzh.zza("FindCurrentPlace"));
        zzf.zza().zzb(zzh.zza("FindCurrentPlace", "Battery"));
        return (FindCurrentPlaceResponse) lVar.d();
    }

    final /* synthetic */ l zza(FindCurrentPlaceRequest findCurrentPlaceRequest, Location location) throws Exception {
        return this.zza.zza(findCurrentPlaceRequest, location, this.zzc.zza());
    }

    final /* synthetic */ FetchPlaceResponse zza(FetchPlaceRequest fetchPlaceRequest, l lVar) throws Exception {
        this.zzd.zza(fetchPlaceRequest);
        return (FetchPlaceResponse) lVar.d();
    }

    final /* synthetic */ FetchPhotoResponse zza(FetchPhotoRequest fetchPhotoRequest, l lVar) throws Exception {
        this.zzd.zza(fetchPhotoRequest);
        return (FetchPhotoResponse) lVar.d();
    }

    final /* synthetic */ FindAutocompletePredictionsResponse zza(FindAutocompletePredictionsRequest findAutocompletePredictionsRequest, l lVar) throws Exception {
        this.zzd.zza(findAutocompletePredictionsRequest);
        return (FindAutocompletePredictionsResponse) lVar.d();
    }
}
