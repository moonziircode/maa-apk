package com.google.android.libraries.places.api.model;

import com.google.android.libraries.places.api.model.AddressComponent;
import com.karumi.dexter.BuildConfig;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zza extends AddressComponent.Builder {
    private String zza;
    private String zzb;
    private List<String> zzc;

    zza() {
    }

    @Override // com.google.android.libraries.places.api.model.AddressComponent.Builder
    final AddressComponent.Builder zza(String str) {
        Objects.requireNonNull(str, "Null name");
        this.zza = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.AddressComponent.Builder
    public final AddressComponent.Builder setShortName(String str) {
        this.zzb = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.AddressComponent.Builder
    final AddressComponent.Builder zza(List<String> list) {
        Objects.requireNonNull(list, "Null types");
        this.zzc = list;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.AddressComponent.Builder
    final AddressComponent zza() {
        String str = this.zza;
        String strConcat = BuildConfig.FLAVOR;
        if (str == null) {
            strConcat = BuildConfig.FLAVOR.concat(" name");
        }
        if (this.zzc == null) {
            strConcat = String.valueOf(strConcat).concat(" types");
        }
        if (!strConcat.isEmpty()) {
            String strValueOf = String.valueOf(strConcat);
            throw new IllegalStateException(strValueOf.length() != 0 ? "Missing required properties:".concat(strValueOf) : new String("Missing required properties:"));
        }
        return new zzy(this.zza, this.zzb, this.zzc);
    }
}
