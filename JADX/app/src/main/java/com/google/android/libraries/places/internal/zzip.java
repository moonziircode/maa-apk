package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.internal.zzrb;
import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class zzip {

    public static final class zza extends zzrb<zza, C0154zza> implements zzso {
        private static final zza zzg;
        private static volatile zzsw<zza> zzh;
        private int zzc;
        private String zzd = BuildConfig.FLAVOR;
        private String zze = BuildConfig.FLAVOR;
        private boolean zzf;

        private zza() {
        }

        /* JADX INFO: renamed from: com.google.android.libraries.places.internal.zzip$zza$zza, reason: collision with other inner class name */
        public static final class C0154zza extends zzrb.zzb<zza, C0154zza> implements zzso {
            private C0154zza() {
                super(zza.zzg);
            }

            /* synthetic */ C0154zza(zzio zzioVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzip$zza>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzio zzioVar = null;
            switch (zzio.zza[i - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new C0154zza(zzioVar);
                case 3:
                    return zza(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\b\u0000\u0002\b\u0001\u0003\u0007\u0002", new Object[]{"zzc", "zzd", "zze", "zzf"});
                case 4:
                    return zzg;
                case 5:
                    zzsw<zza> zzswVar = zzh;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zza.class) {
                            zzsw<zza> zzswVar2 = zzh;
                            r2 = zzswVar2;
                            if (zzswVar2 == null) {
                                ?? zzaVar = new zzrb.zza(zzg);
                                zzh = zzaVar;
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
            zzg = zzaVar;
            zzrb.zza((Class<zza>) zza.class, zzaVar);
        }
    }
}
