package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes.dex */
public enum zzmo implements zzrg {
    UNKNOWN(0),
    TYPE_ADD(1),
    TYPE_REMOVE(2);

    private static final zzrf<zzmo> zzd = new zzrf<zzmo>() { // from class: com.google.android.libraries.places.internal.zzmn
    };
    private final int zze;

    @Override // com.google.android.libraries.places.internal.zzrg
    public final int zza() {
        return this.zze;
    }

    public static zzri zzb() {
        return zzmq.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zze + " name=" + name() + '>';
    }

    zzmo(int i) {
        this.zze = i;
    }
}
