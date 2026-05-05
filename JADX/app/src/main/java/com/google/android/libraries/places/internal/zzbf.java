package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest;
import com.karumi.dexter.BuildConfig;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class zzbf extends zzbm<Object, FindAutocompletePredictionsRequest> {
    zzbf(FindAutocompletePredictionsRequest findAutocompletePredictionsRequest, Locale locale, String str, boolean z, zzcu zzcuVar) {
        super(findAutocompletePredictionsRequest, locale, str, z, zzcuVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbm
    protected final String zzf() {
        return "autocomplete/json";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.places.internal.zzbm
    public final Map<String, String> zze() {
        FindAutocompletePredictionsRequest findAutocompletePredictionsRequest = (FindAutocompletePredictionsRequest) zza();
        HashMap map = new HashMap();
        String query = findAutocompletePredictionsRequest.getQuery();
        zza(map, "input", query == null ? null : query.replaceFirst("^\\s+", BuildConfig.FLAVOR).replaceFirst("\\s+$", " "), null);
        zza(map, "types", zzcc.zza(findAutocompletePredictionsRequest.getTypeFilter()), null);
        zza(map, "sessiontoken", findAutocompletePredictionsRequest.getSessionToken(), null);
        zza(map, "locationbias", zzca.zza(findAutocompletePredictionsRequest.getLocationBias()), null);
        zza(map, "locationrestriction", zzca.zza(findAutocompletePredictionsRequest.getLocationRestriction()), null);
        zza(map, "components", zzca.zza(findAutocompletePredictionsRequest.getCountry()), null);
        return map;
    }
}
