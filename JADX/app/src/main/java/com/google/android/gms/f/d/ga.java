package com.google.android.gms.f.d;

import com.google.android.gms.f.d.bj;

/* JADX INFO: loaded from: classes.dex */
public final class ga {

    public static final class a extends bj<a, C0137a> implements cu {
        private static volatile dd<a> zzbg;
        private static final a zzbil;

        /* JADX INFO: renamed from: com.google.android.gms.f.d.ga$a$a, reason: collision with other inner class name */
        public static final class C0137a extends bj.a<a, C0137a> implements cu {
            private C0137a() {
                super(a.zzbil);
            }

            /* synthetic */ C0137a(gb gbVar) {
                this();
            }
        }

        public enum b implements bm {
            NO_RESTRICTION(0),
            SIDEWINDER_DEVICE(1),
            LATCHSKY_DEVICE(2);


            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private static final bn<b> f5651d = new gc();
            private final int e;

            b(int i) {
                this.e = i;
            }

            public static b a(int i) {
                if (i == 0) {
                    return NO_RESTRICTION;
                }
                if (i == 1) {
                    return SIDEWINDER_DEVICE;
                }
                if (i != 2) {
                    return null;
                }
                return LATCHSKY_DEVICE;
            }

            public static bn<b> b() {
                return f5651d;
            }

            @Override // com.google.android.gms.f.d.bm
            public final int a() {
                return this.e;
            }
        }

        static {
            a aVar = new a();
            zzbil = aVar;
            bj.a((Class<a>) a.class, aVar);
        }

        private a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v13, types: [com.google.android.gms.f.d.bj$b, com.google.android.gms.f.d.dd<com.google.android.gms.f.d.ga$a>] */
        /* JADX WARN: Type inference failed for: r1v16 */
        /* JADX WARN: Type inference failed for: r1v17 */
        @Override // com.google.android.gms.f.d.bj
        protected final Object a(int i, Object obj, Object obj2) {
            ?? r1;
            gb gbVar = null;
            switch (gb.f5652a[i - 1]) {
                case 1:
                    return new a();
                case 2:
                    return new C0137a(gbVar);
                case 3:
                    return a(zzbil, "\u0001\u0000", (Object[]) null);
                case 4:
                    return zzbil;
                case 5:
                    dd<a> ddVar = zzbg;
                    Object obj3 = ddVar;
                    if (ddVar == null) {
                        synchronized (a.class) {
                            dd<a> ddVar2 = zzbg;
                            r1 = ddVar2;
                            if (ddVar2 == null) {
                                ?? bVar = new bj.b(zzbil);
                                zzbg = bVar;
                                r1 = bVar;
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
    }
}
