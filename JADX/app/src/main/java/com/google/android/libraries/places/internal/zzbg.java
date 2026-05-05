package com.google.android.libraries.places.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.b;
import com.google.android.libraries.places.api.net.FetchPlaceResponse;
import com.google.android.libraries.places.api.net.PlacesStatusCodes;

/* JADX INFO: loaded from: classes.dex */
final class zzbg extends zzbl<Object, FetchPlaceResponse> {
    private String errorMessage;
    private String[] htmlAttributions;
    private zzbx result;
    private String status;

    zzbg() {
    }

    public final FetchPlaceResponse zza() throws b {
        int iZza = zzcb.zza(this.status);
        if (PlacesStatusCodes.isError(iZza)) {
            throw new b(new Status(iZza, zzcb.zza(this.status, this.errorMessage)));
        }
        zzbx zzbxVar = this.result;
        String[] strArr = this.htmlAttributions;
        return FetchPlaceResponse.newInstance(zzbz.zza(zzbxVar, strArr != null ? zzgv.zza(strArr) : null));
    }
}
