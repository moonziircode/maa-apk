package com.google.android.libraries.places.api.model;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
abstract class zzd extends AddressComponents {
    private final List<AddressComponent> zza;

    zzd(List<AddressComponent> list) {
        Objects.requireNonNull(list, "Null asList");
        this.zza = list;
    }

    @Override // com.google.android.libraries.places.api.model.AddressComponents
    public List<AddressComponent> asList() {
        return this.zza;
    }

    public String toString() {
        String strValueOf = String.valueOf(this.zza);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 26);
        sb.append("AddressComponents{asList=");
        sb.append(strValueOf);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AddressComponents) {
            return this.zza.equals(((AddressComponents) obj).asList());
        }
        return false;
    }

    public int hashCode() {
        return this.zza.hashCode() ^ 1000003;
    }
}
