package com.google.android.libraries.places.internal;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class zzsi implements zzsf {
    zzsi() {
    }

    @Override // com.google.android.libraries.places.internal.zzsf
    public final zzsd<?, ?> zzc(Object obj) {
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.libraries.places.internal.zzsf
    public final Map<?, ?> zza(Object obj) {
        return (zzsg) obj;
    }

    @Override // com.google.android.libraries.places.internal.zzsf
    public final Object zzb(Object obj) {
        ((zzsg) obj).zzb();
        return obj;
    }

    @Override // com.google.android.libraries.places.internal.zzsf
    public final Object zza(Object obj, Object obj2) {
        zzsg zzsgVarZza = (zzsg) obj;
        zzsg zzsgVar = (zzsg) obj2;
        if (!zzsgVar.isEmpty()) {
            if (!zzsgVarZza.zzc()) {
                zzsgVarZza = zzsgVarZza.zza();
            }
            zzsgVarZza.zza(zzsgVar);
        }
        return zzsgVarZza;
    }

    @Override // com.google.android.libraries.places.internal.zzsf
    public final int zza(int i, Object obj, Object obj2) {
        zzsg zzsgVar = (zzsg) obj;
        if (zzsgVar.isEmpty()) {
            return 0;
        }
        Iterator it = zzsgVar.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw new NoSuchMethodError();
    }
}
