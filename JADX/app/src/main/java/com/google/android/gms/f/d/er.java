package com.google.android.gms.f.d;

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
/* JADX INFO: loaded from: classes.dex */
public class er {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final er f5558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final er f5559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final er f5560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final er f5561d;
    public static final er e;
    public static final er f;
    public static final er g;
    public static final er h;
    public static final er i;
    public static final er j;
    public static final er k;
    public static final er l;
    public static final er m;
    public static final er n;
    public static final er o;
    public static final er p;
    public static final er q;
    public static final er r;
    private static final /* synthetic */ er[] u;
    private final ew s;
    private final int t;

    static {
        er erVar = new er("DOUBLE", 0, ew.DOUBLE, 1);
        f5558a = erVar;
        er erVar2 = new er("FLOAT", 1, ew.FLOAT, 5);
        f5559b = erVar2;
        final int i2 = 2;
        er erVar3 = new er("INT64", 2, ew.LONG, 0);
        f5560c = erVar3;
        final int i3 = 3;
        er erVar4 = new er("UINT64", 3, ew.LONG, 0);
        f5561d = erVar4;
        er erVar5 = new er("INT32", 4, ew.INT, 0);
        e = erVar5;
        er erVar6 = new er("FIXED64", 5, ew.LONG, 1);
        f = erVar6;
        er erVar7 = new er("FIXED32", 6, ew.INT, 5);
        g = erVar7;
        er erVar8 = new er("BOOL", 7, ew.BOOLEAN, 0);
        h = erVar8;
        final ew ewVar = ew.STRING;
        final String str = "STRING";
        final int i4 = 8;
        er erVar9 = new er(str, i4, ewVar, i2) { // from class: com.google.android.gms.f.d.es
            {
                int i5 = 8;
                int i6 = 2;
                eq eqVar = null;
            }
        };
        i = erVar9;
        final ew ewVar2 = ew.MESSAGE;
        final String str2 = "GROUP";
        final int i5 = 9;
        er erVar10 = new er(str2, i5, ewVar2, i3) { // from class: com.google.android.gms.f.d.et
            {
                int i6 = 9;
                int i7 = 3;
                eq eqVar = null;
            }
        };
        j = erVar10;
        final ew ewVar3 = ew.MESSAGE;
        final String str3 = "MESSAGE";
        final int i6 = 10;
        er erVar11 = new er(str3, i6, ewVar3, i2) { // from class: com.google.android.gms.f.d.eu
            {
                int i7 = 10;
                int i8 = 2;
                eq eqVar = null;
            }
        };
        k = erVar11;
        final ew ewVar4 = ew.BYTE_STRING;
        final String str4 = "BYTES";
        final int i7 = 11;
        er erVar12 = new er(str4, i7, ewVar4, i2) { // from class: com.google.android.gms.f.d.ev
            {
                int i8 = 11;
                int i9 = 2;
                eq eqVar = null;
            }
        };
        l = erVar12;
        er erVar13 = new er("UINT32", 12, ew.INT, 0);
        m = erVar13;
        er erVar14 = new er("ENUM", 13, ew.ENUM, 0);
        n = erVar14;
        er erVar15 = new er("SFIXED32", 14, ew.INT, 5);
        o = erVar15;
        er erVar16 = new er("SFIXED64", 15, ew.LONG, 1);
        p = erVar16;
        er erVar17 = new er("SINT32", 16, ew.INT, 0);
        q = erVar17;
        er erVar18 = new er("SINT64", 17, ew.LONG, 0);
        r = erVar18;
        u = new er[]{erVar, erVar2, erVar3, erVar4, erVar5, erVar6, erVar7, erVar8, erVar9, erVar10, erVar11, erVar12, erVar13, erVar14, erVar15, erVar16, erVar17, erVar18};
    }

    private er(String str, int i2, ew ewVar, int i3) {
        this.s = ewVar;
        this.t = i3;
    }

    /* synthetic */ er(String str, int i2, ew ewVar, int i3, eq eqVar) {
        this(str, i2, ewVar, i3);
    }

    public static er[] values() {
        return (er[]) u.clone();
    }

    public final ew a() {
        return this.s;
    }

    public final int b() {
        return this.t;
    }
}
