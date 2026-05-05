package com.google.c;

/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f9515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f9516b;

    public q(float f, float f2) {
        this.f9515a = f;
        this.f9516b = f2;
    }

    public final float a() {
        return this.f9515a;
    }

    public final float b() {
        return this.f9516b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (this.f9515a == qVar.f9515a && this.f9516b == qVar.f9516b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.f9515a) * 31) + Float.floatToIntBits(this.f9516b);
    }

    public final String toString() {
        return "(" + this.f9515a + ',' + this.f9516b + ')';
    }

    public static void a(q[] qVarArr) {
        q qVar;
        q qVar2;
        q qVar3;
        float fA = a(qVarArr[0], qVarArr[1]);
        float fA2 = a(qVarArr[1], qVarArr[2]);
        float fA3 = a(qVarArr[0], qVarArr[2]);
        if (fA2 >= fA && fA2 >= fA3) {
            qVar = qVarArr[0];
            qVar2 = qVarArr[1];
            qVar3 = qVarArr[2];
        } else if (fA3 >= fA2 && fA3 >= fA) {
            qVar = qVarArr[1];
            qVar2 = qVarArr[0];
            qVar3 = qVarArr[2];
        } else {
            qVar = qVarArr[2];
            qVar2 = qVarArr[0];
            qVar3 = qVarArr[1];
        }
        if (a(qVar2, qVar, qVar3) < 0.0f) {
            q qVar4 = qVar3;
            qVar3 = qVar2;
            qVar2 = qVar4;
        }
        qVarArr[0] = qVar2;
        qVarArr[1] = qVar;
        qVarArr[2] = qVar3;
    }

    public static float a(q qVar, q qVar2) {
        return com.google.c.c.a.a.a(qVar.f9515a, qVar.f9516b, qVar2.f9515a, qVar2.f9516b);
    }

    private static float a(q qVar, q qVar2, q qVar3) {
        float f = qVar2.f9515a;
        float f2 = qVar2.f9516b;
        return ((qVar3.f9515a - f) * (qVar.f9516b - f2)) - ((qVar3.f9516b - f2) * (qVar.f9515a - f));
    }
}
