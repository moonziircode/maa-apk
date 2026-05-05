package com.google.c.g.a;

import com.google.c.q;

/* JADX INFO: loaded from: classes.dex */
final class h extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f9414a;

    h(c cVar, boolean z) {
        super(cVar);
        this.f9414a = z;
    }

    private void f() {
        for (d dVar : b()) {
            if (dVar != null) {
                dVar.b();
            }
        }
    }

    void a(a aVar) {
        d[] dVarArrB = b();
        f();
        a(dVarArrB, aVar);
        c cVarA = a();
        q qVarE = this.f9414a ? cVarA.e() : cVarA.f();
        q qVarG = this.f9414a ? cVarA.g() : cVarA.h();
        int iB = b((int) qVarE.b());
        int iB2 = b((int) qVarG.b());
        int iH = -1;
        int i = 0;
        int iMax = 1;
        while (iB < iB2) {
            if (dVarArrB[iB] != null) {
                d dVar = dVarArrB[iB];
                int iH2 = dVar.h() - iH;
                if (iH2 == 0) {
                    i++;
                } else {
                    if (iH2 == 1) {
                        iMax = Math.max(iMax, i);
                        iH = dVar.h();
                    } else if (iH2 < 0 || dVar.h() >= aVar.c() || iH2 > iB) {
                        dVarArrB[iB] = null;
                    } else {
                        if (iMax > 2) {
                            iH2 *= iMax - 2;
                        }
                        boolean z = iH2 >= iB;
                        for (int i2 = 1; i2 <= iH2 && !z; i2++) {
                            z = dVarArrB[iB - i2] != null;
                        }
                        if (z) {
                            dVarArrB[iB] = null;
                        } else {
                            iH = dVar.h();
                        }
                    }
                    i = 1;
                }
            }
            iB++;
        }
    }

    int[] c() {
        int iH;
        a aVarD = d();
        if (aVarD == null) {
            return null;
        }
        b(aVarD);
        int iC = aVarD.c();
        int[] iArr = new int[iC];
        for (d dVar : b()) {
            if (dVar != null && (iH = dVar.h()) < iC) {
                iArr[iH] = iArr[iH] + 1;
            }
        }
        return iArr;
    }

    private void b(a aVar) {
        c cVarA = a();
        q qVarE = this.f9414a ? cVarA.e() : cVarA.f();
        q qVarG = this.f9414a ? cVarA.g() : cVarA.h();
        int iB = b((int) qVarG.b());
        d[] dVarArrB = b();
        int iH = -1;
        int i = 0;
        int iMax = 1;
        for (int iB2 = b((int) qVarE.b()); iB2 < iB; iB2++) {
            if (dVarArrB[iB2] != null) {
                d dVar = dVarArrB[iB2];
                dVar.b();
                int iH2 = dVar.h() - iH;
                if (iH2 == 0) {
                    i++;
                } else {
                    if (iH2 == 1) {
                        iMax = Math.max(iMax, i);
                        iH = dVar.h();
                    } else if (dVar.h() >= aVar.c()) {
                        dVarArrB[iB2] = null;
                    } else {
                        iH = dVar.h();
                    }
                    i = 1;
                }
            }
        }
    }

    a d() {
        d[] dVarArrB = b();
        b bVar = new b();
        b bVar2 = new b();
        b bVar3 = new b();
        b bVar4 = new b();
        for (d dVar : dVarArrB) {
            if (dVar != null) {
                dVar.b();
                int iG = dVar.g() % 30;
                int iH = dVar.h();
                if (!this.f9414a) {
                    iH += 2;
                }
                int i = iH % 3;
                if (i == 0) {
                    bVar2.a((iG * 3) + 1);
                } else if (i == 1) {
                    bVar4.a(iG / 3);
                    bVar3.a(iG % 3);
                } else if (i == 2) {
                    bVar.a(iG + 1);
                }
            }
        }
        if (bVar.a().length == 0 || bVar2.a().length == 0 || bVar3.a().length == 0 || bVar4.a().length == 0 || bVar.a()[0] <= 0 || bVar2.a()[0] + bVar3.a()[0] < 3 || bVar2.a()[0] + bVar3.a()[0] > 90) {
            return null;
        }
        a aVar = new a(bVar.a()[0], bVar2.a()[0], bVar3.a()[0], bVar4.a()[0]);
        a(dVarArrB, aVar);
        return aVar;
    }

    private void a(d[] dVarArr, a aVar) {
        for (int i = 0; i < dVarArr.length; i++) {
            d dVar = dVarArr[i];
            if (dVarArr[i] != null) {
                int iG = dVar.g() % 30;
                int iH = dVar.h();
                if (iH > aVar.c()) {
                    dVarArr[i] = null;
                } else {
                    if (!this.f9414a) {
                        iH += 2;
                    }
                    int i2 = iH % 3;
                    if (i2 != 0) {
                        if (i2 == 1) {
                            if (iG / 3 != aVar.b() || iG % 3 != aVar.e()) {
                                dVarArr[i] = null;
                            }
                        } else if (i2 == 2 && iG + 1 != aVar.a()) {
                            dVarArr[i] = null;
                        }
                    } else if ((iG * 3) + 1 != aVar.d()) {
                        dVarArr[i] = null;
                    }
                }
            }
        }
    }

    boolean e() {
        return this.f9414a;
    }

    @Override // com.google.c.g.a.g
    public String toString() {
        return "IsLeft: " + this.f9414a + '\n' + super.toString();
    }
}
