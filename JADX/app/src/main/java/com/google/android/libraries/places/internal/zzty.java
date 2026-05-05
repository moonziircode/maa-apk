package com.google.android.libraries.places.internal;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class zzty implements Iterator<String> {
    private Iterator<String> zza;
    private final /* synthetic */ zztw zzb;

    zzty(zztw zztwVar) {
        this.zzb = zztwVar;
        this.zza = zztwVar.zza.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ String next() {
        return this.zza.next();
    }
}
