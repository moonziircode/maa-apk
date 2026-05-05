package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes.dex */
public enum zzmp implements zzrg {
    HOME(0),
    WORK(1),
    NICKNAME(2);

    private static final zzrf<zzmp> zzd = new zzrf<zzmp>() { // from class: com.google.android.libraries.places.internal.zzms
    };
    private final int zze;

    @Override // com.google.android.libraries.places.internal.zzrg
    public final int zza() {
        return this.zze;
    }

    public static zzri zzb() {
        return zzmr.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zze + " name=" + name() + '>';
    }

    zzmp(int i) {
        this.zze = i;
    }
}
