package com.google.c.d.b;

import com.google.c.c.b;
import com.google.c.c.g;
import com.google.c.c.i;
import com.google.c.k;
import com.google.c.q;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f9270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.c.c.a.b f9271b;

    public a(b bVar) throws k {
        this.f9270a = bVar;
        this.f9271b = new com.google.c.c.a.b(bVar);
    }

    public g a() throws k {
        int iMax;
        int i;
        q[] qVarArrB = b(a(this.f9271b.a()));
        qVarArrB[3] = c(qVarArrB);
        if (qVarArrB[3] == null) {
            throw k.a();
        }
        q[] qVarArrD = d(qVarArrB);
        q qVar = qVarArrD[0];
        q qVar2 = qVarArrD[1];
        q qVar3 = qVarArrD[2];
        q qVar4 = qVarArrD[3];
        int iA = a(qVar, qVar4) + 1;
        int iA2 = a(qVar3, qVar4) + 1;
        if ((iA & 1) == 1) {
            iA++;
        }
        if ((iA2 & 1) == 1) {
            iA2++;
        }
        if (iA * 4 >= iA2 * 7 || iA2 * 4 >= iA * 7) {
            iMax = iA;
            i = iA2;
        } else {
            iMax = Math.max(iA, iA2);
            i = iMax;
        }
        return new g(a(this.f9270a, qVar, qVar2, qVar3, qVar4, iMax, i), new q[]{qVar, qVar2, qVar3, qVar4});
    }

    private static q a(q qVar, q qVar2, int i) {
        float f = i + 1;
        return new q(qVar.a() + ((qVar2.a() - qVar.a()) / f), qVar.b() + ((qVar2.b() - qVar.b()) / f));
    }

    private static q a(q qVar, float f, float f2) {
        float fA = qVar.a();
        float fB = qVar.b();
        return new q(fA < f ? fA - 1.0f : fA + 1.0f, fB < f2 ? fB - 1.0f : fB + 1.0f);
    }

    private q[] a(q[] qVarArr) {
        q qVar = qVarArr[0];
        q qVar2 = qVarArr[1];
        q qVar3 = qVarArr[3];
        q qVar4 = qVarArr[2];
        int iA = a(qVar, qVar2);
        int iA2 = a(qVar2, qVar3);
        int iA3 = a(qVar3, qVar4);
        int iA4 = a(qVar4, qVar);
        q[] qVarArr2 = {qVar4, qVar, qVar2, qVar3};
        if (iA > iA2) {
            qVarArr2[0] = qVar;
            qVarArr2[1] = qVar2;
            qVarArr2[2] = qVar3;
            qVarArr2[3] = qVar4;
            iA = iA2;
        }
        if (iA > iA3) {
            qVarArr2[0] = qVar2;
            qVarArr2[1] = qVar3;
            qVarArr2[2] = qVar4;
            qVarArr2[3] = qVar;
        } else {
            iA3 = iA;
        }
        if (iA3 > iA4) {
            qVarArr2[0] = qVar3;
            qVarArr2[1] = qVar4;
            qVarArr2[2] = qVar;
            qVarArr2[3] = qVar2;
        }
        return qVarArr2;
    }

    private q[] b(q[] qVarArr) {
        q qVar = qVarArr[0];
        q qVar2 = qVarArr[1];
        q qVar3 = qVarArr[2];
        q qVar4 = qVarArr[3];
        int iA = (a(qVar, qVar4) + 1) << 2;
        if (a(a(qVar2, qVar3, iA), qVar) < a(a(qVar3, qVar2, iA), qVar4)) {
            qVarArr[0] = qVar;
            qVarArr[1] = qVar2;
            qVarArr[2] = qVar3;
            qVarArr[3] = qVar4;
        } else {
            qVarArr[0] = qVar2;
            qVarArr[1] = qVar3;
            qVarArr[2] = qVar4;
            qVarArr[3] = qVar;
        }
        return qVarArr;
    }

    private q c(q[] qVarArr) {
        q qVar = qVarArr[0];
        q qVar2 = qVarArr[1];
        q qVar3 = qVarArr[2];
        q qVar4 = qVarArr[3];
        int iA = a(qVar, qVar4);
        q qVarA = a(qVar, qVar2, (a(qVar2, qVar4) + 1) << 2);
        q qVarA2 = a(qVar3, qVar2, (iA + 1) << 2);
        int iA2 = a(qVarA, qVar4);
        int iA3 = a(qVarA2, qVar4);
        float f = iA2 + 1;
        q qVar5 = new q(qVar4.a() + ((qVar3.a() - qVar2.a()) / f), qVar4.b() + ((qVar3.b() - qVar2.b()) / f));
        float f2 = iA3 + 1;
        q qVar6 = new q(qVar4.a() + ((qVar.a() - qVar2.a()) / f2), qVar4.b() + ((qVar.b() - qVar2.b()) / f2));
        if (a(qVar5)) {
            return (a(qVar6) && a(qVarA, qVar5) + a(qVarA2, qVar5) <= a(qVarA, qVar6) + a(qVarA2, qVar6)) ? qVar6 : qVar5;
        }
        if (a(qVar6)) {
            return qVar6;
        }
        return null;
    }

    private q[] d(q[] qVarArr) {
        q qVar = qVarArr[0];
        q qVar2 = qVarArr[1];
        q qVar3 = qVarArr[2];
        q qVar4 = qVarArr[3];
        int iA = a(qVar, qVar4) + 1;
        q qVarA = a(qVar, qVar2, (a(qVar3, qVar4) + 1) << 2);
        q qVarA2 = a(qVar3, qVar2, iA << 2);
        int iA2 = a(qVarA, qVar4) + 1;
        int iA3 = a(qVarA2, qVar4) + 1;
        if ((iA2 & 1) == 1) {
            iA2++;
        }
        if ((iA3 & 1) == 1) {
            iA3++;
        }
        float fA = (((qVar.a() + qVar2.a()) + qVar3.a()) + qVar4.a()) / 4.0f;
        float fB = (((qVar.b() + qVar2.b()) + qVar3.b()) + qVar4.b()) / 4.0f;
        q qVarA3 = a(qVar, fA, fB);
        q qVarA4 = a(qVar2, fA, fB);
        q qVarA5 = a(qVar3, fA, fB);
        q qVarA6 = a(qVar4, fA, fB);
        int i = iA3 << 2;
        int i2 = iA2 << 2;
        return new q[]{a(a(qVarA3, qVarA4, i), qVarA6, i2), a(a(qVarA4, qVarA3, i), qVarA5, i2), a(a(qVarA5, qVarA6, i), qVarA4, i2), a(a(qVarA6, qVarA5, i), qVarA3, i2)};
    }

    private boolean a(q qVar) {
        return qVar.a() >= 0.0f && qVar.a() < ((float) this.f9270a.e()) && qVar.b() > 0.0f && qVar.b() < ((float) this.f9270a.f());
    }

    private static b a(b bVar, q qVar, q qVar2, q qVar3, q qVar4, int i, int i2) throws k {
        float f = i - 0.5f;
        float f2 = i2 - 0.5f;
        return i.a().a(bVar, i, i2, 0.5f, 0.5f, f, 0.5f, f, f2, 0.5f, f2, qVar.a(), qVar.b(), qVar4.a(), qVar4.b(), qVar3.a(), qVar3.b(), qVar2.a(), qVar2.b());
    }

    private int a(q qVar, q qVar2) {
        int iA = (int) qVar.a();
        int iB = (int) qVar.b();
        int iA2 = (int) qVar2.a();
        int iB2 = (int) qVar2.b();
        int i = 0;
        boolean z = Math.abs(iB2 - iB) > Math.abs(iA2 - iA);
        if (z) {
            iB = iA;
            iA = iB;
            iB2 = iA2;
            iA2 = iB2;
        }
        int iAbs = Math.abs(iA2 - iA);
        int iAbs2 = Math.abs(iB2 - iB);
        int i2 = (-iAbs) / 2;
        int i3 = iB < iB2 ? 1 : -1;
        int i4 = iA >= iA2 ? -1 : 1;
        boolean zA = this.f9270a.a(z ? iB : iA, z ? iA : iB);
        while (iA != iA2) {
            boolean zA2 = this.f9270a.a(z ? iB : iA, z ? iA : iB);
            if (zA2 != zA) {
                i++;
                zA = zA2;
            }
            i2 += iAbs2;
            if (i2 > 0) {
                if (iB == iB2) {
                    break;
                }
                iB += i3;
                i2 -= iAbs;
            }
            iA += i4;
        }
        return i;
    }
}
