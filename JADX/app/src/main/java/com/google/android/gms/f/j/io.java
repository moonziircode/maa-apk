package com.google.android.gms.f.j;

/* JADX INFO: loaded from: classes.dex */
public enum io {
    DOUBLE(0, 1, ji.DOUBLE),
    FLOAT(1, 1, ji.FLOAT),
    INT64(2, 1, ji.LONG),
    UINT64(3, 1, ji.LONG),
    INT32(4, 1, ji.INT),
    FIXED64(5, 1, ji.LONG),
    FIXED32(6, 1, ji.INT),
    BOOL(7, 1, ji.BOOLEAN),
    STRING(8, 1, ji.STRING),
    MESSAGE(9, 1, ji.MESSAGE),
    BYTES(10, 1, ji.BYTE_STRING),
    UINT32(11, 1, ji.INT),
    ENUM(12, 1, ji.ENUM),
    SFIXED32(13, 1, ji.INT),
    SFIXED64(14, 1, ji.LONG),
    SINT32(15, 1, ji.INT),
    SINT64(16, 1, ji.LONG),
    GROUP(17, 1, ji.MESSAGE),
    DOUBLE_LIST(18, 2, ji.DOUBLE),
    FLOAT_LIST(19, 2, ji.FLOAT),
    INT64_LIST(20, 2, ji.LONG),
    UINT64_LIST(21, 2, ji.LONG),
    INT32_LIST(22, 2, ji.INT),
    FIXED64_LIST(23, 2, ji.LONG),
    FIXED32_LIST(24, 2, ji.INT),
    BOOL_LIST(25, 2, ji.BOOLEAN),
    STRING_LIST(26, 2, ji.STRING),
    MESSAGE_LIST(27, 2, ji.MESSAGE),
    BYTES_LIST(28, 2, ji.BYTE_STRING),
    UINT32_LIST(29, 2, ji.INT),
    ENUM_LIST(30, 2, ji.ENUM),
    SFIXED32_LIST(31, 2, ji.INT),
    SFIXED64_LIST(32, 2, ji.LONG),
    SINT32_LIST(33, 2, ji.INT),
    SINT64_LIST(34, 2, ji.LONG),
    DOUBLE_LIST_PACKED(35, 3, ji.DOUBLE),
    FLOAT_LIST_PACKED(36, 3, ji.FLOAT),
    INT64_LIST_PACKED(37, 3, ji.LONG),
    UINT64_LIST_PACKED(38, 3, ji.LONG),
    INT32_LIST_PACKED(39, 3, ji.INT),
    FIXED64_LIST_PACKED(40, 3, ji.LONG),
    FIXED32_LIST_PACKED(41, 3, ji.INT),
    BOOL_LIST_PACKED(42, 3, ji.BOOLEAN),
    UINT32_LIST_PACKED(43, 3, ji.INT),
    ENUM_LIST_PACKED(44, 3, ji.ENUM),
    SFIXED32_LIST_PACKED(45, 3, ji.INT),
    SFIXED64_LIST_PACKED(46, 3, ji.LONG),
    SINT32_LIST_PACKED(47, 3, ji.INT),
    SINT64_LIST_PACKED(48, 3, ji.LONG),
    GROUP_LIST(49, 2, ji.MESSAGE),
    MAP(50, 4, ji.VOID);

    private static final io[] Z;
    private final ji ab;
    private final int ac;
    private final Class<?> ad;

    static {
        io[] ioVarArrValues = values();
        Z = new io[ioVarArrValues.length];
        for (io ioVar : ioVarArrValues) {
            Z[ioVar.ac] = ioVar;
        }
    }

    io(int i, int i2, ji jiVar) {
        this.ac = i;
        this.ab = jiVar;
        ji jiVar2 = ji.VOID;
        int i3 = i2 - 1;
        if (i3 == 1 || i3 == 3) {
            this.ad = jiVar.a();
        } else {
            this.ad = null;
        }
        if (i2 == 1) {
            jiVar.ordinal();
        }
    }

    public final int a() {
        return this.ac;
    }
}
