package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes.dex */
public enum zzlj implements zzrg {
    UNKNOWN_MODEL_VERSION(0),
    SIMPLE_TENSOR_FLOW_TWO_PASS_V1(1),
    DEFAULT_MODEL_V1(2),
    SIMPLE_TENSOR_FLOW_TWO_PASS_V2(3);

    private static final zzrf<zzlj> zze = new zzrf<zzlj>() { // from class: com.google.android.libraries.places.internal.zzli
    };
    private final int zzf;

    @Override // com.google.android.libraries.places.internal.zzrg
    public final int zza() {
        return this.zzf;
    }

    public static zzri zzb() {
        return zzlk.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzf + " name=" + name() + '>';
    }

    zzlj(int i) {
        this.zzf = i;
    }
}
