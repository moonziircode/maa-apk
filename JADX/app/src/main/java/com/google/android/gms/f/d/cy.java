package com.google.android.gms.f.d;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class cy<T> implements dk<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final cs f5496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ec<?, ?> f5497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f5498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final aw<?> f5499d;

    private cy(ec<?, ?> ecVar, aw<?> awVar, cs csVar) {
        this.f5497b = ecVar;
        this.f5498c = awVar.a(csVar);
        this.f5499d = awVar;
        this.f5496a = csVar;
    }

    static <T> cy<T> a(ec<?, ?> ecVar, aw<?> awVar, cs csVar) {
        return new cy<>(ecVar, awVar, csVar);
    }

    @Override // com.google.android.gms.f.d.dk
    public final int a(T t) {
        int iHashCode = this.f5497b.a(t).hashCode();
        return this.f5498c ? (iHashCode * 53) + this.f5499d.a(t).hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.f.d.dk
    public final T a() {
        return (T) this.f5496a.j().f();
    }

    @Override // com.google.android.gms.f.d.dk
    public final void a(T t, ex exVar) throws IOException {
        Iterator itE = this.f5499d.a(t).e();
        while (itE.hasNext()) {
            Map.Entry entry = (Map.Entry) itE.next();
            bd bdVar = (bd) entry.getKey();
            if (bdVar.c() != ew.MESSAGE || bdVar.d() || bdVar.e()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            exVar.a(bdVar.a(), entry instanceof bw ? ((bw) entry).a().c() : entry.getValue());
        }
        ec<?, ?> ecVar = this.f5497b;
        ecVar.b(ecVar.a(t), exVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0061 A[EDGE_INSN: B:49:0x0061->B:27:0x0061 BREAK  A[LOOP:1: B:14:0x0032->B:52:0x0032], SYNTHETIC] */
    @Override // com.google.android.gms.f.d.dk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(T r8, byte[] r9, int r10, int r11, com.google.android.gms.f.d.z r12) throws java.io.IOException {
        /*
            r7 = this;
            com.google.android.gms.f.d.bj r8 = (com.google.android.gms.f.d.bj) r8
            com.google.android.gms.f.d.ed r0 = r8.zzjp
            com.google.android.gms.f.d.ed r1 = com.google.android.gms.f.d.ed.a()
            if (r0 != r1) goto L10
            com.google.android.gms.f.d.ed r0 = com.google.android.gms.f.d.ed.b()
            r8.zzjp = r0
        L10:
            r8 = r0
        L11:
            if (r10 >= r11) goto L6b
            int r2 = com.google.android.gms.f.d.y.a(r9, r10, r12)
            int r0 = r12.f5709a
            r10 = 11
            r1 = 2
            if (r0 == r10) goto L30
            r10 = r0 & 7
            if (r10 != r1) goto L2b
            r1 = r9
            r3 = r11
            r4 = r8
            r5 = r12
            int r10 = com.google.android.gms.f.d.y.a(r0, r1, r2, r3, r4, r5)
            goto L11
        L2b:
            int r10 = com.google.android.gms.f.d.y.a(r0, r9, r2, r11, r12)
            goto L11
        L30:
            r10 = 0
            r0 = 0
        L32:
            if (r2 >= r11) goto L61
            int r2 = com.google.android.gms.f.d.y.a(r9, r2, r12)
            int r3 = r12.f5709a
            int r4 = r3 >>> 3
            r5 = r3 & 7
            if (r4 == r1) goto L4f
            r6 = 3
            if (r4 == r6) goto L44
            goto L58
        L44:
            if (r5 != r1) goto L58
            int r2 = com.google.android.gms.f.d.y.e(r9, r2, r12)
            java.lang.Object r0 = r12.f5711c
            com.google.android.gms.f.d.ad r0 = (com.google.android.gms.f.d.ad) r0
            goto L32
        L4f:
            if (r5 != 0) goto L58
            int r2 = com.google.android.gms.f.d.y.a(r9, r2, r12)
            int r10 = r12.f5709a
            goto L32
        L58:
            r4 = 12
            if (r3 == r4) goto L61
            int r2 = com.google.android.gms.f.d.y.a(r3, r9, r2, r11, r12)
            goto L32
        L61:
            if (r0 == 0) goto L69
            int r10 = r10 << 3
            r10 = r10 | r1
            r8.a(r10, r0)
        L69:
            r10 = r2
            goto L11
        L6b:
            if (r10 != r11) goto L6e
            return
        L6e:
            com.google.android.gms.f.d.br r8 = com.google.android.gms.f.d.br.d()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.f.d.cy.a(java.lang.Object, byte[], int, int, com.google.android.gms.f.d.z):void");
    }

    @Override // com.google.android.gms.f.d.dk
    public final boolean a(T t, T t2) {
        if (!this.f5497b.a(t).equals(this.f5497b.a(t2))) {
            return false;
        }
        if (this.f5498c) {
            return this.f5499d.a(t).equals(this.f5499d.a(t2));
        }
        return true;
    }

    @Override // com.google.android.gms.f.d.dk
    public final int b(T t) {
        ec<?, ?> ecVar = this.f5497b;
        int iC = ecVar.c(ecVar.a(t)) + 0;
        return this.f5498c ? iC + this.f5499d.a(t).i() : iC;
    }

    @Override // com.google.android.gms.f.d.dk
    public final void b(T t, T t2) {
        dm.a(this.f5497b, t, t2);
        if (this.f5498c) {
            dm.a(this.f5499d, t, t2);
        }
    }

    @Override // com.google.android.gms.f.d.dk
    public final void c(T t) {
        this.f5497b.b(t);
        this.f5499d.c(t);
    }

    @Override // com.google.android.gms.f.d.dk
    public final boolean d(T t) {
        return this.f5499d.a(t).g();
    }
}
