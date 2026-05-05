package com.google.b;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes.dex */
public enum v {
    DOUBLE(0, a.SCALAR, ac.DOUBLE),
    FLOAT(1, a.SCALAR, ac.FLOAT),
    INT64(2, a.SCALAR, ac.LONG),
    UINT64(3, a.SCALAR, ac.LONG),
    INT32(4, a.SCALAR, ac.INT),
    FIXED64(5, a.SCALAR, ac.LONG),
    FIXED32(6, a.SCALAR, ac.INT),
    BOOL(7, a.SCALAR, ac.BOOLEAN),
    STRING(8, a.SCALAR, ac.STRING),
    MESSAGE(9, a.SCALAR, ac.MESSAGE),
    BYTES(10, a.SCALAR, ac.BYTE_STRING),
    UINT32(11, a.SCALAR, ac.INT),
    ENUM(12, a.SCALAR, ac.ENUM),
    SFIXED32(13, a.SCALAR, ac.INT),
    SFIXED64(14, a.SCALAR, ac.LONG),
    SINT32(15, a.SCALAR, ac.INT),
    SINT64(16, a.SCALAR, ac.LONG),
    GROUP(17, a.SCALAR, ac.MESSAGE),
    DOUBLE_LIST(18, a.VECTOR, ac.DOUBLE),
    FLOAT_LIST(19, a.VECTOR, ac.FLOAT),
    INT64_LIST(20, a.VECTOR, ac.LONG),
    UINT64_LIST(21, a.VECTOR, ac.LONG),
    INT32_LIST(22, a.VECTOR, ac.INT),
    FIXED64_LIST(23, a.VECTOR, ac.LONG),
    FIXED32_LIST(24, a.VECTOR, ac.INT),
    BOOL_LIST(25, a.VECTOR, ac.BOOLEAN),
    STRING_LIST(26, a.VECTOR, ac.STRING),
    MESSAGE_LIST(27, a.VECTOR, ac.MESSAGE),
    BYTES_LIST(28, a.VECTOR, ac.BYTE_STRING),
    UINT32_LIST(29, a.VECTOR, ac.INT),
    ENUM_LIST(30, a.VECTOR, ac.ENUM),
    SFIXED32_LIST(31, a.VECTOR, ac.INT),
    SFIXED64_LIST(32, a.VECTOR, ac.LONG),
    SINT32_LIST(33, a.VECTOR, ac.INT),
    SINT64_LIST(34, a.VECTOR, ac.LONG),
    DOUBLE_LIST_PACKED(35, a.PACKED_VECTOR, ac.DOUBLE),
    FLOAT_LIST_PACKED(36, a.PACKED_VECTOR, ac.FLOAT),
    INT64_LIST_PACKED(37, a.PACKED_VECTOR, ac.LONG),
    UINT64_LIST_PACKED(38, a.PACKED_VECTOR, ac.LONG),
    INT32_LIST_PACKED(39, a.PACKED_VECTOR, ac.INT),
    FIXED64_LIST_PACKED(40, a.PACKED_VECTOR, ac.LONG),
    FIXED32_LIST_PACKED(41, a.PACKED_VECTOR, ac.INT),
    BOOL_LIST_PACKED(42, a.PACKED_VECTOR, ac.BOOLEAN),
    UINT32_LIST_PACKED(43, a.PACKED_VECTOR, ac.INT),
    ENUM_LIST_PACKED(44, a.PACKED_VECTOR, ac.ENUM),
    SFIXED32_LIST_PACKED(45, a.PACKED_VECTOR, ac.INT),
    SFIXED64_LIST_PACKED(46, a.PACKED_VECTOR, ac.LONG),
    SINT32_LIST_PACKED(47, a.PACKED_VECTOR, ac.INT),
    SINT64_LIST_PACKED(48, a.PACKED_VECTOR, ac.LONG),
    GROUP_LIST(49, a.VECTOR, ac.MESSAGE),
    MAP(50, a.MAP, ac.VOID);

    private static final v[] ae;
    private static final Type[] af = new Type[0];
    private final ac Z;
    private final int aa;
    private final a ab;
    private final Class<?> ac;
    private final boolean ad;

    static {
        v[] vVarArrValues = values();
        ae = new v[vVarArrValues.length];
        for (v vVar : vVarArrValues) {
            ae[vVar.aa] = vVar;
        }
    }

    v(int i, a aVar, ac acVar) {
        int i2;
        this.aa = i;
        this.ab = aVar;
        this.Z = acVar;
        int i3 = AnonymousClass1.f9111a[aVar.ordinal()];
        if (i3 == 1 || i3 == 2) {
            this.ac = acVar.a();
        } else {
            this.ac = null;
        }
        this.ad = (aVar != a.SCALAR || (i2 = AnonymousClass1.f9112b[acVar.ordinal()]) == 1 || i2 == 2 || i2 == 3) ? false : true;
    }

    /* JADX INFO: renamed from: com.google.b.v$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9111a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f9112b;

        static {
            int[] iArr = new int[ac.values().length];
            f9112b = iArr;
            try {
                iArr[ac.BYTE_STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9112b[ac.MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9112b[ac.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[a.values().length];
            f9111a = iArr2;
            try {
                iArr2[a.MAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9111a[a.VECTOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9111a[a.SCALAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public int a() {
        return this.aa;
    }

    public boolean b() {
        return this.ab.a();
    }

    public boolean c() {
        return this.ab == a.MAP;
    }

    enum a {
        SCALAR(false),
        VECTOR(true),
        PACKED_VECTOR(true),
        MAP(false);

        private final boolean e;

        a(boolean z) {
            this.e = z;
        }

        public boolean a() {
            return this.e;
        }
    }
}
