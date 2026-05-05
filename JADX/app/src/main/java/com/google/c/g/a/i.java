package com.google.c.g.a;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes.dex */
final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float[][] f9415a = (float[][]) Array.newInstance((Class<?>) float.class, com.google.c.g.a.f9377a.length, 8);

    static {
        int i;
        for (int i2 = 0; i2 < com.google.c.g.a.f9377a.length; i2++) {
            int i3 = com.google.c.g.a.f9377a[i2];
            int i4 = i3 & 1;
            int i5 = 0;
            while (i5 < 8) {
                float f = 0.0f;
                while (true) {
                    i = i3 & 1;
                    if (i == i4) {
                        f += 1.0f;
                        i3 >>= 1;
                    }
                }
                f9415a[i2][(8 - i5) - 1] = f / 17.0f;
                i5++;
                i4 = i;
            }
        }
    }

    static int a(int[] iArr) {
        int iC = c(b(iArr));
        return iC != -1 ? iC : e(iArr);
    }

    private static int[] b(int[] iArr) {
        float fA = com.google.c.c.a.a.a(iArr);
        int[] iArr2 = new int[8];
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 17; i3++) {
            if (iArr[i2] + i <= (fA / 34.0f) + ((i3 * fA) / 17.0f)) {
                i += iArr[i2];
                i2++;
            }
            iArr2[i2] = iArr2[i2] + 1;
        }
        return iArr2;
    }

    private static int c(int[] iArr) {
        int iD = d(iArr);
        if (com.google.c.g.a.a(iD) == -1) {
            return -1;
        }
        return iD;
    }

    private static int d(int[] iArr) {
        long j = 0;
        for (int i = 0; i < iArr.length; i++) {
            for (int i2 = 0; i2 < iArr[i]; i2++) {
                int i3 = 1;
                long j2 = j << 1;
                if (i % 2 != 0) {
                    i3 = 0;
                }
                j = j2 | ((long) i3);
            }
        }
        return (int) j;
    }

    private static int e(int[] iArr) {
        int iA = com.google.c.c.a.a.a(iArr);
        float[] fArr = new float[8];
        if (iA > 1) {
            for (int i = 0; i < 8; i++) {
                fArr[i] = iArr[i] / iA;
            }
        }
        float f = Float.MAX_VALUE;
        int i2 = -1;
        int i3 = 0;
        while (true) {
            float[][] fArr2 = f9415a;
            if (i3 >= fArr2.length) {
                return i2;
            }
            float f2 = 0.0f;
            float[] fArr3 = fArr2[i3];
            for (int i4 = 0; i4 < 8; i4++) {
                float f3 = fArr3[i4] - fArr[i4];
                f2 += f3 * f3;
                if (f2 >= f) {
                    break;
                }
            }
            if (f2 < f) {
                i2 = com.google.c.g.a.f9377a[i3];
                f = f2;
            }
            i3++;
        }
    }
}
