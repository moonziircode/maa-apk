package com.google.android.libraries.places.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.b;
import com.google.android.libraries.places.api.model.PlaceLikelihood;
import com.google.android.libraries.places.api.net.FindCurrentPlaceResponse;
import com.google.android.libraries.places.api.net.PlacesStatusCodes;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
final class zzbk extends zzbl<Object, FindCurrentPlaceResponse> {
    private String errorMessage;
    private String[] htmlAttributions;
    private zzby[] predictions;
    private String status;

    zzbk() {
    }

    public final FindCurrentPlaceResponse zza() throws b {
        int iZza = zzcb.zza(this.status);
        if (PlacesStatusCodes.isError(iZza)) {
            throw new b(new Status(iZza, zzcb.zza(this.status, this.errorMessage)));
        }
        ArrayList arrayList = new ArrayList();
        zzby[] zzbyVarArr = this.predictions;
        if (zzbyVarArr != null) {
            for (zzby zzbyVar : zzbyVarArr) {
                if (zzbyVar.zzb() == null) {
                    throw new b(new Status(8, "Unexpected server error: PlaceLikelihood returned without a Place value"));
                }
                if (zzbyVar.zza() == null) {
                    throw new b(new Status(8, "Unexpected server error: PlaceLikelihood returned without a likelihood value"));
                }
                zzbx zzbxVarZzb = zzbyVar.zzb();
                String[] strArr = this.htmlAttributions;
                arrayList.add(PlaceLikelihood.newInstance(zzbz.zza(zzbxVarZzb, strArr != null ? zzgv.zza(strArr) : null), zzbyVar.zza().doubleValue()));
            }
        }
        return FindCurrentPlaceResponse.newInstance(arrayList);
    }
}
