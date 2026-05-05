package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class zzsp<T> implements zzsz<T> {
    private final zzsm zza;
    private final zztr<?, ?> zzb;
    private final boolean zzc;
    private final zzqr<?> zzd;

    private zzsp(zztr<?, ?> zztrVar, zzqr<?> zzqrVar, zzsm zzsmVar) {
        this.zzb = zztrVar;
        this.zzc = zzqrVar.zza(zzsmVar);
        this.zzd = zzqrVar;
        this.zza = zzsmVar;
    }

    static <T> zzsp<T> zza(zztr<?, ?> zztrVar, zzqr<?> zzqrVar, zzsm zzsmVar) {
        return new zzsp<>(zztrVar, zzqrVar, zzsmVar);
    }

    @Override // com.google.android.libraries.places.internal.zzsz
    public final boolean zza(T t, T t2) {
        if (!this.zzb.zza(t).equals(this.zzb.zza(t2))) {
            return false;
        }
        if (this.zzc) {
            return this.zzd.zza(t).equals(this.zzd.zza(t2));
        }
        return true;
    }

    @Override // com.google.android.libraries.places.internal.zzsz
    public final int zza(T t) {
        int iHashCode = this.zzb.zza(t).hashCode();
        return this.zzc ? (iHashCode * 53) + this.zzd.zza(t).hashCode() : iHashCode;
    }

    @Override // com.google.android.libraries.places.internal.zzsz
    public final void zzb(T t, T t2) {
        zztb.zza(this.zzb, t, t2);
        if (this.zzc) {
            zztb.zza(this.zzd, t, t2);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzsz
    public final void zza(T t, zzul zzulVar) throws IOException {
        Iterator itZzd = this.zzd.zza(t).zzd();
        while (itZzd.hasNext()) {
            Map.Entry entry = (Map.Entry) itZzd.next();
            zzqy zzqyVar = (zzqy) entry.getKey();
            if (zzqyVar.zzc() != zzum.MESSAGE || zzqyVar.zzd() || zzqyVar.zze()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof zzrs) {
                zzulVar.zza(zzqyVar.zza(), (Object) ((zzrs) entry).zza().zzc());
            } else {
                zzulVar.zza(zzqyVar.zza(), entry.getValue());
            }
        }
        zztr<?, ?> zztrVar = this.zzb;
        zztrVar.zzb(zztrVar.zza(t), zzulVar);
    }

    @Override // com.google.android.libraries.places.internal.zzsz
    public final void zzb(T t) {
        this.zzb.zzb(t);
        this.zzd.zzc(t);
    }

    @Override // com.google.android.libraries.places.internal.zzsz
    public final boolean zzc(T t) {
        return this.zzd.zza(t).zzf();
    }

    @Override // com.google.android.libraries.places.internal.zzsz
    public final int zzd(T t) {
        zztr<?, ?> zztrVar = this.zzb;
        int iZzc = zztrVar.zzc(zztrVar.zza(t)) + 0;
        return this.zzc ? iZzc + this.zzd.zza(t).zzg() : iZzc;
    }
}
