package com.google.firebase.perf.f;

import com.google.b.ba;
import com.google.b.y;
import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends y<a, C0231a> implements b {
    private static final a DEFAULT_INSTANCE;
    public static final int PACKAGE_NAME_FIELD_NUMBER = 1;
    private static volatile ba<a> PARSER = null;
    public static final int SDK_VERSION_FIELD_NUMBER = 2;
    public static final int VERSION_NAME_FIELD_NUMBER = 3;
    private int bitField0_;
    private String packageName_ = BuildConfig.FLAVOR;
    private String sdkVersion_ = BuildConfig.FLAVOR;
    private String versionName_ = BuildConfig.FLAVOR;

    private a() {
    }

    public boolean a() {
        return (this.bitField0_ & 1) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.packageName_ = str;
    }

    public boolean b() {
        return (this.bitField0_ & 2) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        str.getClass();
        this.bitField0_ |= 2;
        this.sdkVersion_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        str.getClass();
        this.bitField0_ |= 4;
        this.versionName_ = str;
    }

    public static C0231a c() {
        return DEFAULT_INSTANCE.E();
    }

    /* JADX INFO: renamed from: com.google.firebase.perf.f.a$a, reason: collision with other inner class name */
    public static final class C0231a extends y.a<a, C0231a> implements b {
        /* synthetic */ C0231a(AnonymousClass1 anonymousClass1) {
            this();
        }

        private C0231a() {
            super(a.DEFAULT_INSTANCE);
        }

        public C0231a a(String str) {
            j();
            ((a) this.f9121a).a(str);
            return this;
        }

        public C0231a b(String str) {
            j();
            ((a) this.f9121a).b(str);
            return this;
        }

        public C0231a c(String str) {
            j();
            ((a) this.f9121a).c(str);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.perf.f.a$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10448a;

        static {
            int[] iArr = new int[y.g.values().length];
            f10448a = iArr;
            try {
                iArr[y.g.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10448a[y.g.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10448a[y.g.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10448a[y.g.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10448a[y.g.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10448a[y.g.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10448a[y.g.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    @Override // com.google.b.y
    protected final Object a(y.g gVar, Object obj, Object obj2) {
        AnonymousClass1 anonymousClass1 = null;
        switch (AnonymousClass1.f10448a[gVar.ordinal()]) {
            case 1:
                return new a();
            case 2:
                return new C0231a(anonymousClass1);
            case 3:
                return a(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002", new Object[]{"bitField0_", "packageName_", "sdkVersion_", "versionName_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                ba<a> bVar = PARSER;
                if (bVar == null) {
                    synchronized (a.class) {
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
        a aVar = new a();
        DEFAULT_INSTANCE = aVar;
        y.a((Class<a>) a.class, aVar);
    }

    public static a d() {
        return DEFAULT_INSTANCE;
    }
}
