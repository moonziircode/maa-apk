package com.google.c.h.b;

import com.google.c.k;
import com.google.c.q;
import com.google.c.r;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f9473a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.c.c.b f9474b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f9476d;
    private final r f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<d> f9475c = new ArrayList();
    private final int[] e = new int[5];

    public e(com.google.c.c.b bVar, r rVar) {
        this.f9474b = bVar;
        this.f = rVar;
    }

    final f a(Map<com.google.c.e, ?> map) throws k {
        boolean z = map != null && map.containsKey(com.google.c.e.TRY_HARDER);
        int iF = this.f9474b.f();
        int iE = this.f9474b.e();
        int i = (iF * 3) / 388;
        if (i < 3 || z) {
            i = 3;
        }
        int[] iArr = new int[5];
        int i2 = i - 1;
        boolean zC = false;
        while (i2 < iF && !zC) {
            c(iArr);
            int i3 = 0;
            int i4 = 0;
            while (i3 < iE) {
                if (this.f9474b.a(i3, i2)) {
                    if ((i4 & 1) == 1) {
                        i4++;
                    }
                    iArr[i4] = iArr[i4] + 1;
                } else if ((i4 & 1) != 0) {
                    iArr[i4] = iArr[i4] + 1;
                } else if (i4 == 4) {
                    if (a(iArr) && a(iArr, i2, i3)) {
                        if (this.f9476d) {
                            zC = c();
                        } else {
                            int iB = b();
                            if (iB > iArr[2]) {
                                i2 += (iB - iArr[2]) - 2;
                                i3 = iE - 1;
                            }
                        }
                        c(iArr);
                        i = 2;
                        i4 = 0;
                    } else {
                        d(iArr);
                        i4 = 3;
                    }
                } else {
                    i4++;
                    iArr[i4] = iArr[i4] + 1;
                }
                i3++;
            }
            if (a(iArr) && a(iArr, i2, iE)) {
                i = iArr[0];
                if (this.f9476d) {
                    zC = c();
                }
            }
            i2 += i;
        }
        d[] dVarArrD = d();
        q.a(dVarArrD);
        return new f(dVarArrD);
    }

    private static float a(int[] iArr, int i) {
        return ((i - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    protected static boolean a(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 5; i2++) {
            int i3 = iArr[i2];
            if (i3 == 0) {
                return false;
            }
            i += i3;
        }
        if (i < 7) {
            return false;
        }
        float f = i / 7.0f;
        float f2 = f / 2.0f;
        return Math.abs(f - ((float) iArr[0])) < f2 && Math.abs(f - ((float) iArr[1])) < f2 && Math.abs((f * 3.0f) - ((float) iArr[2])) < 3.0f * f2 && Math.abs(f - ((float) iArr[3])) < f2 && Math.abs(f - ((float) iArr[4])) < f2;
    }

    protected static boolean b(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 5; i2++) {
            int i3 = iArr[i2];
            if (i3 == 0) {
                return false;
            }
            i += i3;
        }
        if (i < 7) {
            return false;
        }
        float f = i / 7.0f;
        float f2 = f / 1.333f;
        return Math.abs(f - ((float) iArr[0])) < f2 && Math.abs(f - ((float) iArr[1])) < f2 && Math.abs((f * 3.0f) - ((float) iArr[2])) < 3.0f * f2 && Math.abs(f - ((float) iArr[3])) < f2 && Math.abs(f - ((float) iArr[4])) < f2;
    }

    private int[] a() {
        c(this.e);
        return this.e;
    }

    protected static void c(int[] iArr) {
        Arrays.fill(iArr, 0);
    }

    protected static void d(int[] iArr) {
        iArr[0] = iArr[2];
        iArr[1] = iArr[3];
        iArr[2] = iArr[4];
        iArr[3] = 1;
        iArr[4] = 0;
    }

    private boolean a(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int[] iArrA = a();
        int i6 = 0;
        while (i >= i6 && i2 >= i6 && this.f9474b.a(i2 - i6, i - i6)) {
            iArrA[2] = iArrA[2] + 1;
            i6++;
        }
        if (iArrA[2] == 0) {
            return false;
        }
        while (i >= i6 && i2 >= i6 && !this.f9474b.a(i2 - i6, i - i6)) {
            iArrA[1] = iArrA[1] + 1;
            i6++;
        }
        if (iArrA[1] == 0) {
            return false;
        }
        while (i >= i6 && i2 >= i6 && this.f9474b.a(i2 - i6, i - i6)) {
            iArrA[0] = iArrA[0] + 1;
            i6++;
        }
        if (iArrA[0] == 0) {
            return false;
        }
        int iF = this.f9474b.f();
        int iE = this.f9474b.e();
        int i7 = 1;
        while (true) {
            int i8 = i + i7;
            if (i8 >= iF || (i5 = i2 + i7) >= iE || !this.f9474b.a(i5, i8)) {
                break;
            }
            iArrA[2] = iArrA[2] + 1;
            i7++;
        }
        while (true) {
            int i9 = i + i7;
            if (i9 >= iF || (i4 = i2 + i7) >= iE || this.f9474b.a(i4, i9)) {
                break;
            }
            iArrA[3] = iArrA[3] + 1;
            i7++;
        }
        if (iArrA[3] == 0) {
            return false;
        }
        while (true) {
            int i10 = i + i7;
            if (i10 >= iF || (i3 = i2 + i7) >= iE || !this.f9474b.a(i3, i10)) {
                break;
            }
            iArrA[4] = iArrA[4] + 1;
            i7++;
        }
        if (iArrA[4] == 0) {
            return false;
        }
        return b(iArrA);
    }

    private float a(int i, int i2, int i3, int i4) {
        com.google.c.c.b bVar = this.f9474b;
        int iF = bVar.f();
        int[] iArrA = a();
        int i5 = i;
        while (i5 >= 0 && bVar.a(i2, i5)) {
            iArrA[2] = iArrA[2] + 1;
            i5--;
        }
        if (i5 < 0) {
            return Float.NaN;
        }
        while (i5 >= 0 && !bVar.a(i2, i5) && iArrA[1] <= i3) {
            iArrA[1] = iArrA[1] + 1;
            i5--;
        }
        if (i5 >= 0 && iArrA[1] <= i3) {
            while (i5 >= 0 && bVar.a(i2, i5) && iArrA[0] <= i3) {
                iArrA[0] = iArrA[0] + 1;
                i5--;
            }
            if (iArrA[0] > i3) {
                return Float.NaN;
            }
            int i6 = i + 1;
            while (i6 < iF && bVar.a(i2, i6)) {
                iArrA[2] = iArrA[2] + 1;
                i6++;
            }
            if (i6 == iF) {
                return Float.NaN;
            }
            while (i6 < iF && !bVar.a(i2, i6) && iArrA[3] < i3) {
                iArrA[3] = iArrA[3] + 1;
                i6++;
            }
            if (i6 != iF && iArrA[3] < i3) {
                while (i6 < iF && bVar.a(i2, i6) && iArrA[4] < i3) {
                    iArrA[4] = iArrA[4] + 1;
                    i6++;
                }
                if (iArrA[4] < i3 && Math.abs(((((iArrA[0] + iArrA[1]) + iArrA[2]) + iArrA[3]) + iArrA[4]) - i4) * 5 < i4 * 2 && a(iArrA)) {
                    return a(iArrA, i6);
                }
            }
        }
        return Float.NaN;
    }

    private float b(int i, int i2, int i3, int i4) {
        com.google.c.c.b bVar = this.f9474b;
        int iE = bVar.e();
        int[] iArrA = a();
        int i5 = i;
        while (i5 >= 0 && bVar.a(i5, i2)) {
            iArrA[2] = iArrA[2] + 1;
            i5--;
        }
        if (i5 < 0) {
            return Float.NaN;
        }
        while (i5 >= 0 && !bVar.a(i5, i2) && iArrA[1] <= i3) {
            iArrA[1] = iArrA[1] + 1;
            i5--;
        }
        if (i5 >= 0 && iArrA[1] <= i3) {
            while (i5 >= 0 && bVar.a(i5, i2) && iArrA[0] <= i3) {
                iArrA[0] = iArrA[0] + 1;
                i5--;
            }
            if (iArrA[0] > i3) {
                return Float.NaN;
            }
            int i6 = i + 1;
            while (i6 < iE && bVar.a(i6, i2)) {
                iArrA[2] = iArrA[2] + 1;
                i6++;
            }
            if (i6 == iE) {
                return Float.NaN;
            }
            while (i6 < iE && !bVar.a(i6, i2) && iArrA[3] < i3) {
                iArrA[3] = iArrA[3] + 1;
                i6++;
            }
            if (i6 != iE && iArrA[3] < i3) {
                while (i6 < iE && bVar.a(i6, i2) && iArrA[4] < i3) {
                    iArrA[4] = iArrA[4] + 1;
                    i6++;
                }
                if (iArrA[4] < i3 && Math.abs(((((iArrA[0] + iArrA[1]) + iArrA[2]) + iArrA[3]) + iArrA[4]) - i4) * 5 < i4 && a(iArrA)) {
                    return a(iArrA, i6);
                }
            }
        }
        return Float.NaN;
    }

    protected final boolean a(int[] iArr, int i, int i2) {
        boolean z = false;
        int i3 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int iA = (int) a(iArr, i2);
        float fA = a(i, iA, iArr[2], i3);
        if (!Float.isNaN(fA)) {
            int i4 = (int) fA;
            float fB = b(iA, i4, iArr[2], i3);
            if (!Float.isNaN(fB) && a(i4, (int) fB)) {
                float f = i3 / 7.0f;
                int i5 = 0;
                while (true) {
                    if (i5 >= this.f9475c.size()) {
                        break;
                    }
                    d dVar = this.f9475c.get(i5);
                    if (dVar.a(f, fA, fB)) {
                        this.f9475c.set(i5, dVar.b(fA, fB, f));
                        z = true;
                        break;
                    }
                    i5++;
                }
                if (!z) {
                    d dVar2 = new d(fB, fA, f);
                    this.f9475c.add(dVar2);
                    r rVar = this.f;
                    if (rVar != null) {
                        rVar.a(dVar2);
                    }
                }
                return true;
            }
        }
        return false;
    }

    private int b() {
        if (this.f9475c.size() <= 1) {
            return 0;
        }
        d dVar = null;
        for (d dVar2 : this.f9475c) {
            if (dVar2.d() >= 2) {
                if (dVar != null) {
                    this.f9476d = true;
                    return ((int) (Math.abs(dVar.a() - dVar2.a()) - Math.abs(dVar.b() - dVar2.b()))) / 2;
                }
                dVar = dVar2;
            }
        }
        return 0;
    }

    private boolean c() {
        int size = this.f9475c.size();
        float fAbs = 0.0f;
        int i = 0;
        float fC = 0.0f;
        for (d dVar : this.f9475c) {
            if (dVar.d() >= 2) {
                i++;
                fC += dVar.c();
            }
        }
        if (i < 3) {
            return false;
        }
        float f = fC / size;
        Iterator<d> it = this.f9475c.iterator();
        while (it.hasNext()) {
            fAbs += Math.abs(it.next().c() - f);
        }
        return fAbs <= fC * 0.05f;
    }

    private static double a(d dVar, d dVar2) {
        double dA = dVar.a() - dVar2.a();
        double dB = dVar.b() - dVar2.b();
        return (dA * dA) + (dB * dB);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c5 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.google.c.h.b.d[] d() throws com.google.c.k {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.c.h.b.e.d():com.google.c.h.b.d[]");
    }

    private static final class a implements Serializable, Comparator<d> {
        private a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(d dVar, d dVar2) {
            return Float.compare(dVar.c(), dVar2.c());
        }
    }
}
