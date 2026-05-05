package com.google.c.f.a;

import com.google.c.f.k;
import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f9291b;
    private final int[] e;
    private final int[] f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f9290a = new int[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float[] f9292c = new float[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float[] f9293d = new float[4];

    protected a() {
        int[] iArr = new int[8];
        this.f9291b = iArr;
        this.e = new int[iArr.length / 2];
        this.f = new int[iArr.length / 2];
    }

    protected final int[] b() {
        return this.f9290a;
    }

    protected final int[] c() {
        return this.f9291b;
    }

    protected final float[] d() {
        return this.f9292c;
    }

    protected final float[] e() {
        return this.f9293d;
    }

    protected final int[] f() {
        return this.e;
    }

    protected final int[] g() {
        return this.f;
    }

    protected static int a(int[] iArr, int[][] iArr2) throws com.google.c.k {
        for (int i = 0; i < iArr2.length; i++) {
            if (a(iArr, iArr2[i], 0.45f) < 0.2f) {
                return i;
            }
        }
        throw com.google.c.k.a();
    }

    protected static void a(int[] iArr, float[] fArr) {
        int i = 0;
        float f = fArr[0];
        for (int i2 = 1; i2 < iArr.length; i2++) {
            if (fArr[i2] > f) {
                f = fArr[i2];
                i = i2;
            }
        }
        iArr[i] = iArr[i] + 1;
    }

    protected static void b(int[] iArr, float[] fArr) {
        int i = 0;
        float f = fArr[0];
        for (int i2 = 1; i2 < iArr.length; i2++) {
            if (fArr[i2] < f) {
                f = fArr[i2];
                i = i2;
            }
        }
        iArr[i] = iArr[i] - 1;
    }

    protected static boolean a(int[] iArr) {
        float f = (iArr[0] + iArr[1]) / ((iArr[2] + r1) + iArr[3]);
        if (f >= 0.7916667f && f <= 0.89285713f) {
            int i = Reader.READ_DONE;
            int i2 = Integer.MIN_VALUE;
            for (int i3 : iArr) {
                if (i3 > i2) {
                    i2 = i3;
                }
                if (i3 < i) {
                    i = i3;
                }
            }
            if (i2 < i * 10) {
                return true;
            }
        }
        return false;
    }
}
