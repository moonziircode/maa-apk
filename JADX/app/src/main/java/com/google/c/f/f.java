package com.google.c.f;

/* JADX INFO: loaded from: classes.dex */
public final class f extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f9351a = new int[4];

    @Override // com.google.c.f.p
    protected int a(com.google.c.c.a aVar, int[] iArr, StringBuilder sb) throws com.google.c.k {
        int[] iArr2 = this.f9351a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iA = aVar.a();
        int i = iArr[1];
        for (int i2 = 0; i2 < 4 && i < iA; i2++) {
            sb.append((char) (a(aVar, iArr2, i, e) + 48));
            for (int i3 : iArr2) {
                i += i3;
            }
        }
        int i4 = a(aVar, i, true, f9372c)[1];
        for (int i5 = 0; i5 < 4 && i4 < iA; i5++) {
            sb.append((char) (a(aVar, iArr2, i4, e) + 48));
            for (int i6 : iArr2) {
                i4 += i6;
            }
        }
        return i4;
    }

    @Override // com.google.c.f.p
    com.google.c.a b() {
        return com.google.c.a.EAN_8;
    }
}
