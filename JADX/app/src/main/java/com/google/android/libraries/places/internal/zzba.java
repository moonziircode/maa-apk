package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.api.model.PhotoMetadata;
import com.google.android.libraries.places.api.net.FetchPhotoRequest;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class zzba extends zzbm<Object, FetchPhotoRequest> {
    zzba(FetchPhotoRequest fetchPhotoRequest, String str, boolean z, zzcu zzcuVar) {
        super(fetchPhotoRequest, null, str, z, zzcuVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbm
    protected final String zzf() {
        return "photo";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.places.internal.zzbm
    public final Map<String, String> zze() {
        FetchPhotoRequest fetchPhotoRequest = (FetchPhotoRequest) zza();
        PhotoMetadata photoMetadata = fetchPhotoRequest.getPhotoMetadata();
        HashMap map = new HashMap();
        zza(map, "maxheight", fetchPhotoRequest.getMaxHeight(), null);
        zza(map, "maxwidth", fetchPhotoRequest.getMaxWidth(), null);
        map.put("photoreference", photoMetadata.zza());
        return map;
    }
}
