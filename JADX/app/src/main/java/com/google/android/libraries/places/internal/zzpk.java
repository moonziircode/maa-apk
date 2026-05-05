package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes.dex */
public enum zzpk implements zzrg {
    UNDEFINED(0),
    INFERRED_HOME(1),
    INFERRED_WORK(2);

    private static final zzrf<zzpk> zzd = new zzrf<zzpk>() { // from class: com.google.android.libraries.places.internal.zzpj
    };
    private final int zze;

    @Override // com.google.android.libraries.places.internal.zzrg
    public final int zza() {
        return this.zze;
    }

    public static zzri zzb() {
        return zzpm.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zze + " name=" + name() + '>';
    }

    zzpk(int i) {
        this.zze = i;
    }
}
