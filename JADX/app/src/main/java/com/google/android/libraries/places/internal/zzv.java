package com.google.android.libraries.places.internal;

import android.location.Location;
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
public interface zzv {
    l<FetchPhotoResponse> zza(FetchPhotoRequest fetchPhotoRequest);

    l<FetchPlaceResponse> zza(FetchPlaceRequest fetchPlaceRequest);

    l<FindAutocompletePredictionsResponse> zza(FindAutocompletePredictionsRequest findAutocompletePredictionsRequest);

    l<FindCurrentPlaceResponse> zza(FindCurrentPlaceRequest findCurrentPlaceRequest, Location location, zzgv<zzq> zzgvVar);
}
