package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.internal.zzrb;

/* JADX INFO: loaded from: classes.dex */
public final class zzjt {

    public static final class zza extends zzrb<zza, C0164zza> implements zzso {
        private static final zza zzg;
        private static volatile zzsw<zza> zzh;
        private int zzc;
        private int zzd;
        private int zze;
        private byte zzf = 2;

        private zza() {
        }

        /* JADX INFO: renamed from: com.google.android.libraries.places.internal.zzjt$zza$zza, reason: collision with other inner class name */
        public static final class C0164zza extends zzrb.zzb<zza, C0164zza> implements zzso {
            private C0164zza() {
                super(zza.zzg);
            }

            /* synthetic */ C0164zza(zzjs zzjsVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v13 */
        /* JADX WARN: Type inference failed for: r3v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzjt$zza>] */
        /* JADX WARN: Type inference failed for: r3v19 */
        /* JADX WARN: Type inference failed for: r3v20 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r3;
            zzjs zzjsVar = null;
            switch (zzjs.zza[i - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new C0164zza(zzjsVar);
                case 3:
                    return zza(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001Ԇ\u0000\u0002Ԇ\u0001", new Object[]{"zzc", "zzd", "zze"});
                case 4:
                    return zzg;
                case 5:
                    zzsw<zza> zzswVar = zzh;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zza.class) {
                            zzsw<zza> zzswVar2 = zzh;
                            r3 = zzswVar2;
                            if (zzswVar2 == null) {
                                ?? zzaVar = new zzrb.zza(zzg);
                                zzh = zzaVar;
                                r3 = zzaVar;
                            }
                            break;
                        }
                        obj3 = r3;
                    }
                    return obj3;
                case 6:
                    return Byte.valueOf(this.zzf);
                case 7:
                    this.zzf = (byte) (obj == null ? 0 : 1);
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

    public static final class zzb extends zzrb<zzb, zza> implements zzso {
        private static final zzb zzg;
        private static volatile zzsw<zzb> zzh;
        private int zzc;
        private zza zzd;
        private zza zze;
        private byte zzf = 2;

        private zzb() {
        }

        public static final class zza extends zzrb.zzb<zzb, zza> implements zzso {
            private zza() {
                super(zzb.zzg);
            }

            /* synthetic */ zza(zzjs zzjsVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v13 */
        /* JADX WARN: Type inference failed for: r3v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzjt$zzb>] */
        /* JADX WARN: Type inference failed for: r3v19 */
        /* JADX WARN: Type inference failed for: r3v20 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r3;
            zzjs zzjsVar = null;
            switch (zzjs.zza[i - 1]) {
                case 1:
                    return new zzb();
                case 2:
                    return new zza(zzjsVar);
                case 3:
                    return zza(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001Љ\u0000\u0002Љ\u0001", new Object[]{"zzc", "zzd", "zze"});
                case 4:
                    return zzg;
                case 5:
                    zzsw<zzb> zzswVar = zzh;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzb.class) {
                            zzsw<zzb> zzswVar2 = zzh;
                            r3 = zzswVar2;
                            if (zzswVar2 == null) {
                                ?? zzaVar = new zzrb.zza(zzg);
                                zzh = zzaVar;
                                r3 = zzaVar;
                            }
                            break;
                        }
                        obj3 = r3;
                    }
                    return obj3;
                case 6:
                    return Byte.valueOf(this.zzf);
                case 7:
                    this.zzf = (byte) (obj == null ? 0 : 1);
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
}
