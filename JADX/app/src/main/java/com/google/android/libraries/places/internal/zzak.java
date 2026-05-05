package com.google.android.libraries.places.internal;

import com.google.android.gms.j.a;
import com.google.android.libraries.places.internal.zzcq;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzak<TypeT, RequestT extends zzcq> {
    private final RequestT zza;

    protected zzak(RequestT requestt) {
        this.zza = requestt;
    }

    protected abstract Map<String, String> zzc();

    protected abstract String zzd();

    protected final RequestT zza() {
        return this.zza;
    }

    protected final a zzb() {
        return this.zza.getCancellationToken();
    }
}
