package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.internal.zzrb;
import com.karumi.dexter.BuildConfig;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class zzhx {

    public static final class zza extends zzrb<zza, C0150zza> implements zzso {
        private static final zza zzl;
        private static volatile zzsw<zza> zzm;
        private int zzc;
        private int zze;
        private int zzf;
        private int zzh;
        private int zzi;
        private int zzj;
        private int zzk;
        private String zzd = BuildConfig.FLAVOR;
        private String zzg = BuildConfig.FLAVOR;

        public enum zzb implements zzrg {
            STATUS_UNKNOWN(0),
            STATUS_TRUE(1),
            STATUS_FALSE(2);

            private static final zzrf<zzb> zzd = new zzhy();
            private final int zze;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zze;
            }

            public static zzri zzb() {
                return zzhz.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zze + " name=" + name() + '>';
            }

            zzb(int i) {
                this.zze = i;
            }
        }

        public enum zzc implements zzrg {
            GRANULARITY_UNKNOWN(0),
            NONE(1),
            COARSE(2),
            FINE(3);

            private static final zzrf<zzc> zze = new zzib();
            private final int zzf;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzf;
            }

            public static zzri zzb() {
                return zzia.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzf + " name=" + name() + '>';
            }

            zzc(int i) {
                this.zzf = i;
            }
        }

        public enum zzd implements zzrg {
            PERMISSION_UNKNOWN(0),
            ALWAYS(1),
            WHILE_IN_USE(2),
            DENY(3);

            private static final zzrf<zzd> zze = new zzic();
            private final int zzf;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzf;
            }

            public static zzri zzb() {
                return zzie.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzf + " name=" + name() + '>';
            }

            zzd(int i) {
                this.zzf = i;
            }
        }

        private zza() {
        }

        /* JADX INFO: renamed from: com.google.android.libraries.places.internal.zzhx$zza$zza, reason: collision with other inner class name */
        public static final class C0150zza extends zzrb.zzb<zza, C0150zza> implements zzso {
            private C0150zza() {
                super(zza.zzl);
            }

            public final C0150zza zza(String str) {
                zzb();
                ((zza) this.zza).zza(str);
                return this;
            }

            public final C0150zza zza(int i) {
                zzb();
                ((zza) this.zza).zzb(i);
                return this;
            }

            /* synthetic */ C0150zza(zzhw zzhwVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(String str) {
            Objects.requireNonNull(str);
            this.zzc |= 1;
            this.zzd = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(int i) {
            this.zzc |= 2;
            this.zze = i;
        }

        public static C0150zza zza() {
            return zzl.zzf();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzhx$zza>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzhw zzhwVar = null;
            switch (zzhw.zza[i - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new C0150zza(zzhwVar);
                case 3:
                    return zza(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001\b\u0000\u0002\u0004\u0001\u0003\u0004\u0002\u0004\b\u0003\u0005\u0004\u0004\u0006\f\u0005\u0007\f\u0006\b\f\u0007", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", zzb.zzb(), "zzj", zzd.zzb(), "zzk", zzc.zzb()});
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
}
