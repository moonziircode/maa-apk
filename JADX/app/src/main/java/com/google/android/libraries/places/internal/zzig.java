package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.internal.zzrb;
import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class zzig {

    public static final class zza extends zzrb<zza, C0152zza> implements zzso {
        private static final zza zzf;
        private static volatile zzsw<zza> zzg;
        private int zzc;
        private long zzd;
        private int zze;

        private zza() {
        }

        /* JADX INFO: renamed from: com.google.android.libraries.places.internal.zzig$zza$zza, reason: collision with other inner class name */
        public static final class C0152zza extends zzrb.zzb<zza, C0152zza> implements zzso {
            private C0152zza() {
                super(zza.zzf);
            }

            /* synthetic */ C0152zza(zzih zzihVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzig$zza>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzih zzihVar = null;
            switch (zzih.zza[i - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new C0152zza(zzihVar);
                case 3:
                    return zza(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0000\u0002\u0004\u0001", new Object[]{"zzc", "zzd", "zze"});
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

    public static final class zzb extends zzrb<zzb, C0153zzb> implements zzso {
        private static final zzb zzi;
        private static volatile zzsw<zzb> zzj;
        private int zzc;
        private int zzd;
        private zzc zze;
        private zzf zzf;
        private zzd zzg;
        private zze zzh;

        public enum zza implements zzrg {
            UNKNOWN_CHRE_EVENT(0),
            CURRENT_STATE(1),
            REBOOT(2),
            ERROR(3),
            MESSAGE(4);

            private static final zzrf<zza> zzf = new zzij();
            private final int zzg;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzg;
            }

            public static zzri zzb() {
                return zzii.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + '>';
            }

            zza(int i) {
                this.zzg = i;
            }
        }

        private zzb() {
        }

        /* JADX INFO: renamed from: com.google.android.libraries.places.internal.zzig$zzb$zzb, reason: collision with other inner class name */
        public static final class C0153zzb extends zzrb.zzb<zzb, C0153zzb> implements zzso {
            private C0153zzb() {
                super(zzb.zzi);
            }

            /* synthetic */ C0153zzb(zzih zzihVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzig$zzb>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzih zzihVar = null;
            switch (zzih.zza[i - 1]) {
                case 1:
                    return new zzb();
                case 2:
                    return new C0153zzb(zzihVar);
                case 3:
                    return zza(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001\f\u0000\u0002\t\u0001\u0003\t\u0002\u0004\t\u0003\u0005\t\u0004", new Object[]{"zzc", "zzd", zza.zzb(), "zze", "zzf", "zzg", "zzh"});
                case 4:
                    return zzi;
                case 5:
                    zzsw<zzb> zzswVar = zzj;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzb.class) {
                            zzsw<zzb> zzswVar2 = zzj;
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
            zzb zzbVar = new zzb();
            zzi = zzbVar;
            zzrb.zza((Class<zzb>) zzb.class, zzbVar);
        }
    }

    public static final class zzc extends zzrb<zzc, zza> implements zzso {
        private static final zzc zzf;
        private static volatile zzsw<zzc> zzg;
        private int zzc;
        private zzrm<zza> zzd = zzk();
        private int zze;

        private zzc() {
        }

        public static final class zza extends zzrb.zzb<zzc, zza> implements zzso {
            private zza() {
                super(zzc.zzf);
            }

            /* synthetic */ zza(zzih zzihVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzig$zzc>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzih zzihVar = null;
            switch (zzih.zza[i - 1]) {
                case 1:
                    return new zzc();
                case 2:
                    return new zza(zzihVar);
                case 3:
                    return zza(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u0004\u0000", new Object[]{"zzc", "zzd", zza.class, "zze"});
                case 4:
                    return zzf;
                case 5:
                    zzsw<zzc> zzswVar = zzg;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzc.class) {
                            zzsw<zzc> zzswVar2 = zzg;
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
            zzc zzcVar = new zzc();
            zzf = zzcVar;
            zzrb.zza((Class<zzc>) zzc.class, zzcVar);
        }
    }

    public static final class zzd extends zzrb<zzd, zza> implements zzso {
        private static final zzd zzf;
        private static volatile zzsw<zzd> zzg;
        private int zzc;
        private int zzd;
        private String zze = BuildConfig.FLAVOR;

        public enum zzb implements zzrg {
            UNKNOWN_ERROR(0),
            LOAD(1),
            UNLOAD(2);

            private static final zzrf<zzb> zzd = new zzik();
            private final int zze;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zze;
            }

            public static zzri zzb() {
                return zzil.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zze + " name=" + name() + '>';
            }

            zzb(int i) {
                this.zze = i;
            }
        }

        private zzd() {
        }

        public static final class zza extends zzrb.zzb<zzd, zza> implements zzso {
            private zza() {
                super(zzd.zzf);
            }

            /* synthetic */ zza(zzih zzihVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzig$zzd>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzih zzihVar = null;
            switch (zzih.zza[i - 1]) {
                case 1:
                    return new zzd();
                case 2:
                    return new zza(zzihVar);
                case 3:
                    return zza(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0000\u0002\b\u0001", new Object[]{"zzc", "zzd", zzb.zzb(), "zze"});
                case 4:
                    return zzf;
                case 5:
                    zzsw<zzd> zzswVar = zzg;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzd.class) {
                            zzsw<zzd> zzswVar2 = zzg;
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
            zzd zzdVar = new zzd();
            zzf = zzdVar;
            zzrb.zza((Class<zzd>) zzd.class, zzdVar);
        }
    }

    public static final class zze extends zzrb<zze, zzb> implements zzso {
        private static final zze zzg;
        private static volatile zzsw<zze> zzh;
        private int zzc;
        private zza zzd;
        private int zze;
        private int zzf;

        public enum zza implements zzrg {
            UNKNOWN_DIRECTION(0),
            AP_TO_CHRE(1),
            CHRE_TO_AP(2);

            private static final zzrf<zza> zzd = new zzin();
            private final int zze;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zze;
            }

            public static zzri zzb() {
                return zzim.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zze + " name=" + name() + '>';
            }

            zza(int i) {
                this.zze = i;
            }
        }

        private zze() {
        }

        public static final class zzb extends zzrb.zzb<zze, zzb> implements zzso {
            private zzb() {
                super(zze.zzg);
            }

            /* synthetic */ zzb(zzih zzihVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzig$zze>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzih zzihVar = null;
            switch (zzih.zza[i - 1]) {
                case 1:
                    return new zze();
                case 2:
                    return new zzb(zzihVar);
                case 3:
                    return zza(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0000\u0002\f\u0001\u0003\u0004\u0002", new Object[]{"zzc", "zzd", "zze", zza.zzb(), "zzf"});
                case 4:
                    return zzg;
                case 5:
                    zzsw<zze> zzswVar = zzh;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zze.class) {
                            zzsw<zze> zzswVar2 = zzh;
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
            zze zzeVar = new zze();
            zzg = zzeVar;
            zzrb.zza((Class<zze>) zze.class, zzeVar);
        }
    }

    public static final class zzf extends zzrb<zzf, zza> implements zzso {
        private static final zzf zze;
        private static volatile zzsw<zzf> zzf;
        private int zzc;
        private long zzd;

        private zzf() {
        }

        public static final class zza extends zzrb.zzb<zzf, zza> implements zzso {
            private zza() {
                super(zzf.zze);
            }

            /* synthetic */ zza(zzih zzihVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzig$zzf>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzih zzihVar = null;
            switch (zzih.zza[i - 1]) {
                case 1:
                    return new zzf();
                case 2:
                    return new zza(zzihVar);
                case 3:
                    return zza(zze, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0002\u0000", new Object[]{"zzc", "zzd"});
                case 4:
                    return zze;
                case 5:
                    zzsw<zzf> zzswVar = zzf;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzf.class) {
                            zzsw<zzf> zzswVar2 = zzf;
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
            zzf zzfVar = new zzf();
            zze = zzfVar;
            zzrb.zza((Class<zzf>) zzf.class, zzfVar);
        }
    }
}
