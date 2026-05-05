package com.google.android.gms.f.j;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class lj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final lj f6134a = new lj(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f6136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object[] f6137d;
    private int e;
    private boolean f;

    private lj() {
        this(0, new int[8], new Object[8], true);
    }

    private lj(int i, int[] iArr, Object[] objArr, boolean z) {
        this.e = -1;
        this.f6135b = i;
        this.f6136c = iArr;
        this.f6137d = objArr;
        this.f = z;
    }

    static lj a(lj ljVar, lj ljVar2) {
        int i = ljVar.f6135b + ljVar2.f6135b;
        int[] iArrCopyOf = Arrays.copyOf(ljVar.f6136c, i);
        System.arraycopy(ljVar2.f6136c, 0, iArrCopyOf, ljVar.f6135b, ljVar2.f6135b);
        Object[] objArrCopyOf = Arrays.copyOf(ljVar.f6137d, i);
        System.arraycopy(ljVar2.f6137d, 0, objArrCopyOf, ljVar.f6135b, ljVar2.f6135b);
        return new lj(i, iArrCopyOf, objArrCopyOf, true);
    }

    public static lj c() {
        return f6134a;
    }

    static lj d() {
        return new lj(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int iF;
        int iC;
        int iF2;
        int i = this.e;
        if (i != -1) {
            return i;
        }
        int iF3 = 0;
        for (int i2 = 0; i2 < this.f6135b; i2++) {
            int i3 = this.f6136c[i2];
            int i4 = i3 >>> 3;
            int i5 = i3 & 7;
            if (i5 != 0) {
                if (i5 == 1) {
                    ((Long) this.f6137d[i2]).longValue();
                    iF2 = id.f(i4 << 3) + 8;
                } else if (i5 == 2) {
                    hu huVar = (hu) this.f6137d[i2];
                    int iF4 = id.f(i4 << 3);
                    int iB = huVar.b();
                    iF3 += iF4 + id.f(iB) + iB;
                } else if (i5 == 3) {
                    int iE = id.e(i4);
                    iF = iE + iE;
                    iC = ((lj) this.f6137d[i2]).a();
                } else {
                    if (i5 != 5) {
                        throw new IllegalStateException(jh.a());
                    }
                    ((Integer) this.f6137d[i2]).intValue();
                    iF2 = id.f(i4 << 3) + 4;
                }
                iF3 += iF2;
            } else {
                long jLongValue = ((Long) this.f6137d[i2]).longValue();
                iF = id.f(i4 << 3);
                iC = id.c(jLongValue);
            }
            iF2 = iF + iC;
            iF3 += iF2;
        }
        this.e = iF3;
        return iF3;
    }

    final void a(int i, Object obj) {
        if (!this.f) {
            throw new UnsupportedOperationException();
        }
        int i2 = this.f6135b;
        int[] iArr = this.f6136c;
        if (i2 == iArr.length) {
            int i3 = i2 + (i2 < 4 ? 8 : i2 >> 1);
            this.f6136c = Arrays.copyOf(iArr, i3);
            this.f6137d = Arrays.copyOf(this.f6137d, i3);
        }
        int[] iArr2 = this.f6136c;
        int i4 = this.f6135b;
        iArr2[i4] = i;
        this.f6137d[i4] = obj;
        this.f6135b = i4 + 1;
    }

    public final void a(ie ieVar) throws IOException {
        if (this.f6135b != 0) {
            for (int i = 0; i < this.f6135b; i++) {
                int i2 = this.f6136c[i];
                Object obj = this.f6137d[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                if (i4 == 0) {
                    ieVar.b(i3, ((Long) obj).longValue());
                } else if (i4 == 1) {
                    ieVar.a(i3, ((Long) obj).longValue());
                } else if (i4 == 2) {
                    ieVar.a(i3, (hu) obj);
                } else if (i4 == 3) {
                    ieVar.b(i3);
                    ((lj) obj).a(ieVar);
                    ieVar.a(i3);
                } else {
                    if (i4 != 5) {
                        throw new RuntimeException(jh.a());
                    }
                    ieVar.b(i3, ((Integer) obj).intValue());
                }
            }
        }
    }

    final void a(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.f6135b; i2++) {
            kh.a(sb, i, String.valueOf(this.f6136c[i2] >>> 3), this.f6137d[i2]);
        }
    }

    public final int b() {
        int i = this.e;
        if (i != -1) {
            return i;
        }
        int iF = 0;
        for (int i2 = 0; i2 < this.f6135b; i2++) {
            int i3 = this.f6136c[i2];
            hu huVar = (hu) this.f6137d[i2];
            int iF2 = id.f(8);
            int iB = huVar.b();
            iF += iF2 + iF2 + id.f(16) + id.f(i3 >>> 3) + id.f(24) + id.f(iB) + iB;
        }
        this.e = iF;
        return iF;
    }

    public final void e() {
        this.f = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof lj)) {
            return false;
        }
        lj ljVar = (lj) obj;
        int i = this.f6135b;
        if (i == ljVar.f6135b) {
            int[] iArr = this.f6136c;
            int[] iArr2 = ljVar.f6136c;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    Object[] objArr = this.f6137d;
                    Object[] objArr2 = ljVar.f6137d;
                    int i3 = this.f6135b;
                    for (int i4 = 0; i4 < i3; i4++) {
                        if (objArr[i4].equals(objArr2[i4])) {
                        }
                    }
                    return true;
                }
                if (iArr[i2] != iArr2[i2]) {
                    break;
                }
                i2++;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f6135b;
        int i2 = (i + 527) * 31;
        int[] iArr = this.f6136c;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = (i2 + i3) * 31;
        Object[] objArr = this.f6137d;
        int i6 = this.f6135b;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }
}
