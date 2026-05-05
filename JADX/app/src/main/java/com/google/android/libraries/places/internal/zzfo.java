package com.google.android.libraries.places.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
abstract class zzfo<T> implements Iterator<T> {
    private int zza = zzfq.zzb;

    @NullableDecl
    private T zzb;

    protected zzfo() {
    }

    protected abstract T zza();

    @NullableDecl
    protected final T zzb() {
        this.zza = zzfq.zzc;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!(this.zza != zzfq.zzd)) {
            throw new IllegalStateException();
        }
        int i = zzfr.zza[this.zza - 1];
        if (i == 1) {
            return true;
        }
        if (i != 2) {
            this.zza = zzfq.zzd;
            this.zzb = zza();
            if (this.zza != zzfq.zzc) {
                this.zza = zzfq.zza;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.zza = zzfq.zzb;
        T t = this.zzb;
        this.zzb = null;
        return t;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
