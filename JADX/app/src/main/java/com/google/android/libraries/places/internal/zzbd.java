package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class zzbd extends zzbm<Object, FetchPlaceRequest> {
    zzbd(FetchPlaceRequest fetchPlaceRequest, Locale locale, String str, boolean z, zzcu zzcuVar) {
        super(fetchPlaceRequest, locale, str, z, zzcuVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbm
    protected final String zzf() {
        return "details/json";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.places.internal.zzbm
    public final Map<String, String> zze() {
        FetchPlaceRequest fetchPlaceRequest = (FetchPlaceRequest) zza();
        HashMap map = new HashMap();
        zza(map, "placeid", fetchPlaceRequest.getPlaceId(), null);
        zza(map, "sessiontoken", fetchPlaceRequest.getSessionToken(), null);
        zza(map, "fields", zzcd.zzb(fetchPlaceRequest.getPlaceFields()), null);
        return map;
    }
}
