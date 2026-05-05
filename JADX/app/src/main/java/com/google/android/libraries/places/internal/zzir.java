package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.internal.zzrb;

/* JADX INFO: loaded from: classes.dex */
public final class zzir {

    public static final class zza extends zzrb<zza, C0155zza> implements zzso {
        private static final zza zzf;
        private static volatile zzsw<zza> zzg;
        private int zzc;
        private int zzd;
        private zzc zze;

        public enum zzb implements zzrg {
            UNSPECIFIED(0),
            LOWD(1);

            private static final zzrf<zzb> zzc = new zzis();
            private final int zzd;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzd;
            }

            public static zzri zzb() {
                return zzit.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzd + " name=" + name() + '>';
            }

            zzb(int i) {
                this.zzd = i;
            }
        }

        public static final class zzc extends zzrb<zzc, zzb> implements zzso {
            private static final zzc zzg;
            private static volatile zzsw<zzc> zzh;
            private int zzc;
            private int zzd;
            private long zze;
            private long zzf;

            /* JADX INFO: renamed from: com.google.android.libraries.places.internal.zzir$zza$zzc$zza, reason: collision with other inner class name */
            public enum EnumC0156zza implements zzrg {
                UNSPECIFIED(0),
                BACKOFF(1),
                ACCEPT(2),
                REJECT(3);

                private static final zzrf<EnumC0156zza> zze = new zziv();
                private final int zzf;

                @Override // com.google.android.libraries.places.internal.zzrg
                public final int zza() {
                    return this.zzf;
                }

                public static zzri zzb() {
                    return zziu.zza;
                }

                @Override // java.lang.Enum
                public final String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzf + " name=" + name() + '>';
                }

                EnumC0156zza(int i) {
                    this.zzf = i;
                }
            }

            private zzc() {
            }

            public static final class zzb extends zzrb.zzb<zzc, zzb> implements zzso {
                private zzb() {
                    super(zzc.zzg);
                }

                /* synthetic */ zzb(zziq zziqVar) {
                    this();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v13 */
            /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzir$zza$zzc>] */
            /* JADX WARN: Type inference failed for: r2v17 */
            /* JADX WARN: Type inference failed for: r2v18 */
            @Override // com.google.android.libraries.places.internal.zzrb
            protected final Object zza(int i, Object obj, Object obj2) {
                ?? r2;
                zziq zziqVar = null;
                switch (zziq.zza[i - 1]) {
                    case 1:
                        return new zzc();
                    case 2:
                        return new zzb(zziqVar);
                    case 3:
                        return zza(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0000\u0002\u0003\u0001\u0003\u0003\u0002", new Object[]{"zzc", "zzd", EnumC0156zza.zzb(), "zze", "zzf"});
                    case 4:
                        return zzg;
                    case 5:
                        zzsw<zzc> zzswVar = zzh;
                        Object obj3 = zzswVar;
                        if (zzswVar == null) {
                            synchronized (zzc.class) {
                                zzsw<zzc> zzswVar2 = zzh;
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
                zzc zzcVar = new zzc();
                zzg = zzcVar;
                zzrb.zza((Class<zzc>) zzc.class, zzcVar);
            }
        }

        private zza() {
        }

        /* JADX INFO: renamed from: com.google.android.libraries.places.internal.zzir$zza$zza, reason: collision with other inner class name */
        public static final class C0155zza extends zzrb.zzb<zza, C0155zza> implements zzso {
            private C0155zza() {
                super(zza.zzf);
            }

            /* synthetic */ C0155zza(zziq zziqVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzir$zza>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zziq zziqVar = null;
            switch (zziq.zza[i - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new C0155zza(zziqVar);
                case 3:
                    return zza(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0000\u0002\t\u0001", new Object[]{"zzc", "zzd", zzb.zzb(), "zze"});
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
