package com.google.android.gms.f.d;

import com.google.android.gms.f.d.bj;
import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.sqlcipher.database.SQLiteDatabase;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
final class cw<T> implements dk<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Unsafe f5491a = ej.c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f5492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f5493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f5494d;
    private final int e;
    private final int f;
    private final cs g;
    private final boolean h;
    private final boolean i;
    private final boolean j;
    private final boolean k;
    private final int[] l;
    private final int[] m;
    private final int[] n;
    private final da o;
    private final cb p;
    private final ec<?, ?> q;
    private final aw<?> r;
    private final cn s;

    private cw(int[] iArr, Object[] objArr, int i, int i2, int i3, cs csVar, boolean z, boolean z2, int[] iArr2, int[] iArr3, int[] iArr4, da daVar, cb cbVar, ec<?, ?> ecVar, aw<?> awVar, cn cnVar) {
        this.f5492b = iArr;
        this.f5493c = objArr;
        this.f5494d = i;
        this.e = i2;
        this.f = i3;
        this.i = csVar instanceof bj;
        this.j = z;
        this.h = awVar != null && awVar.a(csVar);
        this.k = false;
        this.l = iArr2;
        this.m = iArr3;
        this.n = iArr4;
        this.o = daVar;
        this.p = cbVar;
        this.q = ecVar;
        this.r = awVar;
        this.g = csVar;
        this.s = cnVar;
    }

    private static int a(int i, byte[] bArr, int i2, int i3, Object obj, z zVar) throws IOException {
        return y.a(i, bArr, i2, i3, e(obj), zVar);
    }

    private static int a(dk<?> dkVar, int i, byte[] bArr, int i2, int i3, bq<?> bqVar, z zVar) throws IOException {
        int iA = a((dk) dkVar, bArr, i2, i3, zVar);
        while (true) {
            bqVar.add(zVar.f5711c);
            if (iA >= i3) {
                break;
            }
            int iA2 = y.a(bArr, iA, zVar);
            if (i != zVar.f5709a) {
                break;
            }
            iA = a((dk) dkVar, bArr, iA2, i3, zVar);
        }
        return iA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static int a(dk dkVar, byte[] bArr, int i, int i2, int i3, z zVar) throws IOException {
        cw cwVar = (cw) dkVar;
        Object objA = cwVar.a();
        int iA = cwVar.a(objA, bArr, i, i2, i3, zVar);
        cwVar.c(objA);
        zVar.f5711c = objA;
        return iA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static int a(dk dkVar, byte[] bArr, int i, int i2, z zVar) throws IOException {
        int iA = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iA = y.a(i3, bArr, iA, zVar);
            i3 = zVar.f5709a;
        }
        int i4 = iA;
        if (i3 < 0 || i3 > i2 - i4) {
            throw br.a();
        }
        Object objA = dkVar.a();
        int i5 = i3 + i4;
        dkVar.a(objA, bArr, i4, i5, zVar);
        dkVar.c(objA);
        zVar.f5711c = objA;
        return i5;
    }

    private static <UT, UB> int a(ec<UT, UB> ecVar, T t) {
        return ecVar.d(ecVar.a(t));
    }

    private final int a(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, z zVar) throws IOException {
        Object objValueOf;
        Object objValueOf2;
        int iB;
        long jA;
        int iB2;
        Object objValueOf3;
        int i9;
        Unsafe unsafe = f5491a;
        long j2 = this.f5492b[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                objValueOf = Double.valueOf(y.c(bArr, i));
                unsafe.putObject(t, j, objValueOf);
                iB = i + 8;
                unsafe.putInt(t, j2, i4);
                return iB;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                objValueOf2 = Float.valueOf(y.d(bArr, i));
                unsafe.putObject(t, j, objValueOf2);
                iB = i + 4;
                unsafe.putInt(t, j2, i4);
                return iB;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                iB = y.b(bArr, i, zVar);
                jA = zVar.f5710b;
                objValueOf3 = Long.valueOf(jA);
                unsafe.putObject(t, j, objValueOf3);
                unsafe.putInt(t, j2, i4);
                return iB;
            case 55:
            case R.styleable.AppCompatTheme_dividerHorizontal /* 62 */:
                if (i5 != 0) {
                    return i;
                }
                iB = y.a(bArr, i, zVar);
                iB2 = zVar.f5709a;
                objValueOf3 = Integer.valueOf(iB2);
                unsafe.putObject(t, j, objValueOf3);
                unsafe.putInt(t, j2, i4);
                return iB;
            case 56:
            case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /* 65 */:
                if (i5 != 1) {
                    return i;
                }
                objValueOf = Long.valueOf(y.b(bArr, i));
                unsafe.putObject(t, j, objValueOf);
                iB = i + 8;
                unsafe.putInt(t, j2, i4);
                return iB;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                objValueOf2 = Integer.valueOf(y.a(bArr, i));
                unsafe.putObject(t, j, objValueOf2);
                iB = i + 4;
                unsafe.putInt(t, j2, i4);
                return iB;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                iB = y.b(bArr, i, zVar);
                objValueOf3 = Boolean.valueOf(zVar.f5710b != 0);
                unsafe.putObject(t, j, objValueOf3);
                unsafe.putInt(t, j2, i4);
                return iB;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                iB = y.a(bArr, i, zVar);
                i9 = zVar.f5709a;
                if (i9 == 0) {
                    objValueOf3 = BuildConfig.FLAVOR;
                    unsafe.putObject(t, j, objValueOf3);
                    unsafe.putInt(t, j2, i4);
                    return iB;
                }
                if ((i6 & 536870912) != 0 && !el.a(bArr, iB, iB + i9)) {
                    throw br.e();
                }
                unsafe.putObject(t, j, new String(bArr, iB, i9, bl.f5452a));
                iB += i9;
                unsafe.putInt(t, j2, i4);
                return iB;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                iB = a(a(i8), bArr, i, i2, zVar);
                Object object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                objValueOf3 = zVar.f5711c;
                if (object != null) {
                    objValueOf3 = bl.a(object, objValueOf3);
                }
                unsafe.putObject(t, j, objValueOf3);
                unsafe.putInt(t, j2, i4);
                return iB;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                iB = y.a(bArr, i, zVar);
                i9 = zVar.f5709a;
                if (i9 == 0) {
                    objValueOf3 = ad.f5365a;
                    unsafe.putObject(t, j, objValueOf3);
                    unsafe.putInt(t, j2, i4);
                    return iB;
                }
                unsafe.putObject(t, j, ad.a(bArr, iB, i9));
                iB += i9;
                unsafe.putInt(t, j2, i4);
                return iB;
            case R.styleable.AppCompatTheme_dividerVertical /* 63 */:
                if (i5 != 0) {
                    return i;
                }
                int iA = y.a(bArr, i, zVar);
                int i10 = zVar.f5709a;
                bn<?> bnVarC = c(i8);
                if (bnVarC != null && bnVarC.a(i10) == null) {
                    e(t).a(i3, Long.valueOf(i10));
                    return iA;
                }
                unsafe.putObject(t, j, Integer.valueOf(i10));
                iB = iA;
                unsafe.putInt(t, j2, i4);
                return iB;
            case R.styleable.AppCompatTheme_editTextBackground /* 66 */:
                if (i5 != 0) {
                    return i;
                }
                iB = y.a(bArr, i, zVar);
                iB2 = am.b(zVar.f5709a);
                objValueOf3 = Integer.valueOf(iB2);
                unsafe.putObject(t, j, objValueOf3);
                unsafe.putInt(t, j2, i4);
                return iB;
            case R.styleable.AppCompatTheme_editTextColor /* 67 */:
                if (i5 != 0) {
                    return i;
                }
                iB = y.b(bArr, i, zVar);
                jA = am.a(zVar.f5710b);
                objValueOf3 = Long.valueOf(jA);
                unsafe.putObject(t, j, objValueOf3);
                unsafe.putInt(t, j2, i4);
                return iB;
            case R.styleable.AppCompatTheme_editTextStyle /* 68 */:
                if (i5 != 3) {
                    return i;
                }
                iB = a(a(i8), bArr, i, i2, (i3 & (-8)) | 4, zVar);
                Object object2 = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                objValueOf3 = zVar.f5711c;
                if (object2 != null) {
                    objValueOf3 = bl.a(object2, objValueOf3);
                }
                unsafe.putObject(t, j, objValueOf3);
                unsafe.putInt(t, j2, i4);
                return iB;
            default:
                return i;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x022f, code lost:
    
        if (r29.f5710b != 0) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0231, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0233, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0234, code lost:
    
        r12.a(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0237, code lost:
    
        if (r4 >= r19) goto L245;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0239, code lost:
    
        r6 = com.google.android.gms.f.d.y.a(r17, r4, r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x023f, code lost:
    
        if (r20 != r29.f5709a) goto L246;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0241, code lost:
    
        r4 = com.google.android.gms.f.d.y.b(r17, r6, r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0249, code lost:
    
        if (r29.f5710b == 0) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x0147, code lost:
    
        r12.add(com.google.android.gms.f.d.ad.a(r17, r1, r4));
        r1 = r1 + r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x0234, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0137, code lost:
    
        if (r4 == 0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0139, code lost:
    
        r12.add(com.google.android.gms.f.d.ad.f5365a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x013f, code lost:
    
        r12.add(com.google.android.gms.f.d.ad.a(r17, r1, r4));
        r1 = r1 + r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0147, code lost:
    
        if (r1 >= r19) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0149, code lost:
    
        r4 = com.google.android.gms.f.d.y.a(r17, r1, r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x014f, code lost:
    
        if (r20 != r29.f5709a) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0151, code lost:
    
        r1 = com.google.android.gms.f.d.y.a(r17, r4, r29);
        r4 = r29.f5709a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0157, code lost:
    
        if (r4 != 0) goto L65;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:83:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01d0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:100:0x01de -> B:91:0x01b7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:132:0x0249 -> B:125:0x0231). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0157 -> B:64:0x0139). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:86:0x01a8 -> B:79:0x0189). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final int a(T r16, byte[] r17, int r18, int r19, int r20, int r21, int r22, int r23, long r24, int r26, long r27, com.google.android.gms.f.d.z r29) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 990
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.f.d.cw.a(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, com.google.android.gms.f.d.z):int");
    }

    private final <K, V> int a(T t, byte[] bArr, int i, int i2, int i3, int i4, long j, z zVar) throws IOException {
        Unsafe unsafe = f5491a;
        Object objB = b(i3);
        Object object = unsafe.getObject(t, j);
        if (this.s.c(object)) {
            Object objE = this.s.e(objB);
            this.s.a(objE, object);
            unsafe.putObject(t, j, objE);
            object = objE;
        }
        cl<?, ?> clVarF = this.s.f(objB);
        Map<?, ?> mapA = this.s.a(object);
        int iA = y.a(bArr, i, zVar);
        int i5 = zVar.f5709a;
        if (i5 < 0 || i5 > i2 - iA) {
            throw br.a();
        }
        int i6 = i5 + iA;
        K k = clVarF.f5484b;
        V v = clVarF.f5486d;
        while (iA < i6) {
            int iA2 = iA + 1;
            int i7 = bArr[iA];
            if (i7 < 0) {
                iA2 = y.a(i7, bArr, iA2, zVar);
                i7 = zVar.f5709a;
            }
            int i8 = iA2;
            int i9 = i7 >>> 3;
            int i10 = i7 & 7;
            if (i9 != 1) {
                if (i9 == 2 && i10 == clVarF.f5485c.b()) {
                    iA = a(bArr, i8, i2, clVarF.f5485c, clVarF.f5486d.getClass(), zVar);
                    v = zVar.f5711c;
                } else {
                    iA = y.a(i7, bArr, i8, i2, zVar);
                }
            } else if (i10 == clVarF.f5483a.b()) {
                iA = a(bArr, i8, i2, clVarF.f5483a, (Class<?>) null, zVar);
                k = (K) zVar.f5711c;
            } else {
                iA = y.a(i7, bArr, i8, i2, zVar);
            }
        }
        if (iA != i6) {
            throw br.d();
        }
        mapA.put(k, v);
        return i6;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:19:0x0068. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0370 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final int a(T r27, byte[] r28, int r29, int r30, int r31, com.google.android.gms.f.d.z r32) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1070
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.f.d.cw.a(java.lang.Object, byte[], int, int, int, com.google.android.gms.f.d.z):int");
    }

    private static int a(byte[] bArr, int i, int i2, er erVar, Class<?> cls, z zVar) throws IOException {
        int iB;
        Object objValueOf;
        Object objValueOf2;
        Object objValueOf3;
        int iB2;
        long jA;
        switch (cx.f5495a[erVar.ordinal()]) {
            case 1:
                iB = y.b(bArr, i, zVar);
                objValueOf = Boolean.valueOf(zVar.f5710b != 0);
                zVar.f5711c = objValueOf;
                return iB;
            case 2:
                return y.e(bArr, i, zVar);
            case 3:
                objValueOf2 = Double.valueOf(y.c(bArr, i));
                zVar.f5711c = objValueOf2;
                return i + 8;
            case 4:
            case 5:
                objValueOf3 = Integer.valueOf(y.a(bArr, i));
                zVar.f5711c = objValueOf3;
                return i + 4;
            case 6:
            case 7:
                objValueOf2 = Long.valueOf(y.b(bArr, i));
                zVar.f5711c = objValueOf2;
                return i + 8;
            case 8:
                objValueOf3 = Float.valueOf(y.d(bArr, i));
                zVar.f5711c = objValueOf3;
                return i + 4;
            case 9:
            case 10:
            case 11:
                iB = y.a(bArr, i, zVar);
                iB2 = zVar.f5709a;
                objValueOf = Integer.valueOf(iB2);
                zVar.f5711c = objValueOf;
                return iB;
            case 12:
            case 13:
                iB = y.b(bArr, i, zVar);
                jA = zVar.f5710b;
                objValueOf = Long.valueOf(jA);
                zVar.f5711c = objValueOf;
                return iB;
            case 14:
                return a((dk) df.a().a((Class) cls), bArr, i, i2, zVar);
            case 15:
                iB = y.a(bArr, i, zVar);
                iB2 = am.b(zVar.f5709a);
                objValueOf = Integer.valueOf(iB2);
                zVar.f5711c = objValueOf;
                return iB;
            case 16:
                iB = y.b(bArr, i, zVar);
                jA = am.a(zVar.f5710b);
                objValueOf = Long.valueOf(jA);
                zVar.f5711c = objValueOf;
                return iB;
            case 17:
                return y.d(bArr, i, zVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    static <T> cw<T> a(Class<T> cls, cq cqVar, da daVar, cb cbVar, ec<?, ?> ecVar, aw<?> awVar, cn cnVar) {
        int iK;
        int i;
        int i2;
        int iA;
        int iJ;
        int iA2;
        if (!(cqVar instanceof dh)) {
            ((dx) cqVar).a();
            throw new NoSuchMethodError();
        }
        dh dhVar = (dh) cqVar;
        boolean z = dhVar.a() == bj.g.i;
        if (dhVar.g() == 0) {
            iK = 0;
            i = 0;
            i2 = 0;
        } else {
            int iE = dhVar.e();
            int iF = dhVar.f();
            iK = dhVar.k();
            i = iE;
            i2 = iF;
        }
        int[] iArr = new int[iK << 2];
        Object[] objArr = new Object[iK << 1];
        int[] iArr2 = dhVar.h() > 0 ? new int[dhVar.h()] : null;
        int[] iArr3 = dhVar.i() > 0 ? new int[dhVar.i()] : null;
        di diVarD = dhVar.d();
        if (diVarD.a()) {
            int iB = diVarD.b();
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                if (iB >= dhVar.l() || i3 >= ((iB - i) << 2)) {
                    if (diVarD.d()) {
                        iA = (int) ej.a(diVarD.e());
                        iA2 = (int) ej.a(diVarD.f());
                        iJ = 0;
                    } else {
                        iA = (int) ej.a(diVarD.g());
                        if (diVarD.h()) {
                            iA2 = (int) ej.a(diVarD.i());
                            iJ = diVarD.j();
                        } else {
                            iJ = 0;
                            iA2 = 0;
                        }
                    }
                    iArr[i3] = diVarD.b();
                    int i6 = i3 + 1;
                    iArr[i6] = (diVarD.l() ? 536870912 : 0) | (diVarD.k() ? SQLiteDatabase.CREATE_IF_NECESSARY : 0) | (diVarD.c() << 20) | iA;
                    iArr[i3 + 2] = (iJ << 20) | iA2;
                    if (diVarD.o() != null) {
                        int i7 = (i3 / 4) << 1;
                        objArr[i7] = diVarD.o();
                        if (diVarD.m() != null) {
                            objArr[i7 + 1] = diVarD.m();
                        } else if (diVarD.n() != null) {
                            objArr[i7 + 1] = diVarD.n();
                        }
                    } else if (diVarD.m() != null) {
                        objArr[((i3 / 4) << 1) + 1] = diVarD.m();
                    } else if (diVarD.n() != null) {
                        objArr[((i3 / 4) << 1) + 1] = diVarD.n();
                    }
                    int iC = diVarD.c();
                    if (iC == be.MAP.ordinal()) {
                        iArr2[i4] = i3;
                        i4++;
                    } else if (iC >= 18 && iC <= 49) {
                        iArr3[i5] = iArr[i6] & 1048575;
                        i5++;
                    }
                    if (!diVarD.a()) {
                        break;
                    }
                    iB = diVarD.b();
                } else {
                    for (int i8 = 0; i8 < 4; i8++) {
                        iArr[i3 + i8] = -1;
                    }
                }
                i3 += 4;
            }
        }
        return new cw<>(iArr, objArr, i, i2, dhVar.l(), dhVar.c(), z, false, dhVar.j(), iArr2, iArr3, daVar, cbVar, ecVar, awVar, cnVar);
    }

    private final dk a(int i) {
        int i2 = (i / 4) << 1;
        dk dkVar = (dk) this.f5493c[i2];
        if (dkVar != null) {
            return dkVar;
        }
        dk<T> dkVarA = df.a().a((Class) this.f5493c[i2 + 1]);
        this.f5493c[i2] = dkVarA;
        return dkVarA;
    }

    private final <K, V, UT, UB> UB a(int i, int i2, Map<K, V> map, bn<?> bnVar, UB ub, ec<UT, UB> ecVar) {
        cl<?, ?> clVarF = this.s.f(b(i));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (bnVar.a(((Integer) next.getValue()).intValue()) == null) {
                if (ub == null) {
                    ub = ecVar.a();
                }
                ai aiVarB = ad.b(ck.a(clVarF, next.getKey(), next.getValue()));
                try {
                    ck.a(aiVarB.b(), clVarF, next.getKey(), next.getValue());
                    ecVar.a(ub, i2, aiVarB.a());
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return ub;
    }

    private static <E> List<E> a(Object obj, long j) {
        return (List) ej.f(obj, j);
    }

    private static void a(int i, Object obj, ex exVar) throws IOException {
        if (obj instanceof String) {
            exVar.a(i, (String) obj);
        } else {
            exVar.a(i, (ad) obj);
        }
    }

    private static <UT, UB> void a(ec<UT, UB> ecVar, T t, ex exVar) throws IOException {
        ecVar.a(ecVar.a(t), exVar);
    }

    private final <K, V> void a(ex exVar, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            exVar.a(i, this.s.f(b(i2)), this.s.b(obj));
        }
    }

    private final void a(T t, T t2, int i) {
        long jD = d(i) & 1048575;
        if (a((Object) t2, i)) {
            Object objF = ej.f(t, jD);
            Object objF2 = ej.f(t2, jD);
            if (objF != null && objF2 != null) {
                ej.a(t, jD, bl.a(objF, objF2));
                b((Object) t, i);
            } else if (objF2 != null) {
                ej.a(t, jD, objF2);
                b((Object) t, i);
            }
        }
    }

    private final boolean a(T t, int i) {
        if (!this.j) {
            int iE = e(i);
            return (ej.a(t, (long) (iE & 1048575)) & (1 << (iE >>> 20))) != 0;
        }
        int iD = d(i);
        long j = iD & 1048575;
        switch ((iD & 267386880) >>> 20) {
            case 0:
                return ej.e(t, j) != 0.0d;
            case 1:
                return ej.d(t, j) != 0.0f;
            case 2:
                return ej.b(t, j) != 0;
            case 3:
                return ej.b(t, j) != 0;
            case 4:
                return ej.a(t, j) != 0;
            case 5:
                return ej.b(t, j) != 0;
            case 6:
                return ej.a(t, j) != 0;
            case 7:
                return ej.c(t, j);
            case 8:
                Object objF = ej.f(t, j);
                if (objF instanceof String) {
                    return !((String) objF).isEmpty();
                }
                if (objF instanceof ad) {
                    return !ad.f5365a.equals(objF);
                }
                throw new IllegalArgumentException();
            case 9:
                return ej.f(t, j) != null;
            case 10:
                return !ad.f5365a.equals(ej.f(t, j));
            case 11:
                return ej.a(t, j) != 0;
            case 12:
                return ej.a(t, j) != 0;
            case 13:
                return ej.a(t, j) != 0;
            case 14:
                return ej.b(t, j) != 0;
            case 15:
                return ej.a(t, j) != 0;
            case 16:
                return ej.b(t, j) != 0;
            case 17:
                return ej.f(t, j) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean a(T t, int i, int i2) {
        return ej.a(t, (long) (e(i2) & 1048575)) == i;
    }

    private final boolean a(T t, int i, int i2, int i3) {
        return this.j ? a((Object) t, i) : (i2 & i3) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean a(Object obj, int i, dk dkVar) {
        return dkVar.d(ej.f(obj, i & 1048575));
    }

    private static <T> double b(T t, long j) {
        return ((Double) ej.f(t, j)).doubleValue();
    }

    private final Object b(int i) {
        return this.f5493c[(i / 4) << 1];
    }

    private final void b(T t, int i) {
        if (this.j) {
            return;
        }
        int iE = e(i);
        long j = iE & 1048575;
        ej.a((Object) t, j, ej.a(t, j) | (1 << (iE >>> 20)));
    }

    private final void b(T t, int i, int i2) {
        ej.a((Object) t, e(i2) & 1048575, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void b(T r19, com.google.android.gms.f.d.ex r20) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1342
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.f.d.cw.b(java.lang.Object, com.google.android.gms.f.d.ex):void");
    }

    private final void b(T t, T t2, int i) {
        int iD = d(i);
        int i2 = this.f5492b[i];
        long j = iD & 1048575;
        if (a(t2, i2, i)) {
            Object objF = ej.f(t, j);
            Object objF2 = ej.f(t2, j);
            if (objF != null && objF2 != null) {
                ej.a(t, j, bl.a(objF, objF2));
                b(t, i2, i);
            } else if (objF2 != null) {
                ej.a(t, j, objF2);
                b(t, i2, i);
            }
        }
    }

    private static <T> float c(T t, long j) {
        return ((Float) ej.f(t, j)).floatValue();
    }

    private final bn<?> c(int i) {
        return (bn) this.f5493c[((i / 4) << 1) + 1];
    }

    private final boolean c(T t, T t2, int i) {
        return a((Object) t, i) == a((Object) t2, i);
    }

    private final int d(int i) {
        return this.f5492b[i + 1];
    }

    private static <T> int d(T t, long j) {
        return ((Integer) ej.f(t, j)).intValue();
    }

    private final int e(int i) {
        return this.f5492b[i + 2];
    }

    private static <T> long e(T t, long j) {
        return ((Long) ej.f(t, j)).longValue();
    }

    private static ed e(Object obj) {
        bj bjVar = (bj) obj;
        ed edVar = bjVar.zzjp;
        if (edVar != ed.a()) {
            return edVar;
        }
        ed edVarB = ed.b();
        bjVar.zzjp = edVarB;
        return edVarB;
    }

    private final int f(int i) {
        int i2 = this.f5494d;
        if (i >= i2) {
            int i3 = this.f;
            if (i < i3) {
                int i4 = (i - i2) << 2;
                if (this.f5492b[i4] == i) {
                    return i4;
                }
                return -1;
            }
            if (i <= this.e) {
                int i5 = i3 - i2;
                int length = (this.f5492b.length / 4) - 1;
                while (i5 <= length) {
                    int i6 = (length + i5) >>> 1;
                    int i7 = i6 << 2;
                    int i8 = this.f5492b[i7];
                    if (i == i8) {
                        return i7;
                    }
                    if (i < i8) {
                        length = i6 - 1;
                    } else {
                        i5 = i6 + 1;
                    }
                }
            }
        }
        return -1;
    }

    private static <T> boolean f(T t, long j) {
        return ((Boolean) ej.f(t, j)).booleanValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e2 A[PHI: r3
      0x00e2: PHI (r3v13 java.lang.Object) = (r3v11 java.lang.Object), (r3v14 java.lang.Object) binds: [B:67:0x00e0, B:62:0x00ce] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.f.d.dk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int a(T r9) {
        /*
            Method dump skipped, instruction units count: 476
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.f.d.cw.a(java.lang.Object):int");
    }

    @Override // com.google.android.gms.f.d.dk
    public final T a() {
        return (T) this.o.a(this.g);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0842  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x08bd  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x08d0  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x08e5  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    @Override // com.google.android.gms.f.d.dk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(T r14, com.google.android.gms.f.d.ex r15) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 2736
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.f.d.cw.a(java.lang.Object, com.google.android.gms.f.d.ex):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x0164, code lost:
    
        if (r0 == r15) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0188, code lost:
    
        if (r0 == r15) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01a1, code lost:
    
        if (r0 == r15) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01a3, code lost:
    
        r2 = r0;
     */
    @Override // com.google.android.gms.f.d.dk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(T r23, byte[] r24, int r25, int r26, com.google.android.gms.f.d.z r27) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 518
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.f.d.cw.a(java.lang.Object, byte[], int, int, com.google.android.gms.f.d.z):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01a2  */
    @Override // com.google.android.gms.f.d.dk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(T r10, T r11) {
        /*
            Method dump skipped, instruction units count: 610
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.f.d.cw.a(java.lang.Object, java.lang.Object):boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x0414, code lost:
    
        if (a(r20, r15, r5) != false) goto L394;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x0434, code lost:
    
        if (a(r20, r15, r5) != false) goto L405;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x043c, code lost:
    
        if (a(r20, r15, r5) != false) goto L408;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x045c, code lost:
    
        if (a(r20, r15, r5) != false) goto L420;
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x0464, code lost:
    
        if (a(r20, r15, r5) != false) goto L424;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x047c, code lost:
    
        if (a(r20, r15, r5) != false) goto L433;
     */
    /* JADX WARN: Code restructure failed: missing block: B:393:0x06b4, code lost:
    
        if ((r12 & r18) != 0) goto L394;
     */
    /* JADX WARN: Code restructure failed: missing block: B:394:0x06b6, code lost:
    
        r4 = com.google.android.gms.f.d.ap.c(r15, (com.google.android.gms.f.d.cs) r2.getObject(r20, r10), a(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:404:0x06e1, code lost:
    
        if ((r12 & r18) != 0) goto L405;
     */
    /* JADX WARN: Code restructure failed: missing block: B:405:0x06e3, code lost:
    
        r4 = com.google.android.gms.f.d.ap.h(r15, 0L);
     */
    /* JADX WARN: Code restructure failed: missing block: B:407:0x06ec, code lost:
    
        if ((r12 & r18) != 0) goto L408;
     */
    /* JADX WARN: Code restructure failed: missing block: B:408:0x06ee, code lost:
    
        r9 = com.google.android.gms.f.d.ap.j(r15, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:419:0x0711, code lost:
    
        if ((r12 & r18) != 0) goto L420;
     */
    /* JADX WARN: Code restructure failed: missing block: B:420:0x0713, code lost:
    
        r4 = r2.getObject(r20, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:423:0x0720, code lost:
    
        if ((r12 & r18) != 0) goto L424;
     */
    /* JADX WARN: Code restructure failed: missing block: B:424:0x0722, code lost:
    
        r4 = com.google.android.gms.f.d.dm.a(r15, r2.getObject(r20, r10), a(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:432:0x0747, code lost:
    
        if ((r12 & r18) != 0) goto L433;
     */
    /* JADX WARN: Code restructure failed: missing block: B:433:0x0749, code lost:
    
        r4 = com.google.android.gms.f.d.ap.b(r15, true);
     */
    /* JADX WARN: Removed duplicated region for block: B:142:0x020d A[PHI: r5
      0x020d: PHI (r5v71 int) = 
      (r5v34 int)
      (r5v37 int)
      (r5v40 int)
      (r5v43 int)
      (r5v46 int)
      (r5v49 int)
      (r5v52 int)
      (r5v55 int)
      (r5v58 int)
      (r5v61 int)
      (r5v64 int)
      (r5v67 int)
      (r5v70 int)
      (r5v75 int)
     binds: [B:141:0x020b, B:136:0x01fa, B:131:0x01e9, B:126:0x01d8, B:121:0x01c7, B:116:0x01b6, B:111:0x01a5, B:106:0x0193, B:101:0x0181, B:96:0x016f, B:91:0x015d, B:86:0x014b, B:81:0x0139, B:76:0x0127] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x030a A[PHI: r5
      0x030a: PHI (r5v94 java.lang.Object) = (r5v12 java.lang.Object), (r5v92 java.lang.Object), (r5v96 java.lang.Object) binds: [B:193:0x0331, B:45:0x00ab, B:185:0x0306] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0334 A[PHI: r5
      0x0334: PHI (r5v90 java.lang.Object) = (r5v12 java.lang.Object), (r5v92 java.lang.Object) binds: [B:193:0x0331, B:45:0x00ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:374:0x05fa A[PHI: r4
      0x05fa: PHI (r4v105 int) = 
      (r4v68 int)
      (r4v71 int)
      (r4v74 int)
      (r4v77 int)
      (r4v80 int)
      (r4v83 int)
      (r4v86 int)
      (r4v89 int)
      (r4v92 int)
      (r4v95 int)
      (r4v98 int)
      (r4v101 int)
      (r4v104 int)
      (r4v109 int)
     binds: [B:373:0x05f8, B:368:0x05e7, B:363:0x05d6, B:358:0x05c5, B:353:0x05b4, B:348:0x05a3, B:343:0x0592, B:338:0x0580, B:333:0x056e, B:328:0x055c, B:323:0x054a, B:318:0x0538, B:313:0x0526, B:308:0x0514] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:390:0x06aa A[PHI: r6
      0x06aa: PHI (r6v4 int) = 
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v13 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v14 int)
      (r6v1 int)
     binds: [B:245:0x040b, B:435:0x0751, B:432:0x0747, B:426:0x0732, B:423:0x0720, B:419:0x0711, B:415:0x0704, B:411:0x06f7, B:407:0x06ec, B:404:0x06e1, B:400:0x06d4, B:396:0x06c7, B:393:0x06b4, B:371:0x05f4, B:366:0x05e3, B:361:0x05d2, B:356:0x05c1, B:351:0x05b0, B:346:0x059f, B:341:0x058e, B:336:0x057c, B:331:0x056a, B:326:0x0558, B:321:0x0546, B:316:0x0534, B:311:0x0522, B:306:0x0510, B:301:0x04dc, B:298:0x04cf, B:295:0x04bf, B:292:0x04af, B:289:0x049f, B:286:0x0491, B:283:0x0484, B:280:0x047c, B:275:0x046c, B:272:0x0464, B:269:0x045c, B:266:0x0450, B:263:0x0444, B:409:0x06f3, B:260:0x043c, B:257:0x0434, B:254:0x0428, B:251:0x041c, B:389:0x06a9, B:248:0x0414] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0717 A[PHI: r4
      0x0717: PHI (r4v140 java.lang.Object) = (r4v14 java.lang.Object), (r4v136 java.lang.Object), (r4v143 java.lang.Object) binds: [B:428:0x073a, B:277:0x0474, B:420:0x0713] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:430:0x073d A[PHI: r4
      0x073d: PHI (r4v132 java.lang.Object) = (r4v14 java.lang.Object), (r4v136 java.lang.Object) binds: [B:428:0x073a, B:277:0x0474] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.f.d.dk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int b(T r20) {
        /*
            Method dump skipped, instruction units count: 2290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.f.d.cw.b(java.lang.Object):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    @Override // com.google.android.gms.f.d.dk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(T r7, T r8) {
        /*
            Method dump skipped, instruction units count: 404
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.f.d.cw.b(java.lang.Object, java.lang.Object):void");
    }

    @Override // com.google.android.gms.f.d.dk
    public final void c(T t) {
        int[] iArr = this.m;
        if (iArr != null) {
            for (int i : iArr) {
                long jD = d(i) & 1048575;
                Object objF = ej.f(t, jD);
                if (objF != null) {
                    ej.a(t, jD, this.s.d(objF));
                }
            }
        }
        int[] iArr2 = this.n;
        if (iArr2 != null) {
            for (int i2 : iArr2) {
                this.p.a(t, i2);
            }
        }
        this.q.b(t);
        if (this.h) {
            this.r.c(t);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00c9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0109 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011d A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v10, types: [com.google.android.gms.f.d.dk] */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27, types: [com.google.android.gms.f.d.dk] */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    @Override // com.google.android.gms.f.d.dk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean d(T r17) {
        /*
            Method dump skipped, instruction units count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.f.d.cw.d(java.lang.Object):boolean");
    }
}
