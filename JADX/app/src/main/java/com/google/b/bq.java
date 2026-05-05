package com.google.b;

import com.google.b.bw;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class bq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final bq f9010a = new bq(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f9012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object[] f9013d;
    private int e;
    private boolean f;

    public static bq a() {
        return f9010a;
    }

    static bq b() {
        return new bq();
    }

    static bq a(bq bqVar, bq bqVar2) {
        int i = bqVar.f9011b + bqVar2.f9011b;
        int[] iArrCopyOf = Arrays.copyOf(bqVar.f9012c, i);
        System.arraycopy(bqVar2.f9012c, 0, iArrCopyOf, bqVar.f9011b, bqVar2.f9011b);
        Object[] objArrCopyOf = Arrays.copyOf(bqVar.f9013d, i);
        System.arraycopy(bqVar2.f9013d, 0, objArrCopyOf, bqVar.f9011b, bqVar2.f9011b);
        return new bq(i, iArrCopyOf, objArrCopyOf, true);
    }

    private bq() {
        this(0, new int[8], new Object[8], true);
    }

    private bq(int i, int[] iArr, Object[] objArr, boolean z) {
        this.e = -1;
        this.f9011b = i;
        this.f9012c = iArr;
        this.f9013d = objArr;
        this.f = z;
    }

    public void c() {
        this.f = false;
    }

    void d() {
        if (!this.f) {
            throw new UnsupportedOperationException();
        }
    }

    void a(bw bwVar) throws IOException {
        if (bwVar.a() == bw.a.DESCENDING) {
            for (int i = this.f9011b - 1; i >= 0; i--) {
                bwVar.a(bv.b(this.f9012c[i]), this.f9013d[i]);
            }
            return;
        }
        for (int i2 = 0; i2 < this.f9011b; i2++) {
            bwVar.a(bv.b(this.f9012c[i2]), this.f9013d[i2]);
        }
    }

    public void b(bw bwVar) throws IOException {
        if (this.f9011b == 0) {
            return;
        }
        if (bwVar.a() == bw.a.ASCENDING) {
            for (int i = 0; i < this.f9011b; i++) {
                a(this.f9012c[i], this.f9013d[i], bwVar);
            }
            return;
        }
        for (int i2 = this.f9011b - 1; i2 >= 0; i2--) {
            a(this.f9012c[i2], this.f9013d[i2], bwVar);
        }
    }

    private static void a(int i, Object obj, bw bwVar) throws IOException {
        int iB = bv.b(i);
        int iA = bv.a(i);
        if (iA == 0) {
            bwVar.a(iB, ((Long) obj).longValue());
            return;
        }
        if (iA == 1) {
            bwVar.d(iB, ((Long) obj).longValue());
            return;
        }
        if (iA == 2) {
            bwVar.a(iB, (h) obj);
            return;
        }
        if (iA != 3) {
            if (iA == 5) {
                bwVar.d(iB, ((Integer) obj).intValue());
                return;
            }
            throw new RuntimeException(ab.f());
        }
        if (bwVar.a() == bw.a.ASCENDING) {
            bwVar.a(iB);
            ((bq) obj).b(bwVar);
            bwVar.b(iB);
        } else {
            bwVar.b(iB);
            ((bq) obj).b(bwVar);
            bwVar.a(iB);
        }
    }

    public int e() {
        int i = this.e;
        if (i != -1) {
            return i;
        }
        int iD = 0;
        for (int i2 = 0; i2 < this.f9011b; i2++) {
            iD += k.d(bv.b(this.f9012c[i2]), (h) this.f9013d[i2]);
        }
        this.e = iD;
        return iD;
    }

    public int f() {
        int iG;
        int i = this.e;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f9011b; i3++) {
            int i4 = this.f9012c[i3];
            int iB = bv.b(i4);
            int iA = bv.a(i4);
            if (iA == 0) {
                iG = k.g(iB, ((Long) this.f9013d[i3]).longValue());
            } else if (iA == 1) {
                iG = k.i(iB, ((Long) this.f9013d[i3]).longValue());
            } else if (iA == 2) {
                iG = k.c(iB, (h) this.f9013d[i3]);
            } else if (iA == 3) {
                iG = (k.g(iB) * 2) + ((bq) this.f9013d[i3]).f();
            } else if (iA == 5) {
                iG = k.k(iB, ((Integer) this.f9013d[i3]).intValue());
            } else {
                throw new IllegalStateException(ab.f());
            }
            i2 += iG;
        }
        this.e = i2;
        return i2;
    }

    private static boolean a(int[] iArr, int[] iArr2, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (iArr[i2] != iArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    private static boolean a(Object[] objArr, Object[] objArr2, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (!objArr[i2].equals(objArr2[i2])) {
                return false;
            }
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof bq)) {
            return false;
        }
        bq bqVar = (bq) obj;
        int i = this.f9011b;
        return i == bqVar.f9011b && a(this.f9012c, bqVar.f9012c, i) && a(this.f9013d, bqVar.f9013d, this.f9011b);
    }

    private static int a(int[] iArr, int i) {
        int i2 = 17;
        for (int i3 = 0; i3 < i; i3++) {
            i2 = (i2 * 31) + iArr[i3];
        }
        return i2;
    }

    private static int a(Object[] objArr, int i) {
        int iHashCode = 17;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode = (iHashCode * 31) + objArr[i2].hashCode();
        }
        return iHashCode;
    }

    public int hashCode() {
        int i = this.f9011b;
        return ((((527 + i) * 31) + a(this.f9012c, i)) * 31) + a(this.f9013d, this.f9011b);
    }

    final void a(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.f9011b; i2++) {
            at.a(sb, i, String.valueOf(bv.b(this.f9012c[i2])), this.f9013d[i2]);
        }
    }

    void a(int i, Object obj) {
        d();
        g();
        int[] iArr = this.f9012c;
        int i2 = this.f9011b;
        iArr[i2] = i;
        this.f9013d[i2] = obj;
        this.f9011b = i2 + 1;
    }

    private void g() {
        int i = this.f9011b;
        int[] iArr = this.f9012c;
        if (i == iArr.length) {
            int i2 = i + (i < 4 ? 8 : i >> 1);
            this.f9012c = Arrays.copyOf(iArr, i2);
            this.f9013d = Arrays.copyOf(this.f9013d, i2);
        }
    }
}
