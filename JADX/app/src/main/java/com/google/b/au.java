package com.google.b;

import com.google.b.aa;
import com.google.b.ak;
import com.google.b.bv;
import com.google.b.bw;
import com.google.b.h;
import com.karumi.dexter.R;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.sqlcipher.database.SQLiteDatabase;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
final class au<T> implements bi<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f8956a = new int[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Unsafe f8957b = bt.c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int[] f8958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object[] f8959d;
    private final int e;
    private final int f;
    private final ar g;
    private final boolean h;
    private final boolean i;
    private final boolean j;
    private final boolean k;
    private final int[] l;
    private final int m;
    private final int n;
    private final aw o;
    private final ah p;
    private final bp<?, ?> q;
    private final q<?> r;
    private final am s;

    private static int g(int i) {
        return (i & 267386880) >>> 20;
    }

    private static boolean h(int i) {
        return (i & SQLiteDatabase.CREATE_IF_NECESSARY) != 0;
    }

    private static boolean i(int i) {
        return (i & 536870912) != 0;
    }

    private static long j(int i) {
        return i & 1048575;
    }

    private au(int[] iArr, Object[] objArr, int i, int i2, ar arVar, boolean z, boolean z2, int[] iArr2, int i3, int i4, aw awVar, ah ahVar, bp<?, ?> bpVar, q<?> qVar, am amVar) {
        this.f8958c = iArr;
        this.f8959d = objArr;
        this.e = i;
        this.f = i2;
        this.i = arVar instanceof y;
        this.j = z;
        this.h = qVar != null && qVar.a(arVar);
        this.k = z2;
        this.l = iArr2;
        this.m = i3;
        this.n = i4;
        this.o = awVar;
        this.p = ahVar;
        this.q = bpVar;
        this.r = qVar;
        this.g = arVar;
        this.s = amVar;
    }

    static <T> au<T> a(Class<T> cls, ap apVar, aw awVar, ah ahVar, bp<?, ?> bpVar, q<?> qVar, am amVar) {
        if (apVar instanceof bg) {
            return a((bg) apVar, awVar, ahVar, bpVar, qVar, amVar);
        }
        return a((bm) apVar, awVar, ahVar, bpVar, qVar, amVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x036e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static <T> com.google.b.au<T> a(com.google.b.bg r34, com.google.b.aw r35, com.google.b.ah r36, com.google.b.bp<?, ?> r37, com.google.b.q<?> r38, com.google.b.am r39) {
        /*
            Method dump skipped, instruction units count: 999
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.b.au.a(com.google.b.bg, com.google.b.aw, com.google.b.ah, com.google.b.bp, com.google.b.q, com.google.b.am):com.google.b.au");
    }

    private static Field a(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    static <T> au<T> a(bm bmVar, aw awVar, ah ahVar, bp<?, ?> bpVar, q<?> qVar, am amVar) {
        int iA;
        int iA2;
        int i;
        boolean z = bmVar.a() == bc.PROTO3;
        t[] tVarArrE = bmVar.e();
        if (tVarArrE.length == 0) {
            iA = 0;
            iA2 = 0;
        } else {
            iA = tVarArrE[0].a();
            iA2 = tVarArrE[tVarArrE.length - 1].a();
        }
        int length = tVarArrE.length;
        int[] iArr = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        int i2 = 0;
        int i3 = 0;
        for (t tVar : tVarArrE) {
            if (tVar.c() == v.MAP) {
                i2++;
            } else if (tVar.c().a() >= 18 && tVar.c().a() <= 49) {
                i3++;
            }
        }
        int[] iArr2 = i2 > 0 ? new int[i2] : null;
        int[] iArr3 = i3 > 0 ? new int[i3] : null;
        int[] iArrD = bmVar.d();
        if (iArrD == null) {
            iArrD = f8956a;
        }
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i4 < tVarArrE.length) {
            t tVar2 = tVarArrE[i4];
            int iA3 = tVar2.a();
            a(tVar2, iArr, i5, objArr);
            if (i6 < iArrD.length && iArrD[i6] == iA3) {
                iArrD[i6] = i5;
                i6++;
            }
            if (tVar2.c() == v.MAP) {
                iArr2[i7] = i5;
                i7++;
            } else {
                if (tVar2.c().a() >= 18 && tVar2.c().a() <= 49) {
                    i = i5;
                    iArr3[i8] = (int) bt.a(tVar2.b());
                    i8++;
                }
                i4++;
                i5 = i + 3;
            }
            i = i5;
            i4++;
            i5 = i + 3;
        }
        if (iArr2 == null) {
            iArr2 = f8956a;
        }
        if (iArr3 == null) {
            iArr3 = f8956a;
        }
        int[] iArr4 = new int[iArrD.length + iArr2.length + iArr3.length];
        System.arraycopy(iArrD, 0, iArr4, 0, iArrD.length);
        System.arraycopy(iArr2, 0, iArr4, iArrD.length, iArr2.length);
        System.arraycopy(iArr3, 0, iArr4, iArrD.length + iArr2.length, iArr3.length);
        return new au<>(iArr, objArr, iA, iA2, bmVar.c(), z, true, iArr4, iArrD.length, iArrD.length + iArr2.length, awVar, ahVar, bpVar, qVar, amVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(com.google.b.t r8, int[] r9, int r10, java.lang.Object[] r11) {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.b.au.a(com.google.b.t, int[], int, java.lang.Object[]):void");
    }

    @Override // com.google.b.bi
    public T a() {
        return (T) this.o.a(this.g);
    }

    @Override // com.google.b.bi
    public boolean a(T t, T t2) {
        int length = this.f8958c.length;
        for (int i = 0; i < length; i += 3) {
            if (!a(t, t2, i)) {
                return false;
            }
        }
        if (!this.q.b(t).equals(this.q.b(t2))) {
            return false;
        }
        if (this.h) {
            return this.r.a(t).equals(this.r.a(t2));
        }
        return true;
    }

    private boolean a(T t, T t2, int i) {
        int iE = e(i);
        long j = j(iE);
        switch (g(iE)) {
            case 0:
                return e(t, t2, i) && Double.doubleToLongBits(bt.e(t, j)) == Double.doubleToLongBits(bt.e(t2, j));
            case 1:
                return e(t, t2, i) && Float.floatToIntBits(bt.d(t, j)) == Float.floatToIntBits(bt.d(t2, j));
            case 2:
                return e(t, t2, i) && bt.b(t, j) == bt.b(t2, j);
            case 3:
                return e(t, t2, i) && bt.b(t, j) == bt.b(t2, j);
            case 4:
                return e(t, t2, i) && bt.a(t, j) == bt.a(t2, j);
            case 5:
                return e(t, t2, i) && bt.b(t, j) == bt.b(t2, j);
            case 6:
                return e(t, t2, i) && bt.a(t, j) == bt.a(t2, j);
            case 7:
                return e(t, t2, i) && bt.c(t, j) == bt.c(t2, j);
            case 8:
                return e(t, t2, i) && bk.a(bt.f(t, j), bt.f(t2, j));
            case 9:
                return e(t, t2, i) && bk.a(bt.f(t, j), bt.f(t2, j));
            case 10:
                return e(t, t2, i) && bk.a(bt.f(t, j), bt.f(t2, j));
            case 11:
                return e(t, t2, i) && bt.a(t, j) == bt.a(t2, j);
            case 12:
                return e(t, t2, i) && bt.a(t, j) == bt.a(t2, j);
            case 13:
                return e(t, t2, i) && bt.a(t, j) == bt.a(t2, j);
            case 14:
                return e(t, t2, i) && bt.b(t, j) == bt.b(t2, j);
            case 15:
                return e(t, t2, i) && bt.a(t, j) == bt.a(t2, j);
            case 16:
                return e(t, t2, i) && bt.b(t, j) == bt.b(t2, j);
            case 17:
                return e(t, t2, i) && bk.a(bt.f(t, j), bt.f(t2, j));
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                return bk.a(bt.f(t, j), bt.f(t2, j));
            case 50:
                return bk.a(bt.f(t, j), bt.f(t2, j));
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case R.styleable.AppCompatTheme_dividerHorizontal /* 62 */:
            case R.styleable.AppCompatTheme_dividerVertical /* 63 */:
            case 64:
            case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /* 65 */:
            case R.styleable.AppCompatTheme_editTextBackground /* 66 */:
            case R.styleable.AppCompatTheme_editTextColor /* 67 */:
            case R.styleable.AppCompatTheme_editTextStyle /* 68 */:
                return f(t, t2, i) && bk.a(bt.f(t, j), bt.f(t2, j));
            default:
                return true;
        }
    }

    @Override // com.google.b.bi
    public int a(T t) {
        int i;
        int iA;
        int length = this.f8958c.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iE = e(i3);
            int iD = d(i3);
            long j = j(iE);
            int iHashCode = 37;
            switch (g(iE)) {
                case 0:
                    i = i2 * 53;
                    iA = aa.a(Double.doubleToLongBits(bt.e(t, j)));
                    i2 = i + iA;
                    break;
                case 1:
                    i = i2 * 53;
                    iA = Float.floatToIntBits(bt.d(t, j));
                    i2 = i + iA;
                    break;
                case 2:
                    i = i2 * 53;
                    iA = aa.a(bt.b(t, j));
                    i2 = i + iA;
                    break;
                case 3:
                    i = i2 * 53;
                    iA = aa.a(bt.b(t, j));
                    i2 = i + iA;
                    break;
                case 4:
                    i = i2 * 53;
                    iA = bt.a(t, j);
                    i2 = i + iA;
                    break;
                case 5:
                    i = i2 * 53;
                    iA = aa.a(bt.b(t, j));
                    i2 = i + iA;
                    break;
                case 6:
                    i = i2 * 53;
                    iA = bt.a(t, j);
                    i2 = i + iA;
                    break;
                case 7:
                    i = i2 * 53;
                    iA = aa.a(bt.c(t, j));
                    i2 = i + iA;
                    break;
                case 8:
                    i = i2 * 53;
                    iA = ((String) bt.f(t, j)).hashCode();
                    i2 = i + iA;
                    break;
                case 9:
                    Object objF = bt.f(t, j);
                    if (objF != null) {
                        iHashCode = objF.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iA = bt.f(t, j).hashCode();
                    i2 = i + iA;
                    break;
                case 11:
                    i = i2 * 53;
                    iA = bt.a(t, j);
                    i2 = i + iA;
                    break;
                case 12:
                    i = i2 * 53;
                    iA = bt.a(t, j);
                    i2 = i + iA;
                    break;
                case 13:
                    i = i2 * 53;
                    iA = bt.a(t, j);
                    i2 = i + iA;
                    break;
                case 14:
                    i = i2 * 53;
                    iA = aa.a(bt.b(t, j));
                    i2 = i + iA;
                    break;
                case 15:
                    i = i2 * 53;
                    iA = bt.a(t, j);
                    i2 = i + iA;
                    break;
                case 16:
                    i = i2 * 53;
                    iA = aa.a(bt.b(t, j));
                    i2 = i + iA;
                    break;
                case 17:
                    Object objF2 = bt.f(t, j);
                    if (objF2 != null) {
                        iHashCode = objF2.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i2 * 53;
                    iA = bt.f(t, j).hashCode();
                    i2 = i + iA;
                    break;
                case 50:
                    i = i2 * 53;
                    iA = bt.f(t, j).hashCode();
                    i2 = i + iA;
                    break;
                case 51:
                    if (c(t, iD, i3)) {
                        i = i2 * 53;
                        iA = aa.a(Double.doubleToLongBits(g(t, j)));
                        i2 = i + iA;
                    }
                    break;
                case 52:
                    if (c(t, iD, i3)) {
                        i = i2 * 53;
                        iA = Float.floatToIntBits(h(t, j));
                        i2 = i + iA;
                    }
                    break;
                case 53:
                    if (c(t, iD, i3)) {
                        i = i2 * 53;
                        iA = aa.a(j(t, j));
                        i2 = i + iA;
                    }
                    break;
                case 54:
                    if (c(t, iD, i3)) {
                        i = i2 * 53;
                        iA = aa.a(j(t, j));
                        i2 = i + iA;
                    }
                    break;
                case 55:
                    if (c(t, iD, i3)) {
                        i = i2 * 53;
                        iA = i(t, j);
                        i2 = i + iA;
                    }
                    break;
                case 56:
                    if (c(t, iD, i3)) {
                        i = i2 * 53;
                        iA = aa.a(j(t, j));
                        i2 = i + iA;
                    }
                    break;
                case 57:
                    if (c(t, iD, i3)) {
                        i = i2 * 53;
                        iA = i(t, j);
                        i2 = i + iA;
                    }
                    break;
                case 58:
                    if (c(t, iD, i3)) {
                        i = i2 * 53;
                        iA = aa.a(k(t, j));
                        i2 = i + iA;
                    }
                    break;
                case 59:
                    if (c(t, iD, i3)) {
                        i = i2 * 53;
                        iA = ((String) bt.f(t, j)).hashCode();
                        i2 = i + iA;
                    }
                    break;
                case 60:
                    if (c(t, iD, i3)) {
                        i = i2 * 53;
                        iA = bt.f(t, j).hashCode();
                        i2 = i + iA;
                    }
                    break;
                case 61:
                    if (c(t, iD, i3)) {
                        i = i2 * 53;
                        iA = bt.f(t, j).hashCode();
                        i2 = i + iA;
                    }
                    break;
                case R.styleable.AppCompatTheme_dividerHorizontal /* 62 */:
                    if (c(t, iD, i3)) {
                        i = i2 * 53;
                        iA = i(t, j);
                        i2 = i + iA;
                    }
                    break;
                case R.styleable.AppCompatTheme_dividerVertical /* 63 */:
                    if (c(t, iD, i3)) {
                        i = i2 * 53;
                        iA = i(t, j);
                        i2 = i + iA;
                    }
                    break;
                case 64:
                    if (c(t, iD, i3)) {
                        i = i2 * 53;
                        iA = i(t, j);
                        i2 = i + iA;
                    }
                    break;
                case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /* 65 */:
                    if (c(t, iD, i3)) {
                        i = i2 * 53;
                        iA = aa.a(j(t, j));
                        i2 = i + iA;
                    }
                    break;
                case R.styleable.AppCompatTheme_editTextBackground /* 66 */:
                    if (c(t, iD, i3)) {
                        i = i2 * 53;
                        iA = i(t, j);
                        i2 = i + iA;
                    }
                    break;
                case R.styleable.AppCompatTheme_editTextColor /* 67 */:
                    if (c(t, iD, i3)) {
                        i = i2 * 53;
                        iA = aa.a(j(t, j));
                        i2 = i + iA;
                    }
                    break;
                case R.styleable.AppCompatTheme_editTextStyle /* 68 */:
                    if (c(t, iD, i3)) {
                        i = i2 * 53;
                        iA = bt.f(t, j).hashCode();
                        i2 = i + iA;
                    }
                    break;
            }
        }
        int iHashCode2 = (i2 * 53) + this.q.b(t).hashCode();
        return this.h ? (iHashCode2 * 53) + this.r.a(t).hashCode() : iHashCode2;
    }

    @Override // com.google.b.bi
    public void b(T t, T t2) {
        Objects.requireNonNull(t2);
        for (int i = 0; i < this.f8958c.length; i += 3) {
            b(t, t2, i);
        }
        bk.a(this.q, t, t2);
        if (this.h) {
            bk.a(this.r, t, t2);
        }
    }

    private void b(T t, T t2, int i) {
        int iE = e(i);
        long j = j(iE);
        int iD = d(i);
        switch (g(iE)) {
            case 0:
                if (a((Object) t2, i)) {
                    bt.a(t, j, bt.e(t2, j));
                    b((Object) t, i);
                }
                break;
            case 1:
                if (a((Object) t2, i)) {
                    bt.a((Object) t, j, bt.d(t2, j));
                    b((Object) t, i);
                }
                break;
            case 2:
                if (a((Object) t2, i)) {
                    bt.a((Object) t, j, bt.b(t2, j));
                    b((Object) t, i);
                }
                break;
            case 3:
                if (a((Object) t2, i)) {
                    bt.a((Object) t, j, bt.b(t2, j));
                    b((Object) t, i);
                }
                break;
            case 4:
                if (a((Object) t2, i)) {
                    bt.a((Object) t, j, bt.a(t2, j));
                    b((Object) t, i);
                }
                break;
            case 5:
                if (a((Object) t2, i)) {
                    bt.a((Object) t, j, bt.b(t2, j));
                    b((Object) t, i);
                }
                break;
            case 6:
                if (a((Object) t2, i)) {
                    bt.a((Object) t, j, bt.a(t2, j));
                    b((Object) t, i);
                }
                break;
            case 7:
                if (a((Object) t2, i)) {
                    bt.a(t, j, bt.c(t2, j));
                    b((Object) t, i);
                }
                break;
            case 8:
                if (a((Object) t2, i)) {
                    bt.a(t, j, bt.f(t2, j));
                    b((Object) t, i);
                }
                break;
            case 9:
                c(t, t2, i);
                break;
            case 10:
                if (a((Object) t2, i)) {
                    bt.a(t, j, bt.f(t2, j));
                    b((Object) t, i);
                }
                break;
            case 11:
                if (a((Object) t2, i)) {
                    bt.a((Object) t, j, bt.a(t2, j));
                    b((Object) t, i);
                }
                break;
            case 12:
                if (a((Object) t2, i)) {
                    bt.a((Object) t, j, bt.a(t2, j));
                    b((Object) t, i);
                }
                break;
            case 13:
                if (a((Object) t2, i)) {
                    bt.a((Object) t, j, bt.a(t2, j));
                    b((Object) t, i);
                }
                break;
            case 14:
                if (a((Object) t2, i)) {
                    bt.a((Object) t, j, bt.b(t2, j));
                    b((Object) t, i);
                }
                break;
            case 15:
                if (a((Object) t2, i)) {
                    bt.a((Object) t, j, bt.a(t2, j));
                    b((Object) t, i);
                }
                break;
            case 16:
                if (a((Object) t2, i)) {
                    bt.a((Object) t, j, bt.b(t2, j));
                    b((Object) t, i);
                }
                break;
            case 17:
                c(t, t2, i);
                break;
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                this.p.a(t, t2, j);
                break;
            case 50:
                bk.a(this.s, t, t2, j);
                break;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
                if (c(t2, iD, i)) {
                    bt.a(t, j, bt.f(t2, j));
                    d(t, iD, i);
                }
                break;
            case 60:
                d(t, t2, i);
                break;
            case 61:
            case R.styleable.AppCompatTheme_dividerHorizontal /* 62 */:
            case R.styleable.AppCompatTheme_dividerVertical /* 63 */:
            case 64:
            case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /* 65 */:
            case R.styleable.AppCompatTheme_editTextBackground /* 66 */:
            case R.styleable.AppCompatTheme_editTextColor /* 67 */:
                if (c(t2, iD, i)) {
                    bt.a(t, j, bt.f(t2, j));
                    d(t, iD, i);
                }
                break;
            case R.styleable.AppCompatTheme_editTextStyle /* 68 */:
                d(t, t2, i);
                break;
        }
    }

    private void c(T t, T t2, int i) {
        long j = j(e(i));
        if (a((Object) t2, i)) {
            Object objF = bt.f(t, j);
            Object objF2 = bt.f(t2, j);
            if (objF != null && objF2 != null) {
                bt.a(t, j, aa.a(objF, objF2));
                b((Object) t, i);
            } else if (objF2 != null) {
                bt.a(t, j, objF2);
                b((Object) t, i);
            }
        }
    }

    private void d(T t, T t2, int i) {
        int iE = e(i);
        int iD = d(i);
        long j = j(iE);
        if (c(t2, iD, i)) {
            Object objF = c(t, iD, i) ? bt.f(t, j) : null;
            Object objF2 = bt.f(t2, j);
            if (objF != null && objF2 != null) {
                bt.a(t, j, aa.a(objF, objF2));
                d(t, iD, i);
            } else if (objF2 != null) {
                bt.a(t, j, objF2);
                d(t, iD, i);
            }
        }
    }

    @Override // com.google.b.bi
    public int b(T t) {
        return this.j ? f(t) : e(t);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int e(T t) {
        int i;
        int i2;
        int iB;
        int iB2;
        int iL;
        int i3;
        int iG;
        int i4;
        Unsafe unsafe = f8957b;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        int i8 = 1048575;
        int i9 = 0;
        while (i6 < this.f8958c.length) {
            int iE = e(i6);
            int iD = d(i6);
            int iG2 = g(iE);
            if (iG2 <= 17) {
                i = this.f8958c[i6 + 2];
                int i10 = i & i5;
                i2 = 1 << (i >>> 20);
                if (i10 != i8) {
                    i9 = unsafe.getInt(t, i10);
                    i8 = i10;
                }
            } else {
                i = (!this.k || iG2 < v.DOUBLE_LIST_PACKED.a() || iG2 > v.SINT64_LIST_PACKED.a()) ? 0 : this.f8958c[i6 + 2] & i5;
                i2 = 0;
            }
            long j = j(iE);
            switch (iG2) {
                case 0:
                    if ((i9 & i2) != 0) {
                        iB = k.b(iD, 0.0d);
                        i7 += iB;
                    }
                    break;
                case 1:
                    if ((i9 & i2) != 0) {
                        iB = k.b(iD, 0.0f);
                        i7 += iB;
                    }
                    break;
                case 2:
                    if ((i9 & i2) != 0) {
                        iB = k.f(iD, unsafe.getLong(t, j));
                        i7 += iB;
                    }
                    break;
                case 3:
                    if ((i9 & i2) != 0) {
                        iB = k.g(iD, unsafe.getLong(t, j));
                        i7 += iB;
                    }
                    break;
                case 4:
                    if ((i9 & i2) != 0) {
                        iB = k.h(iD, unsafe.getInt(t, j));
                        i7 += iB;
                    }
                    break;
                case 5:
                    if ((i9 & i2) != 0) {
                        iB = k.i(iD, 0L);
                        i7 += iB;
                    }
                    break;
                case 6:
                    if ((i9 & i2) != 0) {
                        iB = k.k(iD, 0);
                        i7 += iB;
                    }
                    break;
                case 7:
                    if ((i9 & i2) != 0) {
                        iB2 = k.b(iD, true);
                        i7 += iB2;
                    }
                    break;
                case 8:
                    if ((i9 & i2) != 0) {
                        Object object = unsafe.getObject(t, j);
                        if (object instanceof h) {
                            iB2 = k.c(iD, (h) object);
                        } else {
                            iB2 = k.b(iD, (String) object);
                        }
                        i7 += iB2;
                    }
                    break;
                case 9:
                    if ((i9 & i2) != 0) {
                        iB2 = bk.a(iD, unsafe.getObject(t, j), a(i6));
                        i7 += iB2;
                    }
                    break;
                case 10:
                    if ((i9 & i2) != 0) {
                        iB2 = k.c(iD, (h) unsafe.getObject(t, j));
                        i7 += iB2;
                    }
                    break;
                case 11:
                    if ((i9 & i2) != 0) {
                        iB2 = k.i(iD, unsafe.getInt(t, j));
                        i7 += iB2;
                    }
                    break;
                case 12:
                    if ((i9 & i2) != 0) {
                        iB2 = k.m(iD, unsafe.getInt(t, j));
                        i7 += iB2;
                    }
                    break;
                case 13:
                    if ((i9 & i2) != 0) {
                        iL = k.l(iD, 0);
                        i7 += iL;
                    }
                    break;
                case 14:
                    if ((i9 & i2) != 0) {
                        iB2 = k.j(iD, 0L);
                        i7 += iB2;
                    }
                    break;
                case 15:
                    if ((i9 & i2) != 0) {
                        iB2 = k.j(iD, unsafe.getInt(t, j));
                        i7 += iB2;
                    }
                    break;
                case 16:
                    if ((i9 & i2) != 0) {
                        iB2 = k.h(iD, unsafe.getLong(t, j));
                        i7 += iB2;
                    }
                    break;
                case 17:
                    if ((i9 & i2) != 0) {
                        iB2 = k.d(iD, (ar) unsafe.getObject(t, j), a(i6));
                        i7 += iB2;
                    }
                    break;
                case 18:
                    iB2 = bk.i(iD, (List) unsafe.getObject(t, j), false);
                    i7 += iB2;
                    break;
                case 19:
                    iB2 = bk.h(iD, (List) unsafe.getObject(t, j), false);
                    i7 += iB2;
                    break;
                case 20:
                    iB2 = bk.a(iD, (List<Long>) unsafe.getObject(t, j), false);
                    i7 += iB2;
                    break;
                case 21:
                    iB2 = bk.b(iD, (List<Long>) unsafe.getObject(t, j), false);
                    i7 += iB2;
                    break;
                case 22:
                    iB2 = bk.e(iD, (List) unsafe.getObject(t, j), false);
                    i7 += iB2;
                    break;
                case 23:
                    iB2 = bk.i(iD, (List) unsafe.getObject(t, j), false);
                    i7 += iB2;
                    break;
                case 24:
                    iB2 = bk.h(iD, (List) unsafe.getObject(t, j), false);
                    i7 += iB2;
                    break;
                case 25:
                    iB2 = bk.j(iD, (List) unsafe.getObject(t, j), false);
                    i7 += iB2;
                    break;
                case 26:
                    iB2 = bk.a(iD, (List<?>) unsafe.getObject(t, j));
                    i7 += iB2;
                    break;
                case 27:
                    iB2 = bk.a(iD, (List<?>) unsafe.getObject(t, j), a(i6));
                    i7 += iB2;
                    break;
                case 28:
                    iB2 = bk.b(iD, (List) unsafe.getObject(t, j));
                    i7 += iB2;
                    break;
                case 29:
                    iB2 = bk.f(iD, (List) unsafe.getObject(t, j), false);
                    i7 += iB2;
                    break;
                case 30:
                    iB2 = bk.d(iD, (List) unsafe.getObject(t, j), false);
                    i7 += iB2;
                    break;
                case 31:
                    iB2 = bk.h(iD, (List) unsafe.getObject(t, j), false);
                    i7 += iB2;
                    break;
                case 32:
                    iB2 = bk.i(iD, (List) unsafe.getObject(t, j), false);
                    i7 += iB2;
                    break;
                case 33:
                    iB2 = bk.g(iD, (List) unsafe.getObject(t, j), false);
                    i7 += iB2;
                    break;
                case 34:
                    iB2 = bk.c(iD, (List) unsafe.getObject(t, j), false);
                    i7 += iB2;
                    break;
                case 35:
                    i3 = bk.i((List) unsafe.getObject(t, j));
                    if (i3 > 0) {
                        if (this.k) {
                            unsafe.putInt(t, i, i3);
                        }
                        iG = k.g(iD);
                        i4 = k.i(i3);
                        iL = iG + i4 + i3;
                        i7 += iL;
                    }
                    break;
                case 36:
                    i3 = bk.h((List) unsafe.getObject(t, j));
                    if (i3 > 0) {
                        if (this.k) {
                            unsafe.putInt(t, i, i3);
                        }
                        iG = k.g(iD);
                        i4 = k.i(i3);
                        iL = iG + i4 + i3;
                        i7 += iL;
                    }
                    break;
                case 37:
                    i3 = bk.a((List<Long>) unsafe.getObject(t, j));
                    if (i3 > 0) {
                        if (this.k) {
                            unsafe.putInt(t, i, i3);
                        }
                        iG = k.g(iD);
                        i4 = k.i(i3);
                        iL = iG + i4 + i3;
                        i7 += iL;
                    }
                    break;
                case 38:
                    i3 = bk.b((List) unsafe.getObject(t, j));
                    if (i3 > 0) {
                        if (this.k) {
                            unsafe.putInt(t, i, i3);
                        }
                        iG = k.g(iD);
                        i4 = k.i(i3);
                        iL = iG + i4 + i3;
                        i7 += iL;
                    }
                    break;
                case 39:
                    i3 = bk.e((List) unsafe.getObject(t, j));
                    if (i3 > 0) {
                        if (this.k) {
                            unsafe.putInt(t, i, i3);
                        }
                        iG = k.g(iD);
                        i4 = k.i(i3);
                        iL = iG + i4 + i3;
                        i7 += iL;
                    }
                    break;
                case 40:
                    i3 = bk.i((List) unsafe.getObject(t, j));
                    if (i3 > 0) {
                        if (this.k) {
                            unsafe.putInt(t, i, i3);
                        }
                        iG = k.g(iD);
                        i4 = k.i(i3);
                        iL = iG + i4 + i3;
                        i7 += iL;
                    }
                    break;
                case 41:
                    i3 = bk.h((List) unsafe.getObject(t, j));
                    if (i3 > 0) {
                        if (this.k) {
                            unsafe.putInt(t, i, i3);
                        }
                        iG = k.g(iD);
                        i4 = k.i(i3);
                        iL = iG + i4 + i3;
                        i7 += iL;
                    }
                    break;
                case 42:
                    i3 = bk.j((List) unsafe.getObject(t, j));
                    if (i3 > 0) {
                        if (this.k) {
                            unsafe.putInt(t, i, i3);
                        }
                        iG = k.g(iD);
                        i4 = k.i(i3);
                        iL = iG + i4 + i3;
                        i7 += iL;
                    }
                    break;
                case 43:
                    i3 = bk.f((List) unsafe.getObject(t, j));
                    if (i3 > 0) {
                        if (this.k) {
                            unsafe.putInt(t, i, i3);
                        }
                        iG = k.g(iD);
                        i4 = k.i(i3);
                        iL = iG + i4 + i3;
                        i7 += iL;
                    }
                    break;
                case 44:
                    i3 = bk.d((List) unsafe.getObject(t, j));
                    if (i3 > 0) {
                        if (this.k) {
                            unsafe.putInt(t, i, i3);
                        }
                        iG = k.g(iD);
                        i4 = k.i(i3);
                        iL = iG + i4 + i3;
                        i7 += iL;
                    }
                    break;
                case 45:
                    i3 = bk.h((List) unsafe.getObject(t, j));
                    if (i3 > 0) {
                        if (this.k) {
                            unsafe.putInt(t, i, i3);
                        }
                        iG = k.g(iD);
                        i4 = k.i(i3);
                        iL = iG + i4 + i3;
                        i7 += iL;
                    }
                    break;
                case 46:
                    i3 = bk.i((List) unsafe.getObject(t, j));
                    if (i3 > 0) {
                        if (this.k) {
                            unsafe.putInt(t, i, i3);
                        }
                        iG = k.g(iD);
                        i4 = k.i(i3);
                        iL = iG + i4 + i3;
                        i7 += iL;
                    }
                    break;
                case 47:
                    i3 = bk.g((List) unsafe.getObject(t, j));
                    if (i3 > 0) {
                        if (this.k) {
                            unsafe.putInt(t, i, i3);
                        }
                        iG = k.g(iD);
                        i4 = k.i(i3);
                        iL = iG + i4 + i3;
                        i7 += iL;
                    }
                    break;
                case 48:
                    i3 = bk.c((List) unsafe.getObject(t, j));
                    if (i3 > 0) {
                        if (this.k) {
                            unsafe.putInt(t, i, i3);
                        }
                        iG = k.g(iD);
                        i4 = k.i(i3);
                        iL = iG + i4 + i3;
                        i7 += iL;
                    }
                    break;
                case 49:
                    iB2 = bk.b(iD, (List<ar>) unsafe.getObject(t, j), a(i6));
                    i7 += iB2;
                    break;
                case 50:
                    iB2 = this.s.a(iD, unsafe.getObject(t, j), b(i6));
                    i7 += iB2;
                    break;
                case 51:
                    if (c(t, iD, i6)) {
                        iB2 = k.b(iD, 0.0d);
                        i7 += iB2;
                    }
                    break;
                case 52:
                    if (c(t, iD, i6)) {
                        iB2 = k.b(iD, 0.0f);
                        i7 += iB2;
                    }
                    break;
                case 53:
                    if (c(t, iD, i6)) {
                        iB2 = k.f(iD, j(t, j));
                        i7 += iB2;
                    }
                    break;
                case 54:
                    if (c(t, iD, i6)) {
                        iB2 = k.g(iD, j(t, j));
                        i7 += iB2;
                    }
                    break;
                case 55:
                    if (c(t, iD, i6)) {
                        iB2 = k.h(iD, i(t, j));
                        i7 += iB2;
                    }
                    break;
                case 56:
                    if (c(t, iD, i6)) {
                        iB2 = k.i(iD, 0L);
                        i7 += iB2;
                    }
                    break;
                case 57:
                    if (c(t, iD, i6)) {
                        iL = k.k(iD, 0);
                        i7 += iL;
                    }
                    break;
                case 58:
                    if (c(t, iD, i6)) {
                        iB2 = k.b(iD, true);
                        i7 += iB2;
                    }
                    break;
                case 59:
                    if (c(t, iD, i6)) {
                        Object object2 = unsafe.getObject(t, j);
                        if (object2 instanceof h) {
                            iB2 = k.c(iD, (h) object2);
                        } else {
                            iB2 = k.b(iD, (String) object2);
                        }
                        i7 += iB2;
                    }
                    break;
                case 60:
                    if (c(t, iD, i6)) {
                        iB2 = bk.a(iD, unsafe.getObject(t, j), a(i6));
                        i7 += iB2;
                    }
                    break;
                case 61:
                    if (c(t, iD, i6)) {
                        iB2 = k.c(iD, (h) unsafe.getObject(t, j));
                        i7 += iB2;
                    }
                    break;
                case R.styleable.AppCompatTheme_dividerHorizontal /* 62 */:
                    if (c(t, iD, i6)) {
                        iB2 = k.i(iD, i(t, j));
                        i7 += iB2;
                    }
                    break;
                case R.styleable.AppCompatTheme_dividerVertical /* 63 */:
                    if (c(t, iD, i6)) {
                        iB2 = k.m(iD, i(t, j));
                        i7 += iB2;
                    }
                    break;
                case 64:
                    if (c(t, iD, i6)) {
                        iL = k.l(iD, 0);
                        i7 += iL;
                    }
                    break;
                case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /* 65 */:
                    if (c(t, iD, i6)) {
                        iB2 = k.j(iD, 0L);
                        i7 += iB2;
                    }
                    break;
                case R.styleable.AppCompatTheme_editTextBackground /* 66 */:
                    if (c(t, iD, i6)) {
                        iB2 = k.j(iD, i(t, j));
                        i7 += iB2;
                    }
                    break;
                case R.styleable.AppCompatTheme_editTextColor /* 67 */:
                    if (c(t, iD, i6)) {
                        iB2 = k.h(iD, j(t, j));
                        i7 += iB2;
                    }
                    break;
                case R.styleable.AppCompatTheme_editTextStyle /* 68 */:
                    if (c(t, iD, i6)) {
                        iB2 = k.d(iD, (ar) unsafe.getObject(t, j), a(i6));
                        i7 += iB2;
                    }
                    break;
            }
            i6 += 3;
            i5 = 1048575;
        }
        int iA = i7 + a(this.q, (Object) t);
        return this.h ? iA + this.r.a(t).j() : iA;
    }

    private int f(T t) {
        int iB;
        int i;
        int iG;
        int i2;
        Unsafe unsafe = f8957b;
        int i3 = 0;
        for (int i4 = 0; i4 < this.f8958c.length; i4 += 3) {
            int iE = e(i4);
            int iG2 = g(iE);
            int iD = d(i4);
            long j = j(iE);
            int i5 = (iG2 < v.DOUBLE_LIST_PACKED.a() || iG2 > v.SINT64_LIST_PACKED.a()) ? 0 : this.f8958c[i4 + 2] & 1048575;
            switch (iG2) {
                case 0:
                    if (a((Object) t, i4)) {
                        iB = k.b(iD, 0.0d);
                        i3 += iB;
                    }
                    break;
                case 1:
                    if (a((Object) t, i4)) {
                        iB = k.b(iD, 0.0f);
                        i3 += iB;
                    }
                    break;
                case 2:
                    if (a((Object) t, i4)) {
                        iB = k.f(iD, bt.b(t, j));
                        i3 += iB;
                    }
                    break;
                case 3:
                    if (a((Object) t, i4)) {
                        iB = k.g(iD, bt.b(t, j));
                        i3 += iB;
                    }
                    break;
                case 4:
                    if (a((Object) t, i4)) {
                        iB = k.h(iD, bt.a(t, j));
                        i3 += iB;
                    }
                    break;
                case 5:
                    if (a((Object) t, i4)) {
                        iB = k.i(iD, 0L);
                        i3 += iB;
                    }
                    break;
                case 6:
                    if (a((Object) t, i4)) {
                        iB = k.k(iD, 0);
                        i3 += iB;
                    }
                    break;
                case 7:
                    if (a((Object) t, i4)) {
                        iB = k.b(iD, true);
                        i3 += iB;
                    }
                    break;
                case 8:
                    if (a((Object) t, i4)) {
                        Object objF = bt.f(t, j);
                        if (objF instanceof h) {
                            iB = k.c(iD, (h) objF);
                        } else {
                            iB = k.b(iD, (String) objF);
                        }
                        i3 += iB;
                    }
                    break;
                case 9:
                    if (a((Object) t, i4)) {
                        iB = bk.a(iD, bt.f(t, j), a(i4));
                        i3 += iB;
                    }
                    break;
                case 10:
                    if (a((Object) t, i4)) {
                        iB = k.c(iD, (h) bt.f(t, j));
                        i3 += iB;
                    }
                    break;
                case 11:
                    if (a((Object) t, i4)) {
                        iB = k.i(iD, bt.a(t, j));
                        i3 += iB;
                    }
                    break;
                case 12:
                    if (a((Object) t, i4)) {
                        iB = k.m(iD, bt.a(t, j));
                        i3 += iB;
                    }
                    break;
                case 13:
                    if (a((Object) t, i4)) {
                        iB = k.l(iD, 0);
                        i3 += iB;
                    }
                    break;
                case 14:
                    if (a((Object) t, i4)) {
                        iB = k.j(iD, 0L);
                        i3 += iB;
                    }
                    break;
                case 15:
                    if (a((Object) t, i4)) {
                        iB = k.j(iD, bt.a(t, j));
                        i3 += iB;
                    }
                    break;
                case 16:
                    if (a((Object) t, i4)) {
                        iB = k.h(iD, bt.b(t, j));
                        i3 += iB;
                    }
                    break;
                case 17:
                    if (a((Object) t, i4)) {
                        iB = k.d(iD, (ar) bt.f(t, j), a(i4));
                        i3 += iB;
                    }
                    break;
                case 18:
                    iB = bk.i(iD, a(t, j), false);
                    i3 += iB;
                    break;
                case 19:
                    iB = bk.h(iD, a(t, j), false);
                    i3 += iB;
                    break;
                case 20:
                    iB = bk.a(iD, (List<Long>) a(t, j), false);
                    i3 += iB;
                    break;
                case 21:
                    iB = bk.b(iD, (List<Long>) a(t, j), false);
                    i3 += iB;
                    break;
                case 22:
                    iB = bk.e(iD, a(t, j), false);
                    i3 += iB;
                    break;
                case 23:
                    iB = bk.i(iD, a(t, j), false);
                    i3 += iB;
                    break;
                case 24:
                    iB = bk.h(iD, a(t, j), false);
                    i3 += iB;
                    break;
                case 25:
                    iB = bk.j(iD, a(t, j), false);
                    i3 += iB;
                    break;
                case 26:
                    iB = bk.a(iD, a(t, j));
                    i3 += iB;
                    break;
                case 27:
                    iB = bk.a(iD, a(t, j), a(i4));
                    i3 += iB;
                    break;
                case 28:
                    iB = bk.b(iD, a(t, j));
                    i3 += iB;
                    break;
                case 29:
                    iB = bk.f(iD, a(t, j), false);
                    i3 += iB;
                    break;
                case 30:
                    iB = bk.d(iD, a(t, j), false);
                    i3 += iB;
                    break;
                case 31:
                    iB = bk.h(iD, a(t, j), false);
                    i3 += iB;
                    break;
                case 32:
                    iB = bk.i(iD, a(t, j), false);
                    i3 += iB;
                    break;
                case 33:
                    iB = bk.g(iD, a(t, j), false);
                    i3 += iB;
                    break;
                case 34:
                    iB = bk.c(iD, a(t, j), false);
                    i3 += iB;
                    break;
                case 35:
                    i = bk.i((List) unsafe.getObject(t, j));
                    if (i > 0) {
                        if (this.k) {
                            unsafe.putInt(t, i5, i);
                        }
                        iG = k.g(iD);
                        i2 = k.i(i);
                        iB = iG + i2 + i;
                        i3 += iB;
                    }
                    break;
                case 36:
                    i = bk.h((List) unsafe.getObject(t, j));
                    if (i > 0) {
                        if (this.k) {
                            unsafe.putInt(t, i5, i);
                        }
                        iG = k.g(iD);
                        i2 = k.i(i);
                        iB = iG + i2 + i;
                        i3 += iB;
                    }
                    break;
                case 37:
                    i = bk.a((List<Long>) unsafe.getObject(t, j));
                    if (i > 0) {
                        if (this.k) {
                            unsafe.putInt(t, i5, i);
                        }
                        iG = k.g(iD);
                        i2 = k.i(i);
                        iB = iG + i2 + i;
                        i3 += iB;
                    }
                    break;
                case 38:
                    i = bk.b((List) unsafe.getObject(t, j));
                    if (i > 0) {
                        if (this.k) {
                            unsafe.putInt(t, i5, i);
                        }
                        iG = k.g(iD);
                        i2 = k.i(i);
                        iB = iG + i2 + i;
                        i3 += iB;
                    }
                    break;
                case 39:
                    i = bk.e((List) unsafe.getObject(t, j));
                    if (i > 0) {
                        if (this.k) {
                            unsafe.putInt(t, i5, i);
                        }
                        iG = k.g(iD);
                        i2 = k.i(i);
                        iB = iG + i2 + i;
                        i3 += iB;
                    }
                    break;
                case 40:
                    i = bk.i((List) unsafe.getObject(t, j));
                    if (i > 0) {
                        if (this.k) {
                            unsafe.putInt(t, i5, i);
                        }
                        iG = k.g(iD);
                        i2 = k.i(i);
                        iB = iG + i2 + i;
                        i3 += iB;
                    }
                    break;
                case 41:
                    i = bk.h((List) unsafe.getObject(t, j));
                    if (i > 0) {
                        if (this.k) {
                            unsafe.putInt(t, i5, i);
                        }
                        iG = k.g(iD);
                        i2 = k.i(i);
                        iB = iG + i2 + i;
                        i3 += iB;
                    }
                    break;
                case 42:
                    i = bk.j((List) unsafe.getObject(t, j));
                    if (i > 0) {
                        if (this.k) {
                            unsafe.putInt(t, i5, i);
                        }
                        iG = k.g(iD);
                        i2 = k.i(i);
                        iB = iG + i2 + i;
                        i3 += iB;
                    }
                    break;
                case 43:
                    i = bk.f((List) unsafe.getObject(t, j));
                    if (i > 0) {
                        if (this.k) {
                            unsafe.putInt(t, i5, i);
                        }
                        iG = k.g(iD);
                        i2 = k.i(i);
                        iB = iG + i2 + i;
                        i3 += iB;
                    }
                    break;
                case 44:
                    i = bk.d((List) unsafe.getObject(t, j));
                    if (i > 0) {
                        if (this.k) {
                            unsafe.putInt(t, i5, i);
                        }
                        iG = k.g(iD);
                        i2 = k.i(i);
                        iB = iG + i2 + i;
                        i3 += iB;
                    }
                    break;
                case 45:
                    i = bk.h((List) unsafe.getObject(t, j));
                    if (i > 0) {
                        if (this.k) {
                            unsafe.putInt(t, i5, i);
                        }
                        iG = k.g(iD);
                        i2 = k.i(i);
                        iB = iG + i2 + i;
                        i3 += iB;
                    }
                    break;
                case 46:
                    i = bk.i((List) unsafe.getObject(t, j));
                    if (i > 0) {
                        if (this.k) {
                            unsafe.putInt(t, i5, i);
                        }
                        iG = k.g(iD);
                        i2 = k.i(i);
                        iB = iG + i2 + i;
                        i3 += iB;
                    }
                    break;
                case 47:
                    i = bk.g((List) unsafe.getObject(t, j));
                    if (i > 0) {
                        if (this.k) {
                            unsafe.putInt(t, i5, i);
                        }
                        iG = k.g(iD);
                        i2 = k.i(i);
                        iB = iG + i2 + i;
                        i3 += iB;
                    }
                    break;
                case 48:
                    i = bk.c((List) unsafe.getObject(t, j));
                    if (i > 0) {
                        if (this.k) {
                            unsafe.putInt(t, i5, i);
                        }
                        iG = k.g(iD);
                        i2 = k.i(i);
                        iB = iG + i2 + i;
                        i3 += iB;
                    }
                    break;
                case 49:
                    iB = bk.b(iD, (List<ar>) a(t, j), a(i4));
                    i3 += iB;
                    break;
                case 50:
                    iB = this.s.a(iD, bt.f(t, j), b(i4));
                    i3 += iB;
                    break;
                case 51:
                    if (c(t, iD, i4)) {
                        iB = k.b(iD, 0.0d);
                        i3 += iB;
                    }
                    break;
                case 52:
                    if (c(t, iD, i4)) {
                        iB = k.b(iD, 0.0f);
                        i3 += iB;
                    }
                    break;
                case 53:
                    if (c(t, iD, i4)) {
                        iB = k.f(iD, j(t, j));
                        i3 += iB;
                    }
                    break;
                case 54:
                    if (c(t, iD, i4)) {
                        iB = k.g(iD, j(t, j));
                        i3 += iB;
                    }
                    break;
                case 55:
                    if (c(t, iD, i4)) {
                        iB = k.h(iD, i(t, j));
                        i3 += iB;
                    }
                    break;
                case 56:
                    if (c(t, iD, i4)) {
                        iB = k.i(iD, 0L);
                        i3 += iB;
                    }
                    break;
                case 57:
                    if (c(t, iD, i4)) {
                        iB = k.k(iD, 0);
                        i3 += iB;
                    }
                    break;
                case 58:
                    if (c(t, iD, i4)) {
                        iB = k.b(iD, true);
                        i3 += iB;
                    }
                    break;
                case 59:
                    if (c(t, iD, i4)) {
                        Object objF2 = bt.f(t, j);
                        if (objF2 instanceof h) {
                            iB = k.c(iD, (h) objF2);
                        } else {
                            iB = k.b(iD, (String) objF2);
                        }
                        i3 += iB;
                    }
                    break;
                case 60:
                    if (c(t, iD, i4)) {
                        iB = bk.a(iD, bt.f(t, j), a(i4));
                        i3 += iB;
                    }
                    break;
                case 61:
                    if (c(t, iD, i4)) {
                        iB = k.c(iD, (h) bt.f(t, j));
                        i3 += iB;
                    }
                    break;
                case R.styleable.AppCompatTheme_dividerHorizontal /* 62 */:
                    if (c(t, iD, i4)) {
                        iB = k.i(iD, i(t, j));
                        i3 += iB;
                    }
                    break;
                case R.styleable.AppCompatTheme_dividerVertical /* 63 */:
                    if (c(t, iD, i4)) {
                        iB = k.m(iD, i(t, j));
                        i3 += iB;
                    }
                    break;
                case 64:
                    if (c(t, iD, i4)) {
                        iB = k.l(iD, 0);
                        i3 += iB;
                    }
                    break;
                case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /* 65 */:
                    if (c(t, iD, i4)) {
                        iB = k.j(iD, 0L);
                        i3 += iB;
                    }
                    break;
                case R.styleable.AppCompatTheme_editTextBackground /* 66 */:
                    if (c(t, iD, i4)) {
                        iB = k.j(iD, i(t, j));
                        i3 += iB;
                    }
                    break;
                case R.styleable.AppCompatTheme_editTextColor /* 67 */:
                    if (c(t, iD, i4)) {
                        iB = k.h(iD, j(t, j));
                        i3 += iB;
                    }
                    break;
                case R.styleable.AppCompatTheme_editTextStyle /* 68 */:
                    if (c(t, iD, i4)) {
                        iB = k.d(iD, (ar) bt.f(t, j), a(i4));
                        i3 += iB;
                    }
                    break;
            }
        }
        return i3 + a(this.q, (Object) t);
    }

    private <UT, UB> int a(bp<UT, UB> bpVar, T t) {
        return bpVar.f(bpVar.b(t));
    }

    private static List<?> a(Object obj, long j) {
        return (List) bt.f(obj, j);
    }

    @Override // com.google.b.bi
    public void a(T t, bw bwVar) throws IOException {
        if (bwVar.a() == bw.a.DESCENDING) {
            d(t, bwVar);
        } else if (this.j) {
            c(t, bwVar);
        } else {
            b((Object) t, bwVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void b(T r18, com.google.b.bw r19) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.b.au.b(java.lang.Object, com.google.b.bw):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void c(T r13, com.google.b.bw r14) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1584
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.b.au.c(java.lang.Object, com.google.b.bw):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void d(T r11, com.google.b.bw r12) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1586
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.b.au.d(java.lang.Object, com.google.b.bw):void");
    }

    private <K, V> void a(bw bwVar, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            bwVar.a(i, this.s.f(b(i2)), this.s.b(obj));
        }
    }

    private <UT, UB> void a(bp<UT, UB> bpVar, T t, bw bwVar) throws IOException {
        bpVar.a(bpVar.b(t), bwVar);
    }

    @Override // com.google.b.bi
    public void a(T t, bh bhVar, p pVar) throws IOException {
        Objects.requireNonNull(pVar);
        a(this.q, this.r, t, bhVar, pVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0075, code lost:
    
        r0 = r16.m;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0079, code lost:
    
        if (r0 >= r16.n) goto L357;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007b, code lost:
    
        r13 = a(r19, r16.l[r0], r13, r17);
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0086, code lost:
    
        if (r13 == null) goto L361;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0088, code lost:
    
        r17.b(r19, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008b, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private <UT, UB, ET extends com.google.b.u.a<ET>> void a(com.google.b.bp<UT, UB> r17, com.google.b.q<ET> r18, T r19, com.google.b.bh r20, com.google.b.p r21) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1718
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.b.au.a(com.google.b.bp, com.google.b.q, java.lang.Object, com.google.b.bh, com.google.b.p):void");
    }

    private bi a(int i) {
        int i2 = (i / 3) * 2;
        bi biVar = (bi) this.f8959d[i2];
        if (biVar != null) {
            return biVar;
        }
        bi<T> biVarA = bd.a().a((Class) this.f8959d[i2 + 1]);
        this.f8959d[i2] = biVarA;
        return biVarA;
    }

    private Object b(int i) {
        return this.f8959d[(i / 3) * 2];
    }

    private aa.e c(int i) {
        return (aa.e) this.f8959d[((i / 3) * 2) + 1];
    }

    @Override // com.google.b.bi
    public void c(T t) {
        int i;
        int i2 = this.m;
        while (true) {
            i = this.n;
            if (i2 >= i) {
                break;
            }
            long j = j(e(this.l[i2]));
            Object objF = bt.f(t, j);
            if (objF != null) {
                bt.a(t, j, this.s.d(objF));
            }
            i2++;
        }
        int length = this.l.length;
        while (i < length) {
            this.p.b(t, this.l[i]);
            i++;
        }
        this.q.d(t);
        if (this.h) {
            this.r.c(t);
        }
    }

    private final <K, V> void a(Object obj, int i, Object obj2, p pVar, bh bhVar) throws IOException {
        long j = j(e(i));
        Object objF = bt.f(obj, j);
        if (objF == null) {
            objF = this.s.e(obj2);
            bt.a(obj, j, objF);
        } else if (this.s.c(objF)) {
            Object objE = this.s.e(obj2);
            this.s.a(objE, objF);
            bt.a(obj, j, objE);
            objF = objE;
        }
        bhVar.a(this.s.a(objF), this.s.f(obj2), pVar);
    }

    private final <UT, UB> UB a(Object obj, int i, UB ub, bp<UT, UB> bpVar) {
        aa.e eVarC;
        int iD = d(i);
        Object objF = bt.f(obj, j(e(i)));
        return (objF == null || (eVarC = c(i)) == null) ? ub : (UB) a(i, iD, this.s.a(objF), eVarC, ub, bpVar);
    }

    private final <K, V, UT, UB> UB a(int i, int i2, Map<K, V> map, aa.e eVar, UB ub, bp<UT, UB> bpVar) {
        ak.a<?, ?> aVarF = this.s.f(b(i));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!eVar.a(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = bpVar.a();
                }
                h.f fVarC = h.c(ak.a(aVarF, next.getKey(), next.getValue()));
                try {
                    ak.a(fVarC.b(), aVarF, next.getKey(), next.getValue());
                    bpVar.a(ub, i2, fVarC.a());
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return ub;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x008b  */
    @Override // com.google.b.bi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean d(T r18) {
        /*
            r17 = this;
            r6 = r17
            r7 = r18
            r8 = 1048575(0xfffff, float:1.469367E-39)
            r9 = 0
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r1 = 0
            r10 = 0
        Ld:
            int r2 = r6.m
            r3 = 1
            if (r10 >= r2) goto Lb3
            int[] r2 = r6.l
            r11 = r2[r10]
            int r12 = r6.d(r11)
            int r13 = r6.e(r11)
            int[] r2 = r6.f8958c
            int r4 = r11 + 2
            r2 = r2[r4]
            r4 = r2 & r8
            int r2 = r2 >>> 20
            int r14 = r3 << r2
            if (r4 == r0) goto L39
            if (r4 == r8) goto L35
            sun.misc.Unsafe r0 = com.google.b.au.f8957b
            long r1 = (long) r4
            int r1 = r0.getInt(r7, r1)
        L35:
            r16 = r1
            r15 = r4
            goto L3c
        L39:
            r15 = r0
            r16 = r1
        L3c:
            boolean r0 = h(r13)
            if (r0 == 0) goto L52
            r0 = r17
            r1 = r18
            r2 = r11
            r3 = r15
            r4 = r16
            r5 = r14
            boolean r0 = r0.a(r1, r2, r3, r4, r5)
            if (r0 != 0) goto L52
            return r9
        L52:
            int r0 = g(r13)
            r1 = 9
            if (r0 == r1) goto L92
            r1 = 17
            if (r0 == r1) goto L92
            r1 = 27
            if (r0 == r1) goto L8b
            r1 = 60
            if (r0 == r1) goto L7a
            r1 = 68
            if (r0 == r1) goto L7a
            r1 = 49
            if (r0 == r1) goto L8b
            r1 = 50
            if (r0 == r1) goto L73
            goto Lac
        L73:
            boolean r0 = r6.b(r7, r13, r11)
            if (r0 != 0) goto Lac
            return r9
        L7a:
            boolean r0 = r6.c(r7, r12, r11)
            if (r0 == 0) goto Lac
            com.google.b.bi r0 = r6.a(r11)
            boolean r0 = a(r7, r13, r0)
            if (r0 != 0) goto Lac
            return r9
        L8b:
            boolean r0 = r6.a(r7, r13, r11)
            if (r0 != 0) goto Lac
            return r9
        L92:
            r0 = r17
            r1 = r18
            r2 = r11
            r3 = r15
            r4 = r16
            r5 = r14
            boolean r0 = r0.a(r1, r2, r3, r4, r5)
            if (r0 == 0) goto Lac
            com.google.b.bi r0 = r6.a(r11)
            boolean r0 = a(r7, r13, r0)
            if (r0 != 0) goto Lac
            return r9
        Lac:
            int r10 = r10 + 1
            r0 = r15
            r1 = r16
            goto Ld
        Lb3:
            boolean r0 = r6.h
            if (r0 == 0) goto Lc4
            com.google.b.q<?> r0 = r6.r
            com.google.b.u r0 = r0.a(r7)
            boolean r0 = r0.i()
            if (r0 != 0) goto Lc4
            return r9
        Lc4:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.b.au.d(java.lang.Object):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean a(Object obj, int i, bi biVar) {
        return biVar.d(bt.f(obj, j(i)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <N> boolean a(Object obj, int i, int i2) {
        List list = (List) bt.f(obj, j(i));
        if (list.isEmpty()) {
            return true;
        }
        bi biVarA = a(i2);
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (!biVarA.d(list.get(i3))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [com.google.b.bi] */
    private boolean b(T t, int i, int i2) {
        Map<?, ?> mapB = this.s.b(bt.f(t, j(i)));
        if (mapB.isEmpty()) {
            return true;
        }
        if (this.s.f(b(i2)).f8950c.a() != bv.b.MESSAGE) {
            return true;
        }
        ?? A = 0;
        for (Object obj : mapB.values()) {
            A = A;
            if (A == 0) {
                A = bd.a().a((Class) obj.getClass());
            }
            if (!A.d(obj)) {
                return false;
            }
        }
        return true;
    }

    private void a(int i, Object obj, bw bwVar) throws IOException {
        if (obj instanceof String) {
            bwVar.a(i, (String) obj);
        } else {
            bwVar.a(i, (h) obj);
        }
    }

    private void a(Object obj, int i, bh bhVar) throws IOException {
        if (i(i)) {
            bt.a(obj, j(i), bhVar.m());
        } else if (this.i) {
            bt.a(obj, j(i), bhVar.l());
        } else {
            bt.a(obj, j(i), bhVar.n());
        }
    }

    private void b(Object obj, int i, bh bhVar) throws IOException {
        if (i(i)) {
            bhVar.j(this.p.a(obj, j(i)));
        } else {
            bhVar.i(this.p.a(obj, j(i)));
        }
    }

    private <E> void a(Object obj, int i, bh bhVar, bi<E> biVar, p pVar) throws IOException {
        bhVar.a(this.p.a(obj, j(i)), biVar, pVar);
    }

    private <E> void a(Object obj, long j, bh bhVar, bi<E> biVar, p pVar) throws IOException {
        bhVar.b(this.p.a(obj, j), biVar, pVar);
    }

    private int d(int i) {
        return this.f8958c[i];
    }

    private int e(int i) {
        return this.f8958c[i + 1];
    }

    private int f(int i) {
        return this.f8958c[i + 2];
    }

    private static <T> double b(T t, long j) {
        return bt.e(t, j);
    }

    private static <T> float c(T t, long j) {
        return bt.d(t, j);
    }

    private static <T> int d(T t, long j) {
        return bt.a(t, j);
    }

    private static <T> long e(T t, long j) {
        return bt.b(t, j);
    }

    private static <T> boolean f(T t, long j) {
        return bt.c(t, j);
    }

    private static <T> double g(T t, long j) {
        return ((Double) bt.f(t, j)).doubleValue();
    }

    private static <T> float h(T t, long j) {
        return ((Float) bt.f(t, j)).floatValue();
    }

    private static <T> int i(T t, long j) {
        return ((Integer) bt.f(t, j)).intValue();
    }

    private static <T> long j(T t, long j) {
        return ((Long) bt.f(t, j)).longValue();
    }

    private static <T> boolean k(T t, long j) {
        return ((Boolean) bt.f(t, j)).booleanValue();
    }

    private boolean e(T t, T t2, int i) {
        return a((Object) t, i) == a((Object) t2, i);
    }

    private boolean a(T t, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return a((Object) t, i);
        }
        return (i3 & i4) != 0;
    }

    private boolean a(T t, int i) {
        int iF = f(i);
        long j = 1048575 & iF;
        if (j != 1048575) {
            return (bt.a(t, j) & (1 << (iF >>> 20))) != 0;
        }
        int iE = e(i);
        long j2 = j(iE);
        switch (g(iE)) {
            case 0:
                return bt.e(t, j2) != 0.0d;
            case 1:
                return bt.d(t, j2) != 0.0f;
            case 2:
                return bt.b(t, j2) != 0;
            case 3:
                return bt.b(t, j2) != 0;
            case 4:
                return bt.a(t, j2) != 0;
            case 5:
                return bt.b(t, j2) != 0;
            case 6:
                return bt.a(t, j2) != 0;
            case 7:
                return bt.c(t, j2);
            case 8:
                Object objF = bt.f(t, j2);
                if (objF instanceof String) {
                    return !((String) objF).isEmpty();
                }
                if (objF instanceof h) {
                    return !h.f9053a.equals(objF);
                }
                throw new IllegalArgumentException();
            case 9:
                return bt.f(t, j2) != null;
            case 10:
                return !h.f9053a.equals(bt.f(t, j2));
            case 11:
                return bt.a(t, j2) != 0;
            case 12:
                return bt.a(t, j2) != 0;
            case 13:
                return bt.a(t, j2) != 0;
            case 14:
                return bt.b(t, j2) != 0;
            case 15:
                return bt.a(t, j2) != 0;
            case 16:
                return bt.b(t, j2) != 0;
            case 17:
                return bt.f(t, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private void b(T t, int i) {
        int iF = f(i);
        long j = 1048575 & iF;
        if (j == 1048575) {
            return;
        }
        bt.a((Object) t, j, (1 << (iF >>> 20)) | bt.a(t, j));
    }

    private boolean c(T t, int i, int i2) {
        return bt.a(t, (long) (f(i2) & 1048575)) == i;
    }

    private boolean f(T t, T t2, int i) {
        long jF = f(i) & 1048575;
        return bt.a(t, jF) == bt.a(t2, jF);
    }

    private void d(T t, int i, int i2) {
        bt.a((Object) t, f(i2) & 1048575, i);
    }

    private int k(int i) {
        if (i < this.e || i > this.f) {
            return -1;
        }
        return a(i, 0);
    }

    private int a(int i, int i2) {
        int length = (this.f8958c.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int iD = d(i4);
            if (i == iD) {
                return i4;
            }
            if (i < iD) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }
}
