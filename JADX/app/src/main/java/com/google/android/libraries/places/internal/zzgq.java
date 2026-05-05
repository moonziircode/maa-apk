package com.google.android.libraries.places.internal;

import java.io.Serializable;
import java.lang.Comparable;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
abstract class zzgq<C extends Comparable> implements Serializable, Comparable<zzgq<C>> {

    @NullableDecl
    final C zza;

    zzgq(@NullableDecl C c2) {
        this.zza = c2;
    }

    public abstract int hashCode();

    abstract void zza(StringBuilder sb);

    abstract boolean zza(C c2);

    abstract void zzb(StringBuilder sb);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public int compareTo(zzgq<C> zzgqVar) {
        if (zzgqVar == zzgr.zzb) {
            return 1;
        }
        if (zzgqVar == zzgp.zzb) {
            return -1;
        }
        int iZzc = zzhb.zzc(this.zza, zzgqVar.zza);
        if (iZzc != 0) {
            return iZzc;
        }
        boolean z = this instanceof zzgs;
        if (z == (zzgqVar instanceof zzgs)) {
            return 0;
        }
        return z ? 1 : -1;
    }

    public boolean equals(Object obj) {
        if (obj instanceof zzgq) {
            try {
                if (compareTo((zzgq) obj) == 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    static <C extends Comparable> zzgq<C> zzb(C c2) {
        return new zzgu(c2);
    }
}
