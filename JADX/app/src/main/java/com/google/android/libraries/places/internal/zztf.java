package com.google.android.libraries.places.internal;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class zztf extends zztl {
    private final /* synthetic */ zzte zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private zztf(zzte zzteVar) {
        super(zzteVar, null);
        this.zza = zzteVar;
    }

    @Override // com.google.android.libraries.places.internal.zztl, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<Map.Entry<K, V>> iterator() {
        return new zztg(this.zza, null);
    }

    /* synthetic */ zztf(zzte zzteVar, zztd zztdVar) {
        this(zzteVar);
    }
}
