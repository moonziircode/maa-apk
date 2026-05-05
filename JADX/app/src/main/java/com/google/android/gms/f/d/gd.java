package com.google.android.gms.f.d;

import com.google.android.gms.f.d.bj;
import com.karumi.dexter.BuildConfig;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class gd {

    public static final class a extends bj<a, C0138a> implements cu {
        private static volatile dd<a> zzbg;
        private static final a zzbir;
        private bq<b> zzbiq = h();

        /* JADX INFO: renamed from: com.google.android.gms.f.d.gd$a$a, reason: collision with other inner class name */
        public static final class C0138a extends bj.a<a, C0138a> implements cu {
            private C0138a() {
                super(a.zzbir);
            }

            /* synthetic */ C0138a(ge geVar) {
                this();
            }
        }

        public static final class b extends bj<b, C0139a> implements cu {
            private static volatile dd<b> zzbg;
            private static final b zzbiv;
            private int zzbb;
            private String zzbis = BuildConfig.FLAVOR;
            private long zzbit;
            private long zzbiu;
            private int zzya;

            /* JADX INFO: renamed from: com.google.android.gms.f.d.gd$a$b$a, reason: collision with other inner class name */
            public static final class C0139a extends bj.a<b, C0139a> implements cu {
                private C0139a() {
                    super(b.zzbiv);
                }

                /* synthetic */ C0139a(ge geVar) {
                    this();
                }

                public final C0139a a(long j) {
                    b();
                    ((b) this.f5433a).a(j);
                    return this;
                }

                public final C0139a a(String str) {
                    b();
                    ((b) this.f5433a).a(str);
                    return this;
                }

                public final C0139a b(long j) {
                    b();
                    ((b) this.f5433a).b(j);
                    return this;
                }
            }

            static {
                b bVar = new b();
                zzbiv = bVar;
                bj.a((Class<b>) b.class, bVar);
            }

            private b() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final void a(long j) {
                this.zzbb |= 4;
                this.zzbit = j;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final void a(String str) {
                Objects.requireNonNull(str);
                this.zzbb |= 2;
                this.zzbis = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final void b(long j) {
                this.zzbb |= 8;
                this.zzbiu = j;
            }

            public static C0139a p() {
                return (C0139a) ((bj.a) zzbiv.a(bj.g.e, (Object) null, (Object) null));
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v13 */
            /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.f.d.bj$b, com.google.android.gms.f.d.dd<com.google.android.gms.f.d.gd$a$b>] */
            /* JADX WARN: Type inference failed for: r2v17 */
            /* JADX WARN: Type inference failed for: r2v18 */
            @Override // com.google.android.gms.f.d.bj
            protected final Object a(int i, Object obj, Object obj2) {
                ?? r2;
                ge geVar = null;
                switch (ge.f5653a[i - 1]) {
                    case 1:
                        return new b();
                    case 2:
                        return new C0139a(geVar);
                    case 3:
                        return a(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
                    case 4:
                        return zzbiv;
                    case 5:
                        dd<b> ddVar = zzbg;
                        Object obj3 = ddVar;
                        if (ddVar == null) {
                            synchronized (b.class) {
                                dd<b> ddVar2 = zzbg;
                                r2 = ddVar2;
                                if (ddVar2 == null) {
                                    ?? bVar = new bj.b(zzbiv);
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

            public final boolean a() {
                return (this.zzbb & 1) == 1;
            }

            public final int l() {
                return this.zzya;
            }

            public final String m() {
                return this.zzbis;
            }

            public final long n() {
                return this.zzbit;
            }

            public final long o() {
                return this.zzbiu;
            }
        }

        static {
            a aVar = new a();
            zzbir = aVar;
            bj.a((Class<a>) a.class, aVar);
        }

        private a() {
        }

        public static a a(byte[] bArr) throws br {
            return (a) bj.a(zzbir, bArr);
        }

        public static a l() {
            return zzbir;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.f.d.bj$b, com.google.android.gms.f.d.dd<com.google.android.gms.f.d.gd$a>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.gms.f.d.bj
        protected final Object a(int i, Object obj, Object obj2) {
            ?? r2;
            ge geVar = null;
            switch (ge.f5653a[i - 1]) {
                case 1:
                    return new a();
                case 2:
                    return new C0138a(geVar);
                case 3:
                    return a(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", b.class});
                case 4:
                    return zzbir;
                case 5:
                    dd<a> ddVar = zzbg;
                    Object obj3 = ddVar;
                    if (ddVar == null) {
                        synchronized (a.class) {
                            dd<a> ddVar2 = zzbg;
                            r2 = ddVar2;
                            if (ddVar2 == null) {
                                ?? bVar = new bj.b(zzbir);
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

        public final List<b> a() {
            return this.zzbiq;
        }
    }
}
