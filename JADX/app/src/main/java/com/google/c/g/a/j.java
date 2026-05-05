package com.google.c.g.a;

import com.google.c.k;
import com.google.c.q;
import java.lang.reflect.Array;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.c.g.a.a.a f9416a = new com.google.c.g.a.a.a();

    private static int a(int i) {
        return 2 << i;
    }

    private static boolean a(int i, int i2, int i3) {
        return i2 + (-2) <= i && i <= i3 + 2;
    }

    public static com.google.c.c.e a(com.google.c.c.b bVar, q qVar, q qVar2, q qVar3, q qVar4, int i, int i2) throws k, com.google.c.g, com.google.c.d {
        f fVarA;
        g hVar;
        int i3;
        int i4;
        int i5;
        h hVarA = null;
        h hVarA2 = null;
        c cVar = new c(bVar, qVar, qVar2, qVar3, qVar4);
        boolean z = true;
        while (true) {
            if (qVar != null) {
                hVarA = a(bVar, cVar, qVar, true, i, i2);
            }
            if (qVar3 != null) {
                hVarA2 = a(bVar, cVar, qVar3, false, i, i2);
            }
            fVarA = a(hVarA, hVarA2);
            if (fVarA == null) {
                throw k.a();
            }
            c cVarE = fVarA.e();
            if (!z || cVarE == null || (cVarE.c() >= cVar.c() && cVarE.d() <= cVar.d())) {
                break;
            }
            cVar = cVarE;
            z = false;
        }
        fVarA.a(cVar);
        int iB = fVarA.b() + 1;
        fVarA.a(0, hVarA);
        fVarA.a(iB, hVarA2);
        boolean z2 = hVarA != null;
        int iMin = i;
        int iMax = i2;
        for (int i6 = 1; i6 <= iB; i6++) {
            int i7 = z2 ? i6 : iB - i6;
            if (fVarA.a(i7) == null) {
                if (i7 == 0 || i7 == iB) {
                    hVar = new h(cVar, i7 == 0);
                } else {
                    hVar = new g(cVar);
                }
                fVarA.a(i7, hVar);
                int i8 = -1;
                int iC = cVar.c();
                int i9 = -1;
                while (iC <= cVar.d()) {
                    int iA = a(fVarA, i7, iC, z2);
                    if (iA >= 0 && iA <= cVar.b()) {
                        i5 = iA;
                    } else if (i9 != i8) {
                        i5 = i9;
                    } else {
                        i3 = i9;
                        i4 = iC;
                        i9 = i3;
                        iC = i4 + 1;
                        i8 = -1;
                    }
                    i3 = i9;
                    int i10 = iC;
                    d dVarA = a(bVar, cVar.a(), cVar.b(), z2, i5, i10, iMin, iMax);
                    i4 = i10;
                    if (dVarA != null) {
                        hVar.a(i4, dVarA);
                        iMin = Math.min(iMin, dVarA.c());
                        iMax = Math.max(iMax, dVarA.c());
                        i9 = i5;
                    } else {
                        i9 = i3;
                    }
                    iC = i4 + 1;
                    i8 = -1;
                }
            }
        }
        return a(fVarA);
    }

    private static f a(h hVar, h hVar2) throws k {
        a aVarB;
        if ((hVar == null && hVar2 == null) || (aVarB = b(hVar, hVar2)) == null) {
            return null;
        }
        return new f(aVarB, c.a(a(hVar), a(hVar2)));
    }

    private static c a(h hVar) throws k {
        int[] iArrC;
        if (hVar == null || (iArrC = hVar.c()) == null) {
            return null;
        }
        int iA = a(iArrC);
        int i = 0;
        int i2 = 0;
        for (int i3 : iArrC) {
            i2 += iA - i3;
            if (i3 > 0) {
                break;
            }
        }
        d[] dVarArrB = hVar.b();
        for (int i4 = 0; i2 > 0 && dVarArrB[i4] == null; i4++) {
            i2--;
        }
        for (int length = iArrC.length - 1; length >= 0; length--) {
            i += iA - iArrC[length];
            if (iArrC[length] > 0) {
                break;
            }
        }
        for (int length2 = dVarArrB.length - 1; i > 0 && dVarArrB[length2] == null; length2--) {
            i--;
        }
        return hVar.a().a(i2, i, hVar.e());
    }

    private static int a(int[] iArr) {
        int iMax = -1;
        for (int i : iArr) {
            iMax = Math.max(iMax, i);
        }
        return iMax;
    }

    private static a b(h hVar, h hVar2) {
        a aVarD;
        a aVarD2;
        if (hVar == null || (aVarD = hVar.d()) == null) {
            if (hVar2 == null) {
                return null;
            }
            return hVar2.d();
        }
        if (hVar2 == null || (aVarD2 = hVar2.d()) == null || aVarD.a() == aVarD2.a() || aVarD.b() == aVarD2.b() || aVarD.c() == aVarD2.c()) {
            return aVarD;
        }
        return null;
    }

    private static h a(com.google.c.c.b bVar, c cVar, q qVar, boolean z, int i, int i2) {
        int iE;
        h hVar = new h(cVar, z);
        int i3 = 0;
        while (i3 < 2) {
            int i4 = i3 == 0 ? 1 : -1;
            int iA = (int) qVar.a();
            for (int iB = (int) qVar.b(); iB <= cVar.d() && iB >= cVar.c(); iB += i4) {
                d dVarA = a(bVar, 0, bVar.e(), z, iA, iB, i, i2);
                if (dVarA != null) {
                    hVar.a(iB, dVarA);
                    if (z) {
                        iE = dVarA.d();
                    } else {
                        iE = dVarA.e();
                    }
                    iA = iE;
                }
            }
            i3++;
        }
        return hVar;
    }

    private static void a(f fVar, b[][] bVarArr) throws k {
        b bVar = bVarArr[0][1];
        int[] iArrA = bVar.a();
        int iB = (fVar.b() * fVar.c()) - a(fVar.d());
        if (iArrA.length == 0) {
            if (iB <= 0 || iB > 928) {
                throw k.a();
            }
            bVar.a(iB);
            return;
        }
        if (iArrA[0] == iB || iB <= 0 || iB > 928) {
            return;
        }
        bVar.a(iB);
    }

    private static com.google.c.c.e a(f fVar) throws k, com.google.c.g, com.google.c.d {
        b[][] bVarArrB = b(fVar);
        a(fVar, bVarArrB);
        ArrayList arrayList = new ArrayList();
        int[] iArr = new int[fVar.c() * fVar.b()];
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i = 0; i < fVar.c(); i++) {
            int i2 = 0;
            while (i2 < fVar.b()) {
                int i3 = i2 + 1;
                int[] iArrA = bVarArrB[i][i3].a();
                int iB = (fVar.b() * i) + i2;
                if (iArrA.length == 0) {
                    arrayList.add(Integer.valueOf(iB));
                } else if (iArrA.length == 1) {
                    iArr[iB] = iArrA[0];
                } else {
                    arrayList3.add(Integer.valueOf(iB));
                    arrayList2.add(iArrA);
                }
                i2 = i3;
            }
        }
        int size = arrayList2.size();
        int[][] iArr2 = new int[size][];
        for (int i4 = 0; i4 < size; i4++) {
            iArr2[i4] = (int[]) arrayList2.get(i4);
        }
        return a(fVar.d(), iArr, com.google.c.g.a.a(arrayList), com.google.c.g.a.a(arrayList3), iArr2);
    }

    private static com.google.c.c.e a(int i, int[] iArr, int[] iArr2, int[] iArr3, int[][] iArr4) throws com.google.c.g, com.google.c.d {
        int length = iArr3.length;
        int[] iArr5 = new int[length];
        int i2 = 100;
        while (true) {
            int i3 = i2 - 1;
            if (i2 > 0) {
                for (int i4 = 0; i4 < length; i4++) {
                    iArr[iArr3[i4]] = iArr4[i4][iArr5[i4]];
                }
                try {
                    return a(iArr, i, iArr2);
                } catch (com.google.c.d unused) {
                    if (length == 0) {
                        throw com.google.c.d.a();
                    }
                    int i5 = 0;
                    while (true) {
                        if (i5 >= length) {
                            break;
                        }
                        if (iArr5[i5] < iArr4[i5].length - 1) {
                            iArr5[i5] = iArr5[i5] + 1;
                            break;
                        }
                        iArr5[i5] = 0;
                        if (i5 == length - 1) {
                            throw com.google.c.d.a();
                        }
                        i5++;
                    }
                    i2 = i3;
                }
            } else {
                throw com.google.c.d.a();
            }
        }
    }

    private static b[][] b(f fVar) {
        int iH;
        b[][] bVarArr = (b[][]) Array.newInstance((Class<?>) b.class, fVar.c(), fVar.b() + 2);
        for (int i = 0; i < bVarArr.length; i++) {
            for (int i2 = 0; i2 < bVarArr[i].length; i2++) {
                bVarArr[i][i2] = new b();
            }
        }
        int i3 = 0;
        for (g gVar : fVar.a()) {
            if (gVar != null) {
                for (d dVar : gVar.b()) {
                    if (dVar != null && (iH = dVar.h()) >= 0 && iH < bVarArr.length) {
                        bVarArr[iH][i3].a(dVar.g());
                    }
                }
            }
            i3++;
        }
        return bVarArr;
    }

    private static boolean a(f fVar, int i) {
        return i >= 0 && i <= fVar.b() + 1;
    }

    private static int a(f fVar, int i, int i2, boolean z) {
        int i3 = z ? 1 : -1;
        int i4 = i - i3;
        d dVarC = a(fVar, i4) ? fVar.a(i4).c(i2) : null;
        if (dVarC != null) {
            return z ? dVarC.e() : dVarC.d();
        }
        d dVarA = fVar.a(i).a(i2);
        if (dVarA != null) {
            return z ? dVarA.d() : dVarA.e();
        }
        if (a(fVar, i4)) {
            dVarA = fVar.a(i4).a(i2);
        }
        if (dVarA != null) {
            return z ? dVarA.e() : dVarA.d();
        }
        int i5 = 0;
        while (true) {
            i -= i3;
            if (a(fVar, i)) {
                for (d dVar : fVar.a(i).b()) {
                    if (dVar != null) {
                        return (z ? dVar.e() : dVar.d()) + (i3 * i5 * (dVar.e() - dVar.d()));
                    }
                }
                i5++;
            } else {
                c cVarE = fVar.e();
                return z ? cVarE.a() : cVarE.b();
            }
        }
    }

    private static d a(com.google.c.c.b bVar, int i, int i2, boolean z, int i3, int i4, int i5, int i6) {
        int i7;
        int iA;
        int iA2;
        int iB = b(bVar, i, i2, z, i3, i4);
        int[] iArrA = a(bVar, i, i2, z, iB, i4);
        if (iArrA == null) {
            return null;
        }
        int iA3 = com.google.c.c.a.a.a(iArrA);
        if (z) {
            i7 = iB + iA3;
        } else {
            for (int i8 = 0; i8 < iArrA.length / 2; i8++) {
                int i9 = iArrA[i8];
                iArrA[i8] = iArrA[(iArrA.length - 1) - i8];
                iArrA[(iArrA.length - 1) - i8] = i9;
            }
            iB -= iA3;
            i7 = iB;
        }
        if (a(iA3, i5, i6) && (iA2 = com.google.c.g.a.a((iA = i.a(iArrA)))) != -1) {
            return new d(iB, i7, c(iA), iA2);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int[] a(com.google.c.c.b r7, int r8, int r9, boolean r10, int r11, int r12) {
        /*
            r0 = 8
            int[] r1 = new int[r0]
            r2 = 1
            if (r10 == 0) goto L9
            r3 = 1
            goto La
        L9:
            r3 = -1
        La:
            r4 = 0
            r5 = r10
        Lc:
            if (r10 == 0) goto L11
            if (r11 >= r9) goto L27
            goto L13
        L11:
            if (r11 < r8) goto L27
        L13:
            if (r4 >= r0) goto L27
            boolean r6 = r7.a(r11, r12)
            if (r6 != r5) goto L22
            r6 = r1[r4]
            int r6 = r6 + r2
            r1[r4] = r6
            int r11 = r11 + r3
            goto Lc
        L22:
            int r4 = r4 + 1
            r5 = r5 ^ 1
            goto Lc
        L27:
            if (r4 == r0) goto L34
            if (r10 == 0) goto L2c
            r8 = r9
        L2c:
            if (r11 != r8) goto L32
            r7 = 7
            if (r4 != r7) goto L32
            goto L34
        L32:
            r7 = 0
            return r7
        L34:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.c.g.a.j.a(com.google.c.c.b, int, int, boolean, int, int):int[]");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0022, code lost:
    
        r0 = -r0;
        r8 = !r8;
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0022, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0022, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0022, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int b(com.google.c.c.b r5, int r6, int r7, boolean r8, int r9, int r10) {
        /*
            if (r8 == 0) goto L4
            r0 = -1
            goto L5
        L4:
            r0 = 1
        L5:
            r1 = 0
            r2 = r9
        L7:
            r3 = 2
            if (r1 >= r3) goto L28
        La:
            if (r8 == 0) goto Lf
            if (r2 < r6) goto L22
            goto L11
        Lf:
            if (r2 >= r7) goto L22
        L11:
            boolean r4 = r5.a(r2, r10)
            if (r8 != r4) goto L22
            int r4 = r9 - r2
            int r4 = java.lang.Math.abs(r4)
            if (r4 <= r3) goto L20
            return r9
        L20:
            int r2 = r2 + r0
            goto La
        L22:
            int r0 = -r0
            r8 = r8 ^ 1
            int r1 = r1 + 1
            goto L7
        L28:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.c.g.a.j.b(com.google.c.c.b, int, int, boolean, int, int):int");
    }

    private static com.google.c.c.e a(int[] iArr, int i, int[] iArr2) throws com.google.c.g, com.google.c.d {
        if (iArr.length == 0) {
            throw com.google.c.g.a();
        }
        int i2 = 1 << (i + 1);
        int iA = a(iArr, iArr2, i2);
        a(iArr, i2);
        com.google.c.c.e eVarA = e.a(iArr, String.valueOf(i));
        eVarA.a(Integer.valueOf(iA));
        eVarA.b(Integer.valueOf(iArr2.length));
        return eVarA;
    }

    private static int a(int[] iArr, int[] iArr2, int i) throws com.google.c.d {
        if ((iArr2 != null && iArr2.length > (i / 2) + 3) || i < 0 || i > 512) {
            throw com.google.c.d.a();
        }
        return f9416a.a(iArr, i, iArr2);
    }

    private static void a(int[] iArr, int i) throws com.google.c.g {
        if (iArr.length < 4) {
            throw com.google.c.g.a();
        }
        int i2 = iArr[0];
        if (i2 > iArr.length) {
            throw com.google.c.g.a();
        }
        if (i2 == 0) {
            if (i < iArr.length) {
                iArr[0] = iArr.length - i;
                return;
            }
            throw com.google.c.g.a();
        }
    }

    private static int[] b(int i) {
        int[] iArr = new int[8];
        int i2 = 0;
        int i3 = 7;
        while (true) {
            int i4 = i & 1;
            if (i4 != i2) {
                i3--;
                if (i3 < 0) {
                    return iArr;
                }
                i2 = i4;
            }
            iArr[i3] = iArr[i3] + 1;
            i >>= 1;
        }
    }

    private static int c(int i) {
        return b(b(i));
    }

    private static int b(int[] iArr) {
        return ((((iArr[0] - iArr[2]) + iArr[4]) - iArr[6]) + 9) % 9;
    }
}
