package com.google.c.c.a;

import com.google.c.k;
import com.google.c.q;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.c.c.b f9203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f9206d;
    private final int e;
    private final int f;
    private final int g;

    public b(com.google.c.c.b bVar) throws k {
        this(bVar, 10, bVar.e() / 2, bVar.f() / 2);
    }

    public b(com.google.c.c.b bVar, int i, int i2, int i3) throws k {
        this.f9203a = bVar;
        int iF = bVar.f();
        this.f9204b = iF;
        int iE = bVar.e();
        this.f9205c = iE;
        int i4 = i / 2;
        int i5 = i2 - i4;
        this.f9206d = i5;
        int i6 = i2 + i4;
        this.e = i6;
        int i7 = i3 - i4;
        this.g = i7;
        int i8 = i3 + i4;
        this.f = i8;
        if (i7 < 0 || i5 < 0 || i8 >= iF || i6 >= iE) {
            throw k.a();
        }
    }

    public q[] a() throws k {
        int i = this.f9206d;
        int i2 = this.e;
        int i3 = this.g;
        int i4 = this.f;
        boolean z = false;
        boolean z2 = true;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        while (z2) {
            boolean zA = true;
            boolean z7 = false;
            while (true) {
                if ((!zA && z3) || i2 >= this.f9205c) {
                    break;
                }
                zA = a(i3, i4, i2, false);
                if (zA) {
                    i2++;
                    z3 = true;
                    z7 = true;
                } else if (!z3) {
                    i2++;
                }
            }
            if (i2 < this.f9205c) {
                boolean zA2 = true;
                while (true) {
                    if ((!zA2 && z4) || i4 >= this.f9204b) {
                        break;
                    }
                    zA2 = a(i, i2, i4, true);
                    if (zA2) {
                        i4++;
                        z4 = true;
                        z7 = true;
                    } else if (!z4) {
                        i4++;
                    }
                }
                if (i4 < this.f9204b) {
                    boolean zA3 = true;
                    while (true) {
                        if ((!zA3 && z5) || i < 0) {
                            break;
                        }
                        zA3 = a(i3, i4, i, false);
                        if (zA3) {
                            i--;
                            z5 = true;
                            z7 = true;
                        } else if (!z5) {
                            i--;
                        }
                    }
                    if (i >= 0) {
                        z2 = z7;
                        boolean zA4 = true;
                        while (true) {
                            if ((!zA4 && z6) || i3 < 0) {
                                break;
                            }
                            zA4 = a(i, i2, i3, true);
                            if (zA4) {
                                i3--;
                                z2 = true;
                                z6 = true;
                            } else if (!z6) {
                                i3--;
                            }
                        }
                        if (i3 < 0) {
                        }
                    }
                }
            }
            z = true;
            break;
        }
        if (z) {
            throw k.a();
        }
        int i5 = i2 - i;
        q qVarA = null;
        q qVarA2 = null;
        for (int i6 = 1; qVarA2 == null && i6 < i5; i6++) {
            qVarA2 = a(i, i4 - i6, i + i6, i4);
        }
        if (qVarA2 == null) {
            throw k.a();
        }
        q qVarA3 = null;
        for (int i7 = 1; qVarA3 == null && i7 < i5; i7++) {
            qVarA3 = a(i, i3 + i7, i + i7, i3);
        }
        if (qVarA3 == null) {
            throw k.a();
        }
        q qVarA4 = null;
        for (int i8 = 1; qVarA4 == null && i8 < i5; i8++) {
            qVarA4 = a(i2, i3 + i8, i2 - i8, i3);
        }
        if (qVarA4 == null) {
            throw k.a();
        }
        for (int i9 = 1; qVarA == null && i9 < i5; i9++) {
            qVarA = a(i2, i4 - i9, i2 - i9, i4);
        }
        if (qVarA == null) {
            throw k.a();
        }
        return a(qVarA, qVarA2, qVarA4, qVarA3);
    }

    private q a(float f, float f2, float f3, float f4) {
        int iA = a.a(a.a(f, f2, f3, f4));
        float f5 = iA;
        float f6 = (f3 - f) / f5;
        float f7 = (f4 - f2) / f5;
        for (int i = 0; i < iA; i++) {
            float f8 = i;
            int iA2 = a.a((f8 * f6) + f);
            int iA3 = a.a((f8 * f7) + f2);
            if (this.f9203a.a(iA2, iA3)) {
                return new q(iA2, iA3);
            }
        }
        return null;
    }

    private q[] a(q qVar, q qVar2, q qVar3, q qVar4) {
        float fA = qVar.a();
        float fB = qVar.b();
        float fA2 = qVar2.a();
        float fB2 = qVar2.b();
        float fA3 = qVar3.a();
        float fB3 = qVar3.b();
        float fA4 = qVar4.a();
        float fB4 = qVar4.b();
        return fA < ((float) this.f9205c) / 2.0f ? new q[]{new q(fA4 - 1.0f, fB4 + 1.0f), new q(fA2 + 1.0f, fB2 + 1.0f), new q(fA3 - 1.0f, fB3 - 1.0f), new q(fA + 1.0f, fB - 1.0f)} : new q[]{new q(fA4 + 1.0f, fB4 + 1.0f), new q(fA2 + 1.0f, fB2 - 1.0f), new q(fA3 - 1.0f, fB3 + 1.0f), new q(fA - 1.0f, fB - 1.0f)};
    }

    private boolean a(int i, int i2, int i3, boolean z) {
        if (z) {
            while (i <= i2) {
                if (this.f9203a.a(i, i3)) {
                    return true;
                }
                i++;
            }
            return false;
        }
        while (i <= i2) {
            if (this.f9203a.a(i3, i)) {
                return true;
            }
            i++;
        }
        return false;
    }
}
