package com.google.b;

import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class bv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f9026a = a(1, 3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f9027b = a(1, 4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f9028c = a(2, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f9029d = a(3, 2);

    public static int a(int i) {
        return i & 7;
    }

    static int a(int i, int i2) {
        return (i << 3) | i2;
    }

    public static int b(int i) {
        return i >>> 3;
    }

    public enum b {
        INT(0),
        LONG(0L),
        FLOAT(Float.valueOf(0.0f)),
        DOUBLE(Double.valueOf(0.0d)),
        BOOLEAN(false),
        STRING(BuildConfig.FLAVOR),
        BYTE_STRING(h.f9053a),
        ENUM(null),
        MESSAGE(null);

        private final Object j;

        b(Object obj) {
            this.j = obj;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'i' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f9031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f9032b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f9033c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f9034d;
        public static final a e;
        public static final a f;
        public static final a g;
        public static final a h;
        public static final a i;
        public static final a j;
        public static final a k;
        public static final a l;
        public static final a m;
        public static final a n;
        public static final a o;
        public static final a p;
        public static final a q;
        public static final a r;
        private static final /* synthetic */ a[] u;
        private final b s;
        private final int t;

        /* synthetic */ a(String str, int i2, b bVar, int i3, AnonymousClass1 anonymousClass1) {
            this(str, i2, bVar, i3);
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) u.clone();
        }

        static {
            a aVar = new a("DOUBLE", 0, b.DOUBLE, 1);
            f9031a = aVar;
            a aVar2 = new a("FLOAT", 1, b.FLOAT, 5);
            f9032b = aVar2;
            int i2 = 2;
            a aVar3 = new a("INT64", 2, b.LONG, 0);
            f9033c = aVar3;
            a aVar4 = new a("UINT64", 3, b.LONG, 0);
            f9034d = aVar4;
            a aVar5 = new a("INT32", 4, b.INT, 0);
            e = aVar5;
            a aVar6 = new a("FIXED64", 5, b.LONG, 1);
            f = aVar6;
            a aVar7 = new a("FIXED32", 6, b.INT, 5);
            g = aVar7;
            a aVar8 = new a("BOOL", 7, b.BOOLEAN, 0);
            h = aVar8;
            a aVar9 = new a("STRING", 8, b.STRING, i2) { // from class: com.google.b.bv.a.1
                {
                    AnonymousClass1 anonymousClass1 = null;
                }
            };
            i = aVar9;
            a aVar10 = new a("GROUP", 9, b.MESSAGE, 3) { // from class: com.google.b.bv.a.2
                {
                    AnonymousClass1 anonymousClass1 = null;
                }
            };
            j = aVar10;
            a aVar11 = new a("MESSAGE", 10, b.MESSAGE, i2) { // from class: com.google.b.bv.a.3
                {
                    AnonymousClass1 anonymousClass1 = null;
                }
            };
            k = aVar11;
            a aVar12 = new a("BYTES", 11, b.BYTE_STRING, i2) { // from class: com.google.b.bv.a.4
                {
                    AnonymousClass1 anonymousClass1 = null;
                }
            };
            l = aVar12;
            a aVar13 = new a("UINT32", 12, b.INT, 0);
            m = aVar13;
            a aVar14 = new a("ENUM", 13, b.ENUM, 0);
            n = aVar14;
            a aVar15 = new a("SFIXED32", 14, b.INT, 5);
            o = aVar15;
            a aVar16 = new a("SFIXED64", 15, b.LONG, 1);
            p = aVar16;
            a aVar17 = new a("SINT32", 16, b.INT, 0);
            q = aVar17;
            a aVar18 = new a("SINT64", 17, b.LONG, 0);
            r = aVar18;
            u = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11, aVar12, aVar13, aVar14, aVar15, aVar16, aVar17, aVar18};
        }

        private a(String str, int i2, b bVar, int i3) {
            this.s = bVar;
            this.t = i3;
        }

        public b a() {
            return this.s;
        }

        public int b() {
            return this.t;
        }
    }

    /* JADX INFO: renamed from: com.google.b.bv$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9030a;

        static {
            int[] iArr = new int[a.values().length];
            f9030a = iArr;
            try {
                iArr[a.f9031a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9030a[a.f9032b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9030a[a.f9033c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9030a[a.f9034d.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9030a[a.e.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9030a[a.f.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9030a[a.g.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f9030a[a.h.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f9030a[a.l.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f9030a[a.m.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f9030a[a.o.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f9030a[a.p.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f9030a[a.q.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f9030a[a.r.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f9030a[a.i.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f9030a[a.j.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f9030a[a.k.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f9030a[a.n.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }
}
