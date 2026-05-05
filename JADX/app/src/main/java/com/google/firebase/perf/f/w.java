package com.google.firebase.perf.f;

import com.google.b.aa;
import com.google.b.ba;
import com.google.b.y;

/* JADX INFO: loaded from: classes2.dex */
public final class w extends y<w, a> implements x {
    private static final w DEFAULT_INSTANCE;
    public static final int DISPATCH_DESTINATION_FIELD_NUMBER = 1;
    private static volatile ba<w> PARSER;
    private int bitField0_;
    private int dispatchDestination_;

    private w() {
    }

    public enum b implements aa.c {
        SOURCE_UNKNOWN(0),
        FL_LEGACY_V1(1);


        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final aa.d<b> f10485c = new aa.d<b>() { // from class: com.google.firebase.perf.f.w.b.1
            @Override // com.google.b.aa.d
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b b(int i) {
                return b.a(i);
            }
        };

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f10486d;

        @Override // com.google.b.aa.c
        public final int a() {
            return this.f10486d;
        }

        public static b a(int i) {
            if (i == 0) {
                return SOURCE_UNKNOWN;
            }
            if (i != 1) {
                return null;
            }
            return FL_LEGACY_V1;
        }

        public static aa.e b() {
            return a.f10487a;
        }

        private static final class a implements aa.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final aa.e f10487a = new a();

            private a() {
            }

            @Override // com.google.b.aa.e
            public boolean a(int i) {
                return b.a(i) != null;
            }
        }

        b(int i) {
            this.f10486d = i;
        }
    }

    public static final class a extends y.a<w, a> implements x {
        /* synthetic */ a(AnonymousClass1 anonymousClass1) {
            this();
        }

        private a() {
            super(w.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.perf.f.w$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10482a;

        static {
            int[] iArr = new int[y.g.values().length];
            f10482a = iArr;
            try {
                iArr[y.g.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10482a[y.g.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10482a[y.g.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10482a[y.g.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10482a[y.g.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10482a[y.g.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10482a[y.g.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    @Override // com.google.b.y
    protected final Object a(y.g gVar, Object obj, Object obj2) {
        AnonymousClass1 anonymousClass1 = null;
        switch (AnonymousClass1.f10482a[gVar.ordinal()]) {
            case 1:
                return new w();
            case 2:
                return new a(anonymousClass1);
            case 3:
                return a(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဌ\u0000", new Object[]{"bitField0_", "dispatchDestination_", b.b()});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                ba<w> bVar = PARSER;
                if (bVar == null) {
                    synchronized (w.class) {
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
        w wVar = new w();
        DEFAULT_INSTANCE = wVar;
        y.a((Class<w>) w.class, wVar);
    }
}
