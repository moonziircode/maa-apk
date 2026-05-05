package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.libraries.places.internal.zzgg;
import com.google.android.libraries.places.internal.zzgv;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class AddressComponent implements Parcelable {

    public static abstract class Builder {
        public abstract Builder setShortName(String str);

        abstract Builder zza(String str);

        abstract Builder zza(List<String> list);

        abstract AddressComponent zza();

        public AddressComponent build() {
            AddressComponent addressComponentZza = zza();
            zzgg.zzb(!addressComponentZza.getName().isEmpty(), "Name must not be empty.");
            List<String> types = addressComponentZza.getTypes();
            zzgg.zzb(!types.isEmpty(), "Types must not be empty.");
            Iterator<String> it = types.iterator();
            while (it.hasNext()) {
                zzgg.zzb(!TextUtils.isEmpty(it.next()), "Types must not contain null or empty values.");
            }
            zza(zzgv.zza(types));
            return zza();
        }
    }

    public abstract String getName();

    public abstract String getShortName();

    public abstract List<String> getTypes();

    public static Builder builder(String str, List<String> list) {
        return new zza().zza(str).zza(list);
    }
}
