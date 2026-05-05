package com.google.firebase.perf.f;

import com.google.b.ak;
import com.google.b.al;
import com.google.b.ba;
import com.google.b.bv;
import com.google.b.y;
import com.google.firebase.perf.f.a;
import com.karumi.dexter.BuildConfig;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends y<e, a> implements f {
    public static final int ANDROID_APP_INFO_FIELD_NUMBER = 3;
    public static final int APPLICATION_PROCESS_STATE_FIELD_NUMBER = 5;
    public static final int APP_INSTANCE_ID_FIELD_NUMBER = 2;
    public static final int CUSTOM_ATTRIBUTES_FIELD_NUMBER = 6;
    private static final e DEFAULT_INSTANCE;
    public static final int GOOGLE_APP_ID_FIELD_NUMBER = 1;
    private static volatile ba<e> PARSER;
    private com.google.firebase.perf.f.a androidAppInfo_;
    private int applicationProcessState_;
    private int bitField0_;
    private al<String, String> customAttributes_ = al.a();
    private String googleAppId_ = BuildConfig.FLAVOR;
    private String appInstanceId_ = BuildConfig.FLAVOR;

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final ak<String, String> f10451a = ak.a(bv.a.i, BuildConfig.FLAVOR, bv.a.i, BuildConfig.FLAVOR);
    }

    private e() {
    }

    public boolean a() {
        return (this.bitField0_ & 1) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.googleAppId_ = str;
    }

    public boolean b() {
        return (this.bitField0_ & 2) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        str.getClass();
        this.bitField0_ |= 2;
        this.appInstanceId_ = str;
    }

    public boolean c() {
        return (this.bitField0_ & 4) != 0;
    }

    public com.google.firebase.perf.f.a d() {
        com.google.firebase.perf.f.a aVar = this.androidAppInfo_;
        return aVar == null ? com.google.firebase.perf.f.a.d() : aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.google.firebase.perf.f.a aVar) {
        aVar.getClass();
        this.androidAppInfo_ = aVar;
        this.bitField0_ |= 4;
    }

    public boolean e() {
        return (this.bitField0_ & 8) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(g gVar) {
        this.applicationProcessState_ = gVar.a();
        this.bitField0_ |= 8;
    }

    private al<String, String> i() {
        if (!this.customAttributes_.d()) {
            this.customAttributes_ = this.customAttributes_.b();
        }
        return this.customAttributes_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> j() {
        return i();
    }

    public static a f() {
        return DEFAULT_INSTANCE.E();
    }

    public static final class a extends y.a<e, a> implements f {
        /* synthetic */ a(AnonymousClass1 anonymousClass1) {
            this();
        }

        private a() {
            super(e.DEFAULT_INSTANCE);
        }

        public a a(String str) {
            j();
            ((e) this.f9121a).a(str);
            return this;
        }

        public boolean a() {
            return ((e) this.f9121a).b();
        }

        public a b(String str) {
            j();
            ((e) this.f9121a).b(str);
            return this;
        }

        public a a(a.C0231a c0231a) {
            j();
            ((e) this.f9121a).a(c0231a.q());
            return this;
        }

        public a a(g gVar) {
            j();
            ((e) this.f9121a).a(gVar);
            return this;
        }

        public a a(Map<String, String> map) {
            j();
            ((e) this.f9121a).j().putAll(map);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.perf.f.e$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10450a;

        static {
            int[] iArr = new int[y.g.values().length];
            f10450a = iArr;
            try {
                iArr[y.g.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10450a[y.g.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10450a[y.g.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10450a[y.g.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10450a[y.g.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10450a[y.g.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10450a[y.g.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    @Override // com.google.b.y
    protected final Object a(y.g gVar, Object obj, Object obj2) {
        AnonymousClass1 anonymousClass1 = null;
        switch (AnonymousClass1.f10450a[gVar.ordinal()]) {
            case 1:
                return new e();
            case 2:
                return new a(anonymousClass1);
            case 3:
                return a(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0006\u0005\u0001\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0005ဌ\u0003\u00062", new Object[]{"bitField0_", "googleAppId_", "appInstanceId_", "androidAppInfo_", "applicationProcessState_", g.b(), "customAttributes_", b.f10451a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                ba<e> bVar = PARSER;
                if (bVar == null) {
                    synchronized (e.class) {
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
        e eVar = new e();
        DEFAULT_INSTANCE = eVar;
        y.a((Class<e>) e.class, eVar);
    }

    public static e g() {
        return DEFAULT_INSTANCE;
    }
}
