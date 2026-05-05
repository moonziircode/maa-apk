package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.internal.zzrb;

/* JADX INFO: loaded from: classes.dex */
public final class zzpo {

    public static final class zza extends zzrb<zza, C0176zza> implements zzso {
        private static final zza zzj;
        private static volatile zzsw<zza> zzk;
        private int zzc;
        private boolean zzd;
        private boolean zze;
        private boolean zzf;
        private boolean zzg;
        private boolean zzh;
        private boolean zzi;

        private zza() {
        }

        /* JADX INFO: renamed from: com.google.android.libraries.places.internal.zzpo$zza$zza, reason: collision with other inner class name */
        public static final class C0176zza extends zzrb.zzb<zza, C0176zza> implements zzso {
            private C0176zza() {
                super(zza.zzj);
            }

            /* synthetic */ C0176zza(zzpp zzppVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzpo$zza>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzpp zzppVar = null;
            switch (zzpp.zza[i - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new C0176zza(zzppVar);
                case 3:
                    return zza(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u0007\u0000\u0002\u0007\u0001\u0003\u0007\u0002\u0004\u0007\u0003\u0005\u0007\u0004\u0006\u0007\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
                case 4:
                    return zzj;
                case 5:
                    zzsw<zza> zzswVar = zzk;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zza.class) {
                            zzsw<zza> zzswVar2 = zzk;
                            r2 = zzswVar2;
                            if (zzswVar2 == null) {
                                ?? zzaVar = new zzrb.zza(zzj);
                                zzk = zzaVar;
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
            zzj = zzaVar;
            zzrb.zza((Class<zza>) zza.class, zzaVar);
        }
    }
}
