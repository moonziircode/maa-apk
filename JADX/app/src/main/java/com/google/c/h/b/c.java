package com.google.c.h.b;

import com.google.c.c.g;
import com.google.c.c.i;
import com.google.c.h.a.j;
import com.google.c.k;
import com.google.c.q;
import com.google.c.r;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.c.c.b f9469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private r f9470b;

    public c(com.google.c.c.b bVar) {
        this.f9469a = bVar;
    }

    public final g a(Map<com.google.c.e, ?> map) throws k, com.google.c.g {
        this.f9470b = map == null ? null : (r) map.get(com.google.c.e.NEED_RESULT_POINT_CALLBACK);
        return a(new e(this.f9469a, this.f9470b).a(map));
    }

    protected final g a(f fVar) throws k, com.google.c.g {
        d dVarB = fVar.b();
        d dVarC = fVar.c();
        d dVarA = fVar.a();
        float fA = a(dVarB, dVarC, dVarA);
        if (fA < 1.0f) {
            throw k.a();
        }
        int iA = a(dVarB, dVarC, dVarA, fA);
        j jVarA = j.a(iA);
        int iD = jVarA.d() - 7;
        a aVarA = null;
        if (jVarA.b().length > 0) {
            float fA2 = (dVarC.a() - dVarB.a()) + dVarA.a();
            float fB = (dVarC.b() - dVarB.b()) + dVarA.b();
            float f = 1.0f - (3.0f / iD);
            int iA2 = (int) (dVarB.a() + ((fA2 - dVarB.a()) * f));
            int iB = (int) (dVarB.b() + (f * (fB - dVarB.b())));
            for (int i = 4; i <= 16; i <<= 1) {
                try {
                    aVarA = a(fA, iA2, iB, i);
                    break;
                } catch (k unused) {
                }
            }
        }
        return new g(a(this.f9469a, a(dVarB, dVarC, dVarA, aVarA, iA), iA), aVarA == null ? new q[]{dVarA, dVarB, dVarC} : new q[]{dVarA, dVarB, dVarC, aVarA});
    }

    private static com.google.c.c.k a(q qVar, q qVar2, q qVar3, q qVar4, int i) {
        float fA;
        float fB;
        float f;
        float f2 = i - 3.5f;
        if (qVar4 != null) {
            fA = qVar4.a();
            fB = qVar4.b();
            f = f2 - 3.0f;
        } else {
            fA = (qVar2.a() - qVar.a()) + qVar3.a();
            fB = (qVar2.b() - qVar.b()) + qVar3.b();
            f = f2;
        }
        return com.google.c.c.k.a(3.5f, 3.5f, f2, 3.5f, f, f, 3.5f, f2, qVar.a(), qVar.b(), qVar2.a(), qVar2.b(), fA, fB, qVar3.a(), qVar3.b());
    }

    private static com.google.c.c.b a(com.google.c.c.b bVar, com.google.c.c.k kVar, int i) throws k {
        return i.a().a(bVar, i, i, kVar);
    }

    private static int a(q qVar, q qVar2, q qVar3, float f) throws k {
        int iA = ((com.google.c.c.a.a.a(q.a(qVar, qVar2) / f) + com.google.c.c.a.a.a(q.a(qVar, qVar3) / f)) / 2) + 7;
        int i = iA & 3;
        if (i == 0) {
            return iA + 1;
        }
        if (i == 2) {
            return iA - 1;
        }
        if (i != 3) {
            return iA;
        }
        throw k.a();
    }

    protected final float a(q qVar, q qVar2, q qVar3) {
        return (a(qVar, qVar2) + a(qVar, qVar3)) / 2.0f;
    }

    private float a(q qVar, q qVar2) {
        float fA = a((int) qVar.a(), (int) qVar.b(), (int) qVar2.a(), (int) qVar2.b());
        float fA2 = a((int) qVar2.a(), (int) qVar2.b(), (int) qVar.a(), (int) qVar.b());
        return Float.isNaN(fA) ? fA2 / 7.0f : Float.isNaN(fA2) ? fA / 7.0f : (fA + fA2) / 14.0f;
    }

    private float a(int i, int i2, int i3, int i4) {
        float fE;
        float f;
        float fB = b(i, i2, i3, i4);
        int iE = i - (i3 - i);
        int iF = 0;
        if (iE < 0) {
            fE = i / (i - iE);
            iE = 0;
        } else if (iE >= this.f9469a.e()) {
            fE = ((this.f9469a.e() - 1) - i) / (iE - i);
            iE = this.f9469a.e() - 1;
        } else {
            fE = 1.0f;
        }
        float f2 = i2;
        int i5 = (int) (f2 - ((i4 - i2) * fE));
        if (i5 < 0) {
            f = f2 / (i2 - i5);
        } else if (i5 >= this.f9469a.f()) {
            f = ((this.f9469a.f() - 1) - i2) / (i5 - i2);
            iF = this.f9469a.f() - 1;
        } else {
            iF = i5;
            f = 1.0f;
        }
        return (fB + b(i, i2, (int) (i + ((iE - i) * f)), iF)) - 1.0f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0084, code lost:
    
        if (r15 != 2) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x008c, code lost:
    
        return com.google.c.c.a.a.a(r19, r6, r1, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x008d, code lost:
    
        return Float.NaN;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private float b(int r18, int r19, int r20, int r21) {
        /*
            r17 = this;
            int r0 = r21 - r19
            int r0 = java.lang.Math.abs(r0)
            int r1 = r20 - r18
            int r1 = java.lang.Math.abs(r1)
            r3 = 1
            if (r0 <= r1) goto L11
            r0 = 1
            goto L12
        L11:
            r0 = 0
        L12:
            if (r0 == 0) goto L1d
            r4 = r18
            r1 = r19
            r6 = r20
            r5 = r21
            goto L25
        L1d:
            r1 = r18
            r4 = r19
            r5 = r20
            r6 = r21
        L25:
            int r7 = r5 - r1
            int r7 = java.lang.Math.abs(r7)
            int r8 = r6 - r4
            int r8 = java.lang.Math.abs(r8)
            int r9 = -r7
            r10 = 2
            int r9 = r9 / r10
            r11 = -1
            if (r1 >= r5) goto L39
            r12 = 1
            goto L3a
        L39:
            r12 = -1
        L3a:
            if (r4 >= r6) goto L3d
            r11 = 1
        L3d:
            int r5 = r5 + r12
            r13 = r1
            r14 = r4
            r15 = 0
        L41:
            if (r13 == r5) goto L7f
            if (r0 == 0) goto L47
            r2 = r14
            goto L48
        L47:
            r2 = r13
        L48:
            if (r0 == 0) goto L4c
            r10 = r13
            goto L4d
        L4c:
            r10 = r14
        L4d:
            if (r15 != r3) goto L57
            r3 = r17
            r16 = r0
            r19 = r5
            r0 = 1
            goto L5e
        L57:
            r3 = r17
            r16 = r0
            r19 = r5
            r0 = 0
        L5e:
            com.google.c.c.b r5 = r3.f9469a
            boolean r2 = r5.a(r2, r10)
            if (r0 != r2) goto L70
            r0 = 2
            if (r15 != r0) goto L6e
            float r0 = com.google.c.c.a.a.a(r13, r14, r1, r4)
            return r0
        L6e:
            int r15 = r15 + 1
        L70:
            int r9 = r9 + r8
            if (r9 <= 0) goto L77
            if (r14 == r6) goto L83
            int r14 = r14 + r11
            int r9 = r9 - r7
        L77:
            int r13 = r13 + r12
            r5 = r19
            r0 = r16
            r3 = 1
            r10 = 2
            goto L41
        L7f:
            r3 = r17
            r19 = r5
        L83:
            r0 = 2
            if (r15 != r0) goto L8d
            r5 = r19
            float r0 = com.google.c.c.a.a.a(r5, r6, r1, r4)
            return r0
        L8d:
            r0 = 2143289344(0x7fc00000, float:NaN)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.c.h.b.c.b(int, int, int, int):float");
    }

    protected final a a(float f, int i, int i2, float f2) throws k {
        int i3 = (int) (f2 * f);
        int iMax = Math.max(0, i - i3);
        int iMin = Math.min(this.f9469a.e() - 1, i + i3) - iMax;
        float f3 = 3.0f * f;
        if (iMin < f3) {
            throw k.a();
        }
        int iMax2 = Math.max(0, i2 - i3);
        int iMin2 = Math.min(this.f9469a.f() - 1, i2 + i3) - iMax2;
        if (iMin2 < f3) {
            throw k.a();
        }
        return new b(this.f9469a, iMax, iMax2, iMin, iMin2, f, this.f9470b).a();
    }
}
