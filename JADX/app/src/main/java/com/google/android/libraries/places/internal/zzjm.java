package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.internal.zzrb;

/* JADX INFO: loaded from: classes.dex */
public final class zzjm {

    public static final class zza extends zzrb<zza, C0161zza> implements zzso {
        private static final zza zzh;
        private static volatile zzsw<zza> zzi;
        private int zzc;
        private int zzd;
        private int zze;
        private int zzf;
        private int zzg;

        private zza() {
        }

        /* JADX INFO: renamed from: com.google.android.libraries.places.internal.zzjm$zza$zza, reason: collision with other inner class name */
        public static final class C0161zza extends zzrb.zzb<zza, C0161zza> implements zzso {
            private C0161zza() {
                super(zza.zzh);
            }

            /* synthetic */ C0161zza(zzjn zzjnVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzjm$zza>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzjn zzjnVar = null;
            switch (zzjn.zza[i - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new C0161zza(zzjnVar);
                case 3:
                    return zza(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0004\u0000\u0002\u0004\u0001\u0003\u0004\u0002\u0004\u0004\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
                case 4:
                    return zzh;
                case 5:
                    zzsw<zza> zzswVar = zzi;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zza.class) {
                            zzsw<zza> zzswVar2 = zzi;
                            r2 = zzswVar2;
                            if (zzswVar2 == null) {
                                ?? zzaVar = new zzrb.zza(zzh);
                                zzi = zzaVar;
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
            zzh = zzaVar;
            zzrb.zza((Class<zza>) zza.class, zzaVar);
        }
    }

    public static final class zzb extends zzrb<zzb, C0162zzb> implements zzso {
        private static final zzb zzg;
        private static volatile zzsw<zzb> zzh;
        private int zzc;
        private int zzd = 1;
        private zzc zze;
        private zza zzf;

        public enum zza implements zzrg {
            REVERSE_CACHE_STATS(1),
            ERROR_STATS(2);

            private static final zzrf<zza> zzc = new zzjp();
            private final int zzd;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzd;
            }

            public static zzri zzb() {
                return zzjo.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzd + " name=" + name() + '>';
            }

            zza(int i) {
                this.zzd = i;
            }
        }

        private zzb() {
        }

        /* JADX INFO: renamed from: com.google.android.libraries.places.internal.zzjm$zzb$zzb, reason: collision with other inner class name */
        public static final class C0162zzb extends zzrb.zzb<zzb, C0162zzb> implements zzso {
            private C0162zzb() {
                super(zzb.zzg);
            }

            /* synthetic */ C0162zzb(zzjn zzjnVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzjm$zzb>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzjn zzjnVar = null;
            switch (zzjn.zza[i - 1]) {
                case 1:
                    return new zzb();
                case 2:
                    return new C0162zzb(zzjnVar);
                case 3:
                    return zza(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0000\u0002\t\u0001\u0003\t\u0002", new Object[]{"zzc", "zzd", zza.zzb(), "zze", "zzf"});
                case 4:
                    return zzg;
                case 5:
                    zzsw<zzb> zzswVar = zzh;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzb.class) {
                            zzsw<zzb> zzswVar2 = zzh;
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
            zzb zzbVar = new zzb();
            zzg = zzbVar;
            zzrb.zza((Class<zzb>) zzb.class, zzbVar);
        }
    }

    public static final class zzc extends zzrb<zzc, zza> implements zzso {
        private static final zzc zzh;
        private static volatile zzsw<zzc> zzi;
        private int zzc;
        private int zzd;
        private int zze;
        private int zzf;
        private int zzg;

        private zzc() {
        }

        public static final class zza extends zzrb.zzb<zzc, zza> implements zzso {
            private zza() {
                super(zzc.zzh);
            }

            /* synthetic */ zza(zzjn zzjnVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzjm$zzc>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzjn zzjnVar = null;
            switch (zzjn.zza[i - 1]) {
                case 1:
                    return new zzc();
                case 2:
                    return new zza(zzjnVar);
                case 3:
                    return zza(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0004\u0000\u0002\u0004\u0001\u0003\u0004\u0002\u0004\u0004\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
                case 4:
                    return zzh;
                case 5:
                    zzsw<zzc> zzswVar = zzi;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzc.class) {
                            zzsw<zzc> zzswVar2 = zzi;
                            r2 = zzswVar2;
                            if (zzswVar2 == null) {
                                ?? zzaVar = new zzrb.zza(zzh);
                                zzi = zzaVar;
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
            zzc zzcVar = new zzc();
            zzh = zzcVar;
            zzrb.zza((Class<zzc>) zzc.class, zzcVar);
        }
    }
}
