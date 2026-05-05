package com.google.c.g;

import com.google.c.d;
import com.google.c.e;
import com.google.c.g;
import com.google.c.g.a.j;
import com.google.c.k;
import com.google.c.m;
import com.google.c.o;
import com.google.c.p;
import com.google.c.q;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final o[] f9417a = new o[0];

    @Override // com.google.c.m
    public void a() {
    }

    @Override // com.google.c.m
    public o a(com.google.c.c cVar) throws k, g, d {
        return a(cVar, (Map<e, ?>) null);
    }

    @Override // com.google.c.m
    public o a(com.google.c.c cVar, Map<e, ?> map) throws k, g, d {
        o[] oVarArrA = a(cVar, map, false);
        if (oVarArrA.length == 0 || oVarArrA[0] == null) {
            throw k.a();
        }
        return oVarArrA[0];
    }

    private static o[] a(com.google.c.c cVar, Map<e, ?> map, boolean z) throws k, g, d {
        ArrayList arrayList = new ArrayList();
        com.google.c.g.b.b bVarA = com.google.c.g.b.a.a(cVar, map, z);
        for (q[] qVarArr : bVarA.b()) {
            com.google.c.c.e eVarA = j.a(bVarA.a(), qVarArr[4], qVarArr[5], qVarArr[6], qVarArr[7], b(qVarArr), a(qVarArr));
            o oVar = new o(eVarA.c(), eVarA.a(), qVarArr, com.google.c.a.PDF_417);
            oVar.a(p.ERROR_CORRECTION_LEVEL, eVarA.e());
            c cVar2 = (c) eVarA.f();
            if (cVar2 != null) {
                oVar.a(p.PDF417_EXTRA_METADATA, cVar2);
            }
            arrayList.add(oVar);
        }
        return (o[]) arrayList.toArray(f9417a);
    }

    private static int a(q qVar, q qVar2) {
        if (qVar == null || qVar2 == null) {
            return 0;
        }
        return (int) Math.abs(qVar.a() - qVar2.a());
    }

    private static int b(q qVar, q qVar2) {
        return (qVar == null || qVar2 == null) ? Reader.READ_DONE : (int) Math.abs(qVar.a() - qVar2.a());
    }

    private static int a(q[] qVarArr) {
        return Math.max(Math.max(a(qVarArr[0], qVarArr[4]), (a(qVarArr[6], qVarArr[2]) * 17) / 18), Math.max(a(qVarArr[1], qVarArr[5]), (a(qVarArr[7], qVarArr[3]) * 17) / 18));
    }

    private static int b(q[] qVarArr) {
        return Math.min(Math.min(b(qVarArr[0], qVarArr[4]), (b(qVarArr[6], qVarArr[2]) * 17) / 18), Math.min(b(qVarArr[1], qVarArr[5]), (b(qVarArr[7], qVarArr[3]) * 17) / 18));
    }
}
