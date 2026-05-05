package com.google.android.gms.f.d;

/* JADX INFO: loaded from: classes.dex */
final class cf extends cb {
    private cf() {
        super();
    }

    private static <E> bq<E> b(Object obj, long j) {
        return (bq) ej.f(obj, j);
    }

    @Override // com.google.android.gms.f.d.cb
    final void a(Object obj, long j) {
        b(obj, j).b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.google.android.gms.f.d.bq] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.google.android.gms.f.d.bq, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // com.google.android.gms.f.d.cb
    final <E> void a(Object obj, Object obj2, long j) {
        bq bqVarB = b(obj, j);
        ?? B = b(obj2, j);
        int size = bqVarB.size();
        int size2 = B.size();
        ?? r0 = bqVarB;
        r0 = bqVarB;
        if (size > 0 && size2 > 0) {
            boolean zA = bqVarB.a();
            ?? A = bqVarB;
            if (!zA) {
                A = bqVarB.a(size2 + size);
            }
            A.addAll(B);
            r0 = A;
        }
        if (size > 0) {
            B = r0;
        }
        ej.a(obj, j, (Object) B);
    }
}
