package com.google.c;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class j implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final m[] f9497a = new m[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<e, ?> f9498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m[] f9499c;

    @Override // com.google.c.m
    public o a(c cVar) throws k {
        a((Map<e, ?>) null);
        return c(cVar);
    }

    @Override // com.google.c.m
    public o a(c cVar, Map<e, ?> map) throws k {
        a(map);
        return c(cVar);
    }

    public o b(c cVar) throws k {
        if (this.f9499c == null) {
            a((Map<e, ?>) null);
        }
        return c(cVar);
    }

    public void a(Map<e, ?> map) {
        this.f9498b = map;
        boolean z = true;
        boolean z2 = map != null && map.containsKey(e.TRY_HARDER);
        Collection collection = map == null ? null : (Collection) map.get(e.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (!collection.contains(a.UPC_A) && !collection.contains(a.UPC_E) && !collection.contains(a.EAN_13) && !collection.contains(a.EAN_8) && !collection.contains(a.CODABAR) && !collection.contains(a.CODE_39) && !collection.contains(a.CODE_93) && !collection.contains(a.CODE_128) && !collection.contains(a.ITF) && !collection.contains(a.RSS_14) && !collection.contains(a.RSS_EXPANDED)) {
                z = false;
            }
            if (z && !z2) {
                arrayList.add(new com.google.c.f.i(map));
            }
            if (collection.contains(a.QR_CODE)) {
                arrayList.add(new com.google.c.h.a());
            }
            if (collection.contains(a.DATA_MATRIX)) {
                arrayList.add(new com.google.c.d.a());
            }
            if (collection.contains(a.AZTEC)) {
                arrayList.add(new com.google.c.a.b());
            }
            if (collection.contains(a.PDF_417)) {
                arrayList.add(new com.google.c.g.b());
            }
            if (collection.contains(a.MAXICODE)) {
                arrayList.add(new com.google.c.e.a());
            }
            if (z && z2) {
                arrayList.add(new com.google.c.f.i(map));
            }
        }
        if (arrayList.isEmpty()) {
            if (!z2) {
                arrayList.add(new com.google.c.f.i(map));
            }
            arrayList.add(new com.google.c.h.a());
            arrayList.add(new com.google.c.d.a());
            arrayList.add(new com.google.c.a.b());
            arrayList.add(new com.google.c.g.b());
            arrayList.add(new com.google.c.e.a());
            if (z2) {
                arrayList.add(new com.google.c.f.i(map));
            }
        }
        this.f9499c = (m[]) arrayList.toArray(f9497a);
    }

    @Override // com.google.c.m
    public void a() {
        m[] mVarArr = this.f9499c;
        if (mVarArr != null) {
            for (m mVar : mVarArr) {
                mVar.a();
            }
        }
    }

    private o c(c cVar) throws k {
        m[] mVarArr = this.f9499c;
        if (mVarArr != null) {
            for (m mVar : mVarArr) {
                try {
                    return mVar.a(cVar, this.f9498b);
                } catch (n unused) {
                }
            }
        }
        throw k.a();
    }
}
