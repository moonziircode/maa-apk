package com.google.android.libraries.places.internal;

import android.location.Location;
import com.google.android.libraries.places.api.net.FindCurrentPlaceRequest;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class zzbh extends zzbm<Object, FindCurrentPlaceRequest> {
    private final Location zza;
    private final zzgv<zzq> zzb;

    zzbh(FindCurrentPlaceRequest findCurrentPlaceRequest, Location location, zzgv<zzq> zzgvVar, Locale locale, String str, boolean z, zzcu zzcuVar) {
        super(findCurrentPlaceRequest, locale, str, z, zzcuVar);
        this.zza = location;
        this.zzb = zzgvVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbm
    protected final String zzf() {
        return "findplacefromuserlocation/json";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.places.internal.zzbm
    public final Map<String, String> zze() {
        FindCurrentPlaceRequest findCurrentPlaceRequest = (FindCurrentPlaceRequest) zza();
        HashMap map = new HashMap();
        zza(map, "location", zzca.zzb(this.zza), null);
        zza(map, "wifiaccesspoints", zzca.zza(this.zzb), null);
        zza(map, "precision", zzca.zza(this.zza), null);
        zza(map, "timestamp", Long.valueOf(this.zza.getTime()), null);
        zza(map, "fields", zzcd.zzb(findCurrentPlaceRequest.getPlaceFields()), null);
        return map;
    }
}
