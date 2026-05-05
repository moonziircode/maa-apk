package com.google.c.c.b;

/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f9215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f9216b;

    b(a aVar, int[] iArr) {
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        this.f9215a = aVar;
        int length = iArr.length;
        if (length > 1 && iArr[0] == 0) {
            int i = 1;
            while (i < length && iArr[i] == 0) {
                i++;
            }
            if (i == length) {
                this.f9216b = new int[]{0};
                return;
            }
            int[] iArr2 = new int[length - i];
            this.f9216b = iArr2;
            System.arraycopy(iArr, i, iArr2, 0, iArr2.length);
            return;
        }
        this.f9216b = iArr;
    }

    int[] a() {
        return this.f9216b;
    }

    int b() {
        return this.f9216b.length - 1;
    }

    boolean c() {
        return this.f9216b[0] == 0;
    }

    int a(int i) {
        return this.f9216b[(r0.length - 1) - i];
    }

    int b(int i) {
        if (i == 0) {
            return a(0);
        }
        if (i == 1) {
            int iB = 0;
            for (int i2 : this.f9216b) {
                iB = a.b(iB, i2);
            }
            return iB;
        }
        int[] iArr = this.f9216b;
        int iB2 = iArr[0];
        int length = iArr.length;
        for (int i3 = 1; i3 < length; i3++) {
            iB2 = a.b(this.f9215a.c(i, iB2), this.f9216b[i3]);
        }
        return iB2;
    }

    b a(b bVar) {
        if (!this.f9215a.equals(bVar.f9215a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (c()) {
            return bVar;
        }
        if (bVar.c()) {
            return this;
        }
        int[] iArr = this.f9216b;
        int[] iArr2 = bVar.f9216b;
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i = length; i < iArr.length; i++) {
            iArr3[i] = a.b(iArr2[i - length], iArr[i]);
        }
        return new b(this.f9215a, iArr3);
    }

    b b(b bVar) {
        if (!this.f9215a.equals(bVar.f9215a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (c() || bVar.c()) {
            return this.f9215a.a();
        }
        int[] iArr = this.f9216b;
        int length = iArr.length;
        int[] iArr2 = bVar.f9216b;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i = 0; i < length; i++) {
            int i2 = iArr[i];
            for (int i3 = 0; i3 < length2; i3++) {
                int i4 = i + i3;
                iArr3[i4] = a.b(iArr3[i4], this.f9215a.c(i2, iArr2[i3]));
            }
        }
        return new b(this.f9215a, iArr3);
    }

    b c(int i) {
        if (i == 0) {
            return this.f9215a.a();
        }
        if (i == 1) {
            return this;
        }
        int length = this.f9216b.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = this.f9215a.c(this.f9216b[i2], i);
        }
        return new b(this.f9215a, iArr);
    }

    b a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        if (i2 == 0) {
            return this.f9215a.a();
        }
        int length = this.f9216b.length;
        int[] iArr = new int[i + length];
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = this.f9215a.c(this.f9216b[i3], i2);
        }
        return new b(this.f9215a, iArr);
    }

    b[] c(b bVar) {
        if (!this.f9215a.equals(bVar.f9215a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (bVar.c()) {
            throw new IllegalArgumentException("Divide by 0");
        }
        b bVarA = this.f9215a.a();
        int iC = this.f9215a.c(bVar.a(bVar.b()));
        b bVarA2 = this;
        while (bVarA2.b() >= bVar.b() && !bVarA2.c()) {
            int iB = bVarA2.b() - bVar.b();
            int iC2 = this.f9215a.c(bVarA2.a(bVarA2.b()), iC);
            b bVarA3 = bVar.a(iB, iC2);
            bVarA = bVarA.a(this.f9215a.a(iB, iC2));
            bVarA2 = bVarA2.a(bVarA3);
        }
        return new b[]{bVarA, bVarA2};
    }

    public String toString() {
        if (c()) {
            return "0";
        }
        StringBuilder sb = new StringBuilder(b() * 8);
        for (int iB = b(); iB >= 0; iB--) {
            int iA = a(iB);
            if (iA != 0) {
                if (iA < 0) {
                    if (iB == b()) {
                        sb.append("-");
                    } else {
                        sb.append(" - ");
                    }
                    iA = -iA;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (iB == 0 || iA != 1) {
                    int iB2 = this.f9215a.b(iA);
                    if (iB2 == 0) {
                        sb.append('1');
                    } else if (iB2 == 1) {
                        sb.append('a');
                    } else {
                        sb.append("a^");
                        sb.append(iB2);
                    }
                }
                if (iB != 0) {
                    if (iB == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(iB);
                    }
                }
            }
        }
        return sb.toString();
    }
}
