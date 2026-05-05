package com.google.android.gms.f.d;

import com.google.android.gms.f.d.bj;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ed {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ed f5541a = new ed(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f5543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object[] f5544d;
    private int e;
    private boolean f;

    private ed() {
        this(0, new int[8], new Object[8], true);
    }

    private ed(int i, int[] iArr, Object[] objArr, boolean z) {
        this.e = -1;
        this.f5542b = i;
        this.f5543c = iArr;
        this.f5544d = objArr;
        this.f = z;
    }

    public static ed a() {
        return f5541a;
    }

    static ed a(ed edVar, ed edVar2) {
        int i = edVar.f5542b + edVar2.f5542b;
        int[] iArrCopyOf = Arrays.copyOf(edVar.f5543c, i);
        System.arraycopy(edVar2.f5543c, 0, iArrCopyOf, edVar.f5542b, edVar2.f5542b);
        Object[] objArrCopyOf = Arrays.copyOf(edVar.f5544d, i);
        System.arraycopy(edVar2.f5544d, 0, objArrCopyOf, edVar.f5542b, edVar2.f5542b);
        return new ed(i, iArrCopyOf, objArrCopyOf, true);
    }

    private static void a(int i, Object obj, ex exVar) throws IOException {
        int i2 = i >>> 3;
        int i3 = i & 7;
        if (i3 == 0) {
            exVar.a(i2, ((Long) obj).longValue());
            return;
        }
        if (i3 == 1) {
            exVar.d(i2, ((Long) obj).longValue());
            return;
        }
        if (i3 == 2) {
            exVar.a(i2, (ad) obj);
            return;
        }
        if (i3 != 3) {
            if (i3 != 5) {
                throw new RuntimeException(br.c());
            }
            exVar.d(i2, ((Integer) obj).intValue());
        } else if (exVar.a() == bj.g.j) {
            exVar.a(i2);
            ((ed) obj).b(exVar);
            exVar.b(i2);
        } else {
            exVar.b(i2);
            ((ed) obj).b(exVar);
            exVar.a(i2);
        }
    }

    static ed b() {
        return new ed();
    }

    final void a(int i, Object obj) {
        if (!this.f) {
            throw new UnsupportedOperationException();
        }
        int i2 = this.f5542b;
        int[] iArr = this.f5543c;
        if (i2 == iArr.length) {
            int i3 = i2 + (i2 < 4 ? 8 : i2 >> 1);
            this.f5543c = Arrays.copyOf(iArr, i3);
            this.f5544d = Arrays.copyOf(this.f5544d, i3);
        }
        int[] iArr2 = this.f5543c;
        int i4 = this.f5542b;
        iArr2[i4] = i;
        this.f5544d[i4] = obj;
        this.f5542b = i4 + 1;
    }

    final void a(ex exVar) throws IOException {
        if (exVar.a() == bj.g.k) {
            for (int i = this.f5542b - 1; i >= 0; i--) {
                exVar.a(this.f5543c[i] >>> 3, this.f5544d[i]);
            }
            return;
        }
        for (int i2 = 0; i2 < this.f5542b; i2++) {
            exVar.a(this.f5543c[i2] >>> 3, this.f5544d[i2]);
        }
    }

    final void a(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.f5542b; i2++) {
            cv.a(sb, i, String.valueOf(this.f5543c[i2] >>> 3), this.f5544d[i2]);
        }
    }

    public final void b(ex exVar) throws IOException {
        if (this.f5542b == 0) {
            return;
        }
        if (exVar.a() == bj.g.j) {
            for (int i = 0; i < this.f5542b; i++) {
                a(this.f5543c[i], this.f5544d[i], exVar);
            }
            return;
        }
        for (int i2 = this.f5542b - 1; i2 >= 0; i2--) {
            a(this.f5543c[i2], this.f5544d[i2], exVar);
        }
    }

    public final void c() {
        this.f = false;
    }

    public final int d() {
        int i = this.e;
        if (i != -1) {
            return i;
        }
        int iD = 0;
        for (int i2 = 0; i2 < this.f5542b; i2++) {
            iD += ap.d(this.f5543c[i2] >>> 3, (ad) this.f5544d[i2]);
        }
        this.e = iD;
        return iD;
    }

    public final int e() {
        int iE;
        int i = this.e;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f5542b; i3++) {
            int i4 = this.f5543c[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 == 0) {
                iE = ap.e(i5, ((Long) this.f5544d[i3]).longValue());
            } else if (i6 == 1) {
                iE = ap.g(i5, ((Long) this.f5544d[i3]).longValue());
            } else if (i6 == 2) {
                iE = ap.c(i5, (ad) this.f5544d[i3]);
            } else if (i6 == 3) {
                iE = (ap.e(i5) << 1) + ((ed) this.f5544d[i3]).e();
            } else {
                if (i6 != 5) {
                    throw new IllegalStateException(br.c());
                }
                iE = ap.i(i5, ((Integer) this.f5544d[i3]).intValue());
            }
            i2 += iE;
        }
        this.e = i2;
        return i2;
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ed)) {
            return false;
        }
        ed edVar = (ed) obj;
        int i = this.f5542b;
        if (i == edVar.f5542b) {
            int[] iArr = this.f5543c;
            int[] iArr2 = edVar.f5543c;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    z = true;
                    break;
                }
                if (iArr[i2] != iArr2[i2]) {
                    z = false;
                    break;
                }
                i2++;
            }
            if (z) {
                Object[] objArr = this.f5544d;
                Object[] objArr2 = edVar.f5544d;
                int i3 = this.f5542b;
                int i4 = 0;
                while (true) {
                    if (i4 >= i3) {
                        z2 = true;
                        break;
                    }
                    if (!objArr[i4].equals(objArr2[i4])) {
                        z2 = false;
                        break;
                    }
                    i4++;
                }
                if (z2) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f5542b;
        int i2 = (i + 527) * 31;
        int[] iArr = this.f5543c;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = (i2 + i3) * 31;
        Object[] objArr = this.f5544d;
        int i6 = this.f5542b;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }
}
