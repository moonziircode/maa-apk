package com.google.android.libraries.places.internal;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzi' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public class zzuf {
    public static final zzuf zza;
    public static final zzuf zzb;
    public static final zzuf zzc;
    public static final zzuf zzd;
    public static final zzuf zze;
    public static final zzuf zzf;
    public static final zzuf zzg;
    public static final zzuf zzh;
    public static final zzuf zzi;
    public static final zzuf zzj;
    public static final zzuf zzk;
    public static final zzuf zzl;
    public static final zzuf zzm;
    public static final zzuf zzn;
    public static final zzuf zzo;
    public static final zzuf zzp;
    public static final zzuf zzq;
    public static final zzuf zzr;
    private static final /* synthetic */ zzuf[] zzu;
    private final zzum zzs;
    private final int zzt;

    public static zzuf[] values() {
        return (zzuf[]) zzu.clone();
    }

    private zzuf(String str, int i, zzum zzumVar, int i2) {
        this.zzs = zzumVar;
        this.zzt = i2;
    }

    public final zzum zza() {
        return this.zzs;
    }

    public final int zzb() {
        return this.zzt;
    }

    /* synthetic */ zzuf(String str, int i, zzum zzumVar, int i2, zzug zzugVar) {
        this(str, i, zzumVar, i2);
    }

    static {
        zzuf zzufVar = new zzuf("DOUBLE", 0, zzum.DOUBLE, 1);
        zza = zzufVar;
        zzuf zzufVar2 = new zzuf("FLOAT", 1, zzum.FLOAT, 5);
        zzb = zzufVar2;
        final int i = 2;
        zzuf zzufVar3 = new zzuf("INT64", 2, zzum.LONG, 0);
        zzc = zzufVar3;
        final int i2 = 3;
        zzuf zzufVar4 = new zzuf("UINT64", 3, zzum.LONG, 0);
        zzd = zzufVar4;
        zzuf zzufVar5 = new zzuf("INT32", 4, zzum.INT, 0);
        zze = zzufVar5;
        zzuf zzufVar6 = new zzuf("FIXED64", 5, zzum.LONG, 1);
        zzf = zzufVar6;
        zzuf zzufVar7 = new zzuf("FIXED32", 6, zzum.INT, 5);
        zzg = zzufVar7;
        zzuf zzufVar8 = new zzuf("BOOL", 7, zzum.BOOLEAN, 0);
        zzh = zzufVar8;
        final zzum zzumVar = zzum.STRING;
        final String str = "STRING";
        final int i3 = 8;
        zzuf zzufVar9 = new zzuf(str, i3, zzumVar, i) { // from class: com.google.android.libraries.places.internal.zzui
            {
                int i4 = 8;
                int i5 = 2;
                zzug zzugVar = null;
            }
        };
        zzi = zzufVar9;
        final zzum zzumVar2 = zzum.MESSAGE;
        final String str2 = "GROUP";
        final int i4 = 9;
        zzuf zzufVar10 = new zzuf(str2, i4, zzumVar2, i2) { // from class: com.google.android.libraries.places.internal.zzuh
            {
                int i5 = 9;
                int i6 = 3;
                zzug zzugVar = null;
            }
        };
        zzj = zzufVar10;
        final zzum zzumVar3 = zzum.MESSAGE;
        final String str3 = "MESSAGE";
        final int i5 = 10;
        zzuf zzufVar11 = new zzuf(str3, i5, zzumVar3, i) { // from class: com.google.android.libraries.places.internal.zzuk
            {
                int i6 = 10;
                int i7 = 2;
                zzug zzugVar = null;
            }
        };
        zzk = zzufVar11;
        final zzum zzumVar4 = zzum.BYTE_STRING;
        final String str4 = "BYTES";
        final int i6 = 11;
        zzuf zzufVar12 = new zzuf(str4, i6, zzumVar4, i) { // from class: com.google.android.libraries.places.internal.zzuj
            {
                int i7 = 11;
                int i8 = 2;
                zzug zzugVar = null;
            }
        };
        zzl = zzufVar12;
        zzuf zzufVar13 = new zzuf("UINT32", 12, zzum.INT, 0);
        zzm = zzufVar13;
        zzuf zzufVar14 = new zzuf("ENUM", 13, zzum.ENUM, 0);
        zzn = zzufVar14;
        zzuf zzufVar15 = new zzuf("SFIXED32", 14, zzum.INT, 5);
        zzo = zzufVar15;
        zzuf zzufVar16 = new zzuf("SFIXED64", 15, zzum.LONG, 1);
        zzp = zzufVar16;
        zzuf zzufVar17 = new zzuf("SINT32", 16, zzum.INT, 0);
        zzq = zzufVar17;
        zzuf zzufVar18 = new zzuf("SINT64", 17, zzum.LONG, 0);
        zzr = zzufVar18;
        zzu = new zzuf[]{zzufVar, zzufVar2, zzufVar3, zzufVar4, zzufVar5, zzufVar6, zzufVar7, zzufVar8, zzufVar9, zzufVar10, zzufVar11, zzufVar12, zzufVar13, zzufVar14, zzufVar15, zzufVar16, zzufVar17, zzufVar18};
    }
}
