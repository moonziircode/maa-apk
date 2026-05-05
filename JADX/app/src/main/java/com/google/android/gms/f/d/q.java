package com.google.android.gms.f.d;

import com.google.android.gms.f.d.bj;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    public static final class a extends bj<a, C0141a> implements cu {
        private static volatile dd<a> zzbg;
        private static final a zzes;
        private int zzbb;
        private int zzel;
        private int zzem;
        private int zzen;
        private int zzeo;
        private int zzep;
        private int zzeq;
        private int zzer;

        /* JADX INFO: renamed from: com.google.android.gms.f.d.q$a$a, reason: collision with other inner class name */
        public static final class C0141a extends bj.a<a, C0141a> implements cu {
            private C0141a() {
                super(a.zzes);
            }

            /* synthetic */ C0141a(r rVar) {
                this();
            }
        }

        public enum b implements bm {
            UNKNOWN(0),
            ON(1),
            OFF(2);


            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private static final bn<b> f5703d = new s();
            private final int e;

            b(int i) {
                this.e = i;
            }

            public static b a(int i) {
                if (i == 0) {
                    return UNKNOWN;
                }
                if (i == 1) {
                    return ON;
                }
                if (i != 2) {
                    return null;
                }
                return OFF;
            }

            public static bn<b> b() {
                return f5703d;
            }

            @Override // com.google.android.gms.f.d.bm
            public final int a() {
                return this.e;
            }
        }

        static {
            a aVar = new a();
            zzes = aVar;
            bj.a((Class<a>) a.class, aVar);
        }

        private a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.f.d.bj$b, com.google.android.gms.f.d.dd<com.google.android.gms.f.d.q$a>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.gms.f.d.bj
        protected final Object a(int i, Object obj, Object obj2) {
            ?? r2;
            r rVar = null;
            switch (r.f5704a[i - 1]) {
                case 1:
                    return new a();
                case 2:
                    return new C0141a(rVar);
                case 3:
                    return a(zzes, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\b\u0000\u0000\u0000\u0001\f\u0000\u0002\f\u0001\u0003\f\u0002\u0004\f\u0003\u0005\f\u0004\u0006\f\u0005\u0007\f\u0006", new Object[]{"zzbb", "zzel", b.b(), "zzem", b.b(), "zzen", b.b(), "zzeo", b.b(), "zzep", b.b(), "zzeq", b.b(), "zzer", b.b()});
                case 4:
                    return zzes;
                case 5:
                    dd<a> ddVar = zzbg;
                    Object obj3 = ddVar;
                    if (ddVar == null) {
                        synchronized (a.class) {
                            dd<a> ddVar2 = zzbg;
                            r2 = ddVar2;
                            if (ddVar2 == null) {
                                ?? bVar = new bj.b(zzes);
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
