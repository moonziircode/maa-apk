package com.google.firebase.perf.f;

import com.google.b.aa;
import com.google.b.ak;
import com.google.b.al;
import com.google.b.ba;
import com.google.b.bv;
import com.google.b.y;
import com.karumi.dexter.BuildConfig;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends y<n, a> implements o {
    public static final int CLIENT_START_TIME_US_FIELD_NUMBER = 7;
    public static final int CUSTOM_ATTRIBUTES_FIELD_NUMBER = 12;
    private static final n DEFAULT_INSTANCE;
    public static final int HTTP_METHOD_FIELD_NUMBER = 2;
    public static final int HTTP_RESPONSE_CODE_FIELD_NUMBER = 5;
    public static final int NETWORK_CLIENT_ERROR_REASON_FIELD_NUMBER = 11;
    private static volatile ba<n> PARSER = null;
    public static final int PERF_SESSIONS_FIELD_NUMBER = 13;
    public static final int REQUEST_PAYLOAD_BYTES_FIELD_NUMBER = 3;
    public static final int RESPONSE_CONTENT_TYPE_FIELD_NUMBER = 6;
    public static final int RESPONSE_PAYLOAD_BYTES_FIELD_NUMBER = 4;
    public static final int TIME_TO_REQUEST_COMPLETED_US_FIELD_NUMBER = 8;
    public static final int TIME_TO_RESPONSE_COMPLETED_US_FIELD_NUMBER = 10;
    public static final int TIME_TO_RESPONSE_INITIATED_US_FIELD_NUMBER = 9;
    public static final int URL_FIELD_NUMBER = 1;
    private int bitField0_;
    private long clientStartTimeUs_;
    private int httpMethod_;
    private int httpResponseCode_;
    private int networkClientErrorReason_;
    private long requestPayloadBytes_;
    private long responsePayloadBytes_;
    private long timeToRequestCompletedUs_;
    private long timeToResponseCompletedUs_;
    private long timeToResponseInitiatedUs_;
    private al<String, String> customAttributes_ = al.a();
    private String url_ = BuildConfig.FLAVOR;
    private String responseContentType_ = BuildConfig.FLAVOR;
    private aa.j<r> perfSessions_ = K();

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final ak<String, String> f10461a = ak.a(bv.a.i, BuildConfig.FLAVOR, bv.a.i, BuildConfig.FLAVOR);
    }

    private n() {
    }

    public enum c implements aa.c {
        HTTP_METHOD_UNKNOWN(0),
        GET(1),
        PUT(2),
        POST(3),
        DELETE(4),
        HEAD(5),
        PATCH(6),
        OPTIONS(7),
        TRACE(8),
        CONNECT(9);

        private static final aa.d<c> k = new aa.d<c>() { // from class: com.google.firebase.perf.f.n.c.1
            @Override // com.google.b.aa.d
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public c b(int i) {
                return c.a(i);
            }
        };
        private final int l;

        @Override // com.google.b.aa.c
        public final int a() {
            return this.l;
        }

        public static c a(int i) {
            switch (i) {
                case 0:
                    return HTTP_METHOD_UNKNOWN;
                case 1:
                    return GET;
                case 2:
                    return PUT;
                case 3:
                    return POST;
                case 4:
                    return DELETE;
                case 5:
                    return HEAD;
                case 6:
                    return PATCH;
                case 7:
                    return OPTIONS;
                case 8:
                    return TRACE;
                case 9:
                    return CONNECT;
                default:
                    return null;
            }
        }

        public static aa.e b() {
            return a.f10466a;
        }

        private static final class a implements aa.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final aa.e f10466a = new a();

            private a() {
            }

            @Override // com.google.b.aa.e
            public boolean a(int i) {
                return c.a(i) != null;
            }
        }

        c(int i) {
            this.l = i;
        }
    }

    public enum d implements aa.c {
        NETWORK_CLIENT_ERROR_REASON_UNKNOWN(0),
        GENERIC_CLIENT_ERROR(1);


        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final aa.d<d> f10469c = new aa.d<d>() { // from class: com.google.firebase.perf.f.n.d.1
            @Override // com.google.b.aa.d
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public d b(int i) {
                return d.a(i);
            }
        };

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f10470d;

        @Override // com.google.b.aa.c
        public final int a() {
            return this.f10470d;
        }

        public static d a(int i) {
            if (i == 0) {
                return NETWORK_CLIENT_ERROR_REASON_UNKNOWN;
            }
            if (i != 1) {
                return null;
            }
            return GENERIC_CLIENT_ERROR;
        }

        public static aa.e b() {
            return a.f10471a;
        }

        private static final class a implements aa.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final aa.e f10471a = new a();

            private a() {
            }

            @Override // com.google.b.aa.e
            public boolean a(int i) {
                return d.a(i) != null;
            }
        }

        d(int i) {
            this.f10470d = i;
        }
    }

    public String a() {
        return this.url_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.url_ = str;
    }

    public boolean b() {
        return (this.bitField0_ & 2) != 0;
    }

    public c c() {
        c cVarA = c.a(this.httpMethod_);
        return cVarA == null ? c.HTTP_METHOD_UNKNOWN : cVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(c cVar) {
        this.httpMethod_ = cVar.a();
        this.bitField0_ |= 2;
    }

    public boolean d() {
        return (this.bitField0_ & 4) != 0;
    }

    public long e() {
        return this.requestPayloadBytes_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j) {
        this.bitField0_ |= 4;
        this.requestPayloadBytes_ = j;
    }

    public boolean f() {
        return (this.bitField0_ & 8) != 0;
    }

    public long g() {
        return this.responsePayloadBytes_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(long j) {
        this.bitField0_ |= 8;
        this.responsePayloadBytes_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(d dVar) {
        this.networkClientErrorReason_ = dVar.a();
        this.bitField0_ |= 16;
    }

    public boolean h() {
        return (this.bitField0_ & 32) != 0;
    }

    public int i() {
        return this.httpResponseCode_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        this.bitField0_ |= 32;
        this.httpResponseCode_ = i;
    }

    public String j() {
        return this.responseContentType_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        str.getClass();
        this.bitField0_ |= 64;
        this.responseContentType_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O() {
        this.bitField0_ &= -65;
        this.responseContentType_ = u().j();
    }

    public boolean k() {
        return (this.bitField0_ & 128) != 0;
    }

    public long l() {
        return this.clientStartTimeUs_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(long j) {
        this.bitField0_ |= 128;
        this.clientStartTimeUs_ = j;
    }

    public boolean m() {
        return (this.bitField0_ & 256) != 0;
    }

    public long n() {
        return this.timeToRequestCompletedUs_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(long j) {
        this.bitField0_ |= 256;
        this.timeToRequestCompletedUs_ = j;
    }

    public boolean o() {
        return (this.bitField0_ & 512) != 0;
    }

    public long p() {
        return this.timeToResponseInitiatedUs_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(long j) {
        this.bitField0_ |= 512;
        this.timeToResponseInitiatedUs_ = j;
    }

    public boolean q() {
        return (this.bitField0_ & 1024) != 0;
    }

    public long r() {
        return this.timeToResponseCompletedUs_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(long j) {
        this.bitField0_ |= 1024;
        this.timeToResponseCompletedUs_ = j;
    }

    public List<r> s() {
        return this.perfSessions_;
    }

    private void P() {
        aa.j<r> jVar = this.perfSessions_;
        if (jVar.a()) {
            return;
        }
        this.perfSessions_ = y.a(jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Iterable<? extends r> iterable) {
        P();
        com.google.b.a.a(iterable, this.perfSessions_);
    }

    public static a t() {
        return DEFAULT_INSTANCE.E();
    }

    public static final class a extends y.a<n, a> implements o {
        /* synthetic */ a(AnonymousClass1 anonymousClass1) {
            this();
        }

        private a() {
            super(n.DEFAULT_INSTANCE);
        }

        public a a(String str) {
            j();
            ((n) this.f9121a).a(str);
            return this;
        }

        public a a(c cVar) {
            j();
            ((n) this.f9121a).a(cVar);
            return this;
        }

        public a a(long j) {
            j();
            ((n) this.f9121a).a(j);
            return this;
        }

        public a b(long j) {
            j();
            ((n) this.f9121a).b(j);
            return this;
        }

        public a a(d dVar) {
            j();
            ((n) this.f9121a).a(dVar);
            return this;
        }

        public boolean a() {
            return ((n) this.f9121a).h();
        }

        public a a(int i) {
            j();
            ((n) this.f9121a).a(i);
            return this;
        }

        public a b(String str) {
            j();
            ((n) this.f9121a).b(str);
            return this;
        }

        public a b() {
            j();
            ((n) this.f9121a).O();
            return this;
        }

        public boolean c() {
            return ((n) this.f9121a).k();
        }

        public a c(long j) {
            j();
            ((n) this.f9121a).c(j);
            return this;
        }

        public a d(long j) {
            j();
            ((n) this.f9121a).d(j);
            return this;
        }

        public long d() {
            return ((n) this.f9121a).p();
        }

        public a e(long j) {
            j();
            ((n) this.f9121a).e(j);
            return this;
        }

        public boolean e() {
            return ((n) this.f9121a).q();
        }

        public a f(long j) {
            j();
            ((n) this.f9121a).f(j);
            return this;
        }

        public a a(Iterable<? extends r> iterable) {
            j();
            ((n) this.f9121a).a(iterable);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.perf.f.n$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10460a;

        static {
            int[] iArr = new int[y.g.values().length];
            f10460a = iArr;
            try {
                iArr[y.g.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10460a[y.g.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10460a[y.g.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10460a[y.g.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10460a[y.g.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10460a[y.g.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10460a[y.g.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    @Override // com.google.b.y
    protected final Object a(y.g gVar, Object obj, Object obj2) {
        AnonymousClass1 anonymousClass1 = null;
        switch (AnonymousClass1.f10460a[gVar.ordinal()]) {
            case 1:
                return new n();
            case 2:
                return new a(anonymousClass1);
            case 3:
                return a(DEFAULT_INSTANCE, "\u0001\r\u0000\u0001\u0001\r\r\u0001\u0001\u0000\u0001ဈ\u0000\u0002ဌ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005င\u0005\u0006ဈ\u0006\u0007ဂ\u0007\bဂ\b\tဂ\t\nဂ\n\u000bဌ\u0004\f2\r\u001b", new Object[]{"bitField0_", "url_", "httpMethod_", c.b(), "requestPayloadBytes_", "responsePayloadBytes_", "httpResponseCode_", "responseContentType_", "clientStartTimeUs_", "timeToRequestCompletedUs_", "timeToResponseInitiatedUs_", "timeToResponseCompletedUs_", "networkClientErrorReason_", d.b(), "customAttributes_", b.f10461a, "perfSessions_", r.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                ba<n> bVar = PARSER;
                if (bVar == null) {
                    synchronized (n.class) {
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
        n nVar = new n();
        DEFAULT_INSTANCE = nVar;
        y.a((Class<n>) n.class, nVar);
    }

    public static n u() {
        return DEFAULT_INSTANCE;
    }
}
