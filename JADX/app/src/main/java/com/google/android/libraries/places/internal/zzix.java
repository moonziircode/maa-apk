package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.internal.zzrb;
import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class zzix {

    public static final class zza extends zzrb<zza, zzc> implements zzso {
        private static final zza zzl;
        private static volatile zzsw<zza> zzm;
        private int zzc;
        private int zzd;
        private long zzf;
        private int zzg;
        private long zzi;
        private long zzj;
        private int zzk;
        private String zze = BuildConfig.FLAVOR;
        private String zzh = BuildConfig.FLAVOR;

        /* JADX INFO: renamed from: com.google.android.libraries.places.internal.zzix$zza$zza, reason: collision with other inner class name */
        public enum EnumC0157zza implements zzrg {
            UNKNOWN(0),
            DELIVERY(1),
            INTERACTION(2);

            private static final zzrf<EnumC0157zza> zzd = new zziz();
            private final int zze;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zze;
            }

            public static zzri zzb() {
                return zziy.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zze + " name=" + name() + '>';
            }

            EnumC0157zza(int i) {
                this.zze = i;
            }
        }

        public enum zzb implements zzrg {
            UNKNOWN_CONNECTIVITY_TYPE(0),
            CELL(1),
            WIFI(2);

            private static final zzrf<zzb> zzd = new zzjb();
            private final int zze;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zze;
            }

            public static zzri zzb() {
                return zzja.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zze + " name=" + name() + '>';
            }

            zzb(int i) {
                this.zze = i;
            }
        }

        public enum zzd implements zzrg {
            UNKNOWN_TIMESTAMP_TYPE(0),
            NATIVE(1),
            SUPPLIED(2);

            private static final zzrf<zzd> zzd = new zzjc();
            private final int zze;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zze;
            }

            public static zzri zzb() {
                return zzjd.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zze + " name=" + name() + '>';
            }

            zzd(int i) {
                this.zze = i;
            }
        }

        private zza() {
        }

        public static final class zzc extends zzrb.zzb<zza, zzc> implements zzso {
            private zzc() {
                super(zza.zzl);
            }

            /* synthetic */ zzc(zziw zziwVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzix$zza>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zziw zziwVar = null;
            switch (zziw.zza[i - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new zzc(zziwVar);
                case 3:
                    return zza(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001\f\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\f\u0003\u0005\b\u0004\u0006\u0002\u0005\u0007\u0002\u0006\b\f\u0007", new Object[]{"zzc", "zzd", EnumC0157zza.zzb(), "zze", "zzf", "zzg", zzb.zzb(), "zzh", "zzi", "zzj", "zzk", zzd.zzb()});
                case 4:
                    return zzl;
                case 5:
                    zzsw<zza> zzswVar = zzm;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zza.class) {
                            zzsw<zza> zzswVar2 = zzm;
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
            zza zzaVar = new zza();
            zzl = zzaVar;
            zzrb.zza((Class<zza>) zza.class, zzaVar);
        }
    }

    public static final class zzb extends zzrb<zzb, C0158zzb> implements zzso {
        private static final zzb zzf;
        private static volatile zzsw<zzb> zzg;
        private int zzc;
        private int zzd;
        private zza zze;

        public enum zza implements zzrg {
            UNKNOWN(0),
            LIFECYCLE(1);

            private static final zzrf<zza> zzc = new zzjf();
            private final int zzd;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzd;
            }

            public static zzri zzb() {
                return zzje.zza;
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

        /* JADX INFO: renamed from: com.google.android.libraries.places.internal.zzix$zzb$zzb, reason: collision with other inner class name */
        public static final class C0158zzb extends zzrb.zzb<zzb, C0158zzb> implements zzso {
            private C0158zzb() {
                super(zzb.zzf);
            }

            /* synthetic */ C0158zzb(zziw zziwVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzix$zzb>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zziw zziwVar = null;
            switch (zziw.zza[i - 1]) {
                case 1:
                    return new zzb();
                case 2:
                    return new C0158zzb(zziwVar);
                case 3:
                    return zza(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0000\u0002\t\u0001", new Object[]{"zzc", "zzd", zza.zzb(), "zze"});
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
}
