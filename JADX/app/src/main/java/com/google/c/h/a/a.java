package com.google.c.h.a;

/* JADX INFO: loaded from: classes.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.c.c.b f9431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j f9432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g f9433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f9434d;

    a(com.google.c.c.b bVar) throws com.google.c.g {
        int iF = bVar.f();
        if (iF < 21 || (iF & 3) != 1) {
            throw com.google.c.g.a();
        }
        this.f9431a = bVar;
    }

    g a() throws com.google.c.g {
        g gVar = this.f9433c;
        if (gVar != null) {
            return gVar;
        }
        int iA = 0;
        int iA2 = 0;
        for (int i = 0; i < 6; i++) {
            iA2 = a(i, 8, iA2);
        }
        int iA3 = a(8, 7, a(8, 8, a(7, 8, iA2)));
        for (int i2 = 5; i2 >= 0; i2--) {
            iA3 = a(8, i2, iA3);
        }
        int iF = this.f9431a.f();
        int i3 = iF - 7;
        for (int i4 = iF - 1; i4 >= i3; i4--) {
            iA = a(8, i4, iA);
        }
        for (int i5 = iF - 8; i5 < iF; i5++) {
            iA = a(i5, 8, iA);
        }
        g gVarB = g.b(iA3, iA);
        this.f9433c = gVarB;
        if (gVarB != null) {
            return gVarB;
        }
        throw com.google.c.g.a();
    }

    j b() throws com.google.c.g {
        j jVar = this.f9432b;
        if (jVar != null) {
            return jVar;
        }
        int iF = this.f9431a.f();
        int i = (iF - 17) / 4;
        if (i <= 6) {
            return j.b(i);
        }
        int i2 = iF - 11;
        int iA = 0;
        int iA2 = 0;
        for (int i3 = 5; i3 >= 0; i3--) {
            for (int i4 = iF - 9; i4 >= i2; i4--) {
                iA2 = a(i4, i3, iA2);
            }
        }
        j jVarC = j.c(iA2);
        if (jVarC != null && jVarC.d() == iF) {
            this.f9432b = jVarC;
            return jVarC;
        }
        for (int i5 = 5; i5 >= 0; i5--) {
            for (int i6 = iF - 9; i6 >= i2; i6--) {
                iA = a(i5, i6, iA);
            }
        }
        j jVarC2 = j.c(iA);
        if (jVarC2 != null && jVarC2.d() == iF) {
            this.f9432b = jVarC2;
            return jVarC2;
        }
        throw com.google.c.g.a();
    }

    private int a(int i, int i2, int i3) {
        return this.f9434d ? this.f9431a.a(i2, i) : this.f9431a.a(i, i2) ? (i3 << 1) | 1 : i3 << 1;
    }

    byte[] c() throws com.google.c.g {
        g gVarA = a();
        j jVarB = b();
        c cVar = c.values()[gVarA.b()];
        int iF = this.f9431a.f();
        cVar.a(this.f9431a, iF);
        com.google.c.c.b bVarE = jVarB.e();
        byte[] bArr = new byte[jVarB.c()];
        int i = iF - 1;
        boolean z = true;
        int i2 = i;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i2 > 0) {
            if (i2 == 6) {
                i2--;
            }
            for (int i6 = 0; i6 < iF; i6++) {
                int i7 = z ? i - i6 : i6;
                for (int i8 = 0; i8 < 2; i8++) {
                    int i9 = i2 - i8;
                    if (!bVarE.a(i9, i7)) {
                        i4++;
                        i5 <<= 1;
                        if (this.f9431a.a(i9, i7)) {
                            i5 |= 1;
                        }
                        if (i4 == 8) {
                            bArr[i3] = (byte) i5;
                            i3++;
                            i4 = 0;
                            i5 = 0;
                        }
                    }
                }
            }
            z = !z;
            i2 -= 2;
        }
        if (i3 == jVarB.c()) {
            return bArr;
        }
        throw com.google.c.g.a();
    }

    void d() {
        if (this.f9433c == null) {
            return;
        }
        c.values()[this.f9433c.b()].a(this.f9431a, this.f9431a.f());
    }

    void a(boolean z) {
        this.f9432b = null;
        this.f9433c = null;
        this.f9434d = z;
    }

    void e() {
        int i = 0;
        while (i < this.f9431a.e()) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < this.f9431a.f(); i3++) {
                if (this.f9431a.a(i, i3) != this.f9431a.a(i3, i)) {
                    this.f9431a.c(i3, i);
                    this.f9431a.c(i, i3);
                }
            }
            i = i2;
        }
    }
}
