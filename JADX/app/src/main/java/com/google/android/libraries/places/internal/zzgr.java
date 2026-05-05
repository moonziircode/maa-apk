package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes.dex */
final class zzgr extends zzgq<Comparable<?>> {
    private static final zzgr zzb = new zzgr();

    private zzgr() {
        super(null);
    }

    public final String toString() {
        return "-∞";
    }

    @Override // com.google.android.libraries.places.internal.zzgq
    public final int zza(zzgq<Comparable<?>> zzgqVar) {
        return zzgqVar == this ? 0 : -1;
    }

    @Override // com.google.android.libraries.places.internal.zzgq
    final boolean zza(Comparable<?> comparable) {
        return true;
    }

    @Override // com.google.android.libraries.places.internal.zzgq
    final void zza(StringBuilder sb) {
        sb.append("(-∞");
    }

    @Override // com.google.android.libraries.places.internal.zzgq
    final void zzb(StringBuilder sb) {
        throw new AssertionError();
    }

    @Override // com.google.android.libraries.places.internal.zzgq
    public final int hashCode() {
        return System.identityHashCode(this);
    }

    @Override // com.google.android.libraries.places.internal.zzgq, java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return zza((zzgq) obj);
    }
}
