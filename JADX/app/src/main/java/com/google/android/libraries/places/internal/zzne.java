package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes.dex */
public enum zzne implements zzrg {
    TYPE_UNSPECIFIED(0),
    ENTER(1),
    EXIT(2),
    DWELL_DEPRECATED(3),
    DWELL(4);

    private static final zzrf<zzne> zzf = new zzrf<zzne>() { // from class: com.google.android.libraries.places.internal.zzng
    };
    private final int zzg;

    @Override // com.google.android.libraries.places.internal.zzrg
    public final int zza() {
        return this.zzg;
    }

    public static zzri zzb() {
        return zznf.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + '>';
    }

    zzne(int i) {
        this.zzg = i;
    }
}
