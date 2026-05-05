package com.google.firebase.perf.f;

import com.google.b.aa;
import com.google.b.ba;
import com.google.b.y;
import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends y<r, a> implements s {
    private static final r DEFAULT_INSTANCE;
    private static volatile ba<r> PARSER = null;
    public static final int SESSION_ID_FIELD_NUMBER = 1;
    public static final int SESSION_VERBOSITY_FIELD_NUMBER = 2;
    private static final aa.h.a<Integer, t> sessionVerbosity_converter_ = new aa.h.a<Integer, t>() { // from class: com.google.firebase.perf.f.r.1
        @Override // com.google.b.aa.h.a
        public t a(Integer num) {
            t tVarA = t.a(num.intValue());
            return tVarA == null ? t.SESSION_VERBOSITY_NONE : tVarA;
        }
    };
    private int bitField0_;
    private String sessionId_ = BuildConfig.FLAVOR;
    private aa.g sessionVerbosity_ = J();

    private r() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.sessionId_ = str;
    }

    static {
        r rVar = new r();
        DEFAULT_INSTANCE = rVar;
        y.a((Class<r>) r.class, rVar);
    }

    public int a() {
        return this.sessionVerbosity_.size();
    }

    public t a(int i) {
        return sessionVerbosity_converter_.a(Integer.valueOf(this.sessionVerbosity_.c(i)));
    }

    private void d() {
        aa.g gVar = this.sessionVerbosity_;
        if (gVar.a()) {
            return;
        }
        this.sessionVerbosity_ = y.a(gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(t tVar) {
        tVar.getClass();
        d();
        this.sessionVerbosity_.d(tVar.a());
    }

    public static a b() {
        return DEFAULT_INSTANCE.E();
    }

    public static final class a extends y.a<r, a> implements s {
        private a() {
            super(r.DEFAULT_INSTANCE);
        }

        public a a(String str) {
            j();
            ((r) this.f9121a).a(str);
            return this;
        }

        public a a(t tVar) {
            j();
            ((r) this.f9121a).a(tVar);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.perf.f.r$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10473a;

        static {
            int[] iArr = new int[y.g.values().length];
            f10473a = iArr;
            try {
                iArr[y.g.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10473a[y.g.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10473a[y.g.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10473a[y.g.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10473a[y.g.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10473a[y.g.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10473a[y.g.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    @Override // com.google.b.y
    protected final Object a(y.g gVar, Object obj, Object obj2) {
        switch (AnonymousClass2.f10473a[gVar.ordinal()]) {
            case 1:
                return new r();
            case 2:
                return new a();
            case 3:
                return a(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001e", new Object[]{"bitField0_", "sessionId_", "sessionVerbosity_", t.b()});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                ba<r> bVar = PARSER;
                if (bVar == null) {
                    synchronized (r.class) {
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
}
