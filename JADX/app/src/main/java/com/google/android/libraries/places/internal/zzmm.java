package com.google.android.libraries.places.internal;

import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.places.internal.zzhx;
import com.google.android.libraries.places.internal.zzjt;
import com.google.android.libraries.places.internal.zzpl;
import com.google.android.libraries.places.internal.zzrb;
import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class zzmm {

    public static final class zza extends zzrb<zza, C0174zza> implements zzso {
        private static final zza zzf;
        private static volatile zzsw<zza> zzg;
        private int zzc;
        private String zzd = BuildConfig.FLAVOR;
        private int zze;

        public enum zzb implements zzrg {
            UNKNOWN(0),
            CHAIN(1),
            TYPE(2);

            private static final zzrf<zzb> zzd = new zzmt();
            private final int zze;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zze;
            }

            public static zzri zzb() {
                return zzmu.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zze + " name=" + name() + '>';
            }

            zzb(int i) {
                this.zze = i;
            }
        }

        private zza() {
        }

        /* JADX INFO: renamed from: com.google.android.libraries.places.internal.zzmm$zza$zza, reason: collision with other inner class name */
        public static final class C0174zza extends zzrb.zzb<zza, C0174zza> implements zzso {
            private C0174zza() {
                super(zza.zzf);
            }

            /* synthetic */ C0174zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zza>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new C0174zza(zzmlVar);
                case 3:
                    return zza(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\b\u0000\u0002\f\u0001", new Object[]{"zzc", "zzd", "zze", zzb.zzb()});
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

    public static final class zzaa extends zzrb<zzaa, zza> implements zzso {
        private static final zzaa zzk;
        private static volatile zzsw<zzaa> zzl;
        private int zzc;
        private int zzd;
        private int zzf;
        private int zzg;
        private long zzh;
        private boolean zzj;
        private zzrm<String> zze = zzrb.zzk();
        private String zzi = BuildConfig.FLAVOR;

        private zzaa() {
        }

        public static final class zza extends zzrb.zzb<zzaa, zza> implements zzso {
            private zza() {
                super(zzaa.zzk);
            }

            /* synthetic */ zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzaa>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzaa();
                case 2:
                    return new zza(zzmlVar);
                case 3:
                    return zza(zzk, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001\f\u0000\u0002\u001a\u0003\u0004\u0001\u0004\f\u0002\u0005\u0002\u0003\u0006\b\u0004\u0007\u0007\u0005", new Object[]{"zzc", "zzd", zzne.zzb(), "zze", "zzf", "zzg", zzab.zzc.zzb(), "zzh", "zzi", "zzj"});
                case 4:
                    return zzk;
                case 5:
                    zzsw<zzaa> zzswVar = zzl;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzaa.class) {
                            zzsw<zzaa> zzswVar2 = zzl;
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
            zzaa zzaaVar = new zzaa();
            zzk = zzaaVar;
            zzrb.zza((Class<zzaa>) zzaa.class, zzaaVar);
        }
    }

    public static final class zzab extends zzrb<zzab, zzb> implements zzso {
        private static final zzab zzl;
        private static volatile zzsw<zzab> zzm;
        private int zzc;
        private zzh zzd;
        private int zze;
        private int zzf;
        private boolean zzg;
        private long zzh;
        private int zzi;
        private int zzj;
        private int zzk;

        public enum zza implements zzrg {
            TYPE_UNSPECIFIED(0),
            INVALID(-1),
            NO_POWER(100),
            HIGH_POWER(R.styleable.AppCompatTheme_toolbarNavigationButtonStyle);

            private static final zzrf<zza> zze = new zzow();
            private final int zzf;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzf;
            }

            public static zzri zzb() {
                return zzov.zza;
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
            ADAPTIVE(0),
            FIXED_DEPRECATED(1),
            FIXED_MEDIUM(2),
            FIXED_LARGE(4);

            private static final zzrf<zzc> zze = new zzox();
            private final int zzf;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzf;
            }

            public static zzri zzb() {
                return zzoy.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzf + " name=" + name() + '>';
            }

            zzc(int i) {
                this.zzf = i;
            }
        }

        private zzab() {
        }

        public static final class zzb extends zzrb.zzb<zzab, zzb> implements zzso {
            private zzb() {
                super(zzab.zzl);
            }

            /* synthetic */ zzb(zzml zzmlVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzab>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzab();
                case 2:
                    return new zzb(zzmlVar);
                case 3:
                    return zza(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001\t\u0000\u0002\f\u0001\u0003\f\u0002\u0004\u0007\u0003\u0005\u0002\u0004\u0006\f\u0005\u0007\u0004\u0006\b\f\u0007", new Object[]{"zzc", "zzd", "zze", zzne.zzb(), "zzf", zzc.zzb(), "zzg", "zzh", "zzi", zza.zzb(), "zzj", "zzk", zzmo.zzb()});
                case 4:
                    return zzl;
                case 5:
                    zzsw<zzab> zzswVar = zzm;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzab.class) {
                            zzsw<zzab> zzswVar2 = zzm;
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
            zzab zzabVar = new zzab();
            zzl = zzabVar;
            zzrb.zza((Class<zzab>) zzab.class, zzabVar);
        }
    }

    public static final class zzac extends zzrb<zzac, zza> implements zzso {
        private static final zzac zzh;
        private static volatile zzsw<zzac> zzi;
        private int zzc;
        private int zze;
        private boolean zzg;
        private zzrm<String> zzd = zzrb.zzk();
        private String zzf = BuildConfig.FLAVOR;

        private zzac() {
        }

        public static final class zza extends zzrb.zzb<zzac, zza> implements zzso {
            private zza() {
                super(zzac.zzh);
            }

            /* synthetic */ zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzac>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzac();
                case 2:
                    return new zza(zzmlVar);
                case 3:
                    return zza(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u001a\u0002\f\u0000\u0003\b\u0001\u0004\u0007\u0002", new Object[]{"zzc", "zzd", "zze", zzab.zzc.zzb(), "zzf", "zzg"});
                case 4:
                    return zzh;
                case 5:
                    zzsw<zzac> zzswVar = zzi;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzac.class) {
                            zzsw<zzac> zzswVar2 = zzi;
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
            zzac zzacVar = new zzac();
            zzh = zzacVar;
            zzrb.zza((Class<zzac>) zzac.class, zzacVar);
        }
    }

    public static final class zzad extends zzrb<zzad, zza> implements zzso {
        private static final zzad zze;
        private static volatile zzsw<zzad> zzf;
        private int zzc;
        private int zzd;

        private zzad() {
        }

        public static final class zza extends zzrb.zzb<zzad, zza> implements zzso {
            private zza() {
                super(zzad.zze);
            }

            /* synthetic */ zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzad>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzad();
                case 2:
                    return new zza(zzmlVar);
                case 3:
                    return zza(zze, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0004\u0000", new Object[]{"zzc", "zzd"});
                case 4:
                    return zze;
                case 5:
                    zzsw<zzad> zzswVar = zzf;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzad.class) {
                            zzsw<zzad> zzswVar2 = zzf;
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
            zzad zzadVar = new zzad();
            zze = zzadVar;
            zzrb.zza((Class<zzad>) zzad.class, zzadVar);
        }
    }

    public static final class zzae extends zzrb<zzae, zzb> implements zzso {
        private static final zzae zzg;
        private static volatile zzsw<zzae> zzh;
        private int zzc;
        private int zzd;
        private int zze;
        private boolean zzf;

        public enum zza implements zzrg {
            PHOTO_METADATA(0),
            PHOTO_IMAGE(1);

            private static final zzrf<zza> zzc = new zzpa();
            private final int zzd;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzd;
            }

            public static zzri zzb() {
                return zzoz.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzd + " name=" + name() + '>';
            }

            zza(int i) {
                this.zzd = i;
            }
        }

        private zzae() {
        }

        public static final class zzb extends zzrb.zzb<zzae, zzb> implements zzso {
            private zzb() {
                super(zzae.zzg);
            }

            public final zzb zza(zza zzaVar) {
                zzb();
                ((zzae) this.zza).zza(zzaVar);
                return this;
            }

            /* synthetic */ zzb(zzml zzmlVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zza zzaVar) {
            Objects.requireNonNull(zzaVar);
            this.zzc |= 1;
            this.zzd = zzaVar.zza();
        }

        public static zzb zza() {
            return zzg.zzf();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzae>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzae();
                case 2:
                    return new zzb(zzmlVar);
                case 3:
                    return zza(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0000\u0002\u0004\u0001\u0003\u0007\u0002", new Object[]{"zzc", "zzd", zza.zzb(), "zze", "zzf"});
                case 4:
                    return zzg;
                case 5:
                    zzsw<zzae> zzswVar = zzh;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzae.class) {
                            zzsw<zzae> zzswVar2 = zzh;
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
            zzae zzaeVar = new zzae();
            zzg = zzaeVar;
            zzrb.zza((Class<zzae>) zzae.class, zzaeVar);
        }
    }

    public static final class zzaf extends zzrb<zzaf, zza> implements zzso {
        private static final zzaf zzd;
        private static volatile zzsw<zzaf> zze;
        private zzrm<String> zzc = zzrb.zzk();

        private zzaf() {
        }

        public static final class zza extends zzrb.zzb<zzaf, zza> implements zzso {
            private zza() {
                super(zzaf.zzd);
            }

            public final zza zza(Iterable<String> iterable) {
                zzb();
                ((zzaf) this.zza).zza(iterable);
                return this;
            }

            /* synthetic */ zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(Iterable<String> iterable) {
            if (!this.zzc.zza()) {
                this.zzc = zzrb.zza(this.zzc);
            }
            zzpu.zza(iterable, this.zzc);
        }

        public static zza zza() {
            return zzd.zzf();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v13, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzaf>] */
        /* JADX WARN: Type inference failed for: r1v16 */
        /* JADX WARN: Type inference failed for: r1v17 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r1;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzaf();
                case 2:
                    return new zza(zzmlVar);
                case 3:
                    return zza(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zzc"});
                case 4:
                    return zzd;
                case 5:
                    zzsw<zzaf> zzswVar = zze;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzaf.class) {
                            zzsw<zzaf> zzswVar2 = zze;
                            r1 = zzswVar2;
                            if (zzswVar2 == null) {
                                ?? zzaVar = new zzrb.zza(zzd);
                                zze = zzaVar;
                                r1 = zzaVar;
                            }
                            break;
                        }
                        obj3 = r1;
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
            zzaf zzafVar = new zzaf();
            zzd = zzafVar;
            zzrb.zza((Class<zzaf>) zzaf.class, zzafVar);
        }
    }

    public static final class zzag extends zzrb<zzag, zza> implements zzso {
        private static final zzag zzg;
        private static volatile zzsw<zzag> zzh;
        private int zzc;
        private int zzd;
        private long zze;
        private int zzf;

        public enum zzb implements zzrg {
            INVALID(0),
            HIGH_POWER(1),
            BALANCED_POWER(2),
            LOW_POWER(3),
            NO_POWER(4);

            private static final zzrf<zzb> zzf = new zzpb();
            private final int zzg;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzg;
            }

            public static zzri zzb() {
                return zzpc.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + '>';
            }

            zzb(int i) {
                this.zzg = i;
            }
        }

        private zzag() {
        }

        public static final class zza extends zzrb.zzb<zzag, zza> implements zzso {
            private zza() {
                super(zzag.zzg);
            }

            /* synthetic */ zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzag>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzag();
                case 2:
                    return new zza(zzmlVar);
                case 3:
                    return zza(zzg, "\u0001\u0003\u0000\u0001\u0001\b\u0003\u0000\u0000\u0000\u0001\f\u0000\u0002\u0002\u0001\b\f\u0002", new Object[]{"zzc", "zzd", zzb.zzb(), "zze", "zzf", zzmo.zzb()});
                case 4:
                    return zzg;
                case 5:
                    zzsw<zzag> zzswVar = zzh;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzag.class) {
                            zzsw<zzag> zzswVar2 = zzh;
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
            zzag zzagVar = new zzag();
            zzg = zzagVar;
            zzrb.zza((Class<zzag>) zzag.class, zzagVar);
        }
    }

    public static final class zzah extends zzrb<zzah, zzb> implements zzso {
        private static final zzah zzx;
        private static volatile zzsw<zzah> zzy;
        private int zzc;
        private int zzd;
        private zzk zzg;
        private zzal zzh;
        private zzw zzi;
        private zzn zzj;
        private zzv zzk;
        private zzo zzl;
        private zzu zzm;
        private zzam zzn;
        private zzam zzo;
        private zzx zzp;
        private zzr zzq;
        private zzai zzr;
        private zzaj zzs;
        private zzad zzt;
        private zzz zzu;
        private zzak zzv;
        private byte zzw = 2;
        private String zze = BuildConfig.FLAVOR;
        private String zzf = BuildConfig.FLAVOR;

        public enum zza implements zzrg {
            UNKNOWN(0),
            SEARCH(1),
            BY_LATLNG(2),
            ADD_A_PLACE(3),
            BY_ID(4),
            AUTOCOMPLETE(5),
            GET_ALIASES(6),
            SET_ALIAS(7),
            GET_BY_LOCATION(8),
            DELETE_ALIAS(9),
            SEARCH_BY_BEACON(10),
            SEARCH_BY_CHAIN(11),
            NEARBY_ALERTS_RADIUS_REQUEST(12),
            GET_USER_PLACES(13),
            SEARCH_BY_CLIENT(14);

            private static final zzrf<zza> zzp = new zzpe();
            private final int zzq;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzq;
            }

            public static zzri zzb() {
                return zzpd.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzq + " name=" + name() + '>';
            }

            zza(int i) {
                this.zzq = i;
            }
        }

        private zzah() {
        }

        public static final class zzb extends zzrb.zzb<zzah, zzb> implements zzso {
            private zzb() {
                super(zzah.zzx);
            }

            public final zzb zza(zza zzaVar) {
                zzb();
                ((zzah) this.zza).zza(zzaVar);
                return this;
            }

            public final zzb zza(String str) {
                zzb();
                ((zzah) this.zza).zza(str);
                return this;
            }

            public final zzb zzb(String str) {
                zzb();
                ((zzah) this.zza).zzb(str);
                return this;
            }

            public final zzb zza(zzv zzvVar) {
                zzb();
                ((zzah) this.zza).zza(zzvVar);
                return this;
            }

            public final zzb zza(zzo zzoVar) {
                zzb();
                ((zzah) this.zza).zza(zzoVar);
                return this;
            }

            /* synthetic */ zzb(zzml zzmlVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zza zzaVar) {
            Objects.requireNonNull(zzaVar);
            this.zzc |= 1;
            this.zzd = zzaVar.zza();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(String str) {
            Objects.requireNonNull(str);
            this.zzc |= 2;
            this.zze = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(String str) {
            Objects.requireNonNull(str);
            this.zzc |= 4;
            this.zzf = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzv zzvVar) {
            Objects.requireNonNull(zzvVar);
            this.zzk = zzvVar;
            this.zzc |= 128;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzo zzoVar) {
            Objects.requireNonNull(zzoVar);
            this.zzl = zzoVar;
            this.zzc |= 256;
        }

        public static zzb zza() {
            return zzx.zzf();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v13 */
        /* JADX WARN: Type inference failed for: r3v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzah>] */
        /* JADX WARN: Type inference failed for: r3v19 */
        /* JADX WARN: Type inference failed for: r3v20 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r3;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzah();
                case 2:
                    return new zzb(zzmlVar);
                case 3:
                    return zza(zzx, "\u0001\u0013\u0000\u0001\u0001\u0013\u0013\u0000\u0000\u0004\u0001\f\u0000\u0002\b\u0001\u0003\b\u0002\u0004\t\u0003\u0005Љ\u0004\u0006Љ\u0005\u0007Љ\u0006\b\t\u0007\tЉ\b\n\t\t\u000b\t\u000b\f\t\n\r\t\f\u000e\t\r\u000f\t\u000e\u0010\t\u000f\u0011\t\u0010\u0012\t\u0011\u0013\t\u0012", new Object[]{"zzc", "zzd", zza.zzb(), "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzo", "zzn", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv"});
                case 4:
                    return zzx;
                case 5:
                    zzsw<zzah> zzswVar = zzy;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzah.class) {
                            zzsw<zzah> zzswVar2 = zzy;
                            r3 = zzswVar2;
                            if (zzswVar2 == null) {
                                ?? zzaVar = new zzrb.zza(zzx);
                                zzy = zzaVar;
                                r3 = zzaVar;
                            }
                            break;
                        }
                        obj3 = r3;
                    }
                    return obj3;
                case 6:
                    return Byte.valueOf(this.zzw);
                case 7:
                    this.zzw = (byte) (obj == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            zzah zzahVar = new zzah();
            zzx = zzahVar;
            zzrb.zza((Class<zzah>) zzah.class, zzahVar);
        }
    }

    public static final class zzai extends zzrb<zzai, zza> implements zzso {
        private static final zzai zze;
        private static volatile zzsw<zzai> zzf;
        private int zzc;
        private int zzd;

        private zzai() {
        }

        public static final class zza extends zzrb.zzb<zzai, zza> implements zzso {
            private zza() {
                super(zzai.zze);
            }

            /* synthetic */ zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzai>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzai();
                case 2:
                    return new zza(zzmlVar);
                case 3:
                    return zza(zze, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b\u0000", new Object[]{"zzc", "zzd"});
                case 4:
                    return zze;
                case 5:
                    zzsw<zzai> zzswVar = zzf;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzai.class) {
                            zzsw<zzai> zzswVar2 = zzf;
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
            zzai zzaiVar = new zzai();
            zze = zzaiVar;
            zzrb.zza((Class<zzai>) zzai.class, zzaiVar);
        }
    }

    public static final class zzaj extends zzrb<zzaj, zza> implements zzso {
        private static final zzaj zzd;
        private static volatile zzsw<zzaj> zze;
        private zzrm<String> zzc = zzrb.zzk();

        private zzaj() {
        }

        public static final class zza extends zzrb.zzb<zzaj, zza> implements zzso {
            private zza() {
                super(zzaj.zzd);
            }

            /* synthetic */ zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v13, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzaj>] */
        /* JADX WARN: Type inference failed for: r1v16 */
        /* JADX WARN: Type inference failed for: r1v17 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r1;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzaj();
                case 2:
                    return new zza(zzmlVar);
                case 3:
                    return zza(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zzc"});
                case 4:
                    return zzd;
                case 5:
                    zzsw<zzaj> zzswVar = zze;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzaj.class) {
                            zzsw<zzaj> zzswVar2 = zze;
                            r1 = zzswVar2;
                            if (zzswVar2 == null) {
                                ?? zzaVar = new zzrb.zza(zzd);
                                zze = zzaVar;
                                r1 = zzaVar;
                            }
                            break;
                        }
                        obj3 = r1;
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
            zzaj zzajVar = new zzaj();
            zzd = zzajVar;
            zzrb.zza((Class<zzaj>) zzaj.class, zzajVar);
        }
    }

    public static final class zzak extends zzrb<zzak, zza> implements zzso {
        private static final zzak zze;
        private static volatile zzsw<zzak> zzf;
        private zzrm<String> zzc = zzrb.zzk();
        private zzrm<zza> zzd = zzk();

        private zzak() {
        }

        public static final class zza extends zzrb.zzb<zzak, zza> implements zzso {
            private zza() {
                super(zzak.zze);
            }

            /* synthetic */ zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzak>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzak();
                case 2:
                    return new zza(zzmlVar);
                case 3:
                    return zza(zze, "\u0001\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001a\u0002\u001b", new Object[]{"zzc", "zzd", zza.class});
                case 4:
                    return zze;
                case 5:
                    zzsw<zzak> zzswVar = zzf;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzak.class) {
                            zzsw<zzak> zzswVar2 = zzf;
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
            zzak zzakVar = new zzak();
            zze = zzakVar;
            zzrb.zza((Class<zzak>) zzak.class, zzakVar);
        }
    }

    public static final class zzal extends zzrb<zzal, zza> implements zzso {
        private static final zzal zzj;
        private static volatile zzsw<zzal> zzk;
        private int zzc;
        private zzjt.zzb zzd;
        private int zze;
        private int zzf;
        private int zzh;
        private byte zzi = 2;
        private String zzg = BuildConfig.FLAVOR;

        public enum zzb implements zzrg {
            UNKNOWN(0),
            NEARBY_ALERTS(1),
            GEO_DATA_API(2);

            private static final zzrf<zzb> zzd = new zzpf();
            private final int zze;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zze;
            }

            public static zzri zzb() {
                return zzpg.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zze + " name=" + name() + '>';
            }

            zzb(int i) {
                this.zze = i;
            }
        }

        private zzal() {
        }

        public static final class zza extends zzrb.zzb<zzal, zza> implements zzso {
            private zza() {
                super(zzal.zzj);
            }

            /* synthetic */ zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v13 */
        /* JADX WARN: Type inference failed for: r3v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzal>] */
        /* JADX WARN: Type inference failed for: r3v19 */
        /* JADX WARN: Type inference failed for: r3v20 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r3;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzal();
                case 2:
                    return new zza(zzmlVar);
                case 3:
                    return zza(zzj, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0001\u0001Љ\u0000\u0002\u0004\u0001\u0003\u0004\u0002\u0004\b\u0003\u0005\f\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", zzb.zzb()});
                case 4:
                    return zzj;
                case 5:
                    zzsw<zzal> zzswVar = zzk;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzal.class) {
                            zzsw<zzal> zzswVar2 = zzk;
                            r3 = zzswVar2;
                            if (zzswVar2 == null) {
                                ?? zzaVar = new zzrb.zza(zzj);
                                zzk = zzaVar;
                                r3 = zzaVar;
                            }
                            break;
                        }
                        obj3 = r3;
                    }
                    return obj3;
                case 6:
                    return Byte.valueOf(this.zzi);
                case 7:
                    this.zzi = (byte) (obj == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            zzal zzalVar = new zzal();
            zzj = zzalVar;
            zzrb.zza((Class<zzal>) zzal.class, zzalVar);
        }
    }

    public static final class zzam extends zzrb<zzam, zza> implements zzso {
        private static final zzam zzg;
        private static volatile zzsw<zzam> zzh;
        private int zzc;
        private int zzd;
        private String zze = BuildConfig.FLAVOR;
        private String zzf = BuildConfig.FLAVOR;

        private zzam() {
        }

        public static final class zza extends zzrb.zzb<zzam, zza> implements zzso {
            private zza() {
                super(zzam.zzg);
            }

            /* synthetic */ zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzam>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzam();
                case 2:
                    return new zza(zzmlVar);
                case 3:
                    return zza(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0000\u0002\b\u0001\u0003\b\u0002", new Object[]{"zzc", "zzd", zzmp.zzb(), "zze", "zzf"});
                case 4:
                    return zzg;
                case 5:
                    zzsw<zzam> zzswVar = zzh;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzam.class) {
                            zzsw<zzam> zzswVar2 = zzh;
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
            zzam zzamVar = new zzam();
            zzg = zzamVar;
            zzrb.zza((Class<zzam>) zzam.class, zzamVar);
        }
    }

    public static final class zzan extends zzrb<zzan, zza> implements zzso {
        private static final zzan zzf;
        private static volatile zzsw<zzan> zzg;
        private int zzc;
        private boolean zzd;
        private int zze;

        private zzan() {
        }

        public static final class zza extends zzrb.zzb<zzan, zza> implements zzso {
            private zza() {
                super(zzan.zzf);
            }

            /* synthetic */ zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzan>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzan();
                case 2:
                    return new zza(zzmlVar);
                case 3:
                    return zza(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0007\u0000\u0002\u0004\u0001", new Object[]{"zzc", "zzd", "zze"});
                case 4:
                    return zzf;
                case 5:
                    zzsw<zzan> zzswVar = zzg;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzan.class) {
                            zzsw<zzan> zzswVar2 = zzg;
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
            zzan zzanVar = new zzan();
            zzf = zzanVar;
            zzrb.zza((Class<zzan>) zzan.class, zzanVar);
        }
    }

    public static final class zzao extends zzrb<zzao, zza> implements zzso {
        private static final zzao zzf;
        private static volatile zzsw<zzao> zzg;
        private int zzc;
        private int zzd;
        private int zze;

        private zzao() {
        }

        public static final class zza extends zzrb.zzb<zzao, zza> implements zzso {
            private zza() {
                super(zzao.zzf);
            }

            /* synthetic */ zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzao>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzao();
                case 2:
                    return new zza(zzmlVar);
                case 3:
                    return zza(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0000\u0002\u0004\u0001", new Object[]{"zzc", "zzd", "zze"});
                case 4:
                    return zzf;
                case 5:
                    zzsw<zzao> zzswVar = zzg;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzao.class) {
                            zzsw<zzao> zzswVar2 = zzg;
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
            zzao zzaoVar = new zzao();
            zzf = zzaoVar;
            zzrb.zza((Class<zzao>) zzao.class, zzaoVar);
        }
    }

    public static final class zzap extends zzrb<zzap, zza> implements zzso {
        private static final zzap zzg;
        private static volatile zzsw<zzap> zzh;
        private int zzc;
        private int zzd;
        private zzrm<String> zze = zzrb.zzk();
        private zzrm<zzaq> zzf = zzk();

        private zzap() {
        }

        public static final class zza extends zzrb.zzb<zzap, zza> implements zzso {
            private zza() {
                super(zzap.zzg);
            }

            /* synthetic */ zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzap>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzap();
                case 2:
                    return new zza(zzmlVar);
                case 3:
                    return zza(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u0004\u0000\u0002\u001a\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", zzaq.class});
                case 4:
                    return zzg;
                case 5:
                    zzsw<zzap> zzswVar = zzh;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzap.class) {
                            zzsw<zzap> zzswVar2 = zzh;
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
            zzap zzapVar = new zzap();
            zzg = zzapVar;
            zzrb.zza((Class<zzap>) zzap.class, zzapVar);
        }
    }

    public static final class zzaq extends zzrb<zzaq, zza> implements zzso {
        private static final zzaq zzf;
        private static volatile zzsw<zzaq> zzg;
        private int zzc;
        private String zzd = BuildConfig.FLAVOR;
        private int zze;

        private zzaq() {
        }

        public static final class zza extends zzrb.zzb<zzaq, zza> implements zzso {
            private zza() {
                super(zzaq.zzf);
            }

            /* synthetic */ zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzaq>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzaq();
                case 2:
                    return new zza(zzmlVar);
                case 3:
                    return zza(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\b\u0000\u0002\u0004\u0001", new Object[]{"zzc", "zzd", "zze"});
                case 4:
                    return zzf;
                case 5:
                    zzsw<zzaq> zzswVar = zzg;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzaq.class) {
                            zzsw<zzaq> zzswVar2 = zzg;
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
            zzaq zzaqVar = new zzaq();
            zzf = zzaqVar;
            zzrb.zza((Class<zzaq>) zzaq.class, zzaqVar);
        }
    }

    public static final class zzar extends zzrb<zzar, zza> implements zzso {
        private static final zzar zzh;
        private static volatile zzsw<zzar> zzi;
        private int zzc;
        private int zzd;
        private zzrm<String> zze = zzrb.zzk();
        private zzrm<zzas> zzf = zzk();
        private zzrm<zza> zzg = zzk();

        private zzar() {
        }

        public static final class zza extends zzrb.zzb<zzar, zza> implements zzso {
            private zza() {
                super(zzar.zzh);
            }

            /* synthetic */ zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzar>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzar();
                case 2:
                    return new zza(zzmlVar);
                case 3:
                    return zza(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0003\u0000\u0001\u0004\u0000\u0002\u001a\u0003\u001b\u0004\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", zzas.class, "zzg", zza.class});
                case 4:
                    return zzh;
                case 5:
                    zzsw<zzar> zzswVar = zzi;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzar.class) {
                            zzsw<zzar> zzswVar2 = zzi;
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
            zzar zzarVar = new zzar();
            zzh = zzarVar;
            zzrb.zza((Class<zzar>) zzar.class, zzarVar);
        }
    }

    public static final class zzas extends zzrb<zzas, zza> implements zzso {
        private static final zzas zzf;
        private static volatile zzsw<zzas> zzg;
        private int zzc;
        private String zzd = BuildConfig.FLAVOR;
        private int zze;

        private zzas() {
        }

        public static final class zza extends zzrb.zzb<zzas, zza> implements zzso {
            private zza() {
                super(zzas.zzf);
            }

            /* synthetic */ zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzas>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzas();
                case 2:
                    return new zza(zzmlVar);
                case 3:
                    return zza(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\b\u0000\u0002\u0004\u0001", new Object[]{"zzc", "zzd", "zze"});
                case 4:
                    return zzf;
                case 5:
                    zzsw<zzas> zzswVar = zzg;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzas.class) {
                            zzsw<zzas> zzswVar2 = zzg;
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
            zzas zzasVar = new zzas();
            zzf = zzasVar;
            zzrb.zza((Class<zzas>) zzas.class, zzasVar);
        }
    }

    public static final class zzat extends zzrb<zzat, zza> implements zzso {
        private static final zzat zzf;
        private static volatile zzsw<zzat> zzg;
        private int zzc;
        private int zzd;
        private int zze;

        private zzat() {
        }

        public static final class zza extends zzrb.zzb<zzat, zza> implements zzso {
            private zza() {
                super(zzat.zzf);
            }

            /* synthetic */ zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzat>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzat();
                case 2:
                    return new zza(zzmlVar);
                case 3:
                    return zza(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0000\u0002\u0004\u0001", new Object[]{"zzc", "zzd", "zze"});
                case 4:
                    return zzf;
                case 5:
                    zzsw<zzat> zzswVar = zzg;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzat.class) {
                            zzsw<zzat> zzswVar2 = zzg;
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
            zzat zzatVar = new zzat();
            zzf = zzatVar;
            zzrb.zza((Class<zzat>) zzat.class, zzatVar);
        }
    }

    public static final class zzau extends zzrb<zzau, zzb> implements zzso {
        private static final zzau zzf;
        private static volatile zzsw<zzau> zzg;
        private int zzc;
        private int zzd;
        private zzan zze;

        public enum zza implements zzrg {
            UNKNOWN(0),
            SEMANTIC_LOCATION_EVENTS_REGISTER(1),
            SEMANTIC_LOCATION_EVENTS_UNREGISTER(2),
            SEMANTIC_LOCATION_UPDATES_REGISTER(3),
            SEMANTIC_LOCATION_UPDATES_UNREGISTER(4),
            LAST_KNOWN_SEMANTIC_LOCATION(5),
            REPORT_CHECKIN(6);

            private static final zzrf<zza> zzh = new zzpi();
            private final int zzi;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzi;
            }

            public static zzri zzb() {
                return zzph.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzi + " name=" + name() + '>';
            }

            zza(int i) {
                this.zzi = i;
            }
        }

        private zzau() {
        }

        public static final class zzb extends zzrb.zzb<zzau, zzb> implements zzso {
            private zzb() {
                super(zzau.zzf);
            }

            /* synthetic */ zzb(zzml zzmlVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzau>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzau();
                case 2:
                    return new zzb(zzmlVar);
                case 3:
                    return zza(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0000\u0002\t\u0001", new Object[]{"zzc", "zzd", zza.zzb(), "zze"});
                case 4:
                    return zzf;
                case 5:
                    zzsw<zzau> zzswVar = zzg;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzau.class) {
                            zzsw<zzau> zzswVar2 = zzg;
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
            zzau zzauVar = new zzau();
            zzf = zzauVar;
            zzrb.zza((Class<zzau>) zzau.class, zzauVar);
        }
    }

    public static final class zzb extends zzrb<zzb, zza> implements zzso {
        private static final zzb zze;
        private static volatile zzsw<zzb> zzf;
        private int zzc;
        private int zzd;

        private zzb() {
        }

        public static final class zza extends zzrb.zzb<zzb, zza> implements zzso {
            private zza() {
                super(zzb.zze);
            }

            public final zza zza(int i) {
                zzb();
                ((zzb) this.zza).zzb(i);
                return this;
            }

            /* synthetic */ zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(int i) {
            this.zzc |= 1;
            this.zzd = i;
        }

        public static zza zza() {
            return zze.zzf();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzb>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzb();
                case 2:
                    return new zza(zzmlVar);
                case 3:
                    return zza(zze, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0004\u0000", new Object[]{"zzc", "zzd"});
                case 4:
                    return zze;
                case 5:
                    zzsw<zzb> zzswVar = zzf;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzb.class) {
                            zzsw<zzb> zzswVar2 = zzf;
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
            zzb zzbVar = new zzb();
            zze = zzbVar;
            zzrb.zza((Class<zzb>) zzb.class, zzbVar);
        }
    }

    public static final class zzc extends zzrb<zzc, zzb> implements zzso {
        private static final zzrk<Integer, zza> zze = new zzmy();
        private static final zzc zzg;
        private static volatile zzsw<zzc> zzh;
        private int zzc;
        private zzrh zzd = zzi();
        private int zzf;

        public enum zza implements zzrg {
            UNKNOWN(0),
            HOME(1),
            WORK(2),
            NICKNAME(3),
            INFERRED_HOME(4),
            INFERRED_WORK(5);

            private static final zzrf<zza> zzg = new zzmz();
            private final int zzh;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzh;
            }

            public static zzri zzb() {
                return zzna.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzh + " name=" + name() + '>';
            }

            zza(int i) {
                this.zzh = i;
            }
        }

        private zzc() {
        }

        public static final class zzb extends zzrb.zzb<zzc, zzb> implements zzso {
            private zzb() {
                super(zzc.zzg);
            }

            /* synthetic */ zzb(zzml zzmlVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzc>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzc();
                case 2:
                    return new zzb(zzmlVar);
                case 3:
                    return zza(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001e\u0002\u0004\u0000", new Object[]{"zzc", "zzd", zza.zzb(), "zzf"});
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

        /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.libraries.places.internal.zzmy, com.google.android.libraries.places.internal.zzrk<java.lang.Integer, com.google.android.libraries.places.internal.zzmm$zzc$zza>] */
        static {
            zzc zzcVar = new zzc();
            zzg = zzcVar;
            zzrb.zza((Class<zzc>) zzc.class, zzcVar);
        }
    }

    public static final class zzd extends zzrb<zzd, zza> implements zzso {
        private static final zzd zze;
        private static volatile zzsw<zzd> zzf;
        private int zzc;
        private int zzd;

        private zzd() {
        }

        public static final class zza extends zzrb.zzb<zzd, zza> implements zzso {
            private zza() {
                super(zzd.zze);
            }

            public final zza zza(int i) {
                zzb();
                ((zzd) this.zza).zzb(i);
                return this;
            }

            /* synthetic */ zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(int i) {
            this.zzc |= 1;
            this.zzd = i;
        }

        public static zza zza() {
            return zze.zzf();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzd>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzd();
                case 2:
                    return new zza(zzmlVar);
                case 3:
                    return zza(zze, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0004\u0000", new Object[]{"zzc", "zzd"});
                case 4:
                    return zze;
                case 5:
                    zzsw<zzd> zzswVar = zzf;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzd.class) {
                            zzsw<zzd> zzswVar2 = zzf;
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
            zzd zzdVar = new zzd();
            zze = zzdVar;
            zzrb.zza((Class<zzd>) zzd.class, zzdVar);
        }
    }

    public static final class zze extends zzrb<zze, zza> implements zzso {
        private static final zze zzf;
        private static volatile zzsw<zze> zzg;
        private int zzc;
        private int zzd;
        private int zze;

        private zze() {
        }

        public static final class zza extends zzrb.zzb<zze, zza> implements zzso {
            private zza() {
                super(zze.zzf);
            }

            /* synthetic */ zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zze>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zze();
                case 2:
                    return new zza(zzmlVar);
                case 3:
                    return zza(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0000\u0002\u0004\u0001", new Object[]{"zzc", "zzd", "zze"});
                case 4:
                    return zzf;
                case 5:
                    zzsw<zze> zzswVar = zzg;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zze.class) {
                            zzsw<zze> zzswVar2 = zzg;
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
            zze zzeVar = new zze();
            zzf = zzeVar;
            zzrb.zza((Class<zze>) zze.class, zzeVar);
        }
    }

    public static final class zzf extends zzrb<zzf, zza> implements zzso {
        private static final zzf zzf;
        private static volatile zzsw<zzf> zzg;
        private int zzc;
        private int zzd;
        private int zze;

        private zzf() {
        }

        public static final class zza extends zzrb.zzb<zzf, zza> implements zzso {
            private zza() {
                super(zzf.zzf);
            }

            public final zza zza(int i) {
                zzb();
                ((zzf) this.zza).zzb(1);
                return this;
            }

            public final zza zzb(int i) {
                zzb();
                ((zzf) this.zza).zzc(i);
                return this;
            }

            /* synthetic */ zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(int i) {
            this.zzc |= 1;
            this.zzd = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzc(int i) {
            this.zzc |= 2;
            this.zze = i;
        }

        public static zza zza() {
            return zzf.zzf();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzf>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzf();
                case 2:
                    return new zza(zzmlVar);
                case 3:
                    return zza(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0000\u0002\u0004\u0001", new Object[]{"zzc", "zzd", "zze"});
                case 4:
                    return zzf;
                case 5:
                    zzsw<zzf> zzswVar = zzg;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzf.class) {
                            zzsw<zzf> zzswVar2 = zzg;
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
            zzf zzfVar = new zzf();
            zzf = zzfVar;
            zzrb.zza((Class<zzf>) zzf.class, zzfVar);
        }
    }

    public static final class zzg extends zzrb<zzg, zza> implements zzso {
        private static final zzg zzf;
        private static volatile zzsw<zzg> zzg;
        private int zzc;
        private String zzd = BuildConfig.FLAVOR;
        private String zze = BuildConfig.FLAVOR;

        private zzg() {
        }

        public static final class zza extends zzrb.zzb<zzg, zza> implements zzso {
            private zza() {
                super(zzg.zzf);
            }

            /* synthetic */ zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzg>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzg();
                case 2:
                    return new zza(zzmlVar);
                case 3:
                    return zza(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\b\u0000\u0002\b\u0001", new Object[]{"zzc", "zzd", "zze"});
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
        private static final zzh zzi;
        private static volatile zzsw<zzh> zzj;
        private int zzc;
        private zzrh zzd = zzi();
        private zzrm<String> zze = zzrb.zzk();
        private String zzf = BuildConfig.FLAVOR;
        private boolean zzg;
        private int zzh;

        private zzh() {
        }

        public static final class zza extends zzrb.zzb<zzh, zza> implements zzso {
            private zza() {
                super(zzh.zzi);
            }

            /* synthetic */ zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzh>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzh();
                case 2:
                    return new zza(zzmlVar);
                case 3:
                    return zza(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001\u0016\u0002\u001a\u0003\b\u0000\u0004\u0007\u0001\u0005\u000b\u0002", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
                case 4:
                    return zzi;
                case 5:
                    zzsw<zzh> zzswVar = zzj;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzh.class) {
                            zzsw<zzh> zzswVar2 = zzj;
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
            zzh zzhVar = new zzh();
            zzi = zzhVar;
            zzrb.zza((Class<zzh>) zzh.class, zzhVar);
        }
    }

    public static final class zzi extends zzrb<zzi, zzc> implements zzso {
        private static final zzi zzs;
        private static volatile zzsw<zzi> zzt;
        private int zzc;
        private int zzd;
        private int zze;
        private int zzf;
        private int zzg;
        private int zzh;
        private zzf zzi;
        private zzc zzj;
        private zzb zzk;
        private zzao zzl;
        private zzd zzm;
        private zze zzn;
        private zzap zzo;
        private zzat zzp;
        private zzar zzq;
        private int zzr;

        public enum zza implements zzrg {
            UNKNOWN_STATUS(0),
            LOW_BATTERY(1),
            NORMAL_BATTERY(2),
            CHARGING(3);

            private static final zzrf<zza> zze = new zzni();
            private final int zzf;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzf;
            }

            public static zzri zzb() {
                return zznh.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzf + " name=" + name() + '>';
            }

            zza(int i) {
                this.zzf = i;
            }
        }

        public enum zzb implements zzrg {
            UNKNOWN(0),
            WLAN(1),
            MOBILE(2),
            OTHER(3);

            private static final zzrf<zzb> zze = new zznk();
            private final int zzf;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzf;
            }

            public static zzri zzb() {
                return zznj.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzf + " name=" + name() + '>';
            }

            zzb(int i) {
                this.zzf = i;
            }
        }

        public enum zzd implements zzrg {
            UNDEFINED(0),
            ADD_PLACE(1),
            DELETE_ALIAS(2),
            ESTIMATE_PLACES_BY_LOCATION(3),
            GET_ALIASES(4),
            GET_AUTOCOMPLETE_PREDICTIONS(5),
            GET_NEARBY_ALERT_DATA_BY_ID(6),
            GET_PLACE_BY_ID(7),
            GET_PLACE_PHOTO_METADATA(8),
            SEARCH(9),
            SEARCH_BY_BEACON(10),
            SEARCH_BY_CHAIN(11),
            WRITE_ALIAS(12),
            SEARCH_BY_CLIENT(13),
            GET_PHOTO(14),
            SNAP_TO_PLACE(15);

            private static final zzrf<zzd> zzq = new zznl();
            private final int zzr;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzr;
            }

            public static zzri zzb() {
                return zznm.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzr + " name=" + name() + '>';
            }

            zzd(int i) {
                this.zzr = i;
            }
        }

        public enum zze implements zzrg {
            UNKNOWN_SERVER_TYPE(0),
            PLACES_SERVER(1),
            SEMANTIC_LOCATION_SERVER(2);

            private static final zzrf<zze> zzd = new zzno();
            private final int zze;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zze;
            }

            public static zzri zzb() {
                return zznn.zza;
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
            INVALID(0),
            SUCCESS(1),
            TIMEOUT(2),
            NETWORK_ERROR(3);

            private static final zzrf<zzf> zze = new zznp();
            private final int zzf;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzf;
            }

            public static zzri zzb() {
                return zznq.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzf + " name=" + name() + '>';
            }

            zzf(int i) {
                this.zzf = i;
            }
        }

        private zzi() {
        }

        public static final class zzc extends zzrb.zzb<zzi, zzc> implements zzso {
            private zzc() {
                super(zzi.zzs);
            }

            public final zzc zza(zzd zzdVar) {
                zzb();
                ((zzi) this.zza).zza(zzdVar);
                return this;
            }

            public final zzc zza(zzf zzfVar) {
                zzb();
                ((zzi) this.zza).zza(zzfVar);
                return this;
            }

            public final zzc zza(int i) {
                zzb();
                ((zzi) this.zza).zzb(i);
                return this;
            }

            public final zzc zza(zzf zzfVar) {
                zzb();
                ((zzi) this.zza).zza(zzfVar);
                return this;
            }

            public final zzc zza(zzb zzbVar) {
                zzb();
                ((zzi) this.zza).zza(zzbVar);
                return this;
            }

            public final zzc zza(zzd zzdVar) {
                zzb();
                ((zzi) this.zza).zza(zzdVar);
                return this;
            }

            /* synthetic */ zzc(zzml zzmlVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzd zzdVar) {
            Objects.requireNonNull(zzdVar);
            this.zzc |= 1;
            this.zzd = zzdVar.zza();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzf zzfVar) {
            Objects.requireNonNull(zzfVar);
            this.zzc |= 2;
            this.zze = zzfVar.zza();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(int i) {
            this.zzc |= 4;
            this.zzf = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzf zzfVar) {
            Objects.requireNonNull(zzfVar);
            this.zzi = zzfVar;
            this.zzc |= 32;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzb zzbVar) {
            Objects.requireNonNull(zzbVar);
            this.zzk = zzbVar;
            this.zzc |= 128;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzd zzdVar) {
            Objects.requireNonNull(zzdVar);
            this.zzm = zzdVar;
            this.zzc |= 512;
        }

        public static zzc zza() {
            return zzs.zzf();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzi>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzi();
                case 2:
                    return new zzc(zzmlVar);
                case 3:
                    return zza(zzs, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001\f\u0000\u0002\f\u0001\u0003\u0004\u0002\u0004\f\u0003\u0005\f\u0004\u0006\t\u0005\u0007\t\u0006\b\t\u0007\t\t\b\n\t\t\u000b\t\n\f\t\u000b\r\t\f\u000e\t\r\u000f\f\u000e", new Object[]{"zzc", "zzd", zzd.zzb(), "zze", zzf.zzb(), "zzf", "zzg", zzb.zzb(), "zzh", zza.zzb(), "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", zze.zzb()});
                case 4:
                    return zzs;
                case 5:
                    zzsw<zzi> zzswVar = zzt;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzi.class) {
                            zzsw<zzi> zzswVar2 = zzt;
                            r2 = zzswVar2;
                            if (zzswVar2 == null) {
                                ?? zzaVar = new zzrb.zza(zzs);
                                zzt = zzaVar;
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
            zzs = zziVar;
            zzrb.zza((Class<zzi>) zzi.class, zziVar);
        }
    }

    public static final class zzj extends zzrb<zzj, zzb> implements zzso {
        private static final zzj zzg;
        private static volatile zzsw<zzj> zzh;
        private int zzc;
        private String zzd = BuildConfig.FLAVOR;
        private String zze = BuildConfig.FLAVOR;
        private int zzf;

        public enum zza implements zzrg {
            UNKNOWN(0),
            USER_REPORTED(1),
            INFERRED(2),
            INFERRED_GEOFENCING(33),
            INFERRED_RADIO_SIGNALS(34),
            INFERRED_REVERSE_GEOCODING(35),
            INFERRED_SNAPPED_TO_ROAD(36);

            private static final zzrf<zza> zzh = new zzns();
            private final int zzi;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzi;
            }

            public static zzri zzb() {
                return zznr.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzi + " name=" + name() + '>';
            }

            zza(int i) {
                this.zzi = i;
            }
        }

        private zzj() {
        }

        public static final class zzb extends zzrb.zzb<zzj, zzb> implements zzso {
            private zzb() {
                super(zzj.zzg);
            }

            /* synthetic */ zzb(zzml zzmlVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzj>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzj();
                case 2:
                    return new zzb(zzmlVar);
                case 3:
                    return zza(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\b\u0000\u0002\b\u0001\u0003\f\u0002", new Object[]{"zzc", "zzd", "zze", "zzf", zza.zzb()});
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
        private static final zzk zzj;
        private static volatile zzsw<zzk> zzk;
        private int zzc;
        private int zzd;
        private boolean zzh;
        private zzrm<String> zze = zzrb.zzk();
        private String zzf = BuildConfig.FLAVOR;
        private String zzg = BuildConfig.FLAVOR;
        private zzrm<String> zzi = zzrb.zzk();

        private zzk() {
        }

        public static final class zza extends zzrb.zzb<zzk, zza> implements zzso {
            private zza() {
                super(zzk.zzj);
            }

            public final zza zza(String str) {
                zzb();
                ((zzk) this.zza).zza(str);
                return this;
            }

            /* synthetic */ zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(String str) {
            Objects.requireNonNull(str);
            if (!this.zze.zza()) {
                this.zze = zzrb.zza(this.zze);
            }
            this.zze.add(str);
        }

        public static zza zza() {
            return zzj.zzf();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzk>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzk();
                case 2:
                    return new zza(zzmlVar);
                case 3:
                    return zza(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0002\u0000\u0001\u0004\u0000\u0002\u001a\u0003\b\u0001\u0004\b\u0002\u0005\u0007\u0003\u0006\u001a", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
                case 4:
                    return zzj;
                case 5:
                    zzsw<zzk> zzswVar = zzk;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzk.class) {
                            zzsw<zzk> zzswVar2 = zzk;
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
            zzk zzkVar = new zzk();
            zzj = zzkVar;
            zzrb.zza((Class<zzk>) zzk.class, zzkVar);
        }
    }

    public static final class zzl extends zzrb<zzl, zza> implements zzso {
        private static final zzl zzo;
        private static volatile zzsw<zzl> zzp;
        private int zzc;
        private zzk zzf;
        private zzjt.zzb zzg;
        private int zzj;
        private int zzk;
        private int zzm;
        private byte zzn = 2;
        private String zzd = BuildConfig.FLAVOR;
        private String zze = BuildConfig.FLAVOR;
        private int zzh = 1;
        private String zzi = BuildConfig.FLAVOR;
        private String zzl = BuildConfig.FLAVOR;

        public enum zzb implements zzrg {
            MODE_EXPLORATION(1),
            MODE_CHECK_IN(2);

            private static final zzrf<zzb> zzc = new zznt();
            private final int zzd;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzd;
            }

            public static zzri zzb() {
                return zznu.zza;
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
            SEARCH(0),
            GET_CURRENT_PLACE_DEPRECATED(1),
            GET_CURRENT_PLACE_FROM_SERVER(2),
            GET_CURRENT_PLACE_FROM_DEVICE(3);

            private static final zzrf<zzc> zze = new zznw();
            private final int zzf;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzf;
            }

            public static zzri zzb() {
                return zznv.zza;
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
            PLACE_SELECTION_NONE(0),
            PLACE_SELECTION_SELECT_THIS_LOCATION(1),
            PLACE_SELECTION_FROM_NEARBY_LIST(2),
            PLACE_SELECTION_FROM_SEARCH_RESULTS(3),
            PLACE_SELECTION_ADD_A_PLACE(4);

            private static final zzrf<zzd> zzf = new zznx();
            private final int zzg;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzg;
            }

            public static zzri zzb() {
                return zzny.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + '>';
            }

            zzd(int i) {
                this.zzg = i;
            }
        }

        private zzl() {
        }

        public static final class zza extends zzrb.zzb<zzl, zza> implements zzso {
            private zza() {
                super(zzl.zzo);
            }

            /* synthetic */ zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v13 */
        /* JADX WARN: Type inference failed for: r3v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzl>] */
        /* JADX WARN: Type inference failed for: r3v19 */
        /* JADX WARN: Type inference failed for: r3v20 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r3;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzl();
                case 2:
                    return new zza(zzmlVar);
                case 3:
                    return zza(zzo, "\u0001\n\u0000\u0001\u0001\n\n\u0000\u0000\u0001\u0001\b\u0000\u0002\b\u0001\u0003\t\u0002\u0004Љ\u0003\u0005\f\u0004\u0006\b\u0005\u0007\f\u0006\b\u0004\u0007\t\b\b\n\f\t", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", zzb.zzb(), "zzi", "zzj", zzd.zzb(), "zzk", "zzl", "zzm", zzc.zzb()});
                case 4:
                    return zzo;
                case 5:
                    zzsw<zzl> zzswVar = zzp;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzl.class) {
                            zzsw<zzl> zzswVar2 = zzp;
                            r3 = zzswVar2;
                            if (zzswVar2 == null) {
                                ?? zzaVar = new zzrb.zza(zzo);
                                zzp = zzaVar;
                                r3 = zzaVar;
                            }
                            break;
                        }
                        obj3 = r3;
                    }
                    return obj3;
                case 6:
                    return Byte.valueOf(this.zzn);
                case 7:
                    this.zzn = (byte) (obj == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            zzl zzlVar = new zzl();
            zzo = zzlVar;
            zzrb.zza((Class<zzl>) zzl.class, zzlVar);
        }
    }

    public static final class zzm extends zzrb<zzm, zzb> implements zzso {
        private static final zzm zze;
        private static volatile zzsw<zzm> zzf;
        private int zzc;
        private int zzd;

        public enum zza implements zzrg {
            SOURCE_UNKNOWN(0),
            BY_GEOFENCE_EVENT(1),
            BY_LOCATION_UPDATE_PREV_LOCATION_UNKONWN(2),
            BY_LOCATION_UPDATE_MISS_GEOFENCE_UPDATE(3),
            BY_LOCATION_UPDATE_WHEN_NO_POWER(4);

            private static final zzrf<zza> zzf = new zzoa();
            private final int zzg;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzg;
            }

            public static zzri zzb() {
                return zznz.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + '>';
            }

            zza(int i) {
                this.zzg = i;
            }
        }

        private zzm() {
        }

        public static final class zzb extends zzrb.zzb<zzm, zzb> implements zzso {
            private zzb() {
                super(zzm.zze);
            }

            /* synthetic */ zzb(zzml zzmlVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzm>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzm();
                case 2:
                    return new zzb(zzmlVar);
                case 3:
                    return zza(zze, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f\u0000", new Object[]{"zzc", "zzd", zza.zzb()});
                case 4:
                    return zze;
                case 5:
                    zzsw<zzm> zzswVar = zzf;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzm.class) {
                            zzsw<zzm> zzswVar2 = zzf;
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
            zzm zzmVar = new zzm();
            zze = zzmVar;
            zzrb.zza((Class<zzm>) zzm.class, zzmVar);
        }
    }

    public static final class zzn extends zzrb<zzn, zza> implements zzso {
        private static final zzn zzk;
        private static volatile zzsw<zzn> zzl;
        private int zzc;
        private zzjt.zza zze;
        private byte zzj = 2;
        private String zzd = BuildConfig.FLAVOR;
        private String zzf = BuildConfig.FLAVOR;
        private zzrm<String> zzg = zzrb.zzk();
        private String zzh = BuildConfig.FLAVOR;
        private String zzi = BuildConfig.FLAVOR;

        private zzn() {
        }

        public static final class zza extends zzrb.zzb<zzn, zza> implements zzso {
            private zza() {
                super(zzn.zzk);
            }

            /* synthetic */ zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v13 */
        /* JADX WARN: Type inference failed for: r3v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzn>] */
        /* JADX WARN: Type inference failed for: r3v19 */
        /* JADX WARN: Type inference failed for: r3v20 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r3;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzn();
                case 2:
                    return new zza(zzmlVar);
                case 3:
                    return zza(zzk, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0001\u0001\b\u0000\u0002Љ\u0001\u0003\b\u0002\u0004\u001a\u0005\b\u0003\u0006\b\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
                case 4:
                    return zzk;
                case 5:
                    zzsw<zzn> zzswVar = zzl;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzn.class) {
                            zzsw<zzn> zzswVar2 = zzl;
                            r3 = zzswVar2;
                            if (zzswVar2 == null) {
                                ?? zzaVar = new zzrb.zza(zzk);
                                zzl = zzaVar;
                                r3 = zzaVar;
                            }
                            break;
                        }
                        obj3 = r3;
                    }
                    return obj3;
                case 6:
                    return Byte.valueOf(this.zzj);
                case 7:
                    this.zzj = (byte) (obj == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            zzn zznVar = new zzn();
            zzk = zznVar;
            zzrb.zza((Class<zzn>) zzn.class, zznVar);
        }
    }

    public static final class zzo extends zzrb<zzo, zza> implements zzso {
        private static final zzo zzh;
        private static volatile zzsw<zzo> zzi;
        private int zzc;
        private zzjt.zzb zze;
        private zzk zzf;
        private byte zzg = 2;
        private String zzd = BuildConfig.FLAVOR;

        private zzo() {
        }

        public static final class zza extends zzrb.zzb<zzo, zza> implements zzso {
            private zza() {
                super(zzo.zzh);
            }

            public final zza zza(zzk zzkVar) {
                zzb();
                ((zzo) this.zza).zza(zzkVar);
                return this;
            }

            /* synthetic */ zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzk zzkVar) {
            Objects.requireNonNull(zzkVar);
            this.zzf = zzkVar;
            this.zzc |= 4;
        }

        public static zza zza() {
            return zzh.zzf();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v13 */
        /* JADX WARN: Type inference failed for: r3v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzo>] */
        /* JADX WARN: Type inference failed for: r3v19 */
        /* JADX WARN: Type inference failed for: r3v20 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r3;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzo();
                case 2:
                    return new zza(zzmlVar);
                case 3:
                    return zza(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001\b\u0000\u0002Љ\u0001\u0003\t\u0002", new Object[]{"zzc", "zzd", "zze", "zzf"});
                case 4:
                    return zzh;
                case 5:
                    zzsw<zzo> zzswVar = zzi;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzo.class) {
                            zzsw<zzo> zzswVar2 = zzi;
                            r3 = zzswVar2;
                            if (zzswVar2 == null) {
                                ?? zzaVar = new zzrb.zza(zzh);
                                zzi = zzaVar;
                                r3 = zzaVar;
                            }
                            break;
                        }
                        obj3 = r3;
                    }
                    return obj3;
                case 6:
                    return Byte.valueOf(this.zzg);
                case 7:
                    this.zzg = (byte) (obj == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            zzo zzoVar = new zzo();
            zzh = zzoVar;
            zzrb.zza((Class<zzo>) zzo.class, zzoVar);
        }
    }

    public static final class zzp extends zzrb<zzp, zzc> implements zzso {
        private static final zzp zzt;
        private static volatile zzsw<zzp> zzu;
        private int zzc;
        private int zzd;
        private int zze = 1;
        private boolean zzf;
        private boolean zzg;
        private boolean zzh;
        private int zzi;
        private int zzj;
        private int zzk;
        private int zzl;
        private int zzm;
        private int zzn;
        private int zzo;
        private boolean zzp;
        private int zzq;
        private int zzr;
        private int zzs;

        public enum zza implements zzrg {
            OVERLAY(1),
            FULLSCREEN(2);

            private static final zzrf<zza> zzc = new zzoc();
            private final int zzd;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzd;
            }

            public static zzri zzb() {
                return zzob.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzd + " name=" + name() + '>';
            }

            zza(int i) {
                this.zzd = i;
            }
        }

        public enum zzb implements zzrg {
            UNKNOWN(0),
            YES(1),
            NO(2);

            private static final zzrf<zzb> zzd = new zzoe();
            private final int zze;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zze;
            }

            public static zzri zzb() {
                return zzod.zza;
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
            UNKNOWN_ORIGIN(0),
            ANDROID_AUTOCOMPLETE_FRAGMENT(1),
            ANDROID_AUTOCOMPLETE_MANUAL_LAUNCHER(2),
            ANDROID_PLACE_PICKER(3),
            ANDROID_ADAPTER(4),
            IOS_AUTOCOMPLETE_VIEW_CONTROLLER(5),
            IOS_AUTOCOMPLETE_SEARCH_CONTROLLER(6),
            IOS_AUTOCOMPLETE_DATA_SOURCE(7),
            IOS_PLACE_PICKER(8);

            private static final zzrf<zzd> zzj = new zzof();
            private final int zzk;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzk;
            }

            public static zzri zzb() {
                return zzog.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzk + " name=" + name() + '>';
            }

            zzd(int i) {
                this.zzk = i;
            }
        }

        private zzp() {
        }

        public static final class zzc extends zzrb.zzb<zzp, zzc> implements zzso {
            private zzc() {
                super(zzp.zzt);
            }

            public final zzc zza(zzd zzdVar) {
                zzb();
                ((zzp) this.zza).zza(zzdVar);
                return this;
            }

            public final zzc zza(zza zzaVar) {
                zzb();
                ((zzp) this.zza).zza(zzaVar);
                return this;
            }

            public final zzc zza(boolean z) {
                zzb();
                ((zzp) this.zza).zza(z);
                return this;
            }

            public final zzc zzb(boolean z) {
                zzb();
                ((zzp) this.zza).zzb(z);
                return this;
            }

            public final zzc zzc(boolean z) {
                zzb();
                ((zzp) this.zza).zzc(z);
                return this;
            }

            public final zzc zza(int i) {
                zzb();
                ((zzp) this.zza).zzb(i);
                return this;
            }

            public final zzc zzb(int i) {
                zzb();
                ((zzp) this.zza).zzc(i);
                return this;
            }

            public final zzc zzc(int i) {
                zzb();
                ((zzp) this.zza).zzd(i);
                return this;
            }

            public final zzc zzd(int i) {
                zzb();
                ((zzp) this.zza).zze(i);
                return this;
            }

            public final zzc zze(int i) {
                zzb();
                ((zzp) this.zza).zzf(i);
                return this;
            }

            public final zzc zzf(int i) {
                zzb();
                ((zzp) this.zza).zzg(i);
                return this;
            }

            public final zzc zzg(int i) {
                zzb();
                ((zzp) this.zza).zzh(i);
                return this;
            }

            public final zzc zzd(boolean z) {
                zzb();
                ((zzp) this.zza).zzd(z);
                return this;
            }

            public final zzc zzh(int i) {
                zzb();
                ((zzp) this.zza).zzi(i);
                return this;
            }

            /* synthetic */ zzc(zzml zzmlVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzd zzdVar) {
            Objects.requireNonNull(zzdVar);
            this.zzc |= 1;
            this.zzd = zzdVar.zza();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zza zzaVar) {
            Objects.requireNonNull(zzaVar);
            this.zzc |= 2;
            this.zze = zzaVar.zza();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(boolean z) {
            this.zzc |= 4;
            this.zzf = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(boolean z) {
            this.zzc |= 8;
            this.zzg = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzc(boolean z) {
            this.zzc |= 16;
            this.zzh = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(int i) {
            this.zzc |= 32;
            this.zzi = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzc(int i) {
            this.zzc |= 64;
            this.zzj = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzd(int i) {
            this.zzc |= 128;
            this.zzk = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zze(int i) {
            this.zzc |= 256;
            this.zzl = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzf(int i) {
            this.zzc |= 512;
            this.zzm = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzg(int i) {
            this.zzc |= 1024;
            this.zzn = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzh(int i) {
            this.zzc |= RecyclerView.f.FLAG_MOVED;
            this.zzo = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzd(boolean z) {
            this.zzc |= 4096;
            this.zzp = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzi(int i) {
            this.zzc |= 8192;
            this.zzq = i;
        }

        public static zzc zza() {
            return zzt.zzf();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzp>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzp();
                case 2:
                    return new zzc(zzmlVar);
                case 3:
                    return zza(zzt, "\u0001\u0010\u0000\u0001\u0001\u0011\u0010\u0000\u0000\u0000\u0001\f\u0000\u0002\f\u0001\u0003\u0007\u0002\u0004\u0007\u0003\u0005\u0007\u0004\u0006\u000b\u0005\u0007\u000b\u0006\b\u000b\u0007\n\u000b\t\u000b\u000b\n\f\u000b\u000b\r\u0007\f\u000e\u000b\r\u000f\u000b\b\u0010\u000b\u000e\u0011\f\u000f", new Object[]{"zzc", "zzd", zzd.zzb(), "zze", zza.zzb(), "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzm", "zzn", "zzo", "zzp", "zzq", "zzl", "zzr", "zzs", zzb.zzb()});
                case 4:
                    return zzt;
                case 5:
                    zzsw<zzp> zzswVar = zzu;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzp.class) {
                            zzsw<zzp> zzswVar2 = zzu;
                            r2 = zzswVar2;
                            if (zzswVar2 == null) {
                                ?? zzaVar = new zzrb.zza(zzt);
                                zzu = zzaVar;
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
            zzt = zzpVar;
            zzrb.zza((Class<zzp>) zzp.class, zzpVar);
        }
    }

    public static final class zzq extends zzrb<zzq, zzb> implements zzso {
        private static final zzq zzf;
        private static volatile zzsw<zzq> zzg;
        private int zzc;
        private int zzd;
        private int zze;

        public enum zza implements zzrg {
            METHOD_UNKNOWN(0),
            METHOD_PHOTO_IMAGE(1),
            METHOD_PLACE_PICKER(2);

            private static final zzrf<zza> zzd = new zzoi();
            private final int zze;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zze;
            }

            public static zzri zzb() {
                return zzoh.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zze + " name=" + name() + '>';
            }

            zza(int i) {
                this.zze = i;
            }
        }

        private zzq() {
        }

        public static final class zzb extends zzrb.zzb<zzq, zzb> implements zzso {
            private zzb() {
                super(zzq.zzf);
            }

            /* synthetic */ zzb(zzml zzmlVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzq>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzq();
                case 2:
                    return new zzb(zzmlVar);
                case 3:
                    return zza(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0000\u0002\u000b\u0001", new Object[]{"zzc", "zzd", zza.zzb(), "zze"});
                case 4:
                    return zzf;
                case 5:
                    zzsw<zzq> zzswVar = zzg;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzq.class) {
                            zzsw<zzq> zzswVar2 = zzg;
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
            zzq zzqVar = new zzq();
            zzf = zzqVar;
            zzrb.zza((Class<zzq>) zzq.class, zzqVar);
        }
    }

    public static final class zzr extends zzrb<zzr, zza> implements zzso {
        private static final zzr zze;
        private static volatile zzsw<zzr> zzf;
        private int zzc;
        private int zzd;

        private zzr() {
        }

        public static final class zza extends zzrb.zzb<zzr, zza> implements zzso {
            private zza() {
                super(zzr.zze);
            }

            /* synthetic */ zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzr>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzr();
                case 2:
                    return new zza(zzmlVar);
                case 3:
                    return zza(zze, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f\u0000", new Object[]{"zzc", "zzd", zzmp.zzb()});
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

    public static final class zzs extends zzrb<zzs, zza> implements zzso {
        private static final zzs zzak;
        private static volatile zzsw<zzs> zzal;
        private boolean zzaa;
        private zzi zzac;
        private boolean zzad;
        private int zzaf;
        private int zzai;
        private int zzc;
        private int zzd;
        private zzhx.zza zzf;
        private zzjt.zza zzg;
        private int zzh;
        private float zzi;
        private zzah zzk;
        private zzj zzm;
        private zzl zzn;
        private zzae zzo;
        private zzy zzp;
        private zzab zzq;
        private zzaa zzr;
        private zzag zzs;
        private zzp zzt;
        private zzt zzu;
        private zzac zzv;
        private zzq zzw;
        private zzm zzx;
        private zzg zzy;
        private zzau zzz;
        private byte zzaj = 2;
        private int zze = 1;
        private zzrm<zzpl.zza> zzj = zzk();
        private zzrm<zzj> zzl = zzk();
        private String zzab = BuildConfig.FLAVOR;
        private String zzae = BuildConfig.FLAVOR;
        private String zzag = BuildConfig.FLAVOR;
        private String zzah = BuildConfig.FLAVOR;

        public enum zzb implements zzrg {
            UNKNOWN(0),
            GPS(1),
            WIFI(2),
            CELL(3);

            private static final zzrf<zzb> zze = new zzoj();
            private final int zzf;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzf;
            }

            public static zzri zzb() {
                return zzok.zza;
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
            PLACES_QUERY(1),
            PLACE_OBJECT_ACCESS(2),
            PLACE_REPORT(3),
            PLACE_PICKER_RESULT(4),
            PLACE_PHOTO_QUERY(5),
            GET_CURRENT_PLACE(6),
            NEARBY_ALERT_REQUEST(7),
            NEARBY_ALERT(8),
            PLACE_UPDATE_REQUEST(9),
            AUTOCOMPLETE_WIDGET_SESSION(10),
            GEOFENCE_STATUS(11),
            SERVER_RESPONSE(12),
            COUNT_OPERATION(13),
            PLACES_BOUNDS_REFRESH(14),
            HAS_PERSONALIZED_DATA_ACCESS(15),
            NETWORK_REQUEST_EVENT(16),
            SEMANTIC_LOCATION_PROVIDER_EVENT(17);

            private static final zzrf<zzc> zzr = new zzom();
            private final int zzs;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzs;
            }

            public static zzri zzb() {
                return zzol.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzs + " name=" + name() + '>';
            }

            zzc(int i) {
                this.zzs = i;
            }
        }

        public enum zzd implements zzrg {
            UNKNOWN_PLATFORM(0),
            ANDROID(1),
            IOS(2);

            private static final zzrf<zzd> zzd = new zzon();
            private final int zze;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zze;
            }

            public static zzri zzb() {
                return zzoo.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zze + " name=" + name() + '>';
            }

            zzd(int i) {
                this.zze = i;
            }
        }

        public enum zze implements zzrg {
            UNKNOWN_SOURCE(0),
            PROGRAMMATIC_API(1),
            PLACE_PICKER(2),
            AUTOCOMPLETE_WIDGET(3);

            private static final zzrf<zze> zze = new zzoq();
            private final int zzf;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zzf;
            }

            public static zzri zzb() {
                return zzop.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzf + " name=" + name() + '>';
            }

            zze(int i) {
                this.zzf = i;
            }
        }

        private zzs() {
        }

        public static final class zza extends zzrb.zzb<zzs, zza> implements zzso {
            private zza() {
                super(zzs.zzak);
            }

            public final zza zza(zzc zzcVar) {
                zzb();
                ((zzs) this.zza).zza(zzcVar);
                return this;
            }

            public final zza zza(zzhx.zza zzaVar) {
                zzb();
                ((zzs) this.zza).zza(zzaVar);
                return this;
            }

            public final zza zza(zzah zzahVar) {
                zzb();
                ((zzs) this.zza).zza(zzahVar);
                return this;
            }

            public final zza zza(zzae zzaeVar) {
                zzb();
                ((zzs) this.zza).zza(zzaeVar);
                return this;
            }

            public final zza zza(zzy zzyVar) {
                zzb();
                ((zzs) this.zza).zza(zzyVar);
                return this;
            }

            public final zza zza(zzp zzpVar) {
                zzb();
                ((zzs) this.zza).zza(zzpVar);
                return this;
            }

            public final zza zza(zzi zziVar) {
                zzb();
                ((zzs) this.zza).zza(zziVar);
                return this;
            }

            public final zza zza(boolean z) {
                zzb();
                ((zzs) this.zza).zza(true);
                return this;
            }

            public final zza zza(String str) {
                zzb();
                ((zzs) this.zza).zza(str);
                return this;
            }

            public final zza zzb(String str) {
                zzb();
                ((zzs) this.zza).zzb(str);
                return this;
            }

            public final zza zza(zze zzeVar) {
                zzb();
                ((zzs) this.zza).zza(zzeVar);
                return this;
            }

            /* synthetic */ zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzc zzcVar) {
            Objects.requireNonNull(zzcVar);
            this.zzc |= 2;
            this.zze = zzcVar.zza();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzhx.zza zzaVar) {
            Objects.requireNonNull(zzaVar);
            this.zzf = zzaVar;
            this.zzc |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzah zzahVar) {
            Objects.requireNonNull(zzahVar);
            this.zzk = zzahVar;
            this.zzc |= 64;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzae zzaeVar) {
            Objects.requireNonNull(zzaeVar);
            this.zzo = zzaeVar;
            this.zzc |= 512;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzy zzyVar) {
            Objects.requireNonNull(zzyVar);
            this.zzp = zzyVar;
            this.zzc |= 1024;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzp zzpVar) {
            Objects.requireNonNull(zzpVar);
            this.zzt = zzpVar;
            this.zzc |= 16384;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzi zziVar) {
            Objects.requireNonNull(zziVar);
            this.zzac = zziVar;
            this.zzc |= 8388608;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(boolean z) {
            this.zzc |= 16777216;
            this.zzad = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(String str) {
            Objects.requireNonNull(str);
            this.zzc |= 33554432;
            this.zzae = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(String str) {
            Objects.requireNonNull(str);
            this.zzc |= 134217728;
            this.zzag = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zze zzeVar) {
            Objects.requireNonNull(zzeVar);
            this.zzc |= 536870912;
            this.zzai = zzeVar.zza();
        }

        public static zza zza() {
            return zzak.zzf();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v13 */
        /* JADX WARN: Type inference failed for: r3v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzs>] */
        /* JADX WARN: Type inference failed for: r3v19 */
        /* JADX WARN: Type inference failed for: r3v20 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r3;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzs();
                case 2:
                    return new zza(zzmlVar);
                case 3:
                    return zza(zzak, "\u0001 \u0000\u0001\u0001  \u0000\u0002\u0003\u0001\f\u0001\u0002\t\u0002\u0003Љ\u0003\u0004\u001b\u0005Љ\u0006\u0006\u001b\u0007\t\u0007\bЉ\b\t\f\u0004\n\u0001\u0005\u000b\u0007\u0015\f\t\t\r\b\u0016\u000e\t\n\u000f\t\u000b\u0010\t\f\u0011\t\r\u0012\t\u000e\u0013\t\u000f\u0014\t\u0010\u0015\t\u0011\u0016\t\u0012\u0017\t\u0013\u0018\t\u0017\u0019\u0004\u0000\u001a\t\u0014\u001b\u0007\u0018\u001c\b\u0019\u001d\f\u001a\u001e\b\u001b\u001f\b\u001c \f\u001d", new Object[]{"zzc", "zze", zzc.zzb(), "zzf", "zzg", "zzj", zzpl.zza.class, "zzk", "zzl", zzj.class, "zzm", "zzn", "zzh", zzb.zzb(), "zzi", "zzaa", "zzo", "zzab", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzac", "zzd", "zzz", "zzad", "zzae", "zzaf", zzd.zzb(), "zzag", "zzah", "zzai", zze.zzb()});
                case 4:
                    return zzak;
                case 5:
                    zzsw<zzs> zzswVar = zzal;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzs.class) {
                            zzsw<zzs> zzswVar2 = zzal;
                            r3 = zzswVar2;
                            if (zzswVar2 == null) {
                                ?? zzaVar = new zzrb.zza(zzak);
                                zzal = zzaVar;
                                r3 = zzaVar;
                            }
                            break;
                        }
                        obj3 = r3;
                    }
                    return obj3;
                case 6:
                    return Byte.valueOf(this.zzaj);
                case 7:
                    this.zzaj = (byte) (obj == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            zzs zzsVar = new zzs();
            zzak = zzsVar;
            zzrb.zza((Class<zzs>) zzs.class, zzsVar);
        }
    }

    public static final class zzt extends zzrb<zzt, zza> implements zzso {
        private static final zzt zzi;
        private static volatile zzsw<zzt> zzj;
        private int zzc;
        private int zzd;
        private int zze;
        private int zzf;
        private int zzg;
        private int zzh;

        private zzt() {
        }

        public static final class zza extends zzrb.zzb<zzt, zza> implements zzso {
            private zza() {
                super(zzt.zzi);
            }

            /* synthetic */ zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzt>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzt();
                case 2:
                    return new zza(zzmlVar);
                case 3:
                    return zza(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001\u000b\u0000\u0002\u000b\u0001\u0003\u000b\u0002\u0004\u000b\u0003\u0005\f\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", zzmv.zzb()});
                case 4:
                    return zzi;
                case 5:
                    zzsw<zzt> zzswVar = zzj;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzt.class) {
                            zzsw<zzt> zzswVar2 = zzj;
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
            zzt zztVar = new zzt();
            zzi = zztVar;
            zzrb.zza((Class<zzt>) zzt.class, zztVar);
        }
    }

    public static final class zzu extends zzrb<zzu, zza> implements zzso {
        private static final zzrk<Integer, zzmp> zzd = new zzor();
        private static final zzu zze;
        private static volatile zzsw<zzu> zzf;
        private zzrh zzc = zzi();

        private zzu() {
        }

        public static final class zza extends zzrb.zzb<zzu, zza> implements zzso {
            private zza() {
                super(zzu.zze);
            }

            /* synthetic */ zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzu>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzu();
                case 2:
                    return new zza(zzmlVar);
                case 3:
                    return zza(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", zzmp.zzb()});
                case 4:
                    return zze;
                case 5:
                    zzsw<zzu> zzswVar = zzf;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzu.class) {
                            zzsw<zzu> zzswVar2 = zzf;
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

        /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.libraries.places.internal.zzor, com.google.android.libraries.places.internal.zzrk<java.lang.Integer, com.google.android.libraries.places.internal.zzmp>] */
        static {
            zzu zzuVar = new zzu();
            zze = zzuVar;
            zzrb.zza((Class<zzu>) zzu.class, zzuVar);
        }
    }

    public static final class zzv extends zzrb<zzv, zza> implements zzso {
        private static final zzv zzh;
        private static volatile zzsw<zzv> zzi;
        private int zzc;
        private zzrm<String> zzd = zzrb.zzk();
        private int zze;
        private int zzf;
        private zzaf zzg;

        private zzv() {
        }

        public static final class zza extends zzrb.zzb<zzv, zza> implements zzso {
            private zza() {
                super(zzv.zzh);
            }

            public final zza zza(int i) {
                zzb();
                ((zzv) this.zza).zzb(1);
                return this;
            }

            public final zza zza(zzaf zzafVar) {
                zzb();
                ((zzv) this.zza).zza(zzafVar);
                return this;
            }

            /* synthetic */ zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(int i) {
            this.zzc |= 2;
            this.zzf = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzaf zzafVar) {
            Objects.requireNonNull(zzafVar);
            this.zzg = zzafVar;
            this.zzc |= 4;
        }

        public static zza zza() {
            return zzh.zzf();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzv>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzv();
                case 2:
                    return new zza(zzmlVar);
                case 3:
                    return zza(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u001a\u0002\f\u0000\u0003\u000b\u0001\u0004\t\u0002", new Object[]{"zzc", "zzd", "zze", zznc.zzb(), "zzf", "zzg"});
                case 4:
                    return zzh;
                case 5:
                    zzsw<zzv> zzswVar = zzi;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzv.class) {
                            zzsw<zzv> zzswVar2 = zzi;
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
            zzv zzvVar = new zzv();
            zzh = zzvVar;
            zzrb.zza((Class<zzv>) zzv.class, zzvVar);
        }
    }

    public static final class zzw extends zzrb<zzw, zza> implements zzso {
        private static final zzw zzf;
        private static volatile zzsw<zzw> zzg;
        private int zzc;
        private zzjt.zza zzd;
        private byte zze = 2;

        private zzw() {
        }

        public static final class zza extends zzrb.zzb<zzw, zza> implements zzso {
            private zza() {
                super(zzw.zzf);
            }

            /* synthetic */ zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v13 */
        /* JADX WARN: Type inference failed for: r3v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzw>] */
        /* JADX WARN: Type inference failed for: r3v19 */
        /* JADX WARN: Type inference failed for: r3v20 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r3;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzw();
                case 2:
                    return new zza(zzmlVar);
                case 3:
                    return zza(zzf, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001Љ\u0000", new Object[]{"zzc", "zzd"});
                case 4:
                    return zzf;
                case 5:
                    zzsw<zzw> zzswVar = zzg;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzw.class) {
                            zzsw<zzw> zzswVar2 = zzg;
                            r3 = zzswVar2;
                            if (zzswVar2 == null) {
                                ?? zzaVar = new zzrb.zza(zzf);
                                zzg = zzaVar;
                                r3 = zzaVar;
                            }
                            break;
                        }
                        obj3 = r3;
                    }
                    return obj3;
                case 6:
                    return Byte.valueOf(this.zze);
                case 7:
                    this.zze = (byte) (obj == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            zzw zzwVar = new zzw();
            zzf = zzwVar;
            zzrb.zza((Class<zzw>) zzw.class, zzwVar);
        }
    }

    public static final class zzx extends zzrb<zzx, zza> implements zzso {
        private static final zzx zzc;
        private static volatile zzsw<zzx> zzd;

        private zzx() {
        }

        public static final class zza extends zzrb.zzb<zzx, zza> implements zzso {
            private zza() {
                super(zzx.zzc);
            }

            /* synthetic */ zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v13, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzx>] */
        /* JADX WARN: Type inference failed for: r1v16 */
        /* JADX WARN: Type inference failed for: r1v17 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r1;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzx();
                case 2:
                    return new zza(zzmlVar);
                case 3:
                    return zza(zzc, "\u0001\u0000", (Object[]) null);
                case 4:
                    return zzc;
                case 5:
                    zzsw<zzx> zzswVar = zzd;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzx.class) {
                            zzsw<zzx> zzswVar2 = zzd;
                            r1 = zzswVar2;
                            if (zzswVar2 == null) {
                                ?? zzaVar = new zzrb.zza(zzc);
                                zzd = zzaVar;
                                r1 = zzaVar;
                            }
                            break;
                        }
                        obj3 = r1;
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
            zzx zzxVar = new zzx();
            zzc = zzxVar;
            zzrb.zza((Class<zzx>) zzx.class, zzxVar);
        }
    }

    public static final class zzy extends zzrb<zzy, zzb> implements zzso {
        private static final zzy zzh;
        private static volatile zzsw<zzy> zzi;
        private int zzc;
        private zzk zzd;
        private int zze;
        private int zzf;
        private zzaf zzg;

        public enum zza implements zzrg {
            NO_RESULT(0),
            NEARBY_SEARCH(1),
            ON_DEVICE_INFERENCE(2);

            private static final zzrf<zza> zzd = new zzot();
            private final int zze;

            @Override // com.google.android.libraries.places.internal.zzrg
            public final int zza() {
                return this.zze;
            }

            public static zzri zzb() {
                return zzos.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zze + " name=" + name() + '>';
            }

            zza(int i) {
                this.zze = i;
            }
        }

        private zzy() {
        }

        public static final class zzb extends zzrb.zzb<zzy, zzb> implements zzso {
            private zzb() {
                super(zzy.zzh);
            }

            public final zzb zza(zza zzaVar) {
                zzb();
                ((zzy) this.zza).zza(zzaVar);
                return this;
            }

            public final zzb zza(int i) {
                zzb();
                ((zzy) this.zza).zzb(i);
                return this;
            }

            public final zzb zza(zzaf zzafVar) {
                zzb();
                ((zzy) this.zza).zza(zzafVar);
                return this;
            }

            /* synthetic */ zzb(zzml zzmlVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zza zzaVar) {
            Objects.requireNonNull(zzaVar);
            this.zzc |= 2;
            this.zze = zzaVar.zza();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(int i) {
            this.zzc |= 4;
            this.zzf = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzaf zzafVar) {
            Objects.requireNonNull(zzafVar);
            this.zzg = zzafVar;
            this.zzc |= 8;
        }

        public static zzb zza() {
            return zzh.zzf();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzy>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzy();
                case 2:
                    return new zzb(zzmlVar);
                case 3:
                    return zza(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0000\u0002\f\u0001\u0003\u0004\u0002\u0004\t\u0003", new Object[]{"zzc", "zzd", "zze", zza.zzb(), "zzf", "zzg"});
                case 4:
                    return zzh;
                case 5:
                    zzsw<zzy> zzswVar = zzi;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzy.class) {
                            zzsw<zzy> zzswVar2 = zzi;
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
            zzy zzyVar = new zzy();
            zzh = zzyVar;
            zzrb.zza((Class<zzy>) zzy.class, zzyVar);
        }
    }

    public static final class zzz extends zzrb<zzz, zza> implements zzso {
        private static final zzrk<Integer, zzpk> zzd = new zzou();
        private static final zzz zze;
        private static volatile zzsw<zzz> zzf;
        private zzrh zzc = zzi();

        private zzz() {
        }

        public static final class zza extends zzrb.zzb<zzz, zza> implements zzso {
            private zza() {
                super(zzz.zze);
            }

            /* synthetic */ zza(zzml zzmlVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.libraries.places.internal.zzrb$zza, com.google.android.libraries.places.internal.zzsw<com.google.android.libraries.places.internal.zzmm$zzz>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.libraries.places.internal.zzrb
        protected final Object zza(int i, Object obj, Object obj2) {
            ?? r2;
            zzml zzmlVar = null;
            switch (zzml.zza[i - 1]) {
                case 1:
                    return new zzz();
                case 2:
                    return new zza(zzmlVar);
                case 3:
                    return zza(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", zzpk.zzb()});
                case 4:
                    return zze;
                case 5:
                    zzsw<zzz> zzswVar = zzf;
                    Object obj3 = zzswVar;
                    if (zzswVar == null) {
                        synchronized (zzz.class) {
                            zzsw<zzz> zzswVar2 = zzf;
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

        /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.libraries.places.internal.zzou, com.google.android.libraries.places.internal.zzrk<java.lang.Integer, com.google.android.libraries.places.internal.zzpk>] */
        static {
            zzz zzzVar = new zzz();
            zze = zzzVar;
            zzrb.zza((Class<zzz>) zzz.class, zzzVar);
        }
    }
}
