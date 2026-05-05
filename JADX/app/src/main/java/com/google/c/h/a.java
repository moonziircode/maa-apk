package com.google.c.h;

import com.google.c.c;
import com.google.c.d;
import com.google.c.g;
import com.google.c.h.a.e;
import com.google.c.h.a.i;
import com.google.c.k;
import com.google.c.m;
import com.google.c.o;
import com.google.c.p;
import com.google.c.q;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final q[] f9429a = new q[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f9430b = new e();

    @Override // com.google.c.m
    public void a() {
    }

    @Override // com.google.c.m
    public o a(c cVar) throws k, g, d {
        return a(cVar, (Map<com.google.c.e, ?>) null);
    }

    @Override // com.google.c.m
    public final o a(c cVar, Map<com.google.c.e, ?> map) throws k, g, d {
        q[] qVarArrE;
        com.google.c.c.e eVarA;
        if (map != null && map.containsKey(com.google.c.e.PURE_BARCODE)) {
            eVarA = this.f9430b.a(a(cVar.c()), map);
            qVarArrE = f9429a;
        } else {
            com.google.c.c.g gVarA = new com.google.c.h.b.c(cVar.c()).a(map);
            com.google.c.c.e eVarA2 = this.f9430b.a(gVarA.d(), map);
            qVarArrE = gVarA.e();
            eVarA = eVarA2;
        }
        if (eVarA.f() instanceof i) {
            ((i) eVarA.f()).a(qVarArrE);
        }
        o oVar = new o(eVarA.c(), eVarA.a(), qVarArrE, com.google.c.a.QR_CODE);
        List<byte[]> listD = eVarA.d();
        if (listD != null) {
            oVar.a(p.BYTE_SEGMENTS, listD);
        }
        String strE = eVarA.e();
        if (strE != null) {
            oVar.a(p.ERROR_CORRECTION_LEVEL, strE);
        }
        if (eVarA.g()) {
            oVar.a(p.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(eVarA.i()));
            oVar.a(p.STRUCTURED_APPEND_PARITY, Integer.valueOf(eVarA.h()));
        }
        return oVar;
    }

    private static com.google.c.c.b a(com.google.c.c.b bVar) throws k {
        int[] iArrC = bVar.c();
        int[] iArrD = bVar.d();
        if (iArrC == null || iArrD == null) {
            throw k.a();
        }
        float fA = a(iArrC, bVar);
        int i = iArrC[1];
        int i2 = iArrD[1];
        int i3 = iArrC[0];
        int i4 = iArrD[0];
        if (i3 >= i4 || i >= i2) {
            throw k.a();
        }
        int i5 = i2 - i;
        if (i5 != i4 - i3 && (i4 = i3 + i5) >= bVar.e()) {
            throw k.a();
        }
        int iRound = Math.round(((i4 - i3) + 1) / fA);
        int iRound2 = Math.round((i5 + 1) / fA);
        if (iRound <= 0 || iRound2 <= 0) {
            throw k.a();
        }
        if (iRound2 != iRound) {
            throw k.a();
        }
        int i6 = (int) (fA / 2.0f);
        int i7 = i + i6;
        int i8 = i3 + i6;
        int i9 = (((int) ((iRound - 1) * fA)) + i8) - i4;
        if (i9 > 0) {
            if (i9 > i6) {
                throw k.a();
            }
            i8 -= i9;
        }
        int i10 = (((int) ((iRound2 - 1) * fA)) + i7) - i2;
        if (i10 > 0) {
            if (i10 > i6) {
                throw k.a();
            }
            i7 -= i10;
        }
        com.google.c.c.b bVar2 = new com.google.c.c.b(iRound, iRound2);
        for (int i11 = 0; i11 < iRound2; i11++) {
            int i12 = ((int) (i11 * fA)) + i7;
            for (int i13 = 0; i13 < iRound; i13++) {
                if (bVar.a(((int) (i13 * fA)) + i8, i12)) {
                    bVar2.b(i13, i11);
                }
            }
        }
        return bVar2;
    }

    private static float a(int[] iArr, com.google.c.c.b bVar) throws k {
        int iF = bVar.f();
        int iE = bVar.e();
        int i = iArr[0];
        boolean z = true;
        int i2 = iArr[1];
        int i3 = 0;
        while (i < iE && i2 < iF) {
            if (z != bVar.a(i, i2)) {
                i3++;
                if (i3 == 5) {
                    break;
                }
                z = !z;
            }
            i++;
            i2++;
        }
        if (i == iE || i2 == iF) {
            throw k.a();
        }
        return (i - iArr[0]) / 7.0f;
    }
}
