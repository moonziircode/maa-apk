package com.google.c.d.a;

import com.google.c.g;

/* JADX INFO: loaded from: classes.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.c.c.b f9247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.c.c.b f9248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f9249c;

    a(com.google.c.c.b bVar) throws g {
        int iF = bVar.f();
        if (iF < 8 || iF > 144 || (iF & 1) != 0) {
            throw g.a();
        }
        this.f9249c = a(bVar);
        com.google.c.c.b bVarB = b(bVar);
        this.f9247a = bVarB;
        this.f9248b = new com.google.c.c.b(bVarB.e(), bVarB.f());
    }

    e a() {
        return this.f9249c;
    }

    private static e a(com.google.c.c.b bVar) throws g {
        return e.a(bVar.f(), bVar.e());
    }

    byte[] b() throws g {
        byte[] bArr = new byte[this.f9249c.f()];
        int iF = this.f9247a.f();
        int iE = this.f9247a.e();
        int i = 0;
        boolean z = false;
        int i2 = 0;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        int i3 = 4;
        while (true) {
            if (i3 == iF && i == 0 && !z) {
                bArr[i2] = (byte) a(iF, iE);
                i3 -= 2;
                i += 2;
                i2++;
                z = true;
            } else {
                int i4 = iF - 2;
                if (i3 == i4 && i == 0 && (iE & 3) != 0 && !z2) {
                    bArr[i2] = (byte) b(iF, iE);
                    i3 -= 2;
                    i += 2;
                    i2++;
                    z2 = true;
                } else if (i3 == iF + 4 && i == 2 && (iE & 7) == 0 && !z3) {
                    bArr[i2] = (byte) c(iF, iE);
                    i3 -= 2;
                    i += 2;
                    i2++;
                    z3 = true;
                } else if (i3 == i4 && i == 0 && (iE & 7) == 4 && !z4) {
                    bArr[i2] = (byte) d(iF, iE);
                    i3 -= 2;
                    i += 2;
                    i2++;
                    z4 = true;
                } else {
                    do {
                        if (i3 < iF && i >= 0 && !this.f9248b.a(i, i3)) {
                            bArr[i2] = (byte) b(i3, i, iF, iE);
                            i2++;
                        }
                        i3 -= 2;
                        i += 2;
                        if (i3 < 0) {
                            break;
                        }
                    } while (i < iE);
                    int i5 = i3 + 1;
                    int i6 = i + 3;
                    do {
                        if (i5 >= 0 && i6 < iE && !this.f9248b.a(i6, i5)) {
                            bArr[i2] = (byte) b(i5, i6, iF, iE);
                            i2++;
                        }
                        i5 += 2;
                        i6 -= 2;
                        if (i5 >= iF) {
                            break;
                        }
                    } while (i6 >= 0);
                    i3 = i5 + 3;
                    i = i6 + 1;
                }
            }
            if (i3 >= iF && i >= iE) {
                break;
            }
        }
        if (i2 == this.f9249c.f()) {
            return bArr;
        }
        throw g.a();
    }

    private boolean a(int i, int i2, int i3, int i4) {
        if (i < 0) {
            i += i3;
            i2 += 4 - ((i3 + 4) & 7);
        }
        if (i2 < 0) {
            i2 += i4;
            i += 4 - ((i4 + 4) & 7);
        }
        this.f9248b.b(i2, i);
        return this.f9247a.a(i2, i);
    }

    private int b(int i, int i2, int i3, int i4) {
        int i5 = i - 2;
        int i6 = i2 - 2;
        int i7 = (a(i5, i6, i3, i4) ? 1 : 0) << 1;
        int i8 = i2 - 1;
        if (a(i5, i8, i3, i4)) {
            i7 |= 1;
        }
        int i9 = i7 << 1;
        int i10 = i - 1;
        if (a(i10, i6, i3, i4)) {
            i9 |= 1;
        }
        int i11 = i9 << 1;
        if (a(i10, i8, i3, i4)) {
            i11 |= 1;
        }
        int i12 = i11 << 1;
        if (a(i10, i2, i3, i4)) {
            i12 |= 1;
        }
        int i13 = i12 << 1;
        if (a(i, i6, i3, i4)) {
            i13 |= 1;
        }
        int i14 = i13 << 1;
        if (a(i, i8, i3, i4)) {
            i14 |= 1;
        }
        int i15 = i14 << 1;
        return a(i, i2, i3, i4) ? i15 | 1 : i15;
    }

    private int a(int i, int i2) {
        int i3 = i - 1;
        int i4 = (a(i3, 0, i, i2) ? 1 : 0) << 1;
        if (a(i3, 1, i, i2)) {
            i4 |= 1;
        }
        int i5 = i4 << 1;
        if (a(i3, 2, i, i2)) {
            i5 |= 1;
        }
        int i6 = i5 << 1;
        if (a(0, i2 - 2, i, i2)) {
            i6 |= 1;
        }
        int i7 = i6 << 1;
        int i8 = i2 - 1;
        if (a(0, i8, i, i2)) {
            i7 |= 1;
        }
        int i9 = i7 << 1;
        if (a(1, i8, i, i2)) {
            i9 |= 1;
        }
        int i10 = i9 << 1;
        if (a(2, i8, i, i2)) {
            i10 |= 1;
        }
        int i11 = i10 << 1;
        return a(3, i8, i, i2) ? i11 | 1 : i11;
    }

    private int b(int i, int i2) {
        int i3 = (a(i + (-3), 0, i, i2) ? 1 : 0) << 1;
        if (a(i - 2, 0, i, i2)) {
            i3 |= 1;
        }
        int i4 = i3 << 1;
        if (a(i - 1, 0, i, i2)) {
            i4 |= 1;
        }
        int i5 = i4 << 1;
        if (a(0, i2 - 4, i, i2)) {
            i5 |= 1;
        }
        int i6 = i5 << 1;
        if (a(0, i2 - 3, i, i2)) {
            i6 |= 1;
        }
        int i7 = i6 << 1;
        if (a(0, i2 - 2, i, i2)) {
            i7 |= 1;
        }
        int i8 = i7 << 1;
        int i9 = i2 - 1;
        if (a(0, i9, i, i2)) {
            i8 |= 1;
        }
        int i10 = i8 << 1;
        return a(1, i9, i, i2) ? i10 | 1 : i10;
    }

    private int c(int i, int i2) {
        int i3 = i - 1;
        int i4 = (a(i3, 0, i, i2) ? 1 : 0) << 1;
        int i5 = i2 - 1;
        if (a(i3, i5, i, i2)) {
            i4 |= 1;
        }
        int i6 = i4 << 1;
        int i7 = i2 - 3;
        if (a(0, i7, i, i2)) {
            i6 |= 1;
        }
        int i8 = i6 << 1;
        int i9 = i2 - 2;
        if (a(0, i9, i, i2)) {
            i8 |= 1;
        }
        int i10 = i8 << 1;
        if (a(0, i5, i, i2)) {
            i10 |= 1;
        }
        int i11 = i10 << 1;
        if (a(1, i7, i, i2)) {
            i11 |= 1;
        }
        int i12 = i11 << 1;
        if (a(1, i9, i, i2)) {
            i12 |= 1;
        }
        int i13 = i12 << 1;
        return a(1, i5, i, i2) ? i13 | 1 : i13;
    }

    private int d(int i, int i2) {
        int i3 = (a(i + (-3), 0, i, i2) ? 1 : 0) << 1;
        if (a(i - 2, 0, i, i2)) {
            i3 |= 1;
        }
        int i4 = i3 << 1;
        if (a(i - 1, 0, i, i2)) {
            i4 |= 1;
        }
        int i5 = i4 << 1;
        if (a(0, i2 - 2, i, i2)) {
            i5 |= 1;
        }
        int i6 = i5 << 1;
        int i7 = i2 - 1;
        if (a(0, i7, i, i2)) {
            i6 |= 1;
        }
        int i8 = i6 << 1;
        if (a(1, i7, i, i2)) {
            i8 |= 1;
        }
        int i9 = i8 << 1;
        if (a(2, i7, i, i2)) {
            i9 |= 1;
        }
        int i10 = i9 << 1;
        return a(3, i7, i, i2) ? i10 | 1 : i10;
    }

    private com.google.c.c.b b(com.google.c.c.b bVar) {
        int iB = this.f9249c.b();
        int iC = this.f9249c.c();
        if (bVar.f() != iB) {
            throw new IllegalArgumentException("Dimension of bitMatrix must match the version size");
        }
        int iD = this.f9249c.d();
        int iE = this.f9249c.e();
        int i = iB / iD;
        int i2 = iC / iE;
        com.google.c.c.b bVar2 = new com.google.c.c.b(i2 * iE, i * iD);
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = i3 * iD;
            for (int i5 = 0; i5 < i2; i5++) {
                int i6 = i5 * iE;
                for (int i7 = 0; i7 < iD; i7++) {
                    int i8 = ((iD + 2) * i3) + 1 + i7;
                    int i9 = i4 + i7;
                    for (int i10 = 0; i10 < iE; i10++) {
                        if (bVar.a(((iE + 2) * i5) + 1 + i10, i8)) {
                            bVar2.b(i6 + i10, i9);
                        }
                    }
                }
            }
        }
        return bVar2;
    }
}
