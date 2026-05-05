package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.internal.zzrb;
import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class zzkb {

    public static final class zza extends zzrb<zza, C0166zza> implements zzso {
        private static final zza zze;
        private static volatile zzsw<zza> zzf;
        private int zzc;
        private int zzd;

        private zza() {
        }

        /* JADX INFO: renamed from: com.google.android.libraries.places.internal.zzkb$zza$zza, reason: collision with other inner class name */
        public static final class C0166zza extends zzrb.zzb<zza, C0166zza> implements zzso {
            private C0166zza() {
                super(zza.zze);
            }

            /* synthetic */ C0166zza(zzka zzkaVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkb$zza>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzka zzkaVar = null;
            switch (zzka.zza[i - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new C0166zza(zzkaVar);
                case 3:
                    return zza(zze, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f\u0000", new Object[]{"zzc", "zzd", zzkf.zzb()});
                case 4:
                    return zze;
                case 5:
                    zzsw<zza> zzswVar = zzf;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zza.class) {
                            zzsw<zza> zzswVar2 = zzf;
                            r2 = zzswVar2;
                            if (zzswVar2 == null) {
                                ?? zzaVar = new zzrb.zza(zze);
                                zzf = zzaVar;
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
            zze = zzaVar;
            zzrb.zza((Class<zza>) zza.class, zzaVar);
        }
    }

    public static final class zzb extends zzrb<zzb, zza> implements zzso {
        private static final zzb zzg;
        private static volatile zzsw<zzb> zzh;
        private int zzc;
        private int zze;
        private String zzd = BuildConfig.FLAVOR;
        private zzrm<C0167zzb> zzf = zzk();

        /* JADX INFO: renamed from: com.google.android.libraries.places.internal.zzkb$zzb$zzb, reason: collision with other inner class name */
        public static final class C0167zzb extends zzrb<C0167zzb, zza> implements zzso {
            private static final C0167zzb zzm;
            private static volatile zzsw<C0167zzb> zzn;
            private int zzc;
            private float zzd;
            private float zze;
            private float zzf;
            private int zzg;
            private long zzh;
            private long zzi;
            private long zzj;
            private long zzk;
            private long zzl;

            private C0167zzb() {
            }

            /* JADX INFO: renamed from: com.google.android.libraries.places.internal.zzkb$zzb$zzb$zza */
            public static final class zza extends zzrb.zzb<C0167zzb, zza> implements zzso {
                private zza() {
                    super(C0167zzb.zzm);
                }

                /* synthetic */ zza(zzka zzkaVar) {
                    this();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v13 */
            /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkb$zzb$zzb>] */
            /* JADX WARN: Type inference failed for: r2v17 */
            /* JADX WARN: Type inference failed for: r2v18 */
            @Override // com.google.android.libraries.places.internal.zzrb
            protected final Object zza(int i, Object obj, Object obj2) {
                ?? r2;
                zzka zzkaVar = null;
                switch (zzka.zza[i - 1]) {
                    case 1:
                        return new C0167zzb();
                    case 2:
                        return new zza(zzkaVar);
                    case 3:
                        return zza(zzm, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001\u0001\u0000\u0002\u0001\u0001\u0003\u0001\u0002\u0004\u0004\u0003\u0005\u0002\u0004\u0006\u0002\u0005\u0007\u0002\u0006\b\u0002\u0007\t\u0002\b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
                    case 4:
                        return zzm;
                    case 5:
                        zzsw<C0167zzb> zzswVar = zzn;
                        Object obj3 = zzswVar;
                        if (zzswVar == null) {
                            synchronized (C0167zzb.class) {
                                zzsw<C0167zzb> zzswVar2 = zzn;
                                r2 = zzswVar2;
                                if (zzswVar2 == null) {
                                    ?? zzaVar = new zzrb.zza(zzm);
                                    zzn = zzaVar;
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
                C0167zzb c0167zzb = new C0167zzb();
                zzm = c0167zzb;
                zzrb.zza((Class<C0167zzb>) C0167zzb.class, c0167zzb);
            }
        }

        private zzb() {
        }

        public static final class zza extends zzrb.zzb<zzb, zza> implements zzso {
            private zza() {
                super(zzb.zzg);
            }

            /* synthetic */ zza(zzka zzkaVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkb$zzb>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzka zzkaVar = null;
            switch (zzka.zza[i - 1]) {
                case 1:
                    return new zzb();
                case 2:
                    return new zza(zzkaVar);
                case 3:
                    return zza(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\b\u0000\u0002\u0004\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", C0167zzb.class});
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
        private static final zzc zzj;
        private static volatile zzsw<zzc> zzk;
        private int zzc;
        private String zzd = BuildConfig.FLAVOR;
        private int zze;
        private int zzf;
        private float zzg;
        private float zzh;
        private float zzi;

        private zzc() {
        }

        public static final class zza extends zzrb.zzb<zzc, zza> implements zzso {
            private zza() {
                super(zzc.zzj);
            }

            /* synthetic */ zza(zzka zzkaVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkb$zzc>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzka zzkaVar = null;
            switch (zzka.zza[i - 1]) {
                case 1:
                    return new zzc();
                case 2:
                    return new zza(zzkaVar);
                case 3:
                    return zza(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\b\u0000\u0002\f\u0001\u0003\u0004\u0002\u0004\u0001\u0003\u0005\u0001\u0004\u0006\u0001\u0005", new Object[]{"zzc", "zzd", "zze", zzkd.zzb(), "zzf", "zzg", "zzh", "zzi"});
                case 4:
                    return zzj;
                case 5:
                    zzsw<zzc> zzswVar = zzk;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzc.class) {
                            zzsw<zzc> zzswVar2 = zzk;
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
            zzc zzcVar = new zzc();
            zzj = zzcVar;
            zzrb.zza((Class<zzc>) zzc.class, zzcVar);
        }
    }

    public static final class zzd extends zzrb<zzd, zza> implements zzso {
        private static final zzd zzg;
        private static volatile zzsw<zzd> zzh;
        private int zzc;
        private int zzd;
        private int zze;
        private int zzf;

        private zzd() {
        }

        public static final class zza extends zzrb.zzb<zzd, zza> implements zzso {
            private zza() {
                super(zzd.zzg);
            }

            /* synthetic */ zza(zzka zzkaVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkb$zzd>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzka zzkaVar = null;
            switch (zzka.zza[i - 1]) {
                case 1:
                    return new zzd();
                case 2:
                    return new zza(zzkaVar);
                case 3:
                    return zza(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0000\u0002\u0004\u0001\u0003\u0004\u0002", new Object[]{"zzc", "zzd", "zze", "zzf"});
                case 4:
                    return zzg;
                case 5:
                    zzsw<zzd> zzswVar = zzh;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzd.class) {
                            zzsw<zzd> zzswVar2 = zzh;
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
            zzd zzdVar = new zzd();
            zzg = zzdVar;
            zzrb.zza((Class<zzd>) zzd.class, zzdVar);
        }
    }

    public static final class zze extends zzrb<zze, zza> implements zzso {
        private static final zze zzj;
        private static volatile zzsw<zze> zzk;
        private int zzc;
        private int zzd;
        private int zze;
        private int zzf;
        private int zzg;
        private int zzh;
        private zzrm<zzb> zzi = zzk();

        public static final class zzb extends zzrb<zzb, zza> implements zzso {
            private static final zzb zzl;
            private static volatile zzsw<zzb> zzm;
            private int zzc;
            private int zze;
            private int zzf;
            private int zzg;
            private int zzh;
            private int zzi;
            private int zzk;
            private String zzd = BuildConfig.FLAVOR;
            private zzrm<zzd> zzj = zzk();

            private zzb() {
            }

            public static final class zza extends zzrb.zzb<zzb, zza> implements zzso {
                private zza() {
                    super(zzb.zzl);
                }

                /* synthetic */ zza(zzka zzkaVar) {
                    this();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v13 */
            /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkb$zze$zzb>] */
            /* JADX WARN: Type inference failed for: r2v17 */
            /* JADX WARN: Type inference failed for: r2v18 */
            @Override // com.google.android.libraries.places.internal.zzrb
            protected final Object zza(int i, Object obj, Object obj2) {
                ?? r2;
                zzka zzkaVar = null;
                switch (zzka.zza[i - 1]) {
                    case 1:
                        return new zzb();
                    case 2:
                        return new zza(zzkaVar);
                    case 3:
                        return zza(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001\b\u0000\u0002\u0004\u0001\u0003\u0004\u0002\u0004\u0004\u0003\u0005\u0004\u0004\u0006\u0004\u0005\u0007\u001b\b\u0004\u0006", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", zzd.class, "zzk"});
                    case 4:
                        return zzl;
                    case 5:
                        zzsw<zzb> zzswVar = zzm;
                        Object obj3 = zzswVar;
                        if (zzswVar == null) {
                            synchronized (zzb.class) {
                                zzsw<zzb> zzswVar2 = zzm;
                                r2 = zzswVar2;
                                if (zzswVar2 == null) {
                                    ?? zzaVar = new zzrb.zza(zzl);
                                    zzm = zzaVar;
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
                zzl = zzbVar;
                zzrb.zza((Class<zzb>) zzb.class, zzbVar);
            }
        }

        private zze() {
        }

        public static final class zza extends zzrb.zzb<zze, zza> implements zzso {
            private zza() {
                super(zze.zzj);
            }

            /* synthetic */ zza(zzka zzkaVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkb$zze>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzka zzkaVar = null;
            switch (zzka.zza[i - 1]) {
                case 1:
                    return new zze();
                case 2:
                    return new zza(zzkaVar);
                case 3:
                    return zza(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001\u0004\u0000\u0002\u0004\u0001\u0003\u0004\u0002\u0004\u0004\u0003\u0005\u0004\u0004\u0006\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", zzb.class});
                case 4:
                    return zzj;
                case 5:
                    zzsw<zze> zzswVar = zzk;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zze.class) {
                            zzsw<zze> zzswVar2 = zzk;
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
            zze zzeVar = new zze();
            zzj = zzeVar;
            zzrb.zza((Class<zze>) zze.class, zzeVar);
        }
    }

    public static final class zzf extends zzrb<zzf, zza> implements zzso {
        private static final zzf zzi;
        private static volatile zzsw<zzf> zzj;
        private int zzc;
        private boolean zzd;
        private boolean zze;
        private boolean zzf;
        private boolean zzg;
        private boolean zzh;

        private zzf() {
        }

        public static final class zza extends zzrb.zzb<zzf, zza> implements zzso {
            private zza() {
                super(zzf.zzi);
            }

            /* synthetic */ zza(zzka zzkaVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkb$zzf>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzka zzkaVar = null;
            switch (zzka.zza[i - 1]) {
                case 1:
                    return new zzf();
                case 2:
                    return new zza(zzkaVar);
                case 3:
                    return zza(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001\u0007\u0000\u0002\u0007\u0001\u0003\u0007\u0002\u0004\u0007\u0003\u0005\u0007\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
                case 4:
                    return zzi;
                case 5:
                    zzsw<zzf> zzswVar = zzj;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzf.class) {
                            zzsw<zzf> zzswVar2 = zzj;
                            r2 = zzswVar2;
                            if (zzswVar2 == null) {
                                ?? zzaVar = new zzrb.zza(zzi);
                                zzj = zzaVar;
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
            zzf zzfVar = new zzf();
            zzi = zzfVar;
            zzrb.zza((Class<zzf>) zzf.class, zzfVar);
        }
    }

    public static final class zzg extends zzrb<zzg, zza> implements zzso {
        private static final zzg zzf;
        private static volatile zzsw<zzg> zzg;
        private int zzc;
        private zzrm<zzb> zzd = zzk();
        private long zze;

        public static final class zzb extends zzrb<zzb, zza> implements zzso {
            private static final zzb zzf;
            private static volatile zzsw<zzb> zzg;
            private int zzc;
            private int zzd;
            private long zze;

            private zzb() {
            }

            public static final class zza extends zzrb.zzb<zzb, zza> implements zzso {
                private zza() {
                    super(zzb.zzf);
                }

                /* synthetic */ zza(zzka zzkaVar) {
                    this();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v13 */
            /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkb$zzg$zzb>] */
            /* JADX WARN: Type inference failed for: r2v17 */
            /* JADX WARN: Type inference failed for: r2v18 */
            @Override // com.google.android.libraries.places.internal.zzrb
            protected final Object zza(int i, Object obj, Object obj2) {
                ?? r2;
                zzka zzkaVar = null;
                switch (zzka.zza[i - 1]) {
                    case 1:
                        return new zzb();
                    case 2:
                        return new zza(zzkaVar);
                    case 3:
                        return zza(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0000\u0002\u0002\u0001", new Object[]{"zzc", "zzd", zzkd.zzb(), "zze"});
                    case 4:
                        return zzf;
                    case 5:
                        zzsw<zzb> zzswVar = zzg;
                        Object obj3 = zzswVar;
                        if (zzswVar == null) {
                            synchronized (zzb.class) {
                                zzsw<zzb> zzswVar2 = zzg;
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
                zzb zzbVar = new zzb();
                zzf = zzbVar;
                zzrb.zza((Class<zzb>) zzb.class, zzbVar);
            }
        }

        private zzg() {
        }

        public static final class zza extends zzrb.zzb<zzg, zza> implements zzso {
            private zza() {
                super(zzg.zzf);
            }

            /* synthetic */ zza(zzka zzkaVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkb$zzg>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzka zzkaVar = null;
            switch (zzka.zza[i - 1]) {
                case 1:
                    return new zzg();
                case 2:
                    return new zza(zzkaVar);
                case 3:
                    return zza(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u0002\u0000", new Object[]{"zzc", "zzd", zzb.class, "zze"});
                case 4:
                    return zzf;
                case 5:
                    zzsw<zzg> zzswVar = zzg;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzg.class) {
                            zzsw<zzg> zzswVar2 = zzg;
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
            zzg zzgVar = new zzg();
            zzf = zzgVar;
            zzrb.zza((Class<zzg>) zzg.class, zzgVar);
        }
    }

    public static final class zzh extends zzrb<zzh, zza> implements zzso {
        private static final zzh zzf;
        private static volatile zzsw<zzh> zzg;
        private int zzc;
        private zzg zzd;
        private zze zze;

        private zzh() {
        }

        public static final class zza extends zzrb.zzb<zzh, zza> implements zzso {
            private zza() {
                super(zzh.zzf);
            }

            /* synthetic */ zza(zzka zzkaVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkb$zzh>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzka zzkaVar = null;
            switch (zzka.zza[i - 1]) {
                case 1:
                    return new zzh();
                case 2:
                    return new zza(zzkaVar);
                case 3:
                    return zza(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0000\u0002\t\u0001", new Object[]{"zzc", "zzd", "zze"});
                case 4:
                    return zzf;
                case 5:
                    zzsw<zzh> zzswVar = zzg;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzh.class) {
                            zzsw<zzh> zzswVar2 = zzg;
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
            zzh zzhVar = new zzh();
            zzf = zzhVar;
            zzrb.zza((Class<zzh>) zzh.class, zzhVar);
        }
    }

    public static final class zzi extends zzrb<zzi, zza> implements zzso {
        private static final zzi zzo;
        private static volatile zzsw<zzi> zzp;
        private int zzc;
        private long zzd;
        private zzf zze;
        private zzf zzf;
        private zzk zzg;
        private zzh zzh;
        private zzb zzi;
        private zzl zzj;
        private zzm zzk;
        private zzj zzl;
        private zza zzm;
        private zzc zzn;

        private zzi() {
        }

        public static final class zza extends zzrb.zzb<zzi, zza> implements zzso {
            private zza() {
                super(zzi.zzo);
            }

            /* synthetic */ zza(zzka zzkaVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkb$zzi>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzka zzkaVar = null;
            switch (zzka.zza[i - 1]) {
                case 1:
                    return new zzi();
                case 2:
                    return new zza(zzkaVar);
                case 3:
                    return zza(zzo, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0000\u0000\u0001\u0002\u0000\u0002\t\u0001\u0003\t\u0002\u0004\t\u0003\u0005\t\u0004\u0006\t\u0005\u0007\t\u0006\b\t\u0007\t\t\b\n\t\t\u000b\t\n", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn"});
                case 4:
                    return zzo;
                case 5:
                    zzsw<zzi> zzswVar = zzp;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzi.class) {
                            zzsw<zzi> zzswVar2 = zzp;
                            r2 = zzswVar2;
                            if (zzswVar2 == null) {
                                ?? zzaVar = new zzrb.zza(zzo);
                                zzp = zzaVar;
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
            zzi zziVar = new zzi();
            zzo = zziVar;
            zzrb.zza((Class<zzi>) zzi.class, zziVar);
        }
    }

    public static final class zzj extends zzrb<zzj, zza> implements zzso {
        private static final zzj zzg;
        private static volatile zzsw<zzj> zzh;
        private int zzc;
        private int zzd;
        private float zze;
        private float zzf;

        private zzj() {
        }

        public static final class zza extends zzrb.zzb<zzj, zza> implements zzso {
            private zza() {
                super(zzj.zzg);
            }

            /* synthetic */ zza(zzka zzkaVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkb$zzj>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzka zzkaVar = null;
            switch (zzka.zza[i - 1]) {
                case 1:
                    return new zzj();
                case 2:
                    return new zza(zzkaVar);
                case 3:
                    return zza(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0000\u0002\u0001\u0001\u0003\u0001\u0002", new Object[]{"zzc", "zzd", zzkd.zzb(), "zze", "zzf"});
                case 4:
                    return zzg;
                case 5:
                    zzsw<zzj> zzswVar = zzh;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzj.class) {
                            zzsw<zzj> zzswVar2 = zzh;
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
            zzj zzjVar = new zzj();
            zzg = zzjVar;
            zzrb.zza((Class<zzj>) zzj.class, zzjVar);
        }
    }

    public static final class zzk extends zzrb<zzk, zza> implements zzso {
        private static final zzk zzf;
        private static volatile zzsw<zzk> zzg;
        private int zzc;
        private boolean zzd;
        private boolean zze;

        private zzk() {
        }

        public static final class zza extends zzrb.zzb<zzk, zza> implements zzso {
            private zza() {
                super(zzk.zzf);
            }

            /* synthetic */ zza(zzka zzkaVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkb$zzk>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzka zzkaVar = null;
            switch (zzka.zza[i - 1]) {
                case 1:
                    return new zzk();
                case 2:
                    return new zza(zzkaVar);
                case 3:
                    return zza(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0007\u0000\u0002\u0007\u0001", new Object[]{"zzc", "zzd", "zze"});
                case 4:
                    return zzf;
                case 5:
                    zzsw<zzk> zzswVar = zzg;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzk.class) {
                            zzsw<zzk> zzswVar2 = zzg;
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
            zzk zzkVar = new zzk();
            zzf = zzkVar;
            zzrb.zza((Class<zzk>) zzk.class, zzkVar);
        }
    }

    public static final class zzl extends zzrb<zzl, zza> implements zzso {
        private static final zzl zzg;
        private static volatile zzsw<zzl> zzh;
        private int zzc;
        private int zzd;
        private int zze;
        private String zzf = BuildConfig.FLAVOR;

        public enum zzb implements zzrg {
            INVALID_TYPE(0),
            REMOVE_ALL(1),
            REMOVE_BY_PENDING_INTENT(2),
            REMOVE_BY_REQUEST_IDS(3);

            private static final zzrf<zzb> zze = new zzki();
            private final int zzf;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzf;
            }

            public static zzri zzb() {
                return zzkj.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzf + " name=" + name() + '>';
            }

            zzb(int i) {
                this.zzf = i;
            }
        }

        private zzl() {
        }

        public static final class zza extends zzrb.zzb<zzl, zza> implements zzso {
            private zza() {
                super(zzl.zzg);
            }

            /* synthetic */ zza(zzka zzkaVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkb$zzl>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzka zzkaVar = null;
            switch (zzka.zza[i - 1]) {
                case 1:
                    return new zzl();
                case 2:
                    return new zza(zzkaVar);
                case 3:
                    return zza(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0000\u0002\u0004\u0001\u0003\b\u0002", new Object[]{"zzc", "zzd", zzb.zzb(), "zze", "zzf"});
                case 4:
                    return zzg;
                case 5:
                    zzsw<zzl> zzswVar = zzh;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzl.class) {
                            zzsw<zzl> zzswVar2 = zzh;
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
            zzl zzlVar = new zzl();
            zzg = zzlVar;
            zzrb.zza((Class<zzl>) zzl.class, zzlVar);
        }
    }

    public static final class zzm extends zzrb<zzm, zza> implements zzso {
        private static final zzm zzg;
        private static volatile zzsw<zzm> zzh;
        private int zzc;
        private int zzd;
        private long zze;
        private long zzf;

        private zzm() {
        }

        public static final class zza extends zzrb.zzb<zzm, zza> implements zzso {
            private zza() {
                super(zzm.zzg);
            }

            /* synthetic */ zza(zzka zzkaVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkb$zzm>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzka zzkaVar = null;
            switch (zzka.zza[i - 1]) {
                case 1:
                    return new zzm();
                case 2:
                    return new zza(zzkaVar);
                case 3:
                    return zza(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0000\u0002\u0002\u0001\u0003\u0002\u0002", new Object[]{"zzc", "zzd", zzkd.zzb(), "zze", "zzf"});
                case 4:
                    return zzg;
                case 5:
                    zzsw<zzm> zzswVar = zzh;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzm.class) {
                            zzsw<zzm> zzswVar2 = zzh;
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
            zzm zzmVar = new zzm();
            zzg = zzmVar;
            zzrb.zza((Class<zzm>) zzm.class, zzmVar);
        }
    }
}
