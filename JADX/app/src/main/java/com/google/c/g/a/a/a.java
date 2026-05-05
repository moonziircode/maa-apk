package com.google.c.g.a.a;

import com.google.c.d;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f9384a = b.f9385a;

    public int a(int[] iArr, int i, int[] iArr2) throws d {
        c cVar = new c(this.f9384a, iArr);
        int[] iArr3 = new int[i];
        boolean z = false;
        for (int i2 = i; i2 > 0; i2--) {
            int iB = cVar.b(this.f9384a.a(i2));
            iArr3[i - i2] = iB;
            if (iB != 0) {
                z = true;
            }
        }
        if (!z) {
            return 0;
        }
        c cVarB = this.f9384a.b();
        if (iArr2 != null) {
            for (int i3 : iArr2) {
                int iA = this.f9384a.a((iArr.length - 1) - i3);
                b bVar = this.f9384a;
                cVarB = cVarB.c(new c(bVar, new int[]{bVar.c(0, iA), 1}));
            }
        }
        c[] cVarArrA = a(this.f9384a.a(i, 1), new c(this.f9384a, iArr3), i);
        c cVar2 = cVarArrA[0];
        c cVar3 = cVarArrA[1];
        int[] iArrA = a(cVar2);
        int[] iArrA2 = a(cVar3, cVar2, iArrA);
        for (int i4 = 0; i4 < iArrA.length; i4++) {
            int length = (iArr.length - 1) - this.f9384a.b(iArrA[i4]);
            if (length < 0) {
                throw d.a();
            }
            iArr[length] = this.f9384a.c(iArr[length], iArrA2[i4]);
        }
        return iArrA.length;
    }

    private c[] a(c cVar, c cVar2, int i) throws d {
        if (cVar.a() < cVar2.a()) {
            cVar2 = cVar;
            cVar = cVar2;
        }
        c cVarA = this.f9384a.a();
        c cVarB = this.f9384a.b();
        while (true) {
            c cVar3 = cVar2;
            cVar2 = cVar;
            cVar = cVar3;
            c cVar4 = cVarB;
            c cVar5 = cVarA;
            cVarA = cVar4;
            if (cVar.a() >= i / 2) {
                if (cVar.b()) {
                    throw d.a();
                }
                c cVarA2 = this.f9384a.a();
                int iC = this.f9384a.c(cVar.a(cVar.a()));
                while (cVar2.a() >= cVar.a() && !cVar2.b()) {
                    int iA = cVar2.a() - cVar.a();
                    int iD = this.f9384a.d(cVar2.a(cVar2.a()), iC);
                    cVarA2 = cVarA2.a(this.f9384a.a(iA, iD));
                    cVar2 = cVar2.b(cVar.a(iA, iD));
                }
                cVarB = cVarA2.c(cVarA).b(cVar5).c();
            } else {
                int iA2 = cVarA.a(0);
                if (iA2 == 0) {
                    throw d.a();
                }
                int iC2 = this.f9384a.c(iA2);
                return new c[]{cVarA.c(iC2), cVar.c(iC2)};
            }
        }
    }

    private int[] a(c cVar) throws d {
        int iA = cVar.a();
        int[] iArr = new int[iA];
        int i = 0;
        for (int i2 = 1; i2 < this.f9384a.c() && i < iA; i2++) {
            if (cVar.b(i2) == 0) {
                iArr[i] = this.f9384a.c(i2);
                i++;
            }
        }
        if (i == iA) {
            return iArr;
        }
        throw d.a();
    }

    private int[] a(c cVar, c cVar2, int[] iArr) {
        int iA = cVar2.a();
        int[] iArr2 = new int[iA];
        for (int i = 1; i <= iA; i++) {
            iArr2[iA - i] = this.f9384a.d(i, cVar2.a(i));
        }
        c cVar3 = new c(this.f9384a, iArr2);
        int length = iArr.length;
        int[] iArr3 = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            int iC = this.f9384a.c(iArr[i2]);
            iArr3[i2] = this.f9384a.d(this.f9384a.c(0, cVar.b(iC)), this.f9384a.c(cVar3.b(iC)));
        }
        return iArr3;
    }
}
