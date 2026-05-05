package com.google.android.libraries.places.internal;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzts extends RuntimeException {
    private final List<String> zza;

    public zzts(zzsm zzsmVar) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.zza = null;
    }
}
