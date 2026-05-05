package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.internal.zzid;
import com.google.android.libraries.places.internal.zzig;
import com.google.android.libraries.places.internal.zzir;
import com.google.android.libraries.places.internal.zzix;
import com.google.android.libraries.places.internal.zzjh;
import com.google.android.libraries.places.internal.zzjk;
import com.google.android.libraries.places.internal.zzjm;
import com.google.android.libraries.places.internal.zzjv;
import com.google.android.libraries.places.internal.zzkb;
import com.google.android.libraries.places.internal.zzkk;
import com.google.android.libraries.places.internal.zzkp;
import com.google.android.libraries.places.internal.zzkr;
import com.google.android.libraries.places.internal.zzmm;
import com.google.android.libraries.places.internal.zzpo;
import com.google.android.libraries.places.internal.zzrb;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class zzhr {

    public static final class zza extends zzrb<zza, zzb> implements zzso {
        private static final zza zzt;
        private static volatile zzsw<zza> zzu;
        private int zzc;
        private zzmm.zzs zze;
        private zzjh.zza zzf;
        private zzpo.zza zzg;
        private zzkr.zzo zzh;
        private zzjv.zzi zzi;
        private zzjm.zzb zzj;
        private zzir.zza zzk;
        private zzig.zzb zzl;
        private zzjk.zzc zzm;
        private zzkb.zzi zzn;
        private zzkk.zza zzo;
        private zzkp.zza zzp;
        private zzix.zzb zzq;
        private zzid.zzb zzr;
        private byte zzs = 2;
        private int zzd = 1;

        /* JADX INFO: renamed from: com.google.android.libraries.places.internal.zzhr$zza$zza, reason: collision with other inner class name */
        public enum EnumC0149zza implements zzrg {
            PLACES(1),
            ENGINE_STATS(2),
            USER_CONFIG(3),
            PLACE_INFERENCE(4),
            FLP(5),
            GEOCODER_STATS(6),
            DIALOGS(7),
            CHRE(8),
            FOP(9),
            GEOFENCER(10),
            RE_UP(11),
            NANOAPP(12),
            EMERGENCY_ALERT(13),
            BLUEPIXEL(14);

            private static final zzrf<EnumC0149zza> zzo = new zzhv();
            private final int zzp;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzp;
            }

            public static zzri zzb() {
                return zzhu.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzp + " name=" + name() + '>';
            }

            EnumC0149zza(int i) {
                this.zzp = i;
            }
        }

        private zza() {
        }

        public static final class zzb extends zzrb.zzb<zza, zzb> implements zzso {
            private zzb() {
                super(zza.zzt);
            }

            public final zzb zza(EnumC0149zza enumC0149zza) {
                zzb();
                ((zza) this.zza).zza(enumC0149zza);
                return this;
            }

            public final zzb zza(zzmm.zzs zzsVar) {
                zzb();
                ((zza) this.zza).zza(zzsVar);
                return this;
            }

            /* synthetic */ zzb(zzht zzhtVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(EnumC0149zza enumC0149zza) {
            Objects.requireNonNull(enumC0149zza);
            this.zzc |= 1;
            this.zzd = enumC0149zza.zza();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzmm.zzs zzsVar) {
            Objects.requireNonNull(zzsVar);
            this.zze = zzsVar;
            this.zzc |= 2;
        }

        public static zzb zza() {
            return zzt.zzf();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v13 */
        /* JADX WARN: Type inference failed for: r3v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzhr$zza>] */
        /* JADX WARN: Type inference failed for: r3v19 */
        /* JADX WARN: Type inference failed for: r3v20 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r3;
            zzht zzhtVar = null;
            switch (zzht.zza[i - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new zzb(zzhtVar);
                case 3:
                    return zza(zzt, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0001\u0001\f\u0000\u0002Љ\u0001\u0003\t\u0002\u0004\t\u0003\u0005\t\u0004\u0006\t\u0005\u0007\t\u0006\b\t\u0007\t\t\b\n\t\t\u000b\t\n\f\t\u000b\r\t\f\u000e\t\r\u000f\t\u000e", new Object[]{"zzc", "zzd", EnumC0149zza.zzb(), "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr"});
                case 4:
                    return zzt;
                case 5:
                    zzsw<zza> zzswVar = zzu;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zza.class) {
                            zzsw<zza> zzswVar2 = zzu;
                            r3 = zzswVar2;
                            if (zzswVar2 == null) {
                                ?? zzaVar = new zzrb.zza(zzt);
                                zzu = zzaVar;
                                r3 = zzaVar;
                            }
                            break;
                        }
                        obj3 = r3;
                    }
                    return obj3;
                case 6:
                    return Byte.valueOf(this.zzs);
                case 7:
                    this.zzs = (byte) (obj == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            zza zzaVar = new zza();
            zzt = zzaVar;
            zzrb.zza((Class<zza>) zza.class, zzaVar);
        }
    }
}
