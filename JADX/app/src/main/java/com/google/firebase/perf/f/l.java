package com.google.firebase.perf.f;

import com.google.b.aa;
import com.google.b.ba;
import com.google.b.y;
import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends y<l, a> implements m {
    public static final int ANDROID_MEMORY_READINGS_FIELD_NUMBER = 4;
    public static final int CPU_METRIC_READINGS_FIELD_NUMBER = 2;
    private static final l DEFAULT_INSTANCE;
    public static final int GAUGE_METADATA_FIELD_NUMBER = 3;
    private static volatile ba<l> PARSER = null;
    public static final int SESSION_ID_FIELD_NUMBER = 1;
    private int bitField0_;
    private j gaugeMetadata_;
    private String sessionId_ = BuildConfig.FLAVOR;
    private aa.j<h> cpuMetricReadings_ = K();
    private aa.j<c> androidMemoryReadings_ = K();

    private l() {
    }

    public boolean a() {
        return (this.bitField0_ & 1) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.sessionId_ = str;
    }

    public boolean b() {
        return (this.bitField0_ & 2) != 0;
    }

    public j c() {
        j jVar = this.gaugeMetadata_;
        return jVar == null ? j.c() : jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(j jVar) {
        jVar.getClass();
        this.gaugeMetadata_ = jVar;
        this.bitField0_ |= 2;
    }

    public int d() {
        return this.cpuMetricReadings_.size();
    }

    private void i() {
        aa.j<h> jVar = this.cpuMetricReadings_;
        if (jVar.a()) {
            return;
        }
        this.cpuMetricReadings_ = y.a(jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(h hVar) {
        hVar.getClass();
        i();
        this.cpuMetricReadings_.add(hVar);
    }

    public int e() {
        return this.androidMemoryReadings_.size();
    }

    private void j() {
        aa.j<c> jVar = this.androidMemoryReadings_;
        if (jVar.a()) {
            return;
        }
        this.androidMemoryReadings_ = y.a(jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(c cVar) {
        cVar.getClass();
        j();
        this.androidMemoryReadings_.add(cVar);
    }

    public static a f() {
        return DEFAULT_INSTANCE.E();
    }

    public static final class a extends y.a<l, a> implements m {
        /* synthetic */ a(AnonymousClass1 anonymousClass1) {
            this();
        }

        private a() {
            super(l.DEFAULT_INSTANCE);
        }

        public a a(String str) {
            j();
            ((l) this.f9121a).a(str);
            return this;
        }

        public a a(j jVar) {
            j();
            ((l) this.f9121a).a(jVar);
            return this;
        }

        public a a(h hVar) {
            j();
            ((l) this.f9121a).a(hVar);
            return this;
        }

        public a a(c cVar) {
            j();
            ((l) this.f9121a).a(cVar);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.perf.f.l$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10459a;

        static {
            int[] iArr = new int[y.g.values().length];
            f10459a = iArr;
            try {
                iArr[y.g.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10459a[y.g.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10459a[y.g.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10459a[y.g.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10459a[y.g.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10459a[y.g.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10459a[y.g.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    @Override // com.google.b.y
    protected final Object a(y.g gVar, Object obj, Object obj2) {
        AnonymousClass1 anonymousClass1 = null;
        switch (AnonymousClass1.f10459a[gVar.ordinal()]) {
            case 1:
                return new l();
            case 2:
                return new a(anonymousClass1);
            case 3:
                return a(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဉ\u0001\u0004\u001b", new Object[]{"bitField0_", "sessionId_", "cpuMetricReadings_", h.class, "gaugeMetadata_", "androidMemoryReadings_", c.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                ba<l> bVar = PARSER;
                if (bVar == null) {
                    synchronized (l.class) {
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
        l lVar = new l();
        DEFAULT_INSTANCE = lVar;
        y.a((Class<l>) l.class, lVar);
    }

    public static l g() {
        return DEFAULT_INSTANCE;
    }
}
