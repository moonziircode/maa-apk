package com.google.c.f.a;

import com.google.c.k;
import com.google.c.o;
import com.google.c.q;
import com.google.c.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f9337a = {1, 10, 34, 70, 126};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f9338b = {4, 20, 48, 81};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f9339c = {0, 161, 961, 2015, 2715};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f9340d = {0, 336, 1036, 1516};
    private static final int[] e = {8, 6, 4, 3, 1};
    private static final int[] f = {2, 4, 6, 8};
    private static final int[][] g = {new int[]{3, 8, 2, 1}, new int[]{3, 5, 5, 1}, new int[]{3, 3, 7, 1}, new int[]{3, 1, 9, 1}, new int[]{2, 7, 4, 1}, new int[]{2, 5, 6, 1}, new int[]{2, 3, 8, 1}, new int[]{1, 5, 7, 1}, new int[]{1, 3, 9, 1}};
    private final List<d> h = new ArrayList();
    private final List<d> i = new ArrayList();

    @Override // com.google.c.f.k
    public o a(int i, com.google.c.c.a aVar, Map<com.google.c.e, ?> map) throws k {
        a(this.h, a(aVar, false, i, map));
        aVar.e();
        a(this.i, a(aVar, true, i, map));
        aVar.e();
        for (d dVar : this.h) {
            if (dVar.d() > 1) {
                for (d dVar2 : this.i) {
                    if (dVar2.d() > 1 && b(dVar, dVar2)) {
                        return a(dVar, dVar2);
                    }
                }
            }
        }
        throw k.a();
    }

    private static void a(Collection<d> collection, d dVar) {
        if (dVar == null) {
            return;
        }
        boolean z = false;
        Iterator<d> it = collection.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            d next = it.next();
            if (next.a() == dVar.a()) {
                next.e();
                z = true;
                break;
            }
        }
        if (z) {
            return;
        }
        collection.add(dVar);
    }

    @Override // com.google.c.f.k, com.google.c.m
    public void a() {
        this.h.clear();
        this.i.clear();
    }

    private static o a(d dVar, d dVar2) {
        String strValueOf = String.valueOf((((long) dVar.a()) * 4537077) + ((long) dVar2.a()));
        StringBuilder sb = new StringBuilder(14);
        for (int length = 13 - strValueOf.length(); length > 0; length--) {
            sb.append('0');
        }
        sb.append(strValueOf);
        int i = 0;
        for (int i2 = 0; i2 < 13; i2++) {
            int iCharAt = sb.charAt(i2) - '0';
            if ((i2 & 1) == 0) {
                iCharAt *= 3;
            }
            i += iCharAt;
        }
        int i3 = 10 - (i % 10);
        if (i3 == 10) {
            i3 = 0;
        }
        sb.append(i3);
        q[] qVarArrC = dVar.c().c();
        q[] qVarArrC2 = dVar2.c().c();
        return new o(sb.toString(), null, new q[]{qVarArrC[0], qVarArrC[1], qVarArrC2[0], qVarArrC2[1]}, com.google.c.a.RSS_14);
    }

    private static boolean b(d dVar, d dVar2) {
        int iB = (dVar.b() + (dVar2.b() * 16)) % 79;
        int iA = (dVar.c().a() * 9) + dVar2.c().a();
        if (iA > 72) {
            iA--;
        }
        if (iA > 8) {
            iA--;
        }
        return iB == iA;
    }

    private d a(com.google.c.c.a aVar, boolean z, int i, Map<com.google.c.e, ?> map) {
        try {
            c cVarA = a(aVar, i, z, a(aVar, z));
            r rVar = map == null ? null : (r) map.get(com.google.c.e.NEED_RESULT_POINT_CALLBACK);
            if (rVar != null) {
                int[] iArrB = cVarA.b();
                float fA = ((iArrB[0] + iArrB[1]) - 1) / 2.0f;
                if (z) {
                    fA = (aVar.a() - 1) - fA;
                }
                rVar.a(new q(fA, i));
            }
            b bVarA = a(aVar, cVarA, true);
            b bVarA2 = a(aVar, cVarA, false);
            return new d((bVarA.a() * 1597) + bVarA2.a(), bVarA.b() + (bVarA2.b() * 4), cVarA);
        } catch (k unused) {
            return null;
        }
    }

    private b a(com.google.c.c.a aVar, c cVar, boolean z) throws k {
        int[] iArrC = c();
        Arrays.fill(iArrC, 0);
        if (z) {
            b(aVar, cVar.b()[0], iArrC);
        } else {
            a(aVar, cVar.b()[1], iArrC);
            int i = 0;
            for (int length = iArrC.length - 1; i < length; length--) {
                int i2 = iArrC[i];
                iArrC[i] = iArrC[length];
                iArrC[length] = i2;
                i++;
            }
        }
        int i3 = z ? 16 : 15;
        float fA = com.google.c.c.a.a.a(iArrC) / i3;
        int[] iArrF = f();
        int[] iArrG = g();
        float[] fArrD = d();
        float[] fArrE = e();
        for (int i4 = 0; i4 < iArrC.length; i4++) {
            float f2 = iArrC[i4] / fA;
            int i5 = (int) (0.5f + f2);
            if (i5 <= 0) {
                i5 = 1;
            } else if (i5 > 8) {
                i5 = 8;
            }
            int i6 = i4 / 2;
            if ((i4 & 1) == 0) {
                iArrF[i6] = i5;
                fArrD[i6] = f2 - i5;
            } else {
                iArrG[i6] = i5;
                fArrE[i6] = f2 - i5;
            }
        }
        a(z, i3);
        int i7 = 0;
        int i8 = 0;
        for (int length2 = iArrF.length - 1; length2 >= 0; length2--) {
            i7 = (i7 * 9) + iArrF[length2];
            i8 += iArrF[length2];
        }
        int i9 = 0;
        int i10 = 0;
        for (int length3 = iArrG.length - 1; length3 >= 0; length3--) {
            i9 = (i9 * 9) + iArrG[length3];
            i10 += iArrG[length3];
        }
        int i11 = i7 + (i9 * 3);
        if (!z) {
            if ((i10 & 1) != 0 || i10 > 10 || i10 < 4) {
                throw k.a();
            }
            int i12 = (10 - i10) / 2;
            int i13 = f[i12];
            return new b((f.a(iArrG, 9 - i13, false) * f9338b[i12]) + f.a(iArrF, i13, true) + f9340d[i12], i11);
        }
        if ((i8 & 1) != 0 || i8 > 12 || i8 < 4) {
            throw k.a();
        }
        int i14 = (12 - i8) / 2;
        int i15 = e[i14];
        return new b((f.a(iArrF, i15, false) * f9337a[i14]) + f.a(iArrG, 9 - i15, true) + f9339c[i14], i11);
    }

    private int[] a(com.google.c.c.a aVar, boolean z) throws k {
        int[] iArrB = b();
        iArrB[0] = 0;
        iArrB[1] = 0;
        iArrB[2] = 0;
        iArrB[3] = 0;
        int iA = aVar.a();
        int i = 0;
        boolean z2 = false;
        while (i < iA) {
            z2 = !aVar.a(i);
            if (z == z2) {
                break;
            }
            i++;
        }
        int i2 = i;
        int i3 = 0;
        while (i < iA) {
            if (aVar.a(i) != z2) {
                iArrB[i3] = iArrB[i3] + 1;
            } else {
                if (i3 != 3) {
                    i3++;
                } else {
                    if (a(iArrB)) {
                        return new int[]{i2, i};
                    }
                    i2 += iArrB[0] + iArrB[1];
                    iArrB[0] = iArrB[2];
                    iArrB[1] = iArrB[3];
                    iArrB[2] = 0;
                    iArrB[3] = 0;
                    i3--;
                }
                iArrB[i3] = 1;
                z2 = !z2;
            }
            i++;
        }
        throw k.a();
    }

    private c a(com.google.c.c.a aVar, int i, boolean z, int[] iArr) throws k {
        int iA;
        int i2;
        boolean zA = aVar.a(iArr[0]);
        int i3 = iArr[0] - 1;
        while (i3 >= 0 && zA != aVar.a(i3)) {
            i3--;
        }
        int i4 = i3 + 1;
        int i5 = iArr[0] - i4;
        int[] iArrB = b();
        System.arraycopy(iArrB, 0, iArrB, 1, iArrB.length - 1);
        iArrB[0] = i5;
        int iA2 = a(iArrB, g);
        int i6 = iArr[1];
        if (z) {
            int iA3 = (aVar.a() - 1) - i4;
            iA = (aVar.a() - 1) - i6;
            i2 = iA3;
        } else {
            iA = i6;
            i2 = i4;
        }
        return new c(iA2, new int[]{i4, iArr[1]}, i2, iA, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x003f A[PHI: r6 r7
      0x003f: PHI (r6v6 boolean) = (r6v3 boolean), (r6v13 boolean) binds: [B:26:0x003d, B:13:0x0025] A[DONT_GENERATE, DONT_INLINE]
      0x003f: PHI (r7v4 boolean) = (r7v1 boolean), (r7v11 boolean) binds: [B:26:0x003d, B:13:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0041 A[PHI: r6 r7
      0x0041: PHI (r6v9 boolean) = (r6v3 boolean), (r6v13 boolean) binds: [B:26:0x003d, B:13:0x0025] A[DONT_GENERATE, DONT_INLINE]
      0x0041: PHI (r7v9 boolean) = (r7v1 boolean), (r7v11 boolean) binds: [B:26:0x003d, B:13:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(boolean r10, int r11) throws com.google.c.k {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.c.f.a.e.a(boolean, int):void");
    }
}
