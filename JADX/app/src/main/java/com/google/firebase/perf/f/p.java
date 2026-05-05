package com.google.firebase.perf.f;

import com.google.b.ba;
import com.google.b.y;
import com.google.firebase.perf.f.e;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends y<p, a> implements q {
    public static final int APPLICATION_INFO_FIELD_NUMBER = 1;
    private static final p DEFAULT_INSTANCE;
    public static final int GAUGE_METRIC_FIELD_NUMBER = 4;
    public static final int NETWORK_REQUEST_METRIC_FIELD_NUMBER = 3;
    private static volatile ba<p> PARSER = null;
    public static final int TRACE_METRIC_FIELD_NUMBER = 2;
    public static final int TRANSPORT_INFO_FIELD_NUMBER = 5;
    private e applicationInfo_;
    private int bitField0_;
    private l gaugeMetric_;
    private n networkRequestMetric_;
    private u traceMetric_;
    private w transportInfo_;

    private p() {
    }

    public boolean a() {
        return (this.bitField0_ & 1) != 0;
    }

    public e b() {
        e eVar = this.applicationInfo_;
        return eVar == null ? e.g() : eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(e eVar) {
        eVar.getClass();
        this.applicationInfo_ = eVar;
        this.bitField0_ |= 1;
    }

    @Override // com.google.firebase.perf.f.q
    public boolean c() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.firebase.perf.f.q
    public u d() {
        u uVar = this.traceMetric_;
        return uVar == null ? u.j() : uVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(u uVar) {
        uVar.getClass();
        this.traceMetric_ = uVar;
        this.bitField0_ |= 2;
    }

    @Override // com.google.firebase.perf.f.q
    public boolean e() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.google.firebase.perf.f.q
    public n f() {
        n nVar = this.networkRequestMetric_;
        return nVar == null ? n.u() : nVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(n nVar) {
        nVar.getClass();
        this.networkRequestMetric_ = nVar;
        this.bitField0_ |= 4;
    }

    @Override // com.google.firebase.perf.f.q
    public boolean g() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.google.firebase.perf.f.q
    public l h() {
        l lVar = this.gaugeMetric_;
        return lVar == null ? l.g() : lVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(l lVar) {
        lVar.getClass();
        this.gaugeMetric_ = lVar;
        this.bitField0_ |= 8;
    }

    public static a i() {
        return DEFAULT_INSTANCE.E();
    }

    public static final class a extends y.a<p, a> implements q {
        /* synthetic */ a(AnonymousClass1 anonymousClass1) {
            this();
        }

        private a() {
            super(p.DEFAULT_INSTANCE);
        }

        public a a(e.a aVar) {
            j();
            ((p) this.f9121a).a(aVar.q());
            return this;
        }

        @Override // com.google.firebase.perf.f.q
        public boolean c() {
            return ((p) this.f9121a).c();
        }

        @Override // com.google.firebase.perf.f.q
        public u d() {
            return ((p) this.f9121a).d();
        }

        public a a(u uVar) {
            j();
            ((p) this.f9121a).a(uVar);
            return this;
        }

        @Override // com.google.firebase.perf.f.q
        public boolean e() {
            return ((p) this.f9121a).e();
        }

        @Override // com.google.firebase.perf.f.q
        public n f() {
            return ((p) this.f9121a).f();
        }

        public a a(n nVar) {
            j();
            ((p) this.f9121a).a(nVar);
            return this;
        }

        @Override // com.google.firebase.perf.f.q
        public boolean g() {
            return ((p) this.f9121a).g();
        }

        @Override // com.google.firebase.perf.f.q
        public l h() {
            return ((p) this.f9121a).h();
        }

        public a a(l lVar) {
            j();
            ((p) this.f9121a).a(lVar);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.perf.f.p$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10472a;

        static {
            int[] iArr = new int[y.g.values().length];
            f10472a = iArr;
            try {
                iArr[y.g.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10472a[y.g.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10472a[y.g.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10472a[y.g.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10472a[y.g.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10472a[y.g.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10472a[y.g.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    @Override // com.google.b.y
    protected final Object a(y.g gVar, Object obj, Object obj2) {
        AnonymousClass1 anonymousClass1 = null;
        switch (AnonymousClass1.f10472a[gVar.ordinal()]) {
            case 1:
                return new p();
            case 2:
                return new a(anonymousClass1);
            case 3:
                return a(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004", new Object[]{"bitField0_", "applicationInfo_", "traceMetric_", "networkRequestMetric_", "gaugeMetric_", "transportInfo_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                ba<p> bVar = PARSER;
                if (bVar == null) {
                    synchronized (p.class) {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new y.b<>(DEFAULT_INSTANCE);
                            PARSER = bVar;
                        }
                        break;
                    }
                }
                return bVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    static {
        p pVar = new p();
        DEFAULT_INSTANCE = pVar;
        y.a((Class<p>) p.class, pVar);
    }
}
