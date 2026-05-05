package com.google.android.libraries.places.api.net;

import com.google.android.gms.j.l;

/* JADX INFO: loaded from: classes.dex */
public interface PlacesClient {
    l<FetchPhotoResponse> fetchPhoto(FetchPhotoRequest fetchPhotoRequest);

    l<FetchPlaceResponse> fetchPlace(FetchPlaceRequest fetchPlaceRequest);

    l<FindAutocompletePredictionsResponse> findAutocompletePredictions(FindAutocompletePredictionsRequest findAutocompletePredictionsRequest);

    l<FindCurrentPlaceResponse> findCurrentPlace(FindCurrentPlaceRequest findCurrentPlaceRequest);
}
