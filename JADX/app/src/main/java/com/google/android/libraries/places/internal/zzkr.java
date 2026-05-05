package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.internal.zzrb;

/* JADX INFO: loaded from: classes.dex */
public final class zzkr {

    public static final class zza extends zzrb<zza, C0170zza> implements zzso {
        private static final zza zze;
        private static volatile zzsw<zza> zzf;
        private int zzc;
        private int zzd;

        private zza() {
        }

        /* JADX INFO: renamed from: com.google.android.libraries.places.internal.zzkr$zza$zza, reason: collision with other inner class name */
        public static final class C0170zza extends zzrb.zzb<zza, C0170zza> implements zzso {
            private C0170zza() {
                super(zza.zze);
            }

            /* synthetic */ C0170zza(zzkq zzkqVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkr$zza>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzkq zzkqVar = null;
            switch (zzkq.zza[i - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new C0170zza(zzkqVar);
                case 3:
                    return zza(zze, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0004\u0000", new Object[]{"zzc", "zzd"});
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
        private static final zzb zzj;
        private static volatile zzsw<zzb> zzk;
        private int zzc;
        private int zzd;
        private int zze;
        private int zzf;
        private int zzg;
        private boolean zzh;
        private int zzi;

        /* JADX INFO: renamed from: com.google.android.libraries.places.internal.zzkr$zzb$zzb, reason: collision with other inner class name */
        public enum EnumC0171zzb implements zzrg {
            NOT_REQUIRED(0),
            ISSUED(1),
            REQUIRED_BUT_GPS_SPEED_TOO_HIGH(2),
            REQUIRED_BUT_RECENTLY_MADE(3),
            REQUIRED_BUT_USER_ON_THE_GO(4),
            REQUIRED_BUT_USER_IN_TRANSIT(5);

            private static final zzrf<EnumC0171zzb> zzg = new zzks();
            private final int zzh;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzh;
            }

            public static zzri zzb() {
                return zzkt.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzh + " name=" + name() + '>';
            }

            EnumC0171zzb(int i) {
                this.zzh = i;
            }
        }

        private zzb() {
        }

        public static final class zza extends zzrb.zzb<zzb, zza> implements zzso {
            private zza() {
                super(zzb.zzj);
            }

            /* synthetic */ zza(zzkq zzkqVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkr$zzb>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzkq zzkqVar = null;
            switch (zzkq.zza[i - 1]) {
                case 1:
                    return new zzb();
                case 2:
                    return new zza(zzkqVar);
                case 3:
                    return zza(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u0004\u0000\u0002\u0004\u0001\u0003\u0004\u0002\u0004\u0004\u0003\u0005\u0007\u0004\u0006\f\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", EnumC0171zzb.zzb()});
                case 4:
                    return zzj;
                case 5:
                    zzsw<zzb> zzswVar = zzk;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzb.class) {
                            zzsw<zzb> zzswVar2 = zzk;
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
            zzb zzbVar = new zzb();
            zzj = zzbVar;
            zzrb.zza((Class<zzb>) zzb.class, zzbVar);
        }
    }

    public static final class zzc extends zzrb<zzc, zzb> implements zzso {
        private static final zzc zzg;
        private static volatile zzsw<zzc> zzh;
        private int zzc;
        private int zzd;
        private zze zze;
        private zza zzf;

        public enum zza implements zzrg {
            UNKNOWN(0),
            LOCATION_WITH_WIFI(1),
            BLE_BEACON(2);

            private static final zzrf<zza> zzd = new zzkv();
            private final int zze;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zze;
            }

            public static zzri zzb() {
                return zzku.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zze + " name=" + name() + '>';
            }

            zza(int i) {
                this.zze = i;
            }
        }

        private zzc() {
        }

        public static final class zzb extends zzrb.zzb<zzc, zzb> implements zzso {
            private zzb() {
                super(zzc.zzg);
            }

            /* synthetic */ zzb(zzkq zzkqVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkr$zzc>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzkq zzkqVar = null;
            switch (zzkq.zza[i - 1]) {
                case 1:
                    return new zzc();
                case 2:
                    return new zzb(zzkqVar);
                case 3:
                    return zza(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0000\u0002\t\u0001\u0003\t\u0002", new Object[]{"zzc", "zzd", zza.zzb(), "zze", "zzf"});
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

    public static final class zzd extends zzrb<zzd, zza> implements zzso {
        private static final zzd zzg;
        private static volatile zzsw<zzd> zzh;
        private int zzc;
        private int zzd;
        private int zze;
        private int zzf;

        public enum zzb implements zzrg {
            UNKNOWN_COMPONENT(0),
            CENTRAL_ENGINE(1),
            ANONYMOUS_ENGINE(2),
            PERSONALIZED_ENGINE(3);

            private static final zzrf<zzb> zze = new zzkw();
            private final int zzf;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzf;
            }

            public static zzri zzb() {
                return zzkx.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzf + " name=" + name() + '>';
            }

            zzb(int i) {
                this.zzf = i;
            }
        }

        public enum zzc implements zzrg {
            UNKNOWN_MODE(0),
            ZERO_POWER(1),
            STATE_ONLY(2),
            FULL_INFERENCE(3);

            private static final zzrf<zzc> zze = new zzkz();
            private final int zzf;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzf;
            }

            public static zzri zzb() {
                return zzky.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzf + " name=" + name() + '>';
            }

            zzc(int i) {
                this.zzf = i;
            }
        }

        /* JADX INFO: renamed from: com.google.android.libraries.places.internal.zzkr$zzd$zzd, reason: collision with other inner class name */
        public enum EnumC0172zzd implements zzrg {
            UNKNOWN_STATE_CHANGE(0),
            STARTED(1),
            STOPPED(2);

            private static final zzrf<EnumC0172zzd> zzd = new zzla();
            private final int zze;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zze;
            }

            public static zzri zzb() {
                return zzlb.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zze + " name=" + name() + '>';
            }

            EnumC0172zzd(int i) {
                this.zze = i;
            }
        }

        private zzd() {
        }

        public static final class zza extends zzrb.zzb<zzd, zza> implements zzso {
            private zza() {
                super(zzd.zzg);
            }

            /* synthetic */ zza(zzkq zzkqVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkr$zzd>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzkq zzkqVar = null;
            switch (zzkq.zza[i - 1]) {
                case 1:
                    return new zzd();
                case 2:
                    return new zza(zzkqVar);
                case 3:
                    return zza(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0000\u0002\f\u0001\u0003\f\u0002", new Object[]{"zzc", "zzd", zzb.zzb(), "zze", EnumC0172zzd.zzb(), "zzf", zzc.zzb()});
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
        private static final zze zzi;
        private static volatile zzsw<zze> zzj;
        private int zzc;
        private int zzd;
        private int zze;
        private int zzf;
        private int zzg;
        private int zzh;

        private zze() {
        }

        public static final class zza extends zzrb.zzb<zze, zza> implements zzso {
            private zza() {
                super(zze.zzi);
            }

            /* synthetic */ zza(zzkq zzkqVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkr$zze>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzkq zzkqVar = null;
            switch (zzkq.zza[i - 1]) {
                case 1:
                    return new zze();
                case 2:
                    return new zza(zzkqVar);
                case 3:
                    return zza(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\u000f\u0001\u0003\u000f\u0002\u0004\u0004\u0003\u0005\u000f\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
                case 4:
                    return zzi;
                case 5:
                    zzsw<zze> zzswVar = zzj;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zze.class) {
                            zzsw<zze> zzswVar2 = zzj;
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
            zze zzeVar = new zze();
            zzi = zzeVar;
            zzrb.zza((Class<zze>) zze.class, zzeVar);
        }
    }

    public static final class zzf extends zzrb<zzf, zzb> implements zzso {
        private static final zzf zzg;
        private static volatile zzsw<zzf> zzh;
        private int zzc;
        private int zzd;
        private boolean zze;
        private long zzf;

        public enum zza implements zzrg {
            UNKNOWN_TYPE(0),
            IO_EXCEPTION(1),
            FILE_NOT_FOUND(2);

            private static final zzrf<zza> zzd = new zzld();
            private final int zze;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zze;
            }

            public static zzri zzb() {
                return zzlc.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zze + " name=" + name() + '>';
            }

            zza(int i) {
                this.zze = i;
            }
        }

        private zzf() {
        }

        public static final class zzb extends zzrb.zzb<zzf, zzb> implements zzso {
            private zzb() {
                super(zzf.zzg);
            }

            /* synthetic */ zzb(zzkq zzkqVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkr$zzf>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzkq zzkqVar = null;
            switch (zzkq.zza[i - 1]) {
                case 1:
                    return new zzf();
                case 2:
                    return new zzb(zzkqVar);
                case 3:
                    return zza(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0000\u0002\u0007\u0001\u0003\u0002\u0002", new Object[]{"zzc", "zzd", zza.zzb(), "zze", "zzf"});
                case 4:
                    return zzg;
                case 5:
                    zzsw<zzf> zzswVar = zzh;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzf.class) {
                            zzsw<zzf> zzswVar2 = zzh;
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
            zzf zzfVar = new zzf();
            zzg = zzfVar;
            zzrb.zza((Class<zzf>) zzf.class, zzfVar);
        }
    }

    public static final class zzg extends zzrb<zzg, zza> implements zzso {
        private static final zzg zzh;
        private static volatile zzsw<zzg> zzi;
        private int zzc;
        private int zzd;
        private int zze;
        private int zzf;
        private int zzg;

        public enum zzb implements zzrg {
            UNDEFINED_SOURCE(0),
            INTERNAL_STORAGE(1),
            MOBILE_DATA_DOWNLOAD(2),
            APK(3),
            SERVER_DOWNLOAD(4);

            private static final zzrf<zzb> zzf = new zzle();
            private final int zzg;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzg;
            }

            public static zzri zzb() {
                return zzlf.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + '>';
            }

            zzb(int i) {
                this.zzg = i;
            }
        }

        public enum zzc implements zzrg {
            UNDEFINED_STATUS(0),
            SUCCESS(1),
            NO_FILE_AVAILABLE(2),
            PARSING_FAILED(3),
            SERVER_REQUEST_FAILED(4),
            MDD_CONNECTION_FAILED(5),
            FILE_READ_FAILED(6);

            private static final zzrf<zzc> zzh = new zzlh();
            private final int zzi;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzi;
            }

            public static zzri zzb() {
                return zzlg.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzi + " name=" + name() + '>';
            }

            zzc(int i) {
                this.zzi = i;
            }
        }

        private zzg() {
        }

        public static final class zza extends zzrb.zzb<zzg, zza> implements zzso {
            private zza() {
                super(zzg.zzh);
            }

            /* synthetic */ zza(zzkq zzkqVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkr$zzg>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzkq zzkqVar = null;
            switch (zzkq.zza[i - 1]) {
                case 1:
                    return new zzg();
                case 2:
                    return new zza(zzkqVar);
                case 3:
                    return zza(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\f\u0000\u0002\f\u0001\u0003\f\u0002\u0004\u0004\u0003", new Object[]{"zzc", "zzd", zzb.zzb(), "zze", zzc.zzb(), "zzf", zzlj.zzb(), "zzg"});
                case 4:
                    return zzh;
                case 5:
                    zzsw<zzg> zzswVar = zzi;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzg.class) {
                            zzsw<zzg> zzswVar2 = zzi;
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
            zzg zzgVar = new zzg();
            zzh = zzgVar;
            zzrb.zza((Class<zzg>) zzg.class, zzgVar);
        }
    }

    public static final class zzh extends zzrb<zzh, zzb> implements zzso {
        private static final zzh zzm;
        private static volatile zzsw<zzh> zzn;
        private int zzc;
        private int zzd;
        private int zze;
        private int zzf;
        private int zzg;
        private zzq zzh;
        private zzk zzi;
        private zzp zzj;
        private int zzk;
        private int zzl;

        public enum zza implements zzrg {
            UNKNOWN_STATUS(0),
            LOW_BATTERY(1),
            NORMAL_BATTERY(2),
            CHARGING(3);

            private static final zzrf<zza> zze = new zzll();
            private final int zzf;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzf;
            }

            public static zzri zzb() {
                return zzlm.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzf + " name=" + name() + '>';
            }

            zza(int i) {
                this.zzf = i;
            }
        }

        public enum zzc implements zzrg {
            UNKNOWN(0),
            WLAN(1),
            MOBILE(2),
            OTHER(3);

            private static final zzrf<zzc> zze = new zzln();
            private final int zzf;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzf;
            }

            public static zzri zzb() {
                return zzlo.zza;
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
            UNKNOWN_NETWORK_REQUEST(0),
            PLACE_INFO_REQUEST(1),
            PERSONALIZED_PLACE_INFO_REQUEST(2),
            PLACE_INFERENCE_MODEL_WEIGHTS_REQUEST(3);

            private static final zzrf<zzd> zze = new zzlq();
            private final int zzf;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzf;
            }

            public static zzri zzb() {
                return zzlp.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzf + " name=" + name() + '>';
            }

            zzd(int i) {
                this.zzf = i;
            }
        }

        public enum zze implements zzrg {
            UNKNOWN_SERVER_TYPE(0),
            PLACES_SERVER(1),
            SEMANTIC_LOCATION_SERVER(2);

            private static final zzrf<zze> zzd = new zzlr();
            private final int zze;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zze;
            }

            public static zzri zzb() {
                return zzls.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zze + " name=" + name() + '>';
            }

            zze(int i) {
                this.zze = i;
            }
        }

        public enum zzf implements zzrg {
            UNKNOWN_REQUEST_STATUS(0),
            SUCCESS(1),
            TIMEOUT(2),
            NETWORK_ERROR(3);

            private static final zzrf<zzf> zze = new zzlu();
            private final int zzf;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzf;
            }

            public static zzri zzb() {
                return zzlt.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzf + " name=" + name() + '>';
            }

            zzf(int i) {
                this.zzf = i;
            }
        }

        private zzh() {
        }

        public static final class zzb extends zzrb.zzb<zzh, zzb> implements zzso {
            private zzb() {
                super(zzh.zzm);
            }

            /* synthetic */ zzb(zzkq zzkqVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkr$zzh>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzkq zzkqVar = null;
            switch (zzkq.zza[i - 1]) {
                case 1:
                    return new zzh();
                case 2:
                    return new zzb(zzkqVar);
                case 3:
                    return zza(zzm, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001\f\u0000\u0002\f\u0001\u0003\u0004\u0002\u0004\f\u0003\u0005\t\u0004\u0006\t\u0005\u0007\t\u0006\b\f\u0007\t\f\b", new Object[]{"zzc", "zzd", zzd.zzb(), "zze", zzf.zzb(), "zzf", "zzg", zzc.zzb(), "zzh", "zzi", "zzj", "zzk", zza.zzb(), "zzl", zze.zzb()});
                case 4:
                    return zzm;
                case 5:
                    zzsw<zzh> zzswVar = zzn;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzh.class) {
                            zzsw<zzh> zzswVar2 = zzn;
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
            zzh zzhVar = new zzh();
            zzm = zzhVar;
            zzrb.zza((Class<zzh>) zzh.class, zzhVar);
        }
    }

    public static final class zzi extends zzrb<zzi, zza> implements zzso {
        private static final zzi zze;
        private static volatile zzsw<zzi> zzf;
        private int zzc;
        private int zzd;

        private zzi() {
        }

        public static final class zza extends zzrb.zzb<zzi, zza> implements zzso {
            private zza() {
                super(zzi.zze);
            }

            /* synthetic */ zza(zzkq zzkqVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkr$zzi>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzkq zzkqVar = null;
            switch (zzkq.zza[i - 1]) {
                case 1:
                    return new zzi();
                case 2:
                    return new zza(zzkqVar);
                case 3:
                    return zza(zze, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0004\u0000", new Object[]{"zzc", "zzd"});
                case 4:
                    return zze;
                case 5:
                    zzsw<zzi> zzswVar = zzf;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzi.class) {
                            zzsw<zzi> zzswVar2 = zzf;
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
            zzi zziVar = new zzi();
            zze = zziVar;
            zzrb.zza((Class<zzi>) zzi.class, zziVar);
        }
    }

    public static final class zzj extends zzrb<zzj, zza> implements zzso {
        private static final zzj zzl;
        private static volatile zzsw<zzj> zzm;
        private int zzc;
        private int zzd;
        private int zze;
        private int zzf;
        private int zzg;
        private int zzh;
        private boolean zzi;
        private int zzj;
        private int zzk;

        public enum zzb implements zzrg {
            CONTEXT_MANAGER(0),
            MDH(1);

            private static final zzrf<zzb> zzc = new zzlv();
            private final int zzd;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzd;
            }

            public static zzri zzb() {
                return zzlw.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzd + " name=" + name() + '>';
            }

            zzb(int i) {
                this.zzd = i;
            }
        }

        public enum zzc implements zzrg {
            SUCCESS(0),
            PROTO_PARSING_ERROR(1),
            REQUEST_FAILED(2);

            private static final zzrf<zzc> zzd = new zzly();
            private final int zze;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zze;
            }

            public static zzri zzb() {
                return zzlx.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zze + " name=" + name() + '>';
            }

            zzc(int i) {
                this.zze = i;
            }
        }

        private zzj() {
        }

        public static final class zza extends zzrb.zzb<zzj, zza> implements zzso {
            private zza() {
                super(zzj.zzl);
            }

            /* synthetic */ zza(zzkq zzkqVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkr$zzj>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzkq zzkqVar = null;
            switch (zzkq.zza[i - 1]) {
                case 1:
                    return new zzj();
                case 2:
                    return new zza(zzkqVar);
                case 3:
                    return zza(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001\u0004\u0000\u0002\u0004\u0001\u0003\u0004\u0002\u0004\u0004\u0003\u0005\u0004\u0004\u0006\u0007\u0005\u0007\f\u0006\b\f\u0007", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", zzc.zzb(), "zzk", zzb.zzb()});
                case 4:
                    return zzl;
                case 5:
                    zzsw<zzj> zzswVar = zzm;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzj.class) {
                            zzsw<zzj> zzswVar2 = zzm;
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
            zzj zzjVar = new zzj();
            zzl = zzjVar;
            zzrb.zza((Class<zzj>) zzj.class, zzjVar);
        }
    }

    public static final class zzk extends zzrb<zzk, zza> implements zzso {
        private static final zzk zzg;
        private static volatile zzsw<zzk> zzh;
        private int zzc;
        private int zzd;
        private int zze;
        private int zzf;

        private zzk() {
        }

        public static final class zza extends zzrb.zzb<zzk, zza> implements zzso {
            private zza() {
                super(zzk.zzg);
            }

            /* synthetic */ zza(zzkq zzkqVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkr$zzk>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzkq zzkqVar = null;
            switch (zzkq.zza[i - 1]) {
                case 1:
                    return new zzk();
                case 2:
                    return new zza(zzkqVar);
                case 3:
                    return zza(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0000\u0002\u0004\u0001\u0003\u0004\u0002", new Object[]{"zzc", "zzd", "zze", "zzf"});
                case 4:
                    return zzg;
                case 5:
                    zzsw<zzk> zzswVar = zzh;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzk.class) {
                            zzsw<zzk> zzswVar2 = zzh;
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
            zzk zzkVar = new zzk();
            zzg = zzkVar;
            zzrb.zza((Class<zzk>) zzk.class, zzkVar);
        }
    }

    public static final class zzl extends zzrb<zzl, zza> implements zzso {
        private static final zzl zzj;
        private static volatile zzsw<zzl> zzk;
        private int zzc;
        private int zzd;
        private int zze;
        private int zzf;
        private int zzg;
        private int zzh;
        private int zzi;

        private zzl() {
        }

        public static final class zza extends zzrb.zzb<zzl, zza> implements zzso {
            private zza() {
                super(zzl.zzj);
            }

            /* synthetic */ zza(zzkq zzkqVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkr$zzl>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzkq zzkqVar = null;
            switch (zzkq.zza[i - 1]) {
                case 1:
                    return new zzl();
                case 2:
                    return new zza(zzkqVar);
                case 3:
                    return zza(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u0004\u0000\u0002\u0004\u0001\u0003\u0004\u0002\u0004\u0004\u0003\u0005\u0004\u0004\u0006\u0004\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
                case 4:
                    return zzj;
                case 5:
                    zzsw<zzl> zzswVar = zzk;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzl.class) {
                            zzsw<zzl> zzswVar2 = zzk;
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
            zzl zzlVar = new zzl();
            zzj = zzlVar;
            zzrb.zza((Class<zzl>) zzl.class, zzlVar);
        }
    }

    public static final class zzm extends zzrb<zzm, zza> implements zzso {
        private static final zzm zzk;
        private static volatile zzsw<zzm> zzl;
        private int zzc;
        private int zzd;
        private int zze;
        private int zzf;
        private int zzg;
        private int zzh;
        private int zzi;
        private int zzj;

        private zzm() {
        }

        public static final class zza extends zzrb.zzb<zzm, zza> implements zzso {
            private zza() {
                super(zzm.zzk);
            }

            /* synthetic */ zza(zzkq zzkqVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkr$zzm>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzkq zzkqVar = null;
            switch (zzkq.zza[i - 1]) {
                case 1:
                    return new zzm();
                case 2:
                    return new zza(zzkqVar);
                case 3:
                    return zza(zzk, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001\u0004\u0000\u0002\u0004\u0001\u0003\u0004\u0002\u0004\u0004\u0003\u0005\u0004\u0004\u0006\u0004\u0005\u0007\u0004\u0006", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
                case 4:
                    return zzk;
                case 5:
                    zzsw<zzm> zzswVar = zzl;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzm.class) {
                            zzsw<zzm> zzswVar2 = zzl;
                            r2 = zzswVar2;
                            if (zzswVar2 == null) {
                                ?? zzaVar = new zzrb.zza(zzk);
                                zzl = zzaVar;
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
            zzk = zzmVar;
            zzrb.zza((Class<zzm>) zzm.class, zzmVar);
        }
    }

    public static final class zzn extends zzrb<zzn, zza> implements zzso {
        private static final zzn zzp;
        private static volatile zzsw<zzn> zzq;
        private int zzc;
        private int zzd;
        private int zze;
        private int zzf;
        private boolean zzg;
        private boolean zzh;
        private int zzi;
        private int zzj;
        private int zzk;
        private zzrm<zzb> zzl = zzk();
        private int zzm;
        private int zzn;
        private int zzo;

        public static final class zzb extends zzrb<zzb, zza> implements zzso {
            private static final zzb zzg;
            private static volatile zzsw<zzb> zzh;
            private int zzc;
            private int zzd;
            private int zze;
            private int zzf;

            private zzb() {
            }

            public static final class zza extends zzrb.zzb<zzb, zza> implements zzso {
                private zza() {
                    super(zzb.zzg);
                }

                /* synthetic */ zza(zzkq zzkqVar) {
                    this();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v13 */
            /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkr$zzn$zzb>] */
            /* JADX WARN: Type inference failed for: r2v17 */
            /* JADX WARN: Type inference failed for: r2v18 */
            @Override // com.google.android.libraries.places.internal.zzrb
            protected final Object zza(int i, Object obj, Object obj2) {
                ?? r2;
                zzkq zzkqVar = null;
                switch (zzkq.zza[i - 1]) {
                    case 1:
                        return new zzb();
                    case 2:
                        return new zza(zzkqVar);
                    case 3:
                        return zza(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0000\u0002\u0004\u0001\u0003\u0004\u0002", new Object[]{"zzc", "zzd", "zze", "zzf"});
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

        private zzn() {
        }

        public static final class zza extends zzrb.zzb<zzn, zza> implements zzso {
            private zza() {
                super(zzn.zzp);
            }

            /* synthetic */ zza(zzkq zzkqVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkr$zzn>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzkq zzkqVar = null;
            switch (zzkq.zza[i - 1]) {
                case 1:
                    return new zzn();
                case 2:
                    return new zza(zzkqVar);
                case 3:
                    return zza(zzp, "\u0001\f\u0000\u0001\u0001\f\f\u0000\u0001\u0000\u0001\u0004\u0000\u0002\u0004\u0001\u0003\u0004\u0002\u0004\u0007\u0003\u0005\u0007\u0004\u0006\u0004\u0005\u0007\u0004\u0006\b\u0004\u0007\t\u001b\n\u0004\b\u000b\f\t\f\u0004\n", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", zzb.class, "zzm", "zzn", zzlj.zzb(), "zzo"});
                case 4:
                    return zzp;
                case 5:
                    zzsw<zzn> zzswVar = zzq;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzn.class) {
                            zzsw<zzn> zzswVar2 = zzq;
                            r2 = zzswVar2;
                            if (zzswVar2 == null) {
                                ?? zzaVar = new zzrb.zza(zzp);
                                zzq = zzaVar;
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
            zzn zznVar = new zzn();
            zzp = zznVar;
            zzrb.zza((Class<zzn>) zzn.class, zznVar);
        }
    }

    public static final class zzo extends zzrb<zzo, zza> implements zzso {
        private static final zzo zzw;
        private static volatile zzsw<zzo> zzx;
        private int zzc;
        private int zzd;
        private int zze;
        private int zzf;
        private int zzg;
        private boolean zzh;
        private zzrh zzi = zzi();
        private int zzj;
        private zzh zzk;
        private zzn zzl;
        private zzb zzm;
        private zzl zzn;
        private zzj zzo;
        private zzm zzp;
        private zzc zzq;
        private zzd zzr;
        private zzr zzs;
        private zzs zzt;
        private zzg zzu;
        private zzf zzv;

        public enum zzb implements zzrg {
            UNKNOWN_EVENT_TYPE(0),
            NETWORK_REQUEST(1),
            PLACE_INFERENCE_COMPUTATION(2),
            CANDIDATE_SELECTION(3),
            PLACE_INDEX(4),
            PERSONAL_PLACES_UPDATE(5),
            PLACE_INDEX_FREE_SPACE(6),
            INCOMING_SIGNAL(7),
            LIFECYCLE(8),
            PREFETCH(9),
            SEGMENTER(10),
            MODEL_LOAD(11),
            MAPPED_BYTE_BUFFER_ERROR(12);

            private static final zzrf<zzb> zzn = new zzlz();
            private final int zzo;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzo;
            }

            public static zzri zzb() {
                return zzma.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzo + " name=" + name() + '>';
            }

            zzb(int i) {
                this.zzo = i;
            }
        }

        public enum zzc implements zzrg {
            UNKWNOWN_POWER_MODE(0),
            HIGH_POWER(1),
            BALANCED_POWER(2),
            LOW_POWER(3),
            NO_POWER(4);

            private static final zzrf<zzc> zzf = new zzmc();
            private final int zzg;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzg;
            }

            public static zzri zzb() {
                return zzmb.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + '>';
            }

            zzc(int i) {
                this.zzg = i;
            }
        }

        private zzo() {
        }

        public static final class zza extends zzrb.zzb<zzo, zza> implements zzso {
            private zza() {
                super(zzo.zzw);
            }

            /* synthetic */ zza(zzkq zzkqVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkr$zzo>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzkq zzkqVar = null;
            switch (zzkq.zza[i - 1]) {
                case 1:
                    return new zzo();
                case 2:
                    return new zza(zzkqVar);
                case 3:
                    return zza(zzw, "\u0001\u0013\u0000\u0001\u0001\u0013\u0013\u0000\u0001\u0000\u0001\f\u0001\u0002\f\u0002\u0003\u0004\u0003\u0004\t\u0006\u0005\t\u0007\u0006\t\b\u0007\t\t\b\u0007\u0004\t\t\n\n\t\u000b\u000b\u0016\f\u0004\u0005\r\t\f\u000e\t\r\u000f\t\u000e\u0010\t\u000f\u0011\u0004\u0000\u0012\t\u0010\u0013\t\u0011", new Object[]{"zzc", "zze", zzb.zzb(), "zzf", zzc.zzb(), "zzg", "zzk", "zzl", "zzm", "zzn", "zzh", "zzo", "zzp", "zzi", "zzj", "zzq", "zzr", "zzs", "zzt", "zzd", "zzu", "zzv"});
                case 4:
                    return zzw;
                case 5:
                    zzsw<zzo> zzswVar = zzx;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzo.class) {
                            zzsw<zzo> zzswVar2 = zzx;
                            r2 = zzswVar2;
                            if (zzswVar2 == null) {
                                ?? zzaVar = new zzrb.zza(zzw);
                                zzx = zzaVar;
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
            zzo zzoVar = new zzo();
            zzw = zzoVar;
            zzrb.zza((Class<zzo>) zzo.class, zzoVar);
        }
    }

    public static final class zzp extends zzrb<zzp, zza> implements zzso {
        private static final zzp zze;
        private static volatile zzsw<zzp> zzf;
        private int zzc;
        private int zzd;

        private zzp() {
        }

        public static final class zza extends zzrb.zzb<zzp, zza> implements zzso {
            private zza() {
                super(zzp.zze);
            }

            /* synthetic */ zza(zzkq zzkqVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkr$zzp>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzkq zzkqVar = null;
            switch (zzkq.zza[i - 1]) {
                case 1:
                    return new zzp();
                case 2:
                    return new zza(zzkqVar);
                case 3:
                    return zza(zze, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0004\u0000", new Object[]{"zzc", "zzd"});
                case 4:
                    return zze;
                case 5:
                    zzsw<zzp> zzswVar = zzf;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzp.class) {
                            zzsw<zzp> zzswVar2 = zzf;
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
            zzp zzpVar = new zzp();
            zze = zzpVar;
            zzrb.zza((Class<zzp>) zzp.class, zzpVar);
        }
    }

    public static final class zzq extends zzrb<zzq, zza> implements zzso {
        private static final zzq zzh;
        private static volatile zzsw<zzq> zzi;
        private int zzc;
        private int zzd;
        private int zze;
        private int zzf;
        private boolean zzg;

        private zzq() {
        }

        public static final class zza extends zzrb.zzb<zzq, zza> implements zzso {
            private zza() {
                super(zzq.zzh);
            }

            /* synthetic */ zza(zzkq zzkqVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkr$zzq>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzkq zzkqVar = null;
            switch (zzkq.zza[i - 1]) {
                case 1:
                    return new zzq();
                case 2:
                    return new zza(zzkqVar);
                case 3:
                    return zza(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0004\u0000\u0002\u0004\u0001\u0003\u0004\u0002\u0004\u0007\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
                case 4:
                    return zzh;
                case 5:
                    zzsw<zzq> zzswVar = zzi;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzq.class) {
                            zzsw<zzq> zzswVar2 = zzi;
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
            zzq zzqVar = new zzq();
            zzh = zzqVar;
            zzrb.zza((Class<zzq>) zzq.class, zzqVar);
        }
    }

    public static final class zzr extends zzrb<zzr, zza> implements zzso {
        private static final zzr zze;
        private static volatile zzsw<zzr> zzf;
        private int zzc;
        private int zzd;

        public enum zzb implements zzrg {
            UNKNOWN(0),
            SCHEDULE(1),
            TRIGGERED(2),
            CANCEL(3);

            private static final zzrf<zzb> zze = new zzmd();
            private final int zzf;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzf;
            }

            public static zzri zzb() {
                return zzme.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzf + " name=" + name() + '>';
            }

            zzb(int i) {
                this.zzf = i;
            }
        }

        private zzr() {
        }

        public static final class zza extends zzrb.zzb<zzr, zza> implements zzso {
            private zza() {
                super(zzr.zze);
            }

            /* synthetic */ zza(zzkq zzkqVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkr$zzr>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzkq zzkqVar = null;
            switch (zzkq.zza[i - 1]) {
                case 1:
                    return new zzr();
                case 2:
                    return new zza(zzkqVar);
                case 3:
                    return zza(zze, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f\u0000", new Object[]{"zzc", "zzd", zzb.zzb()});
                case 4:
                    return zze;
                case 5:
                    zzsw<zzr> zzswVar = zzf;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzr.class) {
                            zzsw<zzr> zzswVar2 = zzf;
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
            zzr zzrVar = new zzr();
            zze = zzrVar;
            zzrb.zza((Class<zzr>) zzr.class, zzrVar);
        }
    }

    public static final class zzs extends zzrb<zzs, zzb> implements zzso {
        private static final zzs zzj;
        private static volatile zzsw<zzs> zzk;
        private int zzc;
        private int zzd;
        private zza zze;
        private zza zzf;
        private int zzg;
        private zzt zzh;
        private zzi zzi;

        public static final class zza extends zzrb<zza, zzb> implements zzso {
            private static final zza zzf;
            private static volatile zzsw<zza> zzg;
            private int zzc;
            private int zzd;
            private long zze;

            /* JADX INFO: renamed from: com.google.android.libraries.places.internal.zzkr$zzs$zza$zza, reason: collision with other inner class name */
            public enum EnumC0173zza implements zzrg {
                UNKNOWN(0),
                AT_PLACE(1),
                IN_TRANSIT(2);

                private static final zzrf<EnumC0173zza> zzd = new zzmg();
                private final int zze;

                @Override // com.google.android.libraries.places.internal.zzrg
                public final int zza() {
                    return this.zze;
                }

                public static zzri zzb() {
                    return zzmf.zza;
                }

                @Override // java.lang.Enum
                public final String toString() {
                    return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zze + " name=" + name() + '>';
                }

                EnumC0173zza(int i) {
                    this.zze = i;
                }
            }

            private zza() {
            }

            public static final class zzb extends zzrb.zzb<zza, zzb> implements zzso {
                private zzb() {
                    super(zza.zzf);
                }

                /* synthetic */ zzb(zzkq zzkqVar) {
                    this();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v13 */
            /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkr$zzs$zza>] */
            /* JADX WARN: Type inference failed for: r2v17 */
            /* JADX WARN: Type inference failed for: r2v18 */
            @Override // com.google.android.libraries.places.internal.zzrb
            protected final Object zza(int i, Object obj, Object obj2) {
                ?? r2;
                zzkq zzkqVar = null;
                switch (zzkq.zza[i - 1]) {
                    case 1:
                        return new zza();
                    case 2:
                        return new zzb(zzkqVar);
                    case 3:
                        return zza(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0000\u0002\u0003\u0001", new Object[]{"zzc", "zzd", EnumC0173zza.zzb(), "zze"});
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

        public enum zzc implements zzrg {
            UNKNOWN_EVENT_TYPE(0),
            NEW_SEGMENT(1),
            EXTEND_SEGMENT(2);

            private static final zzrf<zzc> zzd = new zzmh();
            private final int zze;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zze;
            }

            public static zzri zzb() {
                return zzmi.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zze + " name=" + name() + '>';
            }

            zzc(int i) {
                this.zze = i;
            }
        }

        public enum zzd implements zzrg {
            UNKNOWN(0),
            SIMPLE_SEGMENTER(1),
            ON_THE_GO_SEGMENTER(2);

            private static final zzrf<zzd> zzd = new zzmk();
            private final int zze;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zze;
            }

            public static zzri zzb() {
                return zzmj.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zze + " name=" + name() + '>';
            }

            zzd(int i) {
                this.zze = i;
            }
        }

        private zzs() {
        }

        public static final class zzb extends zzrb.zzb<zzs, zzb> implements zzso {
            private zzb() {
                super(zzs.zzj);
            }

            /* synthetic */ zzb(zzkq zzkqVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkr$zzs>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzkq zzkqVar = null;
            switch (zzkq.zza[i - 1]) {
                case 1:
                    return new zzs();
                case 2:
                    return new zzb(zzkqVar);
                case 3:
                    return zza(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\f\u0000\u0002\t\u0001\u0003\t\u0002\u0004\f\u0003\u0005\t\u0004\u0006\t\u0005", new Object[]{"zzc", "zzd", zzc.zzb(), "zze", "zzf", "zzg", zzd.zzb(), "zzh", "zzi"});
                case 4:
                    return zzj;
                case 5:
                    zzsw<zzs> zzswVar = zzk;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzs.class) {
                            zzsw<zzs> zzswVar2 = zzk;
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
            zzs zzsVar = new zzs();
            zzj = zzsVar;
            zzrb.zza((Class<zzs>) zzs.class, zzsVar);
        }
    }

    public static final class zzt extends zzrb<zzt, zza> implements zzso {
        private static final zzt zzh;
        private static volatile zzsw<zzt> zzi;
        private int zzc;
        private int zzd;
        private boolean zze;
        private boolean zzf;
        private boolean zzg;

        private zzt() {
        }

        public static final class zza extends zzrb.zzb<zzt, zza> implements zzso {
            private zza() {
                super(zzt.zzh);
            }

            /* synthetic */ zza(zzkq zzkqVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzkr$zzt>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzkq zzkqVar = null;
            switch (zzkq.zza[i - 1]) {
                case 1:
                    return new zzt();
                case 2:
                    return new zza(zzkqVar);
                case 3:
                    return zza(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0004\u0000\u0002\u0007\u0001\u0003\u0007\u0002\u0004\u0007\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
                case 4:
                    return zzh;
                case 5:
                    zzsw<zzt> zzswVar = zzi;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzt.class) {
                            zzsw<zzt> zzswVar2 = zzi;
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
            zzt zztVar = new zzt();
            zzh = zztVar;
            zzrb.zza((Class<zzt>) zzt.class, zztVar);
        }
    }
}
