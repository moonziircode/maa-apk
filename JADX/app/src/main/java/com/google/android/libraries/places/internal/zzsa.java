package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes.dex */
final class zzsa extends zzrv {
    private zzsa() {
        super();
    }

    @Override // com.google.android.libraries.places.internal.zzrv
    final void zza(Object obj, long j) {
        zzb(obj, j).zzb();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.google.android.libraries.places.internal.zzrm] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.google.android.libraries.places.internal.zzrm, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // com.google.android.libraries.places.internal.zzrv
    final <E> void zza(Object obj, Object obj2, long j) {
        zzrm zzrmVarZzb = zzb(obj, j);
        ?? Zzb = zzb(obj2, j);
        int size = zzrmVarZzb.size();
        int size2 = Zzb.size();
        ?? r0 = zzrmVarZzb;
        r0 = zzrmVarZzb;
        if (size > 0 && size2 > 0) {
            boolean zZza = zzrmVarZzb.zza();
            ?? Zzb2 = zzrmVarZzb;
            if (!zZza) {
                Zzb2 = zzrmVarZzb.zzb(size2 + size);
            }
            Zzb2.addAll(Zzb);
            r0 = Zzb2;
        }
        if (size > 0) {
            Zzb = r0;
        }
        zztx.zza(obj, j, (Object) Zzb);
    }

    private static <E> zzrm<E> zzb(Object obj, long j) {
        return (zzrm) zztx.zzf(obj, j);
    }
}
