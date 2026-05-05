package com.google.android.libraries.places.internal;

import com.google.android.gms.j.l;
import com.google.android.libraries.places.api.net.FetchPhotoRequest;
import com.google.android.libraries.places.api.net.FetchPhotoResponse;
import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import com.google.android.libraries.places.api.net.FetchPlaceResponse;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse;
import com.google.android.libraries.places.api.net.FindCurrentPlaceRequest;
import com.google.android.libraries.places.api.net.FindCurrentPlaceResponse;

/* JADX INFO: loaded from: classes.dex */
public interface zzcp {
    void zza(l<FindAutocompletePredictionsResponse> lVar, long j, long j2);

    void zza(FetchPhotoRequest fetchPhotoRequest);

    void zza(FetchPlaceRequest fetchPlaceRequest);

    void zza(FindAutocompletePredictionsRequest findAutocompletePredictionsRequest);

    void zza(FindCurrentPlaceRequest findCurrentPlaceRequest, l<FindCurrentPlaceResponse> lVar, long j, long j2);

    void zzb(l<FetchPlaceResponse> lVar, long j, long j2);

    void zzc(l<FindCurrentPlaceResponse> lVar, long j, long j2);

    void zzd(l<FetchPhotoResponse> lVar, long j, long j2);
}
