package com.google.android.libraries.places.internal;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
final class zzpz extends zzqb {
    private int zza = 0;
    private final int zzb;
    private final /* synthetic */ zzqa zzc;

    zzpz(zzqa zzqaVar) {
        this.zzc = zzqaVar;
        this.zzb = zzqaVar.zza();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza < this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzqf
    public final byte zza() {
        int i = this.zza;
        if (i >= this.zzb) {
            throw new NoSuchElementException();
        }
        this.zza = i + 1;
        return this.zzc.zzb(i);
    }
}
