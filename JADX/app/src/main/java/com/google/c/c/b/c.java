package com.google.c.c.b;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f9217a;

    public c(a aVar) {
        this.f9217a = aVar;
    }

    public void a(int[] iArr, int i) throws e {
        b bVar = new b(this.f9217a, iArr);
        int[] iArr2 = new int[i];
        boolean z = true;
        for (int i2 = 0; i2 < i; i2++) {
            a aVar = this.f9217a;
            int iB = bVar.b(aVar.a(aVar.d() + i2));
            iArr2[(i - 1) - i2] = iB;
            if (iB != 0) {
                z = false;
            }
        }
        if (z) {
            return;
        }
        b[] bVarArrA = a(this.f9217a.a(i, 1), new b(this.f9217a, iArr2), i);
        b bVar2 = bVarArrA[0];
        b bVar3 = bVarArrA[1];
        int[] iArrA = a(bVar2);
        int[] iArrA2 = a(bVar3, iArrA);
        for (int i3 = 0; i3 < iArrA.length; i3++) {
            int length = (iArr.length - 1) - this.f9217a.b(iArrA[i3]);
            if (length < 0) {
                throw new e("Bad error location");
            }
            iArr[length] = a.b(iArr[length], iArrA2[i3]);
        }
    }

    private b[] a(b bVar, b bVar2, int i) throws e {
        if (bVar.b() < bVar2.b()) {
            bVar2 = bVar;
            bVar = bVar2;
        }
        b bVarA = this.f9217a.a();
        b bVarB = this.f9217a.b();
        do {
            b bVar3 = bVar2;
            bVar2 = bVar;
            bVar = bVar3;
            b bVar4 = bVarB;
            b bVar5 = bVarA;
            bVarA = bVar4;
            if (bVar.b() >= i / 2) {
                if (bVar.c()) {
                    throw new e("r_{i-1} was zero");
                }
                b bVarA2 = this.f9217a.a();
                int iC = this.f9217a.c(bVar.a(bVar.b()));
                while (bVar2.b() >= bVar.b() && !bVar2.c()) {
                    int iB = bVar2.b() - bVar.b();
                    int iC2 = this.f9217a.c(bVar2.a(bVar2.b()), iC);
                    bVarA2 = bVarA2.a(this.f9217a.a(iB, iC2));
                    bVar2 = bVar2.a(bVar.a(iB, iC2));
                }
                bVarB = bVarA2.b(bVarA).a(bVar5);
            } else {
                int iA = bVarA.a(0);
                if (iA == 0) {
                    throw new e("sigmaTilde(0) was zero");
                }
                int iC3 = this.f9217a.c(iA);
                return new b[]{bVarA.c(iC3), bVar.c(iC3)};
            }
        } while (bVar2.b() < bVar.b());
        throw new IllegalStateException("Division algorithm failed to reduce polynomial?");
    }

    private int[] a(b bVar) throws e {
        int iB = bVar.b();
        int i = 0;
        if (iB == 1) {
            return new int[]{bVar.a(1)};
        }
        int[] iArr = new int[iB];
        for (int i2 = 1; i2 < this.f9217a.c() && i < iB; i2++) {
            if (bVar.b(i2) == 0) {
                iArr[i] = this.f9217a.c(i2);
                i++;
            }
        }
        if (i == iB) {
            return iArr;
        }
        throw new e("Error locator degree does not match number of roots");
    }

    private int[] a(b bVar, int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i = 0; i < length; i++) {
            int iC = this.f9217a.c(iArr[i]);
            int iC2 = 1;
            for (int i2 = 0; i2 < length; i2++) {
                if (i != i2) {
                    int iC3 = this.f9217a.c(iArr[i2], iC);
                    iC2 = this.f9217a.c(iC2, (iC3 & 1) == 0 ? iC3 | 1 : iC3 & (-2));
                }
            }
            iArr2[i] = this.f9217a.c(bVar.b(iC), this.f9217a.c(iC2));
            if (this.f9217a.d() != 0) {
                iArr2[i] = this.f9217a.c(iArr2[i], iC);
            }
        }
        return iArr2;
    }
}
