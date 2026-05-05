package com.google.c.f;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class h extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f9354a = {6, 8, 10, 12, 14};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f9355c = {1, 1, 1, 1};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[][] f9356d = {new int[]{1, 1, 2}, new int[]{1, 1, 3}};
    private static final int[][] e = {new int[]{1, 1, 2, 2, 1}, new int[]{2, 1, 1, 1, 2}, new int[]{1, 2, 1, 1, 2}, new int[]{2, 2, 1, 1, 1}, new int[]{1, 1, 2, 1, 2}, new int[]{2, 1, 2, 1, 1}, new int[]{1, 2, 2, 1, 1}, new int[]{1, 1, 1, 2, 2}, new int[]{2, 1, 1, 2, 1}, new int[]{1, 2, 1, 2, 1}, new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9357b = -1;

    @Override // com.google.c.f.k
    public com.google.c.o a(int i, com.google.c.c.a aVar, Map<com.google.c.e, ?> map) throws com.google.c.k, com.google.c.g {
        boolean z;
        int[] iArrA = a(aVar);
        int[] iArrC = c(aVar);
        StringBuilder sb = new StringBuilder(20);
        a(aVar, iArrA[1], iArrC[0], sb);
        String string = sb.toString();
        int[] iArr = map != null ? (int[]) map.get(com.google.c.e.ALLOWED_LENGTHS) : null;
        if (iArr == null) {
            iArr = f9354a;
        }
        int length = string.length();
        int length2 = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= length2) {
                z = false;
                break;
            }
            int i4 = iArr[i2];
            if (length == i4) {
                z = true;
                break;
            }
            if (i4 > i3) {
                i3 = i4;
            }
            i2++;
        }
        if (!z && length > i3) {
            z = true;
        }
        if (!z) {
            throw com.google.c.g.a();
        }
        float f = i;
        return new com.google.c.o(string, null, new com.google.c.q[]{new com.google.c.q(iArrA[1], f), new com.google.c.q(iArrC[0], f)}, com.google.c.a.ITF);
    }

    private static void a(com.google.c.c.a aVar, int i, int i2, StringBuilder sb) throws com.google.c.k {
        int[] iArr = new int[10];
        int[] iArr2 = new int[5];
        int[] iArr3 = new int[5];
        while (i < i2) {
            a(aVar, i, iArr);
            for (int i3 = 0; i3 < 5; i3++) {
                int i4 = i3 * 2;
                iArr2[i3] = iArr[i4];
                iArr3[i3] = iArr[i4 + 1];
            }
            sb.append((char) (a(iArr2) + 48));
            sb.append((char) (a(iArr3) + 48));
            for (int i5 = 0; i5 < 10; i5++) {
                i += iArr[i5];
            }
        }
    }

    private int[] a(com.google.c.c.a aVar) throws com.google.c.k {
        int[] iArrC = c(aVar, b(aVar), f9355c);
        this.f9357b = (iArrC[1] - iArrC[0]) / 4;
        a(aVar, iArrC[0]);
        return iArrC;
    }

    private void a(com.google.c.c.a aVar, int i) throws com.google.c.k {
        int iMin = Math.min(this.f9357b * 10, i);
        for (int i2 = i - 1; iMin > 0 && i2 >= 0 && !aVar.a(i2); i2--) {
            iMin--;
        }
        if (iMin != 0) {
            throw com.google.c.k.a();
        }
    }

    private static int b(com.google.c.c.a aVar) throws com.google.c.k {
        int iA = aVar.a();
        int iC = aVar.c(0);
        if (iC != iA) {
            return iC;
        }
        throw com.google.c.k.a();
    }

    private int[] c(com.google.c.c.a aVar) throws com.google.c.k {
        int[] iArrC;
        aVar.e();
        try {
            int iB = b(aVar);
            try {
                iArrC = c(aVar, iB, f9356d[0]);
            } catch (com.google.c.k unused) {
                iArrC = c(aVar, iB, f9356d[1]);
            }
            a(aVar, iArrC[0]);
            int i = iArrC[0];
            iArrC[0] = aVar.a() - iArrC[1];
            iArrC[1] = aVar.a() - i;
            return iArrC;
        } finally {
            aVar.e();
        }
    }

    private static int[] c(com.google.c.c.a aVar, int i, int[] iArr) throws com.google.c.k {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int iA = aVar.a();
        int i2 = i;
        boolean z = false;
        int i3 = 0;
        while (i < iA) {
            if (aVar.a(i) != z) {
                iArr2[i3] = iArr2[i3] + 1;
            } else {
                if (i3 != length - 1) {
                    i3++;
                } else {
                    if (a(iArr2, iArr, 0.5f) < 0.38f) {
                        return new int[]{i2, i};
                    }
                    i2 += iArr2[0] + iArr2[1];
                    int i4 = i3 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i4);
                    iArr2[i4] = 0;
                    iArr2[i3] = 0;
                    i3--;
                }
                iArr2[i3] = 1;
                z = !z;
            }
            i++;
        }
        throw com.google.c.k.a();
    }

    private static int a(int[] iArr) throws com.google.c.k {
        int length = e.length;
        float f = 0.38f;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            float fA = a(iArr, e[i2], 0.5f);
            if (fA < f) {
                i = i2;
                f = fA;
            } else if (fA == f) {
                i = -1;
            }
        }
        if (i >= 0) {
            return i % 10;
        }
        throw com.google.c.k.a();
    }
}
