package com.google.android.libraries.places.internal;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class zztw extends AbstractList<String> implements zzrw, RandomAccess {
    private final zzrw zza;

    public zztw(zzrw zzrwVar) {
        this.zza = zzrwVar;
    }

    @Override // com.google.android.libraries.places.internal.zzrw
    public final zzrw zze() {
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzrw
    public final Object zza(int i) {
        return this.zza.zza(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.size();
    }

    @Override // com.google.android.libraries.places.internal.zzrw
    public final void zza(zzqa zzqaVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<String> listIterator(int i) {
        return new zztv(this, i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<String> iterator() {
        return new zzty(this);
    }

    @Override // com.google.android.libraries.places.internal.zzrw
    public final List<?> zzd() {
        return this.zza.zzd();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.zza.get(i);
    }
}
