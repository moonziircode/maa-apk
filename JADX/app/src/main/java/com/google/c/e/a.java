package com.google.c.e;

import com.google.c.c.b;
import com.google.c.d;
import com.google.c.e;
import com.google.c.e.a.c;
import com.google.c.g;
import com.google.c.k;
import com.google.c.m;
import com.google.c.o;
import com.google.c.p;
import com.google.c.q;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final q[] f9276a = new q[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f9277b = new c();

    @Override // com.google.c.m
    public void a() {
    }

    @Override // com.google.c.m
    public o a(com.google.c.c cVar) throws k, g, d {
        return a(cVar, null);
    }

    @Override // com.google.c.m
    public o a(com.google.c.c cVar, Map<e, ?> map) throws k, g, d {
        com.google.c.c.e eVarA = this.f9277b.a(a(cVar.c()), map);
        o oVar = new o(eVarA.c(), eVarA.a(), f9276a, com.google.c.a.MAXICODE);
        String strE = eVarA.e();
        if (strE != null) {
            oVar.a(p.ERROR_CORRECTION_LEVEL, strE);
        }
        return oVar;
    }

    private static b a(b bVar) throws k {
        int[] iArrB = bVar.b();
        if (iArrB == null) {
            throw k.a();
        }
        int i = iArrB[0];
        int i2 = iArrB[1];
        int i3 = iArrB[2];
        int i4 = iArrB[3];
        b bVar2 = new b(30, 33);
        for (int i5 = 0; i5 < 33; i5++) {
            int i6 = (((i5 * i4) + (i4 / 2)) / 33) + i2;
            for (int i7 = 0; i7 < 30; i7++) {
                if (bVar.a(((((i7 * i3) + (i3 / 2)) + (((i5 & 1) * i3) / 2)) / 30) + i, i6)) {
                    bVar2.b(i7, i5);
                }
            }
        }
        return bVar2;
    }
}
