package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.internal.zzjr;
import com.google.android.libraries.places.internal.zzrb;

/* JADX INFO: loaded from: classes.dex */
public final class zzkp {

    public static final class zza extends zzrb<zza, C0169zza> implements zzso {
        private static final zza zzf;
        private static volatile zzsw<zza> zzg;
        private int zzc;
        private int zzd = 0;
        private Object zze;

        private zza() {
        }

        /* JADX INFO: renamed from: com.google.android.libraries.places.internal.zzkp$zza$zza, reason: collision with other inner class name */
        public static final class C0169zza extends zzrb.zzb<zza, C0169zza> implements zzso {
            private C0169zza() {
                super(zza.zzf);
            }

            /* synthetic */ C0169zza(zzko zzkoVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkp$zza>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzko zzkoVar = null;
            switch (zzko.zza[i - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new C0169zza(zzkoVar);
                case 3:
                    return zza(zzf, "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001<\u0000", new Object[]{"zze", "zzd", "zzc", zzjr.zzb.class});
                case 4:
                    return zzf;
                case 5:
                    zzsw<zza> zzswVar = zzg;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zza.class) {
                            zzsw<zza> zzswVar2 = zzg;
                            r2 = zzswVar2;
                            if (zzswVar2 == null) {
                                ?? zzaVar = new zzrb.zza(zzf);
                                zzg = zzaVar;
                                r2 = zzaVar;
                            }
                            break;
                        }
                        obj3 = r2;
                    }
                    return obj3;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            zza zzaVar = new zza();
            zzf = zzaVar;
            zzrb.zza((Class<zza>) zza.class, zzaVar);
        }
    }
}
