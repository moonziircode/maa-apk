package com.google.android.gms.f.j;

/* JADX INFO: loaded from: classes.dex */
final class jq extends js {
    private jq() {
        super(null);
    }

    /* synthetic */ jq(jp jpVar) {
        super(null);
    }

    @Override // com.google.android.gms.f.j.js
    final void a(Object obj, long j) {
        ((je) ls.e(obj, j)).b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.android.gms.f.j.je] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r6v2, types: [com.google.android.gms.f.j.je, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v4 */
    @Override // com.google.android.gms.f.j.js
    final <E> void a(Object obj, Object obj2, long j) {
        je jeVar = (je) ls.e(obj, j);
        ?? r6 = (je) ls.e(obj2, j);
        int size = jeVar.size();
        int size2 = r6.size();
        ?? r0 = jeVar;
        r0 = jeVar;
        if (size > 0 && size2 > 0) {
            boolean zC = jeVar.c();
            ?? A = jeVar;
            if (!zC) {
                A = jeVar.a(size2 + size);
            }
            A.addAll(r6);
            r0 = A;
        }
        if (size > 0) {
            r6 = r0;
        }
        ls.a(obj, j, (Object) r6);
    }
}
