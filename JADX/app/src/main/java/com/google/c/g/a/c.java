package com.google.c.g.a;

import com.google.c.k;
import com.google.c.q;

/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.c.c.b f9392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f9393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q f9394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q f9395d;
    private final q e;
    private final int f;
    private final int g;
    private final int h;
    private final int i;

    c(com.google.c.c.b bVar, q qVar, q qVar2, q qVar3, q qVar4) throws k {
        boolean z = qVar == null || qVar2 == null;
        boolean z2 = qVar3 == null || qVar4 == null;
        if (z && z2) {
            throw k.a();
        }
        if (z) {
            qVar = new q(0.0f, qVar3.b());
            qVar2 = new q(0.0f, qVar4.b());
        } else if (z2) {
            qVar3 = new q(bVar.e() - 1, qVar.b());
            qVar4 = new q(bVar.e() - 1, qVar2.b());
        }
        this.f9392a = bVar;
        this.f9393b = qVar;
        this.f9394c = qVar2;
        this.f9395d = qVar3;
        this.e = qVar4;
        this.f = (int) Math.min(qVar.a(), qVar2.a());
        this.g = (int) Math.max(qVar3.a(), qVar4.a());
        this.h = (int) Math.min(qVar.b(), qVar3.b());
        this.i = (int) Math.max(qVar2.b(), qVar4.b());
    }

    c(c cVar) {
        this.f9392a = cVar.f9392a;
        this.f9393b = cVar.f9393b;
        this.f9394c = cVar.f9394c;
        this.f9395d = cVar.f9395d;
        this.e = cVar.e;
        this.f = cVar.f;
        this.g = cVar.g;
        this.h = cVar.h;
        this.i = cVar.i;
    }

    static c a(c cVar, c cVar2) throws k {
        return cVar == null ? cVar2 : cVar2 == null ? cVar : new c(cVar.f9392a, cVar.f9393b, cVar.f9394c, cVar2.f9395d, cVar2.e);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    com.google.c.g.a.c a(int r13, int r14, boolean r15) throws com.google.c.k {
        /*
            r12 = this;
            com.google.c.q r0 = r12.f9393b
            com.google.c.q r1 = r12.f9394c
            com.google.c.q r2 = r12.f9395d
            com.google.c.q r3 = r12.e
            if (r13 <= 0) goto L29
            if (r15 == 0) goto Le
            r4 = r0
            goto Lf
        Le:
            r4 = r2
        Lf:
            float r5 = r4.b()
            int r5 = (int) r5
            int r5 = r5 - r13
            if (r5 >= 0) goto L18
            r5 = 0
        L18:
            com.google.c.q r13 = new com.google.c.q
            float r4 = r4.a()
            float r5 = (float) r5
            r13.<init>(r4, r5)
            if (r15 == 0) goto L26
            r8 = r13
            goto L2a
        L26:
            r10 = r13
            r8 = r0
            goto L2b
        L29:
            r8 = r0
        L2a:
            r10 = r2
        L2b:
            if (r14 <= 0) goto L5b
            if (r15 == 0) goto L32
            com.google.c.q r13 = r12.f9394c
            goto L34
        L32:
            com.google.c.q r13 = r12.e
        L34:
            float r0 = r13.b()
            int r0 = (int) r0
            int r0 = r0 + r14
            com.google.c.c.b r14 = r12.f9392a
            int r14 = r14.f()
            if (r0 < r14) goto L4a
            com.google.c.c.b r14 = r12.f9392a
            int r14 = r14.f()
            int r0 = r14 + (-1)
        L4a:
            com.google.c.q r14 = new com.google.c.q
            float r13 = r13.a()
            float r0 = (float) r0
            r14.<init>(r13, r0)
            if (r15 == 0) goto L58
            r9 = r14
            goto L5c
        L58:
            r11 = r14
            r9 = r1
            goto L5d
        L5b:
            r9 = r1
        L5c:
            r11 = r3
        L5d:
            com.google.c.g.a.c r13 = new com.google.c.g.a.c
            com.google.c.c.b r7 = r12.f9392a
            r6 = r13
            r6.<init>(r7, r8, r9, r10, r11)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.c.g.a.c.a(int, int, boolean):com.google.c.g.a.c");
    }

    int a() {
        return this.f;
    }

    int b() {
        return this.g;
    }

    int c() {
        return this.h;
    }

    int d() {
        return this.i;
    }

    q e() {
        return this.f9393b;
    }

    q f() {
        return this.f9395d;
    }

    q g() {
        return this.f9394c;
    }

    q h() {
        return this.e;
    }
}
