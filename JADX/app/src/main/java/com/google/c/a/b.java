package com.google.c.a;

import com.google.c.c;
import com.google.c.e;
import com.google.c.g;
import com.google.c.k;
import com.google.c.m;
import com.google.c.o;
import com.google.c.p;
import com.google.c.q;
import com.google.c.r;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b implements m {
    @Override // com.google.c.m
    public void a() {
    }

    @Override // com.google.c.m
    public o a(c cVar) throws k, g {
        return a(cVar, null);
    }

    @Override // com.google.c.m
    public o a(c cVar, Map<e, ?> map) throws k, g {
        q[] qVarArrE;
        q[] qVarArrE2;
        g gVar;
        r rVar;
        a aVarA;
        com.google.c.a.b.a aVar = new com.google.c.a.b.a(cVar.c());
        com.google.c.c.e eVarA = null;
        try {
            aVarA = aVar.a(false);
            qVarArrE = aVarA.e();
        } catch (g e) {
            e = e;
            qVarArrE = null;
        } catch (k e2) {
            e = e2;
            qVarArrE = null;
        }
        try {
            qVarArrE2 = qVarArrE;
            gVar = null;
            eVarA = new com.google.c.a.a.a().a(aVarA);
            e = null;
        } catch (g e3) {
            e = e3;
            qVarArrE2 = qVarArrE;
            gVar = e;
            e = null;
        } catch (k e4) {
            e = e4;
            qVarArrE2 = qVarArrE;
            gVar = null;
        }
        if (eVarA == null) {
            try {
                a aVarA2 = aVar.a(true);
                qVarArrE2 = aVarA2.e();
                eVarA = new com.google.c.a.a.a().a(aVarA2);
            } catch (g | k e5) {
                if (e != null) {
                    throw e;
                }
                if (gVar != null) {
                    throw gVar;
                }
                throw e5;
            }
        }
        q[] qVarArr = qVarArrE2;
        if (map != null && (rVar = (r) map.get(e.NEED_RESULT_POINT_CALLBACK)) != null) {
            for (q qVar : qVarArr) {
                rVar.a(qVar);
            }
        }
        o oVar = new o(eVarA.c(), eVarA.a(), eVarA.b(), qVarArr, com.google.c.a.AZTEC, System.currentTimeMillis());
        List<byte[]> listD = eVarA.d();
        if (listD != null) {
            oVar.a(p.BYTE_SEGMENTS, listD);
        }
        String strE = eVarA.e();
        if (strE != null) {
            oVar.a(p.ERROR_CORRECTION_LEVEL, strE);
        }
        return oVar;
    }
}
