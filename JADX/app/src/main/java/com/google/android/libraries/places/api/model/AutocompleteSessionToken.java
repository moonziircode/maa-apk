package com.google.android.libraries.places.api.model;

import android.os.ParcelUuid;
import android.os.Parcelable;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public abstract class AutocompleteSessionToken implements Parcelable {
    abstract ParcelUuid zza();

    public static AutocompleteSessionToken newInstance() {
        return new zzaf(new ParcelUuid(UUID.randomUUID()));
    }

    public final String toString() {
        return zza().toString();
    }
}
