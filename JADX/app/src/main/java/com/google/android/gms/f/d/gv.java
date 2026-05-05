package com.google.android.gms.f.d;

import com.google.android.gms.f.d.bj;

/* JADX INFO: loaded from: classes.dex */
public final class gv {

    public static final class a extends bj<a, C0140a> implements cu {
        private static final a zzbf;
        private static volatile dd<a> zzbg;
        private int zzbb;
        private int zzbc;
        private int zzbd;
        private int zzbe;

        /* JADX INFO: renamed from: com.google.android.gms.f.d.gv$a$a, reason: collision with other inner class name */
        public static final class C0140a extends bj.a<a, C0140a> implements cu {
            private C0140a() {
                super(a.zzbf);
            }

            /* synthetic */ C0140a(gw gwVar) {
                this();
            }
        }

        public enum b implements bm {
            ARCH_UNKNOWN(0),
            ARCH_NON_NATIVE(1),
            ARCH_ARMV5(2),
            ARCH_ARMV7(4),
            ARCH_ARM64(5),
            ARCH_MIPS(6),
            ARCH_MIPS_64(7),
            ARCH_X86(8),
            ARCH_X86_64(9);

            private static final bn<b> j = new gx();
            private final int k;

            b(int i) {
                this.k = i;
            }

            public static b a(int i) {
                switch (i) {
                    case 0:
                        return ARCH_UNKNOWN;
                    case 1:
                        return ARCH_NON_NATIVE;
                    case 2:
                        return ARCH_ARMV5;
                    case 3:
                    default:
                        return null;
                    case 4:
                        return ARCH_ARMV7;
                    case 5:
                        return ARCH_ARM64;
                    case 6:
                        return ARCH_MIPS;
                    case 7:
                        return ARCH_MIPS_64;
                    case 8:
                        return ARCH_X86;
                    case 9:
                        return ARCH_X86_64;
                }
            }

            public static bn<b> b() {
                return j;
            }

            @Override // com.google.android.gms.f.d.bm
            public final int a() {
                return this.k;
            }
        }

        public enum c implements bm {
            BUILD_TYPE_UNKNOWN(0),
            BUILD_TYPE_PROD(1),
            BUILD_TYPE_INTERNAL(2),
            BUILD_TYPE_PRODLMP(3),
            BUILD_TYPE_THINGS(4),
            BUILD_TYPE_PRODMNC(5),
            BUILD_TYPE_WEARABLE(6),
            BUILD_TYPE_AUTO(7),
            BUILD_TYPE_SIDEWINDERMNC(8),
            BUILD_TYPE_ATV(9),
            BUILD_TYPE_PRODPIX(10),
            BUILD_TYPE_PRODPI(11);

            private static final bn<c> m = new gy();
            private final int n;

            c(int i) {
                this.n = i;
            }

            public static c a(int i) {
                switch (i) {
                    case 0:
                        return BUILD_TYPE_UNKNOWN;
                    case 1:
                        return BUILD_TYPE_PROD;
                    case 2:
                        return BUILD_TYPE_INTERNAL;
                    case 3:
                        return BUILD_TYPE_PRODLMP;
                    case 4:
                        return BUILD_TYPE_THINGS;
                    case 5:
                        return BUILD_TYPE_PRODMNC;
                    case 6:
                        return BUILD_TYPE_WEARABLE;
                    case 7:
                        return BUILD_TYPE_AUTO;
                    case 8:
                        return BUILD_TYPE_SIDEWINDERMNC;
                    case 9:
                        return BUILD_TYPE_ATV;
                    case 10:
                        return BUILD_TYPE_PRODPIX;
                    case 11:
                        return BUILD_TYPE_PRODPI;
                    default:
                        return null;
                }
            }

            public static bn<c> b() {
                return m;
            }

            @Override // com.google.android.gms.f.d.bm
            public final int a() {
                return this.n;
            }
        }

        public enum d implements bm {
            DENSITY_UNKNOWN(0),
            DENSITY_ALLDPI(1),
            DENSITY_LDPI(2),
            DENSITY_MDPI(3),
            DENSITY_TVDPI(4),
            DENSITY_HDPI(5),
            DENSITY_XHDPI(7),
            DENSITY_DPI400(8),
            DENSITY_XXHDPI(9),
            DENSITY_XXXHDPI(10);

            private static final bn<d> k = new gz();
            private final int l;

            d(int i) {
                this.l = i;
            }

            public static d a(int i) {
                switch (i) {
                    case 0:
                        return DENSITY_UNKNOWN;
                    case 1:
                        return DENSITY_ALLDPI;
                    case 2:
                        return DENSITY_LDPI;
                    case 3:
                        return DENSITY_MDPI;
                    case 4:
                        return DENSITY_TVDPI;
                    case 5:
                        return DENSITY_HDPI;
                    case 6:
                    default:
                        return null;
                    case 7:
                        return DENSITY_XHDPI;
                    case 8:
                        return DENSITY_DPI400;
                    case 9:
                        return DENSITY_XXHDPI;
                    case 10:
                        return DENSITY_XXXHDPI;
                }
            }

            public static bn<d> b() {
                return k;
            }

            @Override // com.google.android.gms.f.d.bm
            public final int a() {
                return this.l;
            }
        }

        static {
            a aVar = new a();
            zzbf = aVar;
            bj.a((Class<a>) a.class, aVar);
        }

        private a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.f.d.bj$b, com.google.android.gms.f.d.dd<com.google.android.gms.f.d.gv$a>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.gms.f.d.bj
        protected final Object a(int i, Object obj, Object obj2) {
            ?? r2;
            gw gwVar = null;
            switch (gw.f5685a[i - 1]) {
                case 1:
                    return new a();
                case 2:
                    return new C0140a(gwVar);
                case 3:
                    return a(zzbf, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0004\u0000\u0000\u0000\u0001\f\u0000\u0002\f\u0001\u0003\f\u0002", new Object[]{"zzbb", "zzbc", c.b(), "zzbd", b.b(), "zzbe", d.b()});
                case 4:
                    return zzbf;
                case 5:
                    dd<a> ddVar = zzbg;
                    Object obj3 = ddVar;
                    if (ddVar == null) {
                        synchronized (a.class) {
                            dd<a> ddVar2 = zzbg;
                            r2 = ddVar2;
                            if (ddVar2 == null) {
                                ?? bVar = new bj.b(zzbf);
                                zzbg = bVar;
                                r2 = bVar;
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
    }
}
