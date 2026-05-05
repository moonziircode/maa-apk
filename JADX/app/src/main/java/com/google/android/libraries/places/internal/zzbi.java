package com.google.android.libraries.places.internal;

import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.b;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse;
import com.google.android.libraries.places.api.net.PlacesStatusCodes;
import com.google.android.libraries.places.internal.zzaz;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class zzbi extends zzbl<Object, FindAutocompletePredictionsResponse> {
    private String errorMessage;
    private zzaz[] predictions;
    private String status;

    zzbi() {
    }

    public final FindAutocompletePredictionsResponse zza() throws b {
        int iZza = zzcb.zza(this.status);
        if (PlacesStatusCodes.isError(iZza)) {
            throw new b(new Status(iZza, zzcb.zza(this.status, this.errorMessage)));
        }
        ArrayList arrayList = new ArrayList();
        zzaz[] zzazVarArr = this.predictions;
        if (zzazVarArr != null) {
            for (zzaz zzazVar : zzazVarArr) {
                if (zzazVar == null || TextUtils.isEmpty(zzazVar.zzb())) {
                    throw new b(new Status(8, "Unexpected server error: Place ID not provided for an autocomplete prediction result"));
                }
                AutocompletePrediction.Builder builderZza = AutocompletePrediction.builder(zzazVar.zzb()).setPlaceTypes(zzbz.zzb(zzbz.zza(zzazVar.zzd()))).setFullText(zzgl.zza(zzazVar.zza())).zza(zza(zzazVar.zze()));
                zzaz.zza zzaVarZzc = zzazVar.zzc();
                if (zzaVarZzc != null) {
                    builderZza.setPrimaryText(zzgl.zza(zzaVarZzc.zza())).zzb(zza(zzaVarZzc.zzc())).setSecondaryText(zzgl.zza(zzaVarZzc.zzb())).zzc(zza(zzaVarZzc.zzd()));
                }
                arrayList.add(builderZza.build());
            }
        }
        return FindAutocompletePredictionsResponse.newInstance(arrayList);
    }

    private static List<AutocompletePrediction.zza> zza(List<zzaz.zzb> list) throws b {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (zzaz.zzb zzbVar : list) {
            if (zzbVar == null || zzbVar.offset == null || zzbVar.length == null) {
                throw new b(new Status(8, "Unexpected server error: Place ID not provided for an autocomplete prediction result"));
            }
            arrayList.add(AutocompletePrediction.zza.zzc().zza(zzbVar.offset.intValue()).zzb(zzbVar.length.intValue()).zza());
        }
        return arrayList;
    }
}
