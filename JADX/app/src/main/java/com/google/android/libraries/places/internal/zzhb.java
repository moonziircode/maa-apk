package com.google.android.libraries.places.internal;

import java.io.Serializable;
import java.lang.Comparable;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public final class zzhb<C extends Comparable> extends zzhe implements Serializable {
    private static final zzhb<Comparable> zza = new zzhb<>(zzgr.zzb, zzgp.zzb);
    private final zzgq<C> zzb;
    private final zzgq<C> zzc;

    private static <C extends Comparable<?>> zzhb<C> zza(zzgq<C> zzgqVar, zzgq<C> zzgqVar2) {
        return new zzhb<>(zzgqVar, zzgqVar2);
    }

    public static <C extends Comparable<?>> zzhb<C> zza(C c2, C c3) {
        return zza(zzgq.zzb(c2), (zzgq) new zzgs(c3));
    }

    public static <C extends Comparable<?>> zzhb<C> zzb(C c2, C c3) {
        return zza(zzgq.zzb(c2), zzgq.zzb(c3));
    }

    public static <C extends Comparable<?>> zzhb<C> zza(C c2) {
        return zza(zzgq.zzb(c2), (zzgq) zzgp.zzb);
    }

    private zzhb(zzgq<C> zzgqVar, zzgq<C> zzgqVar2) {
        this.zzb = (zzgq) zzgg.zza(zzgqVar);
        this.zzc = (zzgq) zzgg.zza(zzgqVar2);
        if (zzgqVar.compareTo((zzgq) zzgqVar2) > 0 || zzgqVar == zzgp.zzb || zzgqVar2 == zzgr.zzb) {
            String strValueOf = String.valueOf(zzb((zzgq<?>) zzgqVar, (zzgq<?>) zzgqVar2));
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "Invalid range: ".concat(strValueOf) : new String("Invalid range: "));
        }
    }

    public final boolean zzb(C c2) {
        zzgg.zza(c2);
        return this.zzb.zza(c2) && !this.zzc.zza(c2);
    }

    public final boolean equals(@NullableDecl Object obj) {
        if (obj instanceof zzhb) {
            zzhb zzhbVar = (zzhb) obj;
            if (this.zzb.equals(zzhbVar.zzb) && this.zzc.equals(zzhbVar.zzc)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.zzb.hashCode() * 31) + this.zzc.hashCode();
    }

    public final String toString() {
        return zzb((zzgq<?>) this.zzb, (zzgq<?>) this.zzc);
    }

    private static String zzb(zzgq<?> zzgqVar, zzgq<?> zzgqVar2) {
        StringBuilder sb = new StringBuilder(16);
        zzgqVar.zza(sb);
        sb.append("..");
        zzgqVar2.zzb(sb);
        return sb.toString();
    }

    static int zzc(Comparable comparable, Comparable comparable2) {
        return comparable.compareTo(comparable2);
    }
}
