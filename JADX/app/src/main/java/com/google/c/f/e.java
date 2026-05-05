package com.google.c.f;

/* JADX INFO: loaded from: classes.dex */
public final class e extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int[] f9350a = {0, 11, 13, 14, 19, 25, 28, 21, 22, 26};
    private final int[] g = new int[4];

    @Override // com.google.c.f.p
    protected int a(com.google.c.c.a aVar, int[] iArr, StringBuilder sb) throws com.google.c.k {
        int[] iArr2 = this.g;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iA = aVar.a();
        int i = iArr[1];
        int i2 = 0;
        for (int i3 = 0; i3 < 6 && i < iA; i3++) {
            int iA2 = a(aVar, iArr2, i, f);
            sb.append((char) ((iA2 % 10) + 48));
            for (int i4 : iArr2) {
                i += i4;
            }
            if (iA2 >= 10) {
                i2 |= 1 << (5 - i3);
            }
        }
        a(sb, i2);
        int i5 = a(aVar, i, true, f9372c)[1];
        for (int i6 = 0; i6 < 6 && i5 < iA; i6++) {
            sb.append((char) (a(aVar, iArr2, i5, e) + 48));
            for (int i7 : iArr2) {
                i5 += i7;
            }
        }
        return i5;
    }

    @Override // com.google.c.f.p
    com.google.c.a b() {
        return com.google.c.a.EAN_13;
    }

    private static void a(StringBuilder sb, int i) throws com.google.c.k {
        for (int i2 = 0; i2 < 10; i2++) {
            if (i == f9350a[i2]) {
                sb.insert(0, (char) (i2 + 48));
                return;
            }
        }
        throw com.google.c.k.a();
    }
}
