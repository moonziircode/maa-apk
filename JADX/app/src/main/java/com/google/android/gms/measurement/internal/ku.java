package com.google.android.gms.measurement.internal;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class ku extends jm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f8158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Set<Integer> f8159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<Integer, ko> f8160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Long f8161d;
    private Long e;

    ku(jw jwVar) {
        super(jwVar);
    }

    private final ko a(Integer num) {
        if (this.f8160c.containsKey(num)) {
            return this.f8160c.get(num);
        }
        ko koVar = new ko(this, this.f8158a, null);
        this.f8160c.put(num, koVar);
        return koVar;
    }

    private final boolean a(int i, int i2) {
        ko koVar = this.f8160c.get(Integer.valueOf(i));
        if (koVar == null) {
            return false;
        }
        return koVar.e.get(i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:400:0x0a1e, code lost:
    
        r0 = r65.s.y_().i();
        r6 = com.google.android.gms.measurement.internal.dn.a(r65.f8158a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:401:0x0a32, code lost:
    
        if (r7.i() == false) goto L403;
     */
    /* JADX WARN: Code restructure failed: missing block: B:402:0x0a34, code lost:
    
        r7 = java.lang.Integer.valueOf(r7.a());
     */
    /* JADX WARN: Code restructure failed: missing block: B:403:0x0a3d, code lost:
    
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:404:0x0a3e, code lost:
    
        r0.a("Invalid property filter ID. appId, id", r6, java.lang.String.valueOf(r7));
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02e1 A[PHI: r0 r5
      0x02e1: PHI (r0v64 java.util.Map) = (r0v46 java.util.Map), (r0v66 java.util.Map), (r0v40 java.util.Map) binds: [B:129:0x030e, B:118:0x02e9, B:115:0x02df] A[DONT_GENERATE, DONT_INLINE]
      0x02e1: PHI (r5v16 android.database.Cursor) = (r5v9 android.database.Cursor), (r5v17 android.database.Cursor), (r5v17 android.database.Cursor) binds: [B:129:0x030e, B:118:0x02e9, B:115:0x02df] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x072a A[PHI: r0 r11 r13 r25 r28 r29
      0x072a: PHI (r0v97 java.util.Map) = (r0v99 java.util.Map), (r0v108 java.util.Map) binds: [B:294:0x0760, B:278:0x0728] A[DONT_GENERATE, DONT_INLINE]
      0x072a: PHI (r11v14 android.database.Cursor) = (r11v15 android.database.Cursor), (r11v17 android.database.Cursor) binds: [B:294:0x0760, B:278:0x0728] A[DONT_GENERATE, DONT_INLINE]
      0x072a: PHI (r13v12 java.lang.String) = (r13v13 java.lang.String), (r13v16 java.lang.String) binds: [B:294:0x0760, B:278:0x0728] A[DONT_GENERATE, DONT_INLINE]
      0x072a: PHI (r25v4 java.lang.String) = (r25v5 java.lang.String), (r25v7 java.lang.String) binds: [B:294:0x0760, B:278:0x0728] A[DONT_GENERATE, DONT_INLINE]
      0x072a: PHI (r28v7 java.lang.String) = (r28v8 java.lang.String), (r28v13 java.lang.String) binds: [B:294:0x0760, B:278:0x0728] A[DONT_GENERATE, DONT_INLINE]
      0x072a: PHI (r29v7 java.lang.String) = (r29v8 java.lang.String), (r29v14 java.lang.String) binds: [B:294:0x0760, B:278:0x0728] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0785  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x082d  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x08f8 A[PHI: r0 r13 r67
      0x08f8: PHI (r0v150 java.util.Map) = (r0v152 java.util.Map), (r0v158 java.util.Map) binds: [B:365:0x091e, B:354:0x08f6] A[DONT_GENERATE, DONT_INLINE]
      0x08f8: PHI (r13v31 android.database.Cursor) = (r13v32 android.database.Cursor), (r13v33 android.database.Cursor) binds: [B:365:0x091e, B:354:0x08f6] A[DONT_GENERATE, DONT_INLINE]
      0x08f8: PHI (r67v7 java.util.Iterator<com.google.android.gms.f.j.fb>) = (r67v8 java.util.Iterator<com.google.android.gms.f.j.fb>), (r67v11 java.util.Iterator<com.google.android.gms.f.j.fb>) binds: [B:365:0x091e, B:354:0x08f6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0a7b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b4 A[Catch: SQLiteException -> 0x0228, all -> 0x0b0b, TRY_LEAVE, TryCatch #12 {SQLiteException -> 0x0228, blocks: (B:61:0x01ae, B:63:0x01b4, B:67:0x01c4, B:68:0x01c9, B:69:0x01d3, B:70:0x01e3, B:72:0x01f2), top: B:450:0x01ae }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01c4 A[Catch: SQLiteException -> 0x0228, all -> 0x0b0b, TRY_ENTER, TryCatch #12 {SQLiteException -> 0x0228, blocks: (B:61:0x01ae, B:63:0x01b4, B:67:0x01c4, B:68:0x01c9, B:69:0x01d3, B:70:0x01e3, B:72:0x01f2), top: B:450:0x01ae }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0251  */
    /* JADX WARN: Type inference failed for: r4v45, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v41, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v45, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v47, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8, types: [android.database.Cursor] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final java.util.List<com.google.android.gms.f.j.ed> a(java.lang.String r66, java.util.List<com.google.android.gms.f.j.eh> r67, java.util.List<com.google.android.gms.f.j.fb> r68, java.lang.Long r69, java.lang.Long r70) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2835
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.ku.a(java.lang.String, java.util.List, java.util.List, java.lang.Long, java.lang.Long):java.util.List");
    }

    @Override // com.google.android.gms.measurement.internal.jm
    protected final boolean m() {
        return false;
    }
}
