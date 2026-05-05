package com.google.c.d;

import com.google.c.c;
import com.google.c.c.b;
import com.google.c.d.a.d;
import com.google.c.e;
import com.google.c.g;
import com.google.c.k;
import com.google.c.m;
import com.google.c.o;
import com.google.c.p;
import com.google.c.q;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final q[] f9245a = new q[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f9246b = new d();

    @Override // com.google.c.m
    public void a() {
    }

    @Override // com.google.c.m
    public o a(c cVar) throws k, g, com.google.c.d {
        return a(cVar, (Map<e, ?>) null);
    }

    @Override // com.google.c.m
    public o a(c cVar, Map<e, ?> map) throws k, g, com.google.c.d {
        q[] qVarArrE;
        com.google.c.c.e eVarA;
        if (map != null && map.containsKey(e.PURE_BARCODE)) {
            eVarA = this.f9246b.a(a(cVar.c()));
            qVarArrE = f9245a;
        } else {
            com.google.c.c.g gVarA = new com.google.c.d.b.a(cVar.c()).a();
            com.google.c.c.e eVarA2 = this.f9246b.a(gVarA.d());
            qVarArrE = gVarA.e();
            eVarA = eVarA2;
        }
        o oVar = new o(eVarA.c(), eVarA.a(), qVarArrE, com.google.c.a.DATA_MATRIX);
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

    private static b a(b bVar) throws k {
        int[] iArrC = bVar.c();
        int[] iArrD = bVar.d();
        if (iArrC == null || iArrD == null) {
            throw k.a();
        }
        int iA = a(iArrC, bVar);
        int i = iArrC[1];
        int i2 = iArrD[1];
        int i3 = iArrC[0];
        int i4 = ((iArrD[0] - i3) + 1) / iA;
        int i5 = ((i2 - i) + 1) / iA;
        if (i4 <= 0 || i5 <= 0) {
            throw k.a();
        }
        int i6 = iA / 2;
        int i7 = i + i6;
        int i8 = i3 + i6;
        b bVar2 = new b(i4, i5);
        for (int i9 = 0; i9 < i5; i9++) {
            int i10 = (i9 * iA) + i7;
            for (int i11 = 0; i11 < i4; i11++) {
                if (bVar.a((i11 * iA) + i8, i10)) {
                    bVar2.b(i11, i9);
                }
            }
        }
        return bVar2;
    }

    private static int a(int[] iArr, b bVar) throws k {
        int iE = bVar.e();
        int i = iArr[0];
        int i2 = iArr[1];
        while (i < iE && bVar.a(i, i2)) {
            i++;
        }
        if (i == iE) {
            throw k.a();
        }
        int i3 = i - iArr[0];
        if (i3 != 0) {
            return i3;
        }
        throw k.a();
    }
}
