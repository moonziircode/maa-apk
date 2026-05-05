package com.google.android.libraries.places.api.model;

import android.os.ParcelUuid;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
abstract class zzg extends AutocompleteSessionToken {
    private final ParcelUuid zza;

    zzg(ParcelUuid parcelUuid) {
        Objects.requireNonNull(parcelUuid, "Null UUID");
        this.zza = parcelUuid;
    }

    @Override // com.google.android.libraries.places.api.model.AutocompleteSessionToken
    final ParcelUuid zza() {
        return this.zza;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AutocompleteSessionToken) {
            return this.zza.equals(((AutocompleteSessionToken) obj).zza());
        }
        return false;
    }

    public int hashCode() {
        return this.zza.hashCode() ^ 1000003;
    }
}
