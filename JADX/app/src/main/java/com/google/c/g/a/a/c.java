package com.google.c.g.a.a;

/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f9389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f9390b;

    c(b bVar, int[] iArr) {
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        this.f9389a = bVar;
        int length = iArr.length;
        if (length > 1 && iArr[0] == 0) {
            int i = 1;
            while (i < length && iArr[i] == 0) {
                i++;
            }
            if (i == length) {
                this.f9390b = new int[]{0};
                return;
            }
            int[] iArr2 = new int[length - i];
            this.f9390b = iArr2;
            System.arraycopy(iArr, i, iArr2, 0, iArr2.length);
            return;
        }
        this.f9390b = iArr;
    }

    int a() {
        return this.f9390b.length - 1;
    }

    boolean b() {
        return this.f9390b[0] == 0;
    }

    int a(int i) {
        return this.f9390b[(r0.length - 1) - i];
    }

    int b(int i) {
        if (i == 0) {
            return a(0);
        }
        if (i == 1) {
            int iB = 0;
            for (int i2 : this.f9390b) {
                iB = this.f9389a.b(iB, i2);
            }
            return iB;
        }
        int[] iArr = this.f9390b;
        int iB2 = iArr[0];
        int length = iArr.length;
        for (int i3 = 1; i3 < length; i3++) {
            b bVar = this.f9389a;
            iB2 = bVar.b(bVar.d(i, iB2), this.f9390b[i3]);
        }
        return iB2;
    }

    c a(c cVar) {
        if (!this.f9389a.equals(cVar.f9389a)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        }
        if (b()) {
            return cVar;
        }
        if (cVar.b()) {
            return this;
        }
        int[] iArr = this.f9390b;
        int[] iArr2 = cVar.f9390b;
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i = length; i < iArr.length; i++) {
            iArr3[i] = this.f9389a.b(iArr2[i - length], iArr[i]);
        }
        return new c(this.f9389a, iArr3);
    }

    c b(c cVar) {
        if (this.f9389a.equals(cVar.f9389a)) {
            return cVar.b() ? this : a(cVar.c());
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    c c(c cVar) {
        if (!this.f9389a.equals(cVar.f9389a)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        }
        if (b() || cVar.b()) {
            return this.f9389a.a();
        }
        int[] iArr = this.f9390b;
        int length = iArr.length;
        int[] iArr2 = cVar.f9390b;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i = 0; i < length; i++) {
            int i2 = iArr[i];
            for (int i3 = 0; i3 < length2; i3++) {
                int i4 = i + i3;
                b bVar = this.f9389a;
                iArr3[i4] = bVar.b(iArr3[i4], bVar.d(i2, iArr2[i3]));
            }
        }
        return new c(this.f9389a, iArr3);
    }

    c c() {
        int length = this.f9390b.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = this.f9389a.c(0, this.f9390b[i]);
        }
        return new c(this.f9389a, iArr);
    }

    c c(int i) {
        if (i == 0) {
            return this.f9389a.a();
        }
        if (i == 1) {
            return this;
        }
        int length = this.f9390b.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = this.f9389a.d(this.f9390b[i2], i);
        }
        return new c(this.f9389a, iArr);
    }

    c a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        if (i2 == 0) {
            return this.f9389a.a();
        }
        int length = this.f9390b.length;
        int[] iArr = new int[i + length];
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = this.f9389a.d(this.f9390b[i3], i2);
        }
        return new c(this.f9389a, iArr);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(a() * 8);
        for (int iA = a(); iA >= 0; iA--) {
            int iA2 = a(iA);
            if (iA2 != 0) {
                if (iA2 < 0) {
                    sb.append(" - ");
                    iA2 = -iA2;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (iA == 0 || iA2 != 1) {
                    sb.append(iA2);
                }
                if (iA != 0) {
                    if (iA == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(iA);
                    }
                }
            }
        }
        return sb.toString();
    }
}
