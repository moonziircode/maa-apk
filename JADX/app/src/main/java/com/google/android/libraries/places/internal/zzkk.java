package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.internal.zzrb;
import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class zzkk {

    public static final class zza extends zzrb<zza, zzb> implements zzso {
        private static final zza zzg;
        private static volatile zzsw<zza> zzh;
        private int zzc;
        private String zzd = BuildConfig.FLAVOR;
        private int zze;
        private long zzf;

        /* JADX INFO: renamed from: com.google.android.libraries.places.internal.zzkk$zza$zza, reason: collision with other inner class name */
        public enum EnumC0168zza implements zzrg {
            INVALID(0),
            SHOW_NOTIFICATION(1),
            USER_DISMISSED(2),
            USER_VIEW_DASHBOARD(3);

            private static final zzrf<EnumC0168zza> zze = new zzkn();
            private final int zzf;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzf;
            }

            public static zzri zzb() {
                return zzkm.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzf + " name=" + name() + '>';
            }

            EnumC0168zza(int i) {
                this.zzf = i;
            }
        }

        private zza() {
        }

        public static final class zzb extends zzrb.zzb<zza, zzb> implements zzso {
            private zzb() {
                super(zza.zzg);
            }

            /* synthetic */ zzb(zzkl zzklVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkk$zza>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzkl zzklVar = null;
            switch (zzkl.zza[i - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new zzb(zzklVar);
                case 3:
                    return zza(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\b\u0000\u0002\f\u0001\u0003\u0002\u0002", new Object[]{"zzc", "zzd", "zze", EnumC0168zza.zzb(), "zzf"});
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
