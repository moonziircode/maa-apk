package com.google.android.libraries.places.internal;

import java.lang.Comparable;

/* JADX INFO: loaded from: classes.dex */
final class zzgs<C extends Comparable> extends zzgq<C> {
    zzgs(C c2) {
        super((Comparable) zzgg.zza(c2));
    }

    @Override // com.google.android.libraries.places.internal.zzgq
    final boolean zza(C c2) {
        return zzhb.zzc(this.zza, c2) < 0;
    }

    @Override // com.google.android.libraries.places.internal.zzgq
    final void zza(StringBuilder sb) {
        sb.append('(');
        sb.append(this.zza);
    }

    @Override // com.google.android.libraries.places.internal.zzgq
    final void zzb(StringBuilder sb) {
        sb.append(this.zza);
        sb.append(']');
    }

    @Override // com.google.android.libraries.places.internal.zzgq
    public final int hashCode() {
        return ~this.zza.hashCode();
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zza);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 2);
        sb.append("/");
        sb.append(strValueOf);
        sb.append("\\");
        return sb.toString();
    }
}
