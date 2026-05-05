package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes.dex */
public enum zznc implements zzrg {
    OTHERS(0),
    NEARBY_ALERT(1),
    GET_CURRENT_PLACE(2),
    GEO_DATA_API(3);

    private static final zzrf<zznc> zze = new zzrf<zznc>() { // from class: com.google.android.libraries.places.internal.zznb
    };
    private final int zzf;

    @Override // com.google.android.libraries.places.internal.zzrg
    public final int zza() {
        return this.zzf;
    }

    public static zzri zzb() {
        return zznd.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzf + " name=" + name() + '>';
    }

    zznc(int i) {
        this.zzf = i;
    }
}
